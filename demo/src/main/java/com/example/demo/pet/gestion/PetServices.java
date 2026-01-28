package com.example.demo.pet.gestion;

import com.example.demo.pet.PetClient;
import com.example.demo.pet.model.PetRequest;
import com.example.demo.pet.model.ResponseCrearPet;
import com.example.demo.pet.model.ResponsePet;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.RequestBody;

import java.time.LocalDateTime;
import java.util.UUID;

@Service
public class PetServices {

    private PetClient petClient;

    public PetServices(PetClient petClient) {
        this.petClient = petClient;
    }

    public ResponsePet getPetById(String id){
        return  petClient.getPetById(id);

    }

    public  ResponseCrearPet crearPet(PetRequest request){
        petClient.crearPet(request);

        ResponseCrearPet response = new ResponseCrearPet();
        response.setName(request.getName());
        response.setStatus(request.getStatus());
        response.setDateCreate(LocalDateTime.now());
        response.setTransactionId(UUID.randomUUID().toString());

        return response;

    }
}
