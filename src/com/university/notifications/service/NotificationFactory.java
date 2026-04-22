/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.university.notifications.service;

/**
 *
 * @author PATINO
 */


import com.university.notifications.model.NotificationChannel;
import com.university.notifications.model.NotificationRequest;
import com.university.notifications.notification.EmailNotification;
import com.university.notifications.notification.MobileAppNotification;
import com.university.notifications.notification.Notification;
import com.university.notifications.notification.SmsNotification;
import com.university.notifications.util.CodeGenerator;

public class NotificationFactory {

    private final NotificationMessageBuilder messageBuilder;
    private final CodeGenerator codeGenerator;

    public NotificationFactory(NotificationMessageBuilder messageBuilder, CodeGenerator codeGenerator) {
        this.messageBuilder = messageBuilder;
        this.codeGenerator = codeGenerator;
    }

    // Crea la notificación concreta según el canal solicitado.
    public Notification createNotification(NotificationRequest request) {
        String code = codeGenerator.generateCode(request.getChannel());
        String message = messageBuilder.buildMessage(request.getScenario(), request.getRecipient());

        return switch (request.getChannel()) {
            case EMAIL -> new EmailNotification(
                    code,
                    request.getRecipient(),
                    message,
                    messageBuilder.buildEmailSubject(request.getScenario())
            );
            case SMS -> new SmsNotification(
                    code,
                    request.getRecipient(),
                    message
            );
            case MOBILE_APP -> new MobileAppNotification(
                    code,
                    request.getRecipient(),
                    message,
                    messageBuilder.buildAppSection(request.getScenario())
            );
        };
    }
}