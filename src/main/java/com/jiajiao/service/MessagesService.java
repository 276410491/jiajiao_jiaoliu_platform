package com.jiajiao.service;

import com.jiajiao.entity.po.Messages;
import com.jiajiao.entity.vo.MessagesVO;

import java.util.List;

public interface MessagesService {

    void sendMessage(Messages messages);

    Messages getMessageById(Long messagesId);

    List<Messages> getConversation(Long userId1, Long userId2);

    List<Messages> getUnreadMessages(Long receiverId);

    Boolean markAsRead(Long messagesId, Long userId);

    Boolean deleteMessage(Long messagesId, Long userId);

    List<Messages> getMessagesByOrderId(Long orderId);

    List<MessagesVO> loadContact(Long userId);
}
