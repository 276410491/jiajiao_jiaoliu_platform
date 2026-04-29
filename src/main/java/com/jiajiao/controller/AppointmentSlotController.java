package com.jiajiao.controller;
import com.jiajiao.entity.dto.AppointmentSlotCreateDTO;
import com.jiajiao.entity.dto.ScheduleInfo;
import com.jiajiao.entity.po.AppointmentSlot;
import com.jiajiao.entity.vo.AppointmentSlotVO;
import com.jiajiao.entity.vo.ResultVO;
import com.jiajiao.service.AppointmentSlotService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;


import java.util.ArrayList;
import java.util.List;

@Validated
@RestController
@RequestMapping("/appointment")
public class AppointmentSlotController {

    @Autowired
    private AppointmentSlotService appointmentSlotService;

    @PostMapping("/create")
    public ResultVO<AppointmentSlot> createAppointment(@Validated @RequestBody AppointmentSlotCreateDTO appointmentSlotCreateDTO) {
        AppointmentSlot appointmentSlot=new AppointmentSlot();
        appointmentSlot.setUserId(appointmentSlotCreateDTO.getUserId());
        appointmentSlot.setTeacherId(appointmentSlotCreateDTO.getTeacherId());
        appointmentSlot.setStartTime(appointmentSlotCreateDTO.getStartTime());
        appointmentSlot.setEndTime(appointmentSlotCreateDTO.getEndTime());
        appointmentSlot.setTeachingMode(appointmentSlotCreateDTO.getTeachingMode());
        appointmentSlot.setDescription(appointmentSlotCreateDTO.getDescription());
        appointmentSlot.setTeachingAddress(appointmentSlotCreateDTO.getTeachingAddress());
        ScheduleInfo scheduleInfo=new ScheduleInfo();
        scheduleInfo.setWeekday(appointmentSlotCreateDTO.getWeekday());
        scheduleInfo.setStartTime(appointmentSlotCreateDTO.getStartDayTime());
        scheduleInfo.setEndTime(appointmentSlotCreateDTO.getEndDayTime());
        List<ScheduleInfo> list=new ArrayList<>();
        list.add(scheduleInfo);
        appointmentSlot.setAppointmentTimes(list);
        System.out.println(appointmentSlotCreateDTO);

        appointmentSlotService.createAppointment(appointmentSlot);
        return ResultVO.success(null);
    }

    @RequestMapping("/delete")
    public ResultVO<String> deleteAppointment(@RequestAttribute("userId")Long userId, @RequestBody AppointmentSlot appointmentSlot) {
        appointmentSlotService.deleteAppointment(userId,appointmentSlot.getAppointmentId());
        return ResultVO.success("删除成功", null);
    }

    @RequestMapping("/update")
    public ResultVO<String> updateAppointment(@RequestBody AppointmentSlot appointmentSlot) {
        appointmentSlotService.updateAppointment(appointmentSlot);
        return ResultVO.success("更新成功", null);
    }

    @RequestMapping("/getAppointmentById")
    public ResultVO<AppointmentSlotVO> getAppointmentById(@RequestBody AppointmentSlot appointmentSlot) {
        AppointmentSlotVO appointment = appointmentSlotService.getAppointmentById(appointmentSlot.getAppointmentId());
        return ResultVO.success(appointment);
    }


    @RequestMapping("/teacher")
    public ResultVO<List<AppointmentSlotVO>> getAppointmentsByTeacherId(@RequestBody AppointmentSlot appointmentSlot) {
        return ResultVO.success(appointmentSlotService.getAppointmentsByTeacherId(appointmentSlot));
    }

    @RequestMapping("/user")
    public ResultVO<List<AppointmentSlotVO>> getAppointmentsByUserId(@RequestBody AppointmentSlot appointmentSlot) {
        return ResultVO.success(appointmentSlotService.getAppointmentsByUserId(appointmentSlot.getUserId()));
    }

}
