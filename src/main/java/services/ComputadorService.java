package services;

import lombok.RequiredArgsConstructor;
import models.ComputadorModel;
import org.springframework.stereotype.Service;
import repositories.ComputadorRepository;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class ComputadorService {
    private final ComputadorRepository computadorRepository;

    public ComputadorModel save(ComputadorModel computadorModel) {
        return computadorRepository.save(computadorModel);
    }

    public ComputadorModel update(ComputadorModel computadorModel) {
        return computadorRepository.save(computadorModel);
    }

    public List<ComputadorModel> findAll() {
        return computadorRepository.findAll();
    }

    public Optional<ComputadorModel> findById(Long id) {
        return computadorRepository.findById(id);
    }

    public void deleteById(Long id){
        computadorRepository.deleteById(id);
    }
}
