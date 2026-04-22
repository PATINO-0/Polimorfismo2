/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package com.university.notifications;

/**
 *
 * @author PATINO
 */

import com.university.notifications.model.NotificationChannel;
import com.university.notifications.model.NotificationRequest;
import com.university.notifications.model.NotificationScenario;
import com.university.notifications.model.Recipient;
import com.university.notifications.service.NotificationFactory;
import com.university.notifications.service.NotificationMessageBuilder;
import com.university.notifications.service.NotificationService;
import com.university.notifications.util.CodeGenerator;

public class Main {

    public static void main(String[] args) {
        // Se crean las dependencias principales del sistema.
        NotificationMessageBuilder messageBuilder = new NotificationMessageBuilder();
        CodeGenerator codeGenerator = new CodeGenerator();
        NotificationFactory notificationFactory = new NotificationFactory(messageBuilder, codeGenerator);
        NotificationService notificationService = new NotificationService(notificationFactory);

        // Se crean destinatarios de ejemplo.
        Recipient student = new Recipient(
                "U001",
                "Laura Martínez",
                "laura.martinez@universidad.edu",
                "3001234567",
                "DEVICE-TOKEN-STUDENT-001"
        );

        Recipient parent = new Recipient(
                "U002",
                "Carlos Gómez",
                "carlos.gomez@correo.com",
                "3119876543",
                "DEVICE-TOKEN-PARENT-002"
        );

        Recipient teacher = new Recipient(
                "U003",
                "Ana Rodríguez",
                "ana.rodriguez@universidad.edu",
                "3204567890",
                "DEVICE-TOKEN-TEACHER-003"
        );

        // Se procesan diferentes notificaciones para demostrar herencia y polimorfismo.
        notificationService.processNotification(new NotificationRequest(
                NotificationScenario.GRADE_PUBLICATION,
                NotificationChannel.EMAIL,
                student
        ));

        notificationService.processNotification(new NotificationRequest(
                NotificationScenario.TUITION_PAYMENT_REMINDER,
                NotificationChannel.SMS,
                parent
        ));

        notificationService.processNotification(new NotificationRequest(
                NotificationScenario.CLASS_CANCELLATION,
                NotificationChannel.MOBILE_APP,
                teacher
        ));

        notificationService.processNotification(new NotificationRequest(
                NotificationScenario.ACADEMIC_EVENT_REGISTRATION_CONFIRMATION,
                NotificationChannel.EMAIL,
                student
        ));

        // Se imprime el historial completo.
        notificationService.printNotificationHistory();
    }
}