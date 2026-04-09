package services;


import lombok.RequiredArgsConstructor;
import models.PerifericoModel;
import org.springframework.stereotype.Service;
import repositories.PerifericoRepository;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class PerifericoService {
    private final PerifericoRepository perifericoRepository;

    public PerifericoModel save(PerifericoModel perifericoModel) {
        return perifericoRepository.save(perifericoModel);
    }

    public PerifericoModel update(PerifericoModel perifericoModel) {
        return perifericoRepository.save(perifericoModel);
    }

    public List<PerifericoModel> findAll() {
        return perifericoRepository.findAll();
    }

    public Optional<PerifericoModel> findById(Long id) {
        return perifericoRepository.findById(id);
    }

    public void deleteById(Long id){
        perifericoRepository.deleteById(id);
    }
}

