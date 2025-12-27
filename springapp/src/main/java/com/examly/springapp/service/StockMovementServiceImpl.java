package com.examly.springapp.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;


import com.examly.springapp.model.StockMovement;
import com.examly.springapp.repository.StockMovementRepo;
@Service
public class StockMovementServiceImpl implements StockMovementService
{
    @Autowired
    private StockMovementRepo stockMovementRepo;

    @Override
    public StockMovement addStockMovement(StockMovement stockMovement)
    {
        StockMovement saved=stockMovementRepo.save(stockMovement);
        return saved;
    }
   
    @Override
    public List<StockMovement> getAllStockMovements()
    {
        List<StockMovement> stockMovement=stockMovementRepo.findAll();
        return stockMovement;
    }
    
    @Override
    public StockMovement getStockMovementById(Long id)
    {
        StockMovement stockMovement=stockMovementRepo.findById(id).orElse(null);
        
        return stockMovement;
    }
}
