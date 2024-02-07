package tn.esprit.piDev.controllers;

import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import tn.esprit.piDev.entities.Application;
import tn.esprit.piDev.entities.Offer;
import tn.esprit.piDev.services.IApplicationService;
import tn.esprit.piDev.services.IFeedBackService;

import java.util.List;

@Slf4j
@RestController
@AllArgsConstructor
@RequestMapping("/application")
public class ApplicationRestController {
    @Autowired
    IApplicationService applicationService ;


    @GetMapping("/retrieve-all-applications")
    public List<Application> getApplications() {
        List<Application> listApplications = applicationService.retrieveAllApplications() ;
        return listApplications ;
    }

    @PostMapping("/add-application")
    public Application  addApplication(@RequestBody Application a) {
        Application application=applicationService.addApplication(a) ;
        return application ;
    }

    @DeleteMapping("/remove-application/{idApplication}")
    public void removeApplication(@PathVariable("idApplication") long idApplication) {
        applicationService.removeApplication(idApplication);
    }

    @PutMapping("/modify-application")
    public Application modifyApplication(@RequestBody Application a) {
        Application application=applicationService.modifyApplication(a) ;
        return application;
    }


}
