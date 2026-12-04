package sn.edu.ept.milia.ScolariteApi.controller;

import io.swagger.v3.oas.annotations.Operation;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;
import sn.edu.ept.milia.ScolariteApi.entities.Etudiant;
import sn.edu.ept.milia.ScolariteApi.services.EtudiantService;

import java.util.List;
import java.util.Optional;

@RequiredArgsConstructor
@RestController
@RequestMapping("/etudiants")

public class EtudiantController {
    private final EtudiantService etudiantService;

    @Operation(summary = "Liste des étudiants",
            description = "Retourne la liste de tous les étudiants de l'école")
    @GetMapping
    public List<Etudiant> getAll(){
        return etudiantService.getAllEtudiants();
    }

    @GetMapping("/{id}")
    public Etudiant getbyId (@PathVariable Integer id){
        Optional<Etudiant> res=etudiantService.findById(id);
        if(res.isPresent()){
            Etudiant etudiant=res.get();
            return etudiant;

        }
        return null;
    }

    @PostMapping
    public void createEtudiant(@RequestBody Etudiant e){
        etudiantService.create(e);
    }

    @PutMapping
    public void modifEtudiant(@RequestBody Etudiant e){
        etudiantService.update(e);
    }


    
}
