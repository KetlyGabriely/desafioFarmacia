package com.Farmacia.services;

import java.util.List;
import java.util.Optional;
import org.springframework.stereotype.Service;
import com.Farmacia.entities.Drogaria;
import com.Farmacia.repositories.DrogariaRepository;

@Service
public class DrogariaService {
	
private final DrogariaRepository drogariaRepository;
	
	public DrogariaService(DrogariaRepository drogariaRepository) {
		this.drogariaRepository = drogariaRepository;
	}
	
	public Drogaria saveDrogaria(Drogaria drogaria) {
		return drogariaRepository.save(drogaria);
	}
	
	public Drogaria getDrogariaById(Long id) {
		return drogariaRepository.findById(id).orElse(null);
	}
	
	public List<Drogaria> getAllDrogaria(){
		return drogariaRepository.findAll();
	}
	
	public Drogaria alterDrogaria(Long id, Drogaria alterDrogaria) {
		Optional<Drogaria> existeDrogaria = drogariaRepository.findById(id);
		if (existeDrogaria.isPresent()) {
			alterDrogaria.setId(id);
			return drogariaRepository.save(alterDrogaria);
		} else {
			return null;
		}
	}
	
	public boolean deleteDrogaria (Long id) {
		Optional<Drogaria> existeDrogaria = drogariaRepository.findById(id);
		if (existeDrogaria.isPresent()) {
			drogariaRepository.deleteById(id);
			return true;
		} else {
			return false;
		}
	}

}
