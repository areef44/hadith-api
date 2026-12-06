package com.domain.controllers;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.domain.dto.TransferRequest;
import com.domain.models.entities.Rekening;
import com.domain.services.RekeningService;

@RestController 
@RequestMapping ("/api/v1/rekening")
public class RekeningController {
    
    @Autowired 
    private RekeningService rekeningService;

    @PostMapping 
    public Rekening create(@RequestBody Rekening rekening) {
        return rekeningService.create(rekening);
    }

    @GetMapping 
    public Iterable<Rekening> getAll() {
        return rekeningService.getAll();
    }

    @PostMapping ("/transfer")
    public void transfer(@RequestBody TransferRequest request) {
        rekeningService.transfer(request.getSourceAccountNumber(), request.getDestinationAccountNumber(), request.getAmount());
    }
}
