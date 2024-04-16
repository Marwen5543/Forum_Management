package tn.esprit.piDev.controllers;

import lombok.AllArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import tn.esprit.piDev.entities.Stand;
import tn.esprit.piDev.repositories.StandRepository;
import tn.esprit.piDev.services.IStandService;

import java.util.List;

@CrossOrigin(origins = "http://localhost:4200")
@RestController
@AllArgsConstructor
@RequestMapping("/stand")
public class StandRestController {
    @Autowired
    IStandService standService;

    @GetMapping("/retrieve-all-stands")
    public List<Stand> getStands() {
        List<Stand> listStands = standService.findAllStand();
        return listStands;
    }

    @GetMapping("/retrieve-stand/{stand-id}")
    public Stand retrieveStand(@PathVariable("stand-id") Long chId) {
        Stand stand = standService.findById(chId);
        return stand;}

    @PostMapping("/add-stand")
    public Stand addStand(@RequestBody Stand s) {
        Stand stand = standService.AddStand(s);
        return stand;
    }

    @DeleteMapping("/remove-stand/{stand-id}")
    public void removeStand(@PathVariable("stand-id") Long chId) {
        standService.deleteStand(chId);
    }

    @PutMapping("/modify-stand")
    public Stand modifyStand(@RequestBody Stand s) {
        Stand stand = standService.UpdateStand(s);
        return stand;
    }
//    @GetMapping("/{standId}")
//    public ResponseEntity<List<Object[]>> getStandWithPhotos(@PathVariable Long standId) {
//        List<Object[]> standsWithPhotos = standService.findStandWithPhotosById(standId);
//        return ResponseEntity.ok(standsWithPhotos);
//    }

    @GetMapping("/stand/{standId}/images")
    public ResponseEntity<List<String>> getStandImages(@PathVariable Long standId) {
        List<String> imageNames = standService.getStandImages(standId); // Assuming standService has a method to retrieve image names
        return ResponseEntity.ok(imageNames);
    }

    @PostMapping("/assign/{standId}/user/{userId}")
    public ResponseEntity<String> assignStandToUser(@PathVariable Long standId, @PathVariable Long userId) {
        boolean assigned = standService.assignStandToUser(standId, userId);
        if (assigned) {
            return ResponseEntity.ok("Stand assigned to user successfully.");
        } else {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body("Failed to assign stand to user.");
        }
    }

}
