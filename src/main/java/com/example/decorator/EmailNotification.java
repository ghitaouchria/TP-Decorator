package com.example.decorator;
public class EmailNotification implements Notification {

    @Override
    public boolean envoyer(String message, String destinataire) {

        System.out.println("[EMAIL] Destinataire : " + destinataire);
        System.out.println("[EMAIL] Message : " + message);

        // Simulation d'un échec de 5 %
        double valeur = Math.random();

        if (valeur < 0.05) {
            System.out.println(
                    "[EMAIL] Erreur: Serveur SMTP indisponible"
            );
            return false;
        }

        System.out.println("[EMAIL] Envoi réussi !");
        return true;
    }

    @Override
    public String getCanal() {
        return "EMAIL";
    }
}
