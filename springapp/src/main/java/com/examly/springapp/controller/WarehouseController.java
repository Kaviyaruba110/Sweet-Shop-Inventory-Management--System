package com.examly.springapp.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.examly.springapp.model.Warehouse;
import com.examly.springapp.repository.WarehouseRepo;

@RestController
@RequestMapping("/api/warehouses")
public class WarehouseController 
{
   @Autowired
   private WarehouseRepo warehouseRepo;
   @PostMapping
   public ResponseEntity<Warehouse> addWarehouse(@RequestBody Warehouse warehouse)
   {
      Warehouse saved=warehouseRepo.save(warehouse);
      return ResponseEntity.status(HttpStatus.CREATED).body(saved);
   }
   @GetMapping
   public ResponseEntity<List<Warehouse>>getAllWarehouses()
   {
      return ResponseEntity.ok(warehouseRepo.findAll());
   }
   @GetMapping("/{warehouseId}")
    public ResponseEntity<Warehouse>getWarehouseById(@PathVariable Long warehouseId)
    {
      return warehouseRepo.findById(warehouseId).map(ResponseEntity::ok).orElse(ResponseEntity.notFound().build());
    }
   
   @PutMapping("/{id}")
   public ResponseEntity<Warehouse>updateWarehouse(@PathVariable Long id,@RequestBody Warehouse warehouse)
   {
      return warehouseRepo.findById(id).map(existing->{existing.setName(warehouse.getName());
      existing.setLocation(warehouse.getLocation());
   return ResponseEntity.ok(warehouseRepo.save(existing));
}).orElse(ResponseEntity.notFound().build());
   }
   
   @GetMapping("/location/{location}")
   public ResponseEntity<?>getWarehouseByLocation(@PathVariable String location)
   {
      List<Warehouse> warehouses=warehouseRepo.findByLocation(location);
      if(warehouses.isEmpty())
      {
         return ResponseEntity.status(HttpStatus.NO_CONTENT).body("No warehouses found at location: Chennai");
      }
      return ResponseEntity.ok(warehouses);
   }
   @GetMapping("/location/{location}/name/{name}")
   public ResponseEntity<List<Warehouse>>getWarehouseByLocationAndName(@PathVariable("location") String location,@PathVariable("name") String name)
   {
      List<Warehouse> warehouses=warehouseRepo.findByLocationAndName(location,name);
      if(warehouses.isEmpty())
      {
         return ResponseEntity.noContent().build();
      }
      return ResponseEntity.ok(warehouses);
   }
}
