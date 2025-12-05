package com.fresco.tenderManagement.controller;

import com.fresco.tenderManagement.model.BiddingModel;
import com.fresco.tenderManagement.service.BiddingService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;
@RestController
@RequestMapping("/bidding")
public class BiddingController {

     /*
  This controller would be responsible for the BiddingController endpoints
  Add the required annotations and create the endpoints
   */


    @Autowired
    BiddingService service;

    @PostMapping("/add")
    public ResponseEntity<Object> add(@RequestBody BiddingModel model) {
        return service.add(model);
    }

    @GetMapping("/list")
    public ResponseEntity<Object> list(@RequestParam double bidAmount) {
        return service.list(bidAmount);
    }

    @PatchMapping("/update/{id}")
    public ResponseEntity<Object> update(@PathVariable int id, @RequestBody BiddingModel model) {
        return service.update(id, model);
    }

    @DeleteMapping("/delete/{id}")
    public ResponseEntity<Object> delete(@PathVariable int id) {
        return service.delete(id);
    }

}
