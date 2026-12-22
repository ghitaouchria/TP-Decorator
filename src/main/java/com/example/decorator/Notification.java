
package com.example.decorator;

public interface Notification {

    boolean envoyer(String message, String destinataire);

    String getCanal();
}
