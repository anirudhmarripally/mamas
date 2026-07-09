package com.MAMA.Controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.MAMA.Models.Seating;
import com.MAMA.Paylods.SeatingCreationRequest;
import com.MAMA.Service.SeatingService;

@RestController
@RequestMapping("/seating")
public class SeatingController {
   @Autowired
   private SeatingService seatingService;
   @PostMapping("/addseat")
   public ResponseEntity<Seating> create(@RequestBody Seating seating) {
       return new ResponseEntity<>(seatingService.createSeating(seating), HttpStatus.CREATED);
   }
   @GetMapping("/get/{id}")
   public ResponseEntity<Seating> getById(@PathVariable Long id) {
       return ResponseEntity.ok(seatingService.getSeatingById(id));
   }
   @GetMapping("/getall")
   public ResponseEntity<List<Seating>> getAll() {
       return ResponseEntity.ok(seatingService.getAllSeatings());
   }
   @PutMapping("/edit/{id}")
   public ResponseEntity<Seating> update(@PathVariable Long id, @RequestBody Seating seating) {
       return ResponseEntity.ok(seatingService.updateSeating(id, seating));
   }
   @DeleteMapping("/delete/{id}")
   public ResponseEntity<Void> delete(@PathVariable Long id) {
       seatingService.deleteSeating(id);
       return ResponseEntity.noContent().build();
   }
   @PostMapping("/vendor/{vendorId}")
   public ResponseEntity<String> createTablesForVendor(
           @PathVariable Long vendorId,
           @RequestBody SeatingCreationRequest request) {
       String response = seatingService.createTables(vendorId, request);
       return ResponseEntity.ok(response);
   }
   @GetMapping("/all/vendor/{vendorId}")
   public ResponseEntity<?> getAllByVendorId(@PathVariable Long vendorId){
 	   List<Seating> seat = seatingService.getAllByVendorId(vendorId);
 	   return ResponseEntity.ok(seat);
   }

}

