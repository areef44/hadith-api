package com.domain.services;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.domain.models.entities.Rekening;
import com.domain.models.repos.RekeningRepo;

import jakarta.transaction.Transactional;

@Service
public class RekeningService {

    @Autowired
    private RekeningRepo rekeningRepo;

    public Rekening create(Rekening rekening) {
        return rekeningRepo.save(rekening);
    }

    public Iterable<Rekening> getAll() {
        return rekeningRepo.findAll();
    }

    @Transactional 
    public void transfer(String sourceAccountNumber, String destinationAccountNumber, Double amount) {
        Rekening sourceRekening = rekeningRepo.findByAccountNumber(sourceAccountNumber);
        if (sourceRekening == null) {
            throw new IllegalArgumentException("Source rekening not found");
        }
        if (sourceRekening.getBalance() < amount) {
            throw new IllegalArgumentException("Insufficient balance in source rekening");
        }
        sourceRekening.setBalance(sourceRekening.getBalance() - amount);
        rekeningRepo.save(sourceRekening);

        Rekening destinationRekening = rekeningRepo.findByAccountNumber(destinationAccountNumber);
        if (destinationRekening == null) {
            throw new IllegalArgumentException("Destination rekening not found");
        }
        destinationRekening.setBalance(destinationRekening.getBalance() + amount);
        rekeningRepo.save(destinationRekening);
    }
}
