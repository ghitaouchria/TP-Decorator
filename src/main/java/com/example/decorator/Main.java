
package com.example.decorator;

public class Main {

    public static void main(String[] args) {

        // 1. Créer la notification de base
        Notification email = new EmailNotification();

        // 2. Ajouter le décorateur Retry
        Notification emailAvecRetry =
                new RetryDecorator(email, 3);

        // 3. Ajouter le décorateur Chiffrement
        Notification emailFinal =
                new ChiffrementDecorator(
                        emailAvecRetry,
                        new Base64Chiffreur()
                );

        // 4. Envoyer la notification
        System.out.println("===== ENVOI NOTIFICATION =====");

        emailFinal.envoyer(
                "Bonjour, votre commande est prête.",
                "client@gmail.com"
        );

        System.out.println("==============================");
    }
}
