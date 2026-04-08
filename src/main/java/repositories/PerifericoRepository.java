package repositories;

import models.PerifericoModel;

import java.util.List;
import java.util.Optional;

public interface PerifericoRepository {
    void deleteById(Long id);

    Optional<PerifericoModel> findById(Long id);

    List<PerifericoModel> findAll();

    PerifericoModel save(PerifericoModel perifericoModel);
}
