/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.university.notifications.notification;

/**
 *
 * @author PATINO
 */

import com.university.notifications.model.Recipient;

public class MobileAppNotification extends Notification {

    private final String appSection;

    public MobileAppNotification(String code, Recipient recipient, String message, String appSection) {
        super(code, recipient, message);
        this.appSection = appSection;
    }

    @Override
    protected void validateRecipientData() {
        if (getRecipient().getDeviceToken() == null || getRecipient().getDeviceToken().isBlank()) {
            throw new IllegalStateException("El destinatario no tiene un dispositivo móvil registrado.");
        }
    }

    @Override
    protected void performDelivery() {
        System.out.println("Enviando notificación a la aplicación móvil...");
        System.out.println("Dispositivo destino: " + getRecipient().getDeviceToken());
        System.out.println("Sección de la app: " + appSection);
        System.out.println("Contenido: " + getMessage());
    }

    @Override
    protected String getChannelName() {
        return "notificación en aplicación móvil";
    }

    @Override
    protected String getAdditionalDetails() {
        return "Sección: " + appSection + " | Token: " + getRecipient().getDeviceToken();
    }
}