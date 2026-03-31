package fr.simplon.application.usecase;

import fr.simplon.domain.entity.User;
import fr.simplon.domain.repository.UserRepositoryInterface;

import java.util.Optional;

public class LoginUseCase {

    private final UserRepositoryInterface userRepository;

    public LoginUseCase(UserRepositoryInterface userRepository) {
        this.userRepository = userRepository;
    }

    /**
     * Tente de connecter un utilisateur avec son username et password.
     * @return l'utilisateur si les identifiants sont corrects, sinon Optional.empty()
     */
    public Optional<User> execute(String username, String password) {
        Optional<User> userOpt = userRepository.findByUsername(username);
        if (userOpt.isPresent() && userOpt.get().getPassword().equals(password)) {
            return userOpt;
        }
        return Optional.empty();
    }
}
