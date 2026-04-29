package com.jiajiao.mapper;

import com.jiajiao.entity.po.AppointmentSlot;
import com.jiajiao.entity.vo.AppointmentSlotVO;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

@Mapper
public interface AppointmentSlotMapper {

    Integer insert(@Param("bean") AppointmentSlot appointmentSlot);

    Integer deleteById(@Param("appointmentId") Long appointmentId);

    Integer updateById(@Param("bean") AppointmentSlot appointmentSlot);

    AppointmentSlot selectById(@Param("appointmentId") Long appointmentId);


    List<AppointmentSlotVO> selectByTeacherId(@Param("query") AppointmentSlot appointmentSlot);

    List<AppointmentSlotVO> selectByUserId(@Param("userId") Long userId);

    AppointmentSlotVO joinSelectById(@Param("appointmentId") Long appointmentId);
}
