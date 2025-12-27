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

import com.examly.springapp.model.StockEntry;
import com.examly.springapp.service.StockEntryService;

@RestController
@RequestMapping("/api/stockEntries")
public class StockEntryController 
{
  @Autowired
  private StockEntryService stockEntryService;

  @PostMapping
  public ResponseEntity<StockEntry>addStockEntry(@RequestBody StockEntry stockEntry)
  {
    StockEntry saved=stockEntryService.addStockEntry(stockEntry);
    return new ResponseEntity<>(saved,HttpStatus.CREATED);
  }
  @GetMapping
  public ResponseEntity<List<StockEntry>>getAllStockEntries()
  {
    List<StockEntry> stockEntries=stockEntryService.getAllStockEntries();
    return new ResponseEntity<>(stockEntries,HttpStatus.OK);
  }
  @GetMapping("/{id}")
  public ResponseEntity<StockEntry>getStockEntryById(@PathVariable Long id)
  {
    StockEntry stockEntry=stockEntryService.getStockEntryById(id);
    if(stockEntry==null)
    {
        return new ResponseEntity<>(HttpStatus.NOT_FOUND);
    }
    return new ResponseEntity<>(stockEntry,HttpStatus.OK);
  }

}
