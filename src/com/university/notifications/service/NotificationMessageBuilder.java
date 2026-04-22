/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.university.notifications.service;

/**
 *
 * @author PATINO
 */

import com.university.notifications.model.NotificationScenario;
import com.university.notifications.model.Recipient;

public class NotificationMessageBuilder {

    // Construye el mensaje en español según la situación.
    public String buildMessage(NotificationScenario scenario, Recipient recipient) {
        return switch (scenario) {
            case GRADE_PUBLICATION ->
                    "Hola " + recipient.getName() + ", tus calificaciones han sido publicadas en el sistema académico.";
            case TUITION_PAYMENT_REMINDER ->
                    "Hola " + recipient.getName() + ", te recordamos que tienes pendiente el pago de la matrícula.";
            case CLASS_CANCELLATION ->
                    "Hola " + recipient.getName() + ", una de tus clases ha sido cancelada. Revisa el horario actualizado.";
            case ACADEMIC_EVENT_REGISTRATION_CONFIRMATION ->
                    "Hola " + recipient.getName() + ", tu inscripción al evento académico fue confirmada exitosamente.";
        };
    }

    // Construye el asunto del correo electrónico según la situación.
    public String buildEmailSubject(NotificationScenario scenario) {
        return switch (scenario) {
            case GRADE_PUBLICATION -> "Publicación de calificaciones";
            case TUITION_PAYMENT_REMINDER -> "Recordatorio de pago de matrícula";
            case CLASS_CANCELLATION -> "Aviso de cancelación de clase";
            case ACADEMIC_EVENT_REGISTRATION_CONFIRMATION -> "Confirmación de inscripción a evento académico";
        };
    }

    // Define una sección de la app para la notificación móvil.
    public String buildAppSection(NotificationScenario scenario) {
        return switch (scenario) {
            case GRADE_PUBLICATION -> "Módulo de calificaciones";
            case TUITION_PAYMENT_REMINDER -> "Módulo financiero";
            case CLASS_CANCELLATION -> "Módulo de horarios";
            case ACADEMIC_EVENT_REGISTRATION_CONFIRMATION -> "Módulo de eventos";
        };
    }
}
