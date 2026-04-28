package com.Farmacia.services;

import java.util.List;
import java.util.Optional;
import org.springframework.stereotype.Service;
import com.Farmacia.entities.Medicamento;
import com.Farmacia.repositories.MedicamentoRepository;

@Service
public class MedicamentoService {
	
	private final MedicamentoRepository medicamentoRepository;
	
	public MedicamentoService(MedicamentoRepository medicamentoRepository) {
		this.medicamentoRepository = medicamentoRepository;
	}
	
	public Medicamento saveMedicamento (Medicamento medicamento) {
		return medicamentoRepository.save(medicamento);
	}
	
	public Medicamento getMedicamentoById(Long id) {
		return medicamentoRepository.findById(id).orElse(null);
	}
	
	public List<Medicamento> getAllMedicamento(){
		return medicamentoRepository.findAll();
	}
	
	public Medicamento alterMedicamento(Long id, Medicamento alterMedicamento) {
		Optional<Medicamento> existeMedicamento = medicamentoRepository.findById(id);
		if (existeMedicamento.isPresent()) {
			alterMedicamento.setId(id);
			return medicamentoRepository.save(alterMedicamento);
		} else {
			return null;
		}
	}
	
	public boolean deleteMedicamento (Long id) {
		Optional<Medicamento> existeMedicamento = medicamentoRepository.findById(id);
		if (existeMedicamento.isPresent()) {
			medicamentoRepository.deleteById(id);
			return true;
		} else {
			return false;
		}
	}

}
