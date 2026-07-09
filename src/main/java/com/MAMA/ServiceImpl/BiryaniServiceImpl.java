//package com.MAMA.ServiceImpl;
//
//import java.util.List;
//
//import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.stereotype.Service;
//
//import com.MAMA.Models.Biryani;
//import com.MAMA.Repo.BiryaniRepo;
//import com.MAMA.Service.BiryaniService;
//
//@Service
//
//public class BiryaniServiceImpl implements BiryaniService {
//	
//	@Autowired
//	BiryaniRepo biryaniRepo;
//
//	@Override
//	public Biryani addbiryani(Biryani biryani) {
//		
//		return biryaniRepo.save(biryani);
//	}
//
//	@Override
//	public List<Biryani> getbiryani() {
//		return biryaniRepo.findAll();
//	}
//
//}
