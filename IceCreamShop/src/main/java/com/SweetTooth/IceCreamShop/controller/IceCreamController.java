package com.SweetTooth.IceCreamShop.controller;

import com.SweetTooth.IceCreamShop.model.IceCream;
import com.SweetTooth.IceCreamShop.service.IceCreamService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/ICECREAM")
public class IceCreamController {

    @Autowired
    private IceCreamService service;

    @PostMapping("/add")
    public ResponseEntity<IceCream> addIceCream(@RequestBody IceCream ic){
        return ResponseEntity.ok(service.addIceCream(ic));
    }

    @GetMapping()
    public ResponseEntity<List<IceCream>> getAll(){
        return ResponseEntity.ok(service.getAll());
    }

    @GetMapping("/comp")
    public ResponseEntity<List<String>> getAllCompanies(){
        return ResponseEntity.ok(service.getAllCompanies());
    }

    @PutMapping("/update/id")
    public ResponseEntity<IceCream> update(@PathVariable Long id, @RequestBody IceCream ic){
        return ResponseEntity.ok(service.updateIceCream(id, ic));
    }

    @DeleteMapping("/id")
    public ResponseEntity<String> delete(@PathVariable Long id) {
        return ResponseEntity.ok(service.deleteIceCream(id));

    }
}
