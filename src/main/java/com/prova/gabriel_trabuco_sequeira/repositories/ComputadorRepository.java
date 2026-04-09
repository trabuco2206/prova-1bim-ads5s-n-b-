package repositories;

import models.ComputadorModel;

import java.util.List;
import java.util.Optional;

public interface ComputadorRepository {

    List<ComputadorModel> findAll();

    ComputadorModel save(ComputadorModel computadorModel);

    Optional<ComputadorModel> findById(Long id);

    void deleteById(Long id);
}
