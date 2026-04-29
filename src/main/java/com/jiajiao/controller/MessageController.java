package com.jiajiao.controller;

import com.jiajiao.entity.po.Messages;
import com.jiajiao.entity.vo.MessagesVO;
import com.jiajiao.entity.vo.ResultVO;
import com.jiajiao.service.MessagesService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/message")
public class MessageController {
    @Autowired
    private MessagesService messagesService;


    @RequestMapping("/loadContact")
    public ResultVO<List<MessagesVO>> loadContact(@RequestAttribute("userId") Long userId) {
        return ResultVO.success(messagesService.loadContact(userId));
    }

    @RequestMapping("/send")
    public ResultVO<Messages> sendMessage(@RequestAttribute("userId") Long senderId, @RequestBody Messages messages) {
        //两个Id
        messages.setSenderId(senderId);
        messagesService.sendMessage(messages);
        return ResultVO.success(null);
    }


    @RequestMapping("/conversation/{userId2}")
    public ResultVO<List<Messages>> getConversation(@RequestAttribute("userId") Long userId1, @PathVariable Long userId2) {
        List<Messages> conversation = messagesService.getConversation(userId1, userId2);
        return ResultVO.success(conversation);
    }

    @RequestMapping("/unread")
    public ResultVO<List<Messages>> getUnreadMessages(@RequestAttribute("userId") Long receiverId) {
        List<Messages> unreadMessages = messagesService.getUnreadMessages(receiverId);
        return ResultVO.success(unreadMessages);
    }

    @RequestMapping("/read/{messagesId}")
    public ResultVO<Boolean> markAsRead(@PathVariable Long messagesId, @RequestAttribute("userId") Long userId) {
        Boolean result = messagesService.markAsRead(messagesId, userId);
        return ResultVO.success(result);
    }

    @RequestMapping("/{messagesId}")
    public ResultVO<Boolean> deleteMessage(@PathVariable Long messagesId, @RequestAttribute("userId") Long userId) {
        Boolean result = messagesService.deleteMessage(messagesId, userId);
        return ResultVO.success(result);
    }

    @RequestMapping("/order/{orderId}")
    public ResultVO<List<Messages>> getMessagesByOrderId(@PathVariable Long orderId) {
        List<Messages> messages = messagesService.getMessagesByOrderId(orderId);
        return ResultVO.success(messages);
    }
}
