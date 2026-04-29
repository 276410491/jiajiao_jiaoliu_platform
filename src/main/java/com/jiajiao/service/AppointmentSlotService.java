package com.jiajiao.service;
import com.jiajiao.entity.po.AppointmentSlot;
import com.jiajiao.entity.vo.AppointmentSlotVO;

import java.util.List;

public interface AppointmentSlotService {

    void createAppointment(AppointmentSlot appointmentSlot);

    Integer deleteAppointment(Long userId,Long appointmentId);

    Integer updateAppointment(AppointmentSlot appointmentSlot);

    AppointmentSlotVO getAppointmentById(Long appointmentId);

    List<AppointmentSlotVO> getAppointmentsByTeacherId(AppointmentSlot appointmentSlot);

    List<AppointmentSlotVO> getAppointmentsByUserId(Long userId);


}
