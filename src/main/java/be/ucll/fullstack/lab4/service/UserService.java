package be.ucll.fullstack.lab4.service;

import be.ucll.fullstack.lab4.model.User;
import be.ucll.fullstack.lab4.repository.UserRepository;
import org.springframework.stereotype.Service;

@Service
public class UserService {

    private final UserRepository userRepository;

    public UserService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    public User createUser(User user) {
        return userRepository.save(user);
    }
}
