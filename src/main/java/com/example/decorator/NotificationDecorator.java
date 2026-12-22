
package com.example.decorator;

public abstract class NotificationDecorator
        implements Notification {

    protected Notification notification;

    public NotificationDecorator(Notification notification) {
        this.notification = notification;
    }

    @Override
    public boolean envoyer(String message, String destinataire) {
        return notification.envoyer(message, destinataire);
    }

    @Override
    public String getCanal() {
        return notification.getCanal();
    }
}
