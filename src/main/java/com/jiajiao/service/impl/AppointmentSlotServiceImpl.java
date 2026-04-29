package com.jiajiao.service.impl;
import com.jiajiao.entity.dto.ScheduleInfo;
import com.jiajiao.entity.po.AppointmentSlot;
import com.jiajiao.entity.po.Orders;
import com.jiajiao.entity.po.TeacherProfile;
import com.jiajiao.entity.vo.AppointmentSlotVO;
import com.jiajiao.mapper.AppointmentSlotMapper;
import com.jiajiao.mapper.TeacherProfileMapper;
import com.jiajiao.service.AppointmentSlotService;
import com.jiajiao.service.OrdersService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

@Slf4j
@Service
public class AppointmentSlotServiceImpl implements AppointmentSlotService {

    @Autowired
    private AppointmentSlotMapper appointmentSlotMapper;

    @Autowired
    private TeacherProfileMapper teacherProfileMapper;

    @Autowired
    private OrdersService ordersService;

    @Override
    public void createAppointment(AppointmentSlot appointmentSlot) {
        appointmentSlot.setStatus(0);
        
        try {
            appointmentSlotMapper.insert(appointmentSlot);
        } catch (Exception e) {
            throw new RuntimeException(e+"创建预约失败");
        }
    }

    @Override
    public Integer deleteAppointment(Long userId,Long appointmentId) {
        if (appointmentId == null) {
            throw new IllegalArgumentException("预约ID不能为空");
        }
        
        AppointmentSlot appointment = appointmentSlotMapper.selectById(appointmentId);
        if (appointment == null) {
            throw new RuntimeException("预约不存在");
        }
        
        try {
            return appointmentSlotMapper.deleteById(appointmentId);
        } catch (Exception e) {
            throw new RuntimeException("删除预约失败");
        }
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public Integer updateAppointment(AppointmentSlot appointmentSlot) {
        if (appointmentSlot.getAppointmentId() == null) {
            throw new IllegalArgumentException("预约ID不能为空");
        }
        AppointmentSlot existingAppointment = appointmentSlotMapper.selectById(appointmentSlot.getAppointmentId());
        if (existingAppointment == null) {
            throw new RuntimeException("预约不存在");
        }

        if (existingAppointment.getStatus() != 0) {
            throw new RuntimeException("该预约已处理，无法重复操作");
        }
        try {
            Integer result = appointmentSlotMapper.updateById(appointmentSlot);

            if (appointmentSlot.getStatus() != null && appointmentSlot.getStatus() == 1) {
                createOrderFromAppointment(existingAppointment);
            }

            return result;
        } catch (RuntimeException e) {
            throw e;
        } catch (Exception e) {
            throw new RuntimeException("更新预约失败");
        }
    }

    private void createOrderFromAppointment(AppointmentSlot appointment) {
        TeacherProfile teacherProfile = teacherProfileMapper.selectByUserId(appointment.getTeacherId());
        if (teacherProfile == null) {
            throw new RuntimeException("教师不存在");
        }

        if (teacherProfile.getHourlyRate() == null || teacherProfile.getHourlyRate() <= 0) {
            throw new RuntimeException("教师时薪设置不正确");
        }

        if (appointment.getAppointmentTimes() == null || appointment.getAppointmentTimes().isEmpty()) {
            throw new RuntimeException("预约时间信息不完整");
        }

        ScheduleInfo firstSchedule = appointment.getAppointmentTimes().get(0);

        BigDecimal hourlyRate = new BigDecimal(teacherProfile.getHourlyRate());

        int totalHours = calculateTotalHours(appointment.getStartTime(), appointment.getEndTime(),
                appointment.getAppointmentTimes());

        BigDecimal totalAmount = hourlyRate.multiply(new BigDecimal(totalHours));

        Orders order = new Orders();
        order.setStudentId(appointment.getUserId());
        order.setTeacherId(appointment.getTeacherId());
        order.setSubject(teacherProfile.getMajorSubjects());
        order.setGradeLevel(teacherProfile.getSubjectLevel());
        order.setTeachingMode(appointment.getTeachingMode());
        order.setTeachingAddress(appointment.getTeachingAddress());
        order.setTotalHours(totalHours);
        order.setHoursPerSession(calculateSessionHours(firstSchedule));
        order.setHourlyRate(hourlyRate);
        order.setTotalAmount(totalAmount);//TODO 计算天数
        order.setOrderStatus(0);
        order.setScheduleInfo(appointment.getAppointmentTimes());
        order.setStudentRequirements(appointment.getDescription());
        order.setTeacherNotes("");
        order.setParentContact("");
        order.setStartDate(appointment.getStartTime());
        order.setEndDate(appointment.getEndTime());

        ordersService.createOrder(order);

        AppointmentSlot updateSlot = new AppointmentSlot();
        updateSlot.setAppointmentId(appointment.getAppointmentId());
        updateSlot.setOrderId(order.getOrdersId());
        appointmentSlotMapper.updateById(updateSlot);

    }

    private int calculateTotalHours(LocalDate startDate, LocalDate endDate, List<ScheduleInfo> schedules) {
        if (schedules == null || schedules.isEmpty()) {
            return 0;
        }

        int totalHours = 0;
        
        for (ScheduleInfo schedule : schedules) {
            if (schedule.getStartTime() == null || schedule.getEndTime() == null || schedule.getWeekday() == null) {
                continue;
            }
            
            int sessionHours = (int) java.time.temporal.ChronoUnit.HOURS.between(
                    schedule.getStartTime(), schedule.getEndTime());
            
            if (sessionHours <= 0) {
                continue;
            }
            
            String[] weekdays = schedule.getWeekday().split(",");
            
            for (String weekday : weekdays) {
                String trimmedWeekday = weekday.trim();
                int targetDayOfWeek = convertWeekdayToInt(trimmedWeekday);
                
                if (targetDayOfWeek == -1) {
                    continue;
                }
                
                long count = countDaysOfWeekInRange(startDate, endDate, targetDayOfWeek);
                totalHours += sessionHours * count;
            }
        }
        
        return totalHours;
    }

    private int convertWeekdayToInt(String weekday) {
        switch (weekday) {
            case "周一": return 1;
            case "周二": return 2;
            case "周三": return 3;
            case "周四": return 4;
            case "周五": return 5;
            case "周六": return 6;
            case "周日": return 7;
            default: return -1;
        }
    }

    private long countDaysOfWeekInRange(LocalDate startDate, LocalDate endDate, int dayOfWeek) {
        if (startDate.isAfter(endDate)) {
            return 0;
        }
        
        LocalDate firstOccurrence = startDate;
        while (firstOccurrence.getDayOfWeek().getValue() != dayOfWeek) {
            firstOccurrence = firstOccurrence.plusDays(1);
            if (firstOccurrence.isAfter(endDate)) {
                return 0;
            }
        }
        
        long daysBetween = java.time.temporal.ChronoUnit.DAYS.between(firstOccurrence, endDate);
        return (daysBetween / 7) + 1;
    }

    private int calculateSessionHours(ScheduleInfo schedule) {
        if (schedule.getStartTime() == null || schedule.getEndTime() == null) {
            return 0;
        }
        return (int) java.time.temporal.ChronoUnit.HOURS.between(schedule.getStartTime(), schedule.getEndTime());
    }

    @Override
    public AppointmentSlotVO getAppointmentById(Long appointmentId) {
        if (appointmentId == null) {
            throw new IllegalArgumentException("预约ID不能为空");
        }
        
        AppointmentSlotVO appointment = appointmentSlotMapper.joinSelectById(appointmentId);
        if (appointment == null) {
            throw new RuntimeException("预约不存在");
        }

        if (appointment.getAppointmentTimes() != null && !appointment.getAppointmentTimes().isEmpty()) {
            ScheduleInfo firstSchedule = appointment.getAppointmentTimes().get(0);
            appointment.setWeekday(firstSchedule.getWeekday());
            appointment.setStartDayTime(firstSchedule.getStartTime());
            appointment.setEndDayTime(firstSchedule.getEndTime());
        }

        return appointment;
    }

    @Override
    public List<AppointmentSlotVO> getAppointmentsByTeacherId(AppointmentSlot appointmentSlot) {
        if (appointmentSlot.getTeacherId() == null) {
            throw new IllegalArgumentException("教师ID不能为空");
        }
        List<AppointmentSlotVO> list= appointmentSlotMapper.selectByTeacherId(appointmentSlot);

        list.forEach(vo -> {
            if (vo.getAppointmentTimes() != null && !vo.getAppointmentTimes().isEmpty()) {
                ScheduleInfo firstSchedule = vo.getAppointmentTimes().get(0);
                vo.setWeekday(firstSchedule.getWeekday());
                vo.setStartDayTime(firstSchedule.getStartTime());
                vo.setEndDayTime(firstSchedule.getEndTime());
            }
        });
        return list;
    }

    @Override
    public List<AppointmentSlotVO> getAppointmentsByUserId(Long userId) {
        if (userId == null) {
            throw new IllegalArgumentException("用户ID不能为空");
        }
        List<AppointmentSlotVO> list = appointmentSlotMapper.selectByUserId(userId);

        list.forEach(vo -> {
            if (vo.getAppointmentTimes() != null && !vo.getAppointmentTimes().isEmpty()) {
                ScheduleInfo firstSchedule = vo.getAppointmentTimes().get(0);
                vo.setWeekday(firstSchedule.getWeekday());
                vo.setStartDayTime(firstSchedule.getStartTime());
                vo.setEndDayTime(firstSchedule.getEndTime());
            }
        });
        return list;
    }

}
