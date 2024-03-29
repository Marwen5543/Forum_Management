package tn.esprit.piDev.services;

import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import tn.esprit.piDev.entities.Stand;
import tn.esprit.piDev.entities.User;
import tn.esprit.piDev.repositories.StandRepository;
import tn.esprit.piDev.repositories.UserRepository;

import java.util.List;
import java.util.Optional;

@Slf4j
@Service
public class StandService implements IStandService{
    @Autowired
    private UserRepository userRepository;

    @Autowired
    private StandRepository repo;
    @Override
    public List<Stand> findAllStand() {
        return repo.findAll()  ;
    }

    @Override
    public void deleteStand(Long id) {
        repo.deleteById(id);
    }

    @Override
    public Stand UpdateStand(Stand stand) {
        repo.save(stand);
        return stand;
    }

    @Override
    public Stand findById(Long id) {
        return repo.findById(id).get();
    }

    @Override
    public Stand AddStand(Stand stand) {
        repo.save(stand);
        return stand;
    }
    public List<Object[]> findStandWithPhotosById(Long standId) {
        return repo.findStandWithPhotosById(standId);
    }

    @Override
    public boolean assignStandToUser(Long standId, Long userId) {
        Optional<Stand> standOptional = repo.findById(standId);
        if (standOptional.isEmpty()) {
            log.error("Stand with ID {} not found.", standId);
            return false;
        }

        Stand stand = standOptional.get();
        if (stand.getUserStand() != null && stand.getUserStand().getIdUser() == userId) {
            log.info("Stand with ID {} is already assigned to user with ID {}.", standId, userId);
            return true;
        }

        // Fetch user from the database
        Optional<User> userOptional = userRepository.findById(userId);
        if (userOptional.isEmpty()) {
            log.error("User with ID {} not found.", userId);
            return false;
        }

        User user = userOptional.get();
        stand.setUserStand(user);
        stand.setReserved(true);
        repo.save(stand);
        log.info("Stand with ID {} assigned to user with ID {} successfully.", standId, userId);
        return true;
    }

    @Override
    public List<String> getStandImages(Long standId) {
        Stand stand = repo.findById(standId).orElse(null);
        if (stand != null) {
            return stand.getGallery();
        }
        return null;
    }


}
