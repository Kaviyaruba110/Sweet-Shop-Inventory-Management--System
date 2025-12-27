package com.examly.springapp.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.examly.springapp.model.Warehouse;

@Service
public interface WarehouseService {
    Warehouse addWarehouse(Warehouse warehouse);

    List<Warehouse> getAllWarehouses();

    Warehouse getWarehouseById(Long id);

    Warehouse updateWarehouse(Long id,Warehouse warehouse);

    List<Warehouse> getWarehousesByLocation(String location);

    List<Warehouse> getWarehousesByLocationAndName(String location,String name);
   
    
} 