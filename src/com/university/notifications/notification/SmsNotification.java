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

public class SmsNotification extends Notification {

    public SmsNotification(String code, Recipient recipient, String message) {
        super(code, recipient, message);
    }

    @Override
    protected void validateRecipientData() {
        if (getRecipient().getPhoneNumber() == null || getRecipient().getPhoneNumber().isBlank()) {
            throw new IllegalStateException("El destinatario no tiene un número de celular registrado.");
        }
    }

    @Override
    protected void performDelivery() {
        System.out.println("Enviando mensaje de texto...");
        System.out.println("Número destino: " + getRecipient().getPhoneNumber());
        System.out.println("Contenido: " + getMessage());
    }

    @Override
    protected String getChannelName() {
        return "mensaje de texto";
    }

    @Override
    protected String getAdditionalDetails() {
        return "Celular: " + getRecipient().getPhoneNumber();
    }
}
