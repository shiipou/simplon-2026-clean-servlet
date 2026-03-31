package fr.simplon.domain.repository;

import fr.simplon.domain.entity.User;

import java.util.List;
import java.util.Optional;

/**
 * Interface pour accéder aux données des utilisateurs.
 * Permet de séparer la logique métier de la persistance des données.
 * Pour changer de base de données, il suffit de remplacer l'implémentation de UserRepositoryInterface.
 */
public interface UserRepositoryInterface {

    Optional<User> findByUsername(String username);

    List<User> findAll();

    void save(User user);

    void delete(String username);
}
