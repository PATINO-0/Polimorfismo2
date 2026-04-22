/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.university.notifications.util;

/**
 *
 * @author PATINO
 */

import com.university.notifications.model.NotificationChannel;

public class CodeGenerator {

    private int sequence = 1;

    // Genera un código incremental con prefijo según el canal.
    public String generateCode(NotificationChannel channel) {
        String prefix = switch (channel) {
            case EMAIL -> "EML";
            case SMS -> "SMS";
            case MOBILE_APP -> "APP";
        };

        String generatedCode = prefix + "-" + String.format("%04d", sequence);
        sequence++;
        return generatedCode;
    }
}
