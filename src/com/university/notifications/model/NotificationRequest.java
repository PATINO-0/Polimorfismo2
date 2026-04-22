/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.university.notifications.model;

/**
 *
 * @author PATINO
 */

public class NotificationRequest {

    private final NotificationScenario scenario;
    private final NotificationChannel channel;
    private final Recipient recipient;

    public NotificationRequest(NotificationScenario scenario, NotificationChannel channel, Recipient recipient) {
        this.scenario = scenario;
        this.channel = channel;
        this.recipient = recipient;
    }

    public NotificationScenario getScenario() {
        return scenario;
    }

    public NotificationChannel getChannel() {
        return channel;
    }

    public Recipient getRecipient() {
        return recipient;
    }
}
