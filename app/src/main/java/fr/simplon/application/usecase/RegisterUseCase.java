package fr.simplon.application.usecase;

import fr.simplon.domain.entity.User;
import fr.simplon.domain.repository.UserRepositoryInterface;

public class RegisterUseCase {

    private final UserRepositoryInterface userRepository;

    public RegisterUseCase(UserRepositoryInterface userRepository) {
        this.userRepository = userRepository;
    }

    /**
     * Enregistre un nouvel utilisateur.
     * @return true si l'inscription a réussi, false si le username existe déjà
     */
    public boolean execute(String username, String password) {
        if (userRepository.findByUsername(username).isPresent()) {
            return false;
        }
        userRepository.save(new User(username, password));
        return true;
    }
}
