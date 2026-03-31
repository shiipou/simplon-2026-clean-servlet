package fr.simplon.infrastructure.config;

import fr.simplon.application.usecase.GetGreetingUseCase;
import fr.simplon.application.usecase.LoginUseCase;
import fr.simplon.application.usecase.RegisterUseCase;
import fr.simplon.domain.database.Database;
import fr.simplon.domain.entity.User;
import fr.simplon.domain.repository.UserRepositoryInterface;
import fr.simplon.infrastructure.database.InMemoryDatabase;
import fr.simplon.infrastructure.repository.UserRepository;

/**
 * Point central d'initialisation et d'injection des dépendances.
 * Singleton qui crée et fournit les instances pour toute l'application.
 */
public class ServiceLocator {

    private static ServiceLocator instance;

    private final Database database;
    private final UserRepositoryInterface userRepository;
    private final LoginUseCase loginUseCase;
    private final RegisterUseCase registerUseCase;
    private final GetGreetingUseCase getGreetingUseCase;

    private ServiceLocator() {
        this.database = new InMemoryDatabase();
        this.userRepository = new UserRepository(database);

        this.userRepository.save(new User("admin", "admin"));
        this.userRepository.save(new User("user", "password"));

        this.loginUseCase = new LoginUseCase(userRepository);
        this.registerUseCase = new RegisterUseCase(userRepository);
        this.getGreetingUseCase = new GetGreetingUseCase();
    }

    public static synchronized ServiceLocator getInstance() {
        if (instance == null) {
            instance = new ServiceLocator();
        }
        return instance;
    }

    public LoginUseCase getLoginUseCase() {
        return loginUseCase;
    }

    public RegisterUseCase getRegisterUseCase() {
        return registerUseCase;
    }

    public GetGreetingUseCase getGetGreetingUseCase() {
        return getGreetingUseCase;
    }
}
