package com.klef.fsad.exam.controller;

import com.klef.fsad.exam.model.Transport;
import com.klef.fsad.exam.service.TransportService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/transport")
@CrossOrigin(origins = "*")
public class TransportController {

    private final TransportService transportService;

    public TransportController(TransportService transportService) {
        this.transportService = transportService;
    }

    @PostMapping("/add")
    public ResponseEntity<Map<String, Object>> addTransport(@RequestBody Transport transport) {
        Map<String, Object> response = new HashMap<>();
        try {
            Transport savedTransport = transportService.addTransport(transport);
            response.put("message", "Transport added successfully");
            response.put("data", savedTransport);
            return new ResponseEntity<>(response, HttpStatus.CREATED);
        } catch (IllegalArgumentException e) {
            response.put("message", e.getMessage());
            return new ResponseEntity<>(response, HttpStatus.BAD_REQUEST);
        } catch (Exception e) {
            response.put("message", "Error while adding transport");
            response.put("error", e.getMessage());
            return new ResponseEntity<>(response, HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

    @DeleteMapping("/delete/{id}")
    public ResponseEntity<Map<String, String>> deleteTransport(@PathVariable Integer id) {
        Map<String, String> response = new HashMap<>();
        boolean deleted = transportService.deleteTransportById(id);

        if (deleted) {
            response.put("message", "Transport deleted successfully with ID: " + id);
            return new ResponseEntity<>(response, HttpStatus.OK);
        } else {
            response.put("message", "Transport not found with ID: " + id);
            return new ResponseEntity<>(response, HttpStatus.NOT_FOUND);
        }
    }
}
