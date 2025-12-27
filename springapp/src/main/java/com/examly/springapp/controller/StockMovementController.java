package com.examly.springapp.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.examly.springapp.model.StockMovement;
import com.examly.springapp.service.StockMovementService;

@RestController
@RequestMapping("/api/stockMovements")
public class StockMovementController 
{
    @Autowired
    private StockMovementService stockMovementService;

    @PostMapping
    public ResponseEntity<StockMovement> addStockMovement(@RequestBody StockMovement stockMovement)
    {
        StockMovement saved=stockMovementService.addStockMovement(stockMovement);
        return new ResponseEntity<>(saved,HttpStatus.CREATED);
    }
    @GetMapping
    public ResponseEntity<List<StockMovement>>getAllStockMovements()
    {
        List<StockMovement> stockMovement=stockMovementService.getAllStockMovements();
        return new ResponseEntity<>(stockMovement,HttpStatus.OK);
    }
    @GetMapping("/{id}")
    public ResponseEntity<StockMovement>getStockMovementById(@PathVariable Long id)
    {
        StockMovement stockMovement=stockMovementService.getStockMovementById(id);
        if(stockMovement==null)
        {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
        return new ResponseEntity<>(stockMovement,HttpStatus.OK);
    }
}
