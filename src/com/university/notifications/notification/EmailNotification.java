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

public class EmailNotification extends Notification {

    private final String subject;

    public EmailNotification(String code, Recipient recipient, String message, String subject) {
        super(code, recipient, message);
        this.subject = subject;
    }

    @Override
    protected void validateRecipientData() {
        if (getRecipient().getEmail() == null || getRecipient().getEmail().isBlank()) {
            throw new IllegalStateException("El destinatario no tiene un correo electrónico registrado.");
        }
    }

    @Override
    protected void performDelivery() {
        System.out.println("Enviando correo electrónico...");
        System.out.println("Asunto: " + subject);
        System.out.println("Correo destino: " + getRecipient().getEmail());
        System.out.println("Contenido: " + getMessage());
    }

    @Override
    protected String getChannelName() {
        return "correo electrónico";
    }

    @Override
    protected String getAdditionalDetails() {
        return "Asunto: " + subject + " | Email: " + getRecipient().getEmail();
    }
}