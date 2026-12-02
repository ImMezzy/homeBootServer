package rut.home.tournaments.services;

import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import rut.home.tournaments.dto.UserRegistrationDto;
import rut.home.tournaments.models.entities.User;
import rut.home.tournaments.models.enums.UserRoles;
import rut.home.tournaments.models.exceptions.RegistrationConflictException;
import rut.home.tournaments.repository.UserRepository;
import rut.home.tournaments.repository.UserRoleRepository;
import rut.home.tournaments.views.UserProfileView;

import java.nio.charset.StandardCharsets;
import java.util.Locale;
import java.util.Set;

@Service
@Transactional(readOnly=true)
public class AuthServiceImpl implements AuthService {

    private final UserRepository userRepository;
    private final UserRoleRepository userRoleRepository;
    private final PasswordEncoder passwordEncoder;

    public AuthServiceImpl(UserRepository userRepository, UserRoleRepository userRoleRepository, PasswordEncoder passwordEncoder) {
        this.userRepository = userRepository;
        this.userRoleRepository = userRoleRepository;
        this.passwordEncoder = passwordEncoder;
    }

    @Override
    @Transactional
    public void register(UserRegistrationDto registrationDTO) {
        registerWithRole(registrationDTO, UserRoles.USER);
    }

    @Transactional
    public void createInitialAdmin(UserRegistrationDto form) {
        if (!userRepository.existsByUsernameIgnoreCase(form.getUsername())) {
            registerWithRole(form, UserRoles.ADMIN);
        }
    }

    private void registerWithRole(UserRegistrationDto registrationDTO, UserRoles role) {
        if (registrationDTO.getPassword().getBytes(StandardCharsets.UTF_8).length > 72) {
            throw new RegistrationConflictException("password", "Пароль должен содержать не более 72 байт UTF-8");
        }
        if (!registrationDTO.getPassword().equals(registrationDTO.getConfirmPassword())) {
            throw new RegistrationConflictException(
                    "confirmPassword",
                    "Пароли не совпадают"
            );
        }

        String username = registrationDTO.getUsername().trim().toLowerCase(Locale.ROOT);
        String email = registrationDTO.getEmail().trim().toLowerCase(Locale.ROOT);
        if (userRepository.existsByUsernameIgnoreCase(username)) {
            throw new RegistrationConflictException(
                    "username",
                    "Это имя пользователя уже занято"
            );
        }
        if (userRepository.existsByEmailIgnoreCase(email)) {
            throw new RegistrationConflictException(
                    "email",
                    "Этот email уже зарегистрирован"
            );
        }

        var userRole = userRoleRepository.findRoleByName(role).orElseThrow();

        User user = new User(
                username,
                passwordEncoder.encode(registrationDTO.getPassword()),
                email,
                registrationDTO.getFullname().trim(),
                registrationDTO.getAge()
        );

        user.setRoles(Set.of(userRole));

        userRepository.saveAndFlush(user);
    }

    @Override
    public UserProfileView getProfile(String username) {
        User user = userRepository.findByUsernameIgnoreCase(username)
                .orElseThrow(() -> new UsernameNotFoundException("Пользователь не найден"));
        return new UserProfileView(
                user.getUsername(),
                user.getEmail(),
                user.getFullName(),
                user.getAge()
        );
    }
}
