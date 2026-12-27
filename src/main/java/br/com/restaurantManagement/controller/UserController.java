package br.com.restaurantManagement.controller;

import java.util.List;
import java.util.Optional;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import br.com.restaurantManagement.services.UserService;


@RestController
@RequestMapping("/users")
public class UserController {

    private static final Logger logger = LoggerFactory.getLogger(UserController.class);

    private final UserService personService;

    public UserController(UserService personService) {
        this.personService = personService;
    }

    // Response entity is a class to response the HTTP methods
    // Path Variable, Query Params goes directly on requisition URI
    // Ex.: http://localhost:8080/persons?page=1&size=10
    @GetMapping
    public ResponseEntity<List<Person>> findAllPersons(
            @RequestParam("page") int param,
            @RequestParam("size") int size) {
        logger.info("It was accessed the person endpoint /person");
        return ResponseEntity.ok(this.personService.findAllPersons(param, size));
    }

    // Ex.: http://localhost:8080/persons/1 ----- {id}
    @GetMapping("/{id}")
    public ResponseEntity<Optional<Person>> findPerson(
            @PathVariable("id") Long id) {
        logger.info("It was accessed the person endpoint findPerson person/" + id);
        return ResponseEntity.ok(this.personService.findPersonById(id));
    }

    @PostMapping
    public ResponseEntity<Void> savePerson(
            @RequestBody Person person) {
        logger.info("Post /person");
        this.personService.savePerson(person);
        return ResponseEntity.status(201).build();
    }

    @PutMapping("/{id}")
    public ResponseEntity<Void> updatePerson(
            @PathVariable("id") Long id,
            @RequestBody Person person) {
        logger.info("Put /person/" + id);
        this.personService.updatePerson(person, id);
        return ResponseEntity.status(204).build();
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletePerson(
            @PathVariable("id") Long id) {
        logger.info("Delete /person/" + id);
        this.personService.deletePerson(id);
        return ResponseEntity.ok().build();
    }
}
