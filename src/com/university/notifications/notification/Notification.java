/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.university.notifications.notification;

/**
 *
 * @author PATINO
 */

import com.university.notifications.model.NotificationStatus;
import com.university.notifications.model.Recipient;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public abstract class Notification {

    private final String code;
    private final Recipient recipient;
    private final String message;
    private LocalDateTime sentDate;
    private NotificationStatus status;

    protected Notification(String code, Recipient recipient, String message) {
        this.code = code;
        this.recipient = recipient;
        this.message = message;
        this.status = NotificationStatus.PENDING;
    }

    // Método plantilla: define el flujo general de envío.
    public final void send() {
        try {
            validateRecipientData();
            performDelivery();
            this.sentDate = LocalDateTime.now();
            this.status = NotificationStatus.SENT;
            printSuccessMessage();
        } catch (IllegalStateException exception) {
            this.sentDate = LocalDateTime.now();
            this.status = NotificationStatus.FAILED;
            printFailureMessage(exception.getMessage());
        } catch (Exception exception) {
            this.sentDate = LocalDateTime.now();
            this.status = NotificationStatus.FAILED;
            printFailureMessage("Ocurrió un error inesperado durante el envío.");
        }
    }

    // Cada subclase valida sus propios datos.
    protected abstract void validateRecipientData();

    // Cada subclase implementa su forma particular de envío.
    protected abstract void performDelivery();

    // Cada subclase informa el nombre del canal.
    protected abstract String getChannelName();

    // Cada subclase puede mostrar información adicional.
    protected abstract String getAdditionalDetails();

    public void printSummary() {
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");

        System.out.println("--------------------------------------------------");
        System.out.println("Resumen de notificación");
        System.out.println("Código: " + code);
        System.out.println("Destinatario: " + recipient.getName());
        System.out.println("Mensaje: " + message);
        System.out.println("Fecha de envío: " + (sentDate != null ? sentDate.format(formatter) : "No enviada"));
        System.out.println("Estado: " + translateStatus(status));
        System.out.println("Canal: " + getChannelName());
        System.out.println("Detalle adicional: " + getAdditionalDetails());
        System.out.println("--------------------------------------------------");
    }

    private void printSuccessMessage() {
        System.out.println("Notificación enviada correctamente por " + getChannelName() + " para " + recipient.getName() + ".");
    }

    private void printFailureMessage(String reason) {
        System.out.println("No fue posible enviar la notificación por " + getChannelName() + " para " + recipient.getName() + ".");
        System.out.println("Motivo: " + reason);
    }

    private String translateStatus(NotificationStatus status) {
        return switch (status) {
            case PENDING -> "Pendiente";
            case SENT -> "Enviada";
            case FAILED -> "Fallida";
        };
    }

    public String getCode() {
        return code;
    }

    public Recipient getRecipient() {
        return recipient;
    }

    public String getMessage() {
        return message;
    }

    public LocalDateTime getSentDate() {
        return sentDate;
    }

    public NotificationStatus getStatus() {
        return status;
    }
}