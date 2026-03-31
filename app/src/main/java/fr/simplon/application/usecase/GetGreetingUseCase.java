package fr.simplon.application.usecase;

public class GetGreetingUseCase {

    /**
     * Retourne le message d'accueil en fonction de l'utilisateur connecté.
     * @param username le nom d'utilisateur ou null si non connecté
     * @return "Hello World" si non connecté, "Hello {username}" sinon
     */
    public String execute(String username) {
        if (username == null || username.isBlank()) {
            return "Hello World";
        }
        return "Hello " + username;
    }
}
