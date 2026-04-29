package com.jiajiao.service.impl;
import com.jiajiao.entity.po.Messages;
import com.jiajiao.entity.vo.MessagesVO;
import com.jiajiao.mapper.MessagesMapper;
import com.jiajiao.service.MessagesService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Slf4j
@Service
public class MessagesServiceImpl implements MessagesService {

    @Autowired
    private MessagesMapper messagesMapper;

    @Override
    public void sendMessage(Messages messages) {
        if (messages.getSenderId() == null || messages.getReceiverId() == null) {
            throw new IllegalArgumentException("发送者和接收者ID不能为空");
        }
        if (messages.getContent() == null || messages.getContent().isEmpty()) {
            throw new IllegalArgumentException("消息内容不能为空");
        }
        if (messages.getMessageType() == null) {
            messages.setMessageType(0);
        }
        if (messages.getIsRead() == null) {
            messages.setIsRead(0);
        }
        
        messagesMapper.insert(messages);
    }

    @Override
    public Messages getMessageById(Long messagesId) {
        if (messagesId == null) {
            throw new IllegalArgumentException("消息ID不能为空");
        }
        Messages message = messagesMapper.selectById(messagesId);
        if (message == null) {
            throw new RuntimeException("消息不存在");
        }
        return message;
    }

    @Override
    public List<Messages> getConversation(Long userId1, Long userId2) {
        if (userId1 == null || userId2 == null) {
            throw new IllegalArgumentException("用户ID不能为空");
        }
        return messagesMapper.selectByConversation(userId1, userId2);
    }

    @Override
    public List<Messages> getUnreadMessages(Long receiverId) {
        if (receiverId == null) {
            throw new IllegalArgumentException("接收者ID不能为空");
        }
        return messagesMapper.selectUnreadMessages(receiverId);
    }

    @Override
    public Boolean markAsRead(Long messagesId, Long userId) {
        if (messagesId == null) {
            throw new IllegalArgumentException("消息ID不能为空");
        }
        Messages message = messagesMapper.selectById(messagesId);
        if (message == null) {
            throw new RuntimeException("消息不存在");
        }
        if (!message.getReceiverId().equals(userId)) {
            throw new RuntimeException("无权操作此消息");
        }
        return messagesMapper.markAsRead(messagesId) > 0;
    }

    @Override
    public Boolean deleteMessage(Long messagesId, Long userId) {
        if (messagesId == null) {
            throw new IllegalArgumentException("消息ID不能为空");
        }
        Messages message = messagesMapper.selectById(messagesId);
        if (message == null) {
            throw new RuntimeException("消息不存在");
        }
        if (!message.getSenderId().equals(userId)) {
            throw new RuntimeException("只能删除自己发送的消息");
        }
        return messagesMapper.deleteMessage(messagesId, userId) > 0;
    }

    @Override
    public List<Messages> getMessagesByOrderId(Long orderId) {
        if (orderId == null) {
            throw new IllegalArgumentException("订单ID不能为空");
        }
        return messagesMapper.selectByOrderId(orderId);
    }

    @Override
    public List<MessagesVO> loadContact(Long userId) {
        return messagesMapper.loadContact(userId);
    }
}
