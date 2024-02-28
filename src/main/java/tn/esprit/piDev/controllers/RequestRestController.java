package tn.esprit.piDev.controllers;

import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import tn.esprit.piDev.entities.Request;
import tn.esprit.piDev.services.RequestService;

import java.util.List;

@Slf4j
@RestController
@AllArgsConstructor
@RequestMapping("/request")
public class RequestRestController {
    @Autowired
    RequestService requestService;


    @GetMapping("/retrieve-all-requests")
    public List<Request> getRequests() {
        List<Request> listRequests = requestService.retrieveAllRequests() ;
        return listRequests ;
    }

    @PostMapping("/add-request")
    public Request  addRequest(@RequestBody Request i) {
        Request request=requestService.addRequest(i) ;
        return request ;
    }

    @DeleteMapping("/remove-request/{idRequest}")
    public void removeRequest(@PathVariable("idRequest") long idRequest) {
        requestService.removeRequest(idRequest);
    }

    @PutMapping("/modify-request")
    public Request modifyRequest(@RequestBody Request i) {
        Request request=requestService.modifyRequest(i) ;
        return request;
    }


}
