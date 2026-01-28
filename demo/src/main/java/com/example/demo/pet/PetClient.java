package com.example.demo.pet;

import com.example.demo.pet.model.PetRequest;
import com.example.demo.pet.model.ResponseCrearPet;
import com.example.demo.pet.model.ResponsePet;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestTemplate;

@Component
public class PetClient {

    private RestTemplate restTemplate;
    private static  final String  URL_PET = "https://petstore.swagger.io/v2/pet/";

    public PetClient() {
        this.restTemplate = new RestTemplate();
    }

    public ResponsePet getPetById(String id){
        return  restTemplate.getForObject(URL_PET + id, ResponsePet.class);

    }

    public void crearPet(PetRequest request){
        restTemplate.postForObject(URL_PET, request, ResponseCrearPet.class);

    }
}
