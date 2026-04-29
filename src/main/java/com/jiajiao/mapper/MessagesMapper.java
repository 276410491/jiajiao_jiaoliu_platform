package com.jiajiao.mapper;
import com.jiajiao.entity.po.Messages;
import com.jiajiao.entity.vo.MessagesVO;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

@Mapper
public interface MessagesMapper {

    Integer insert(@Param("bean") Messages messages);

    Messages selectById(@Param("messagesId") Long messagesId);

    List<Messages> selectByConversation(@Param("userId1") Long userId1, @Param("userId2") Long userId2);

    List<Messages> selectUnreadMessages(@Param("receiverId") Long receiverId);

    Integer markAsRead(@Param("messagesId") Long messagesId);

    Integer deleteMessage(@Param("messagesId") Long messagesId, @Param("userId") Long userId);

    List<Messages> selectByOrderId(@Param("orderId") Long orderId);

    List<MessagesVO> loadContact(@Param("userId") Long userId);
}
