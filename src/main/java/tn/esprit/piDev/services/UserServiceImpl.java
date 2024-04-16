package tn.esprit.piDev.services;

import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import tn.esprit.piDev.entities.Stand;
import tn.esprit.piDev.entities.User;
import tn.esprit.piDev.repositories.UserRepository;

@Slf4j
@Service
@AllArgsConstructor
public class UserServiceImpl implements IUserService {
    @Autowired
    private UserRepository userRepository;

    public User getUserById(Long id) {
        return userRepository.findById(id).orElse(null);
    }

    public void assignStandToUser(Long userId, Stand stand) {
        User user = getUserById(userId);
        if (user != null) {
            stand.setUserStand(user);
            user.getStands().add(stand);
            userRepository.save(user);
        }
    }
}
