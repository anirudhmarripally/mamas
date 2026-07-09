package com.MAMA.ServiceImpl;

import java.util.ArrayList;
import java.util.List;
import java.util.NoSuchElementException;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.MAMA.Helper.EnumCollections.SeatingStatus;
import com.MAMA.Models.Seating;
import com.MAMA.Models.Vendor;
import com.MAMA.Paylods.SeatingCreationRequest;
import com.MAMA.Repo.SeatingRepo;
import com.MAMA.Repo.VendorRepo;
import com.MAMA.Service.SeatingService;

@Service
public class SeatingServiceImpl implements SeatingService {
   @Autowired
   private SeatingRepo seatingRepository;
   
   @Autowired
   private VendorRepo vendorRepo;
   
   @Override
   public Seating createSeating(Seating seating) {
       return seatingRepository.save(seating);
   }
   @Override
   public Seating getSeatingById(Long id) {
       return seatingRepository.findById(id)
               .orElseThrow(() -> new NoSuchElementException("Seating not found with id: " + id));
   }
   @Override
   public List<Seating> getAllSeatings() {
       return seatingRepository.findAll();
   }
   @Override
   public Seating updateSeating(Long id, Seating updatedSeating) {
       Seating existing = seatingRepository.findById(id)
               .orElseThrow(() -> new NoSuchElementException("Seating not found with id: " + id));
       existing.setName(updatedSeating.getName());
       existing.setSeatingStatus(updatedSeating.getSeatingStatus());
       existing.setCapacity(updatedSeating.getCapacity());
       existing.setDescription(updatedSeating.getDescription());
       existing.setRemarks(updatedSeating.getRemarks());
       return seatingRepository.save(existing);
   }
   @Override
   public void deleteSeating(Long id) {
       if (!seatingRepository.existsById(id)) {
           throw new NoSuchElementException("Seating not found with id: " + id);
       }
       seatingRepository.deleteById(id);
   }
   public String createTables(Long vendorId, SeatingCreationRequest request) {
	      Vendor vendor = vendorRepo.findById(vendorId)
	              .orElseThrow(() -> new RuntimeException("Vendor not found"));
	      List<Seating> tables = new ArrayList<>();
	      for (int i = 1; i <= request.getNumberOfTables(); i++) {
	          Seating seating = new Seating();
	          seating.setName( request.getName()+"T" + i);
	          seating.setCapacity(request.getCapacityPerTable());
	          seating.setSeatingStatus(SeatingStatus.Vacant); // default
	          seating.setVendor(vendor);
	          tables.add(seating);
	      }
	      seatingRepository.saveAll(tables);
	      return request.getNumberOfTables() + " tables created successfully for vendor ID: " + vendorId;
	  }
		@Override
		public List<Seating> getAllByVendorId(Long vendorId) {
			List<Seating> seat = seatingRepository.findByVendorVendorId(vendorId);
			return seat;
		}

}
