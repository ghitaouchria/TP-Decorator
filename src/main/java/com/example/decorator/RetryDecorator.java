
package com.example.decorator;

public class RetryDecorator extends NotificationDecorator {

    private int maxTentatives;

    public RetryDecorator(
            Notification notification,
            int maxTentatives) {

        super(notification);
        this.maxTentatives = maxTentatives;
    }

    @Override
    public boolean envoyer(String message, String destinataire) {

        System.out.println("[RETRY] Nombre maximum de tentatives : "
                + maxTentatives);

        for (int i = 1; i <= maxTentatives; i++) {

            System.out.println(
                    "[RETRY] Tentative " + i + "/" + maxTentatives
            );

            boolean succes =
                    notification.envoyer(message, destinataire);

            if (succes) {

                System.out.println(
                        "[RETRY] Notification envoyée avec succès !"
                );

                return true;
            }
        }

        System.out.println(
                "[RETRY] Échec définitif après "
                        + maxTentatives + " tentatives."
        );

        return false;
    }
}
