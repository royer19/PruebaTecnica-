package com.example.demo.pet;

import com.example.demo.pet.gestion.PetServices;
import com.example.demo.pet.model.PetRequest;
import com.example.demo.pet.model.ResponseCrearPet;
import com.example.demo.pet.model.ResponsePet;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/pet")
public class PetController {
    private final PetServices petServices;

    public PetController(PetServices petServices) {
        this.petServices = petServices;
    }

    @GetMapping("/{petId}")
    public ResponsePet getPetById(@PathVariable String petId){
       return petServices.getPetById(petId);
    }

    @PostMapping
    public ResponseCrearPet crearPet(@RequestBody PetRequest request){
         return  petServices.crearPet(request);
    }


}
