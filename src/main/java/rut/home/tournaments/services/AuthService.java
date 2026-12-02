package rut.home.tournaments.services;

import rut.home.tournaments.dto.UserRegistrationDto;
import rut.home.tournaments.views.UserProfileView;

public interface AuthService {
    void register(UserRegistrationDto registrationDTO);

    UserProfileView getProfile(String username);
}
