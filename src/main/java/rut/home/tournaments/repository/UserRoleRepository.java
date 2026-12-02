package rut.home.tournaments.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import rut.home.tournaments.models.entities.Role;
import rut.home.tournaments.models.enums.UserRoles;

import java.util.Optional;
import java.util.UUID;

@Repository
public interface UserRoleRepository extends JpaRepository<Role, UUID> {
    Optional<Role> findRoleByName(UserRoles role);
}
