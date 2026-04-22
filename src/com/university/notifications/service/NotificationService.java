/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.university.notifications.service;

/**
 *
 * @author PATINO
 */

import com.university.notifications.model.NotificationRequest;
import com.university.notifications.notification.Notification;

import java.util.ArrayList;
import java.util.List;

public class NotificationService {

    private final NotificationFactory notificationFactory;
    private final List<Notification> notificationHistory;

    public NotificationService(NotificationFactory notificationFactory) {
        this.notificationFactory = notificationFactory;
        this.notificationHistory = new ArrayList<>();
    }

    // Procesa la solicitud, aplica polimorfismo y guarda el historial.
    public void processNotification(NotificationRequest request) {
        Notification notification = notificationFactory.createNotification(request);
        notification.send();
        notification.printSummary();
        notificationHistory.add(notification);
    }

    // Imprime todas las notificaciones enviadas o fallidas.
    public void printNotificationHistory() {
        System.out.println();
        System.out.println("=========== HISTORIAL GENERAL DE NOTIFICACIONES ===========");

        if (notificationHistory.isEmpty()) {
            System.out.println("No hay notificaciones registradas.");
            return;
        }

        for (Notification notification : notificationHistory) {
            notification.printSummary();
        }
    }
}