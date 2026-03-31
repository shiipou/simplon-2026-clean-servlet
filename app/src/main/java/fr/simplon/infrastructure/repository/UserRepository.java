package fr.simplon.infrastructure.repository;

import fr.simplon.domain.database.Database;
import fr.simplon.domain.entity.User;
import fr.simplon.domain.repository.UserRepositoryInterface;

import java.util.List;
import java.util.Optional;

/**
 * Implémentation de UserRepositoryInterface utilisant une Database.
 * Permet de séparer la logique métier de la persistance des données.
 * Pour changer de base de données, il suffit de remplacer l'implémentation de Database.
 */
public class UserRepository implements UserRepositoryInterface {

    private final Database database;

    public UserRepository(Database database) {
        this.database = database;
    }

    @Override
    public Optional<User> findByUsername(String username) {
        return database.findFirst(User.class, u -> u.getUsername().equals(username));
    }

    @Override
    public List<User> findAll() {
        return database.getAll(User.class);
    }

    @Override
    public void save(User user) {
        database.removeIf(User.class, u -> u.getUsername().equals(user.getUsername()));
        database.add(user);
    }

    @Override
    public void delete(String username) {
        database.removeIf(User.class, u -> u.getUsername().equals(username));
    }
}
