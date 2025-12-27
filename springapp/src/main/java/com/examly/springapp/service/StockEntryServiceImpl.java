package com.examly.springapp.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.examly.springapp.model.StockEntry;
import com.examly.springapp.repository.StockEntryRepo;

@Service
public class StockEntryServiceImpl implements StockEntryService
{
  @Autowired
  private StockEntryRepo stockEntryRepo;

 
  public StockEntry addStockEntry(StockEntry stockEntry)
  {
    StockEntry saved=stockEntryRepo.save(stockEntry);
    return saved;
  }
  
  public List<StockEntry>getAllStockEntries()
  {
    List<StockEntry> stockEntries=stockEntryRepo.findAll();
    return stockEntries;
  }
  
  public StockEntry getStockEntryById(Long id)
  {
    StockEntry stockEntry=stockEntryRepo.findById(id).orElse(null);
    return stockEntry;
  }
}
