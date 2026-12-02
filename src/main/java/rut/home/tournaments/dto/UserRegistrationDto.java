package rut.home.tournaments.dto;

import jakarta.validation.constraints.*;

public class UserRegistrationDto {

    @NotBlank(message = "Введите имя пользователя")
    @Size(min = 3, max = 50, message = "Имя пользователя должно содержать от 3 до 50 символов")
    private String username;

    @NotBlank(message = "Введите полное имя")
    @Size(min = 2, max = 200, message = "Полное имя должно содержать от 2 до 200 символов")
    private String fullname;

    @NotBlank(message = "Введите email")
    @Email(message = "Введите корректный email")
    @Size(max = 254, message = "Email слишком длинный")
    private String email;

    @Min(value = 14, message = "Возраст должен быть не меньше 14 лет")
    @Max(value = 150, message = "Возраст должен быть не больше 150 лет")
    private int age;

    @NotBlank(message = "Введите пароль")
    @Size(min = 15, max = 64, message = "Пароль должен содержать от 15 до 64 символов")
    private String password;

    @NotBlank(message = "Повторите пароль")
    @Size(max = 64, message = "Не более 64 символов")
    private String confirmPassword;

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username == null ? null : username.trim().toLowerCase(java.util.Locale.ROOT);
    }

    public String getFullname() {
        return fullname;
    }

    public void setFullname(String fullname) {
        this.fullname = fullname == null ? null : fullname.trim();
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email == null ? null : email.trim().toLowerCase(java.util.Locale.ROOT);
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public String getConfirmPassword() {
        return confirmPassword;
    }

    public void setConfirmPassword(String confirmPassword) {
        this.confirmPassword = confirmPassword;
    }
}