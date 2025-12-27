package com.examly.springapp.service;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.examly.springapp.model.Warehouse;
import com.examly.springapp.repository.WarehouseRepo;

@Service
public class WarehouseServiceImpl implements WarehouseService
{
    @Autowired
    private WarehouseRepo warehouseRepo;

    @Override
    public Warehouse addWarehouse(Warehouse warehouse)
    {
        return warehouseRepo.save(warehouse);
    }
    @Override
   public List<Warehouse>getAllWarehouses()
   {
      return warehouseRepo.findAll();
   }
   @Override
    public Warehouse getWarehouseById(Long warehouseId)
    {
      return warehouseRepo.findById(warehouseId).orElse(null);
    }
   
   @Override
   public Warehouse updateWarehouse(Long id,Warehouse warehouse)
   {
      Warehouse existing=warehouseRepo.findById(id).orElse(null);
      if(existing==null)
      {
        return null;
      }
      existing.setName(warehouse.getName());
      existing.setLocation(warehouse.getLocation());
      return warehouseRepo.save(existing);
   }
   
   @Override
   public List<Warehouse>getWarehousesByLocation(String location)
   {
      return warehouseRepo.findByLocation(location);
   }
   @Override
   public List<Warehouse>getWarehousesByLocationAndName(String location,String name)
   {
    return warehouseRepo.findByLocationAndName(location,name);
    }
}
