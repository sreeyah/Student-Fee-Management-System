package repository;

import model.Accountant;
import java.util.List;

public interface AccountantRepository {

    void save(Accountant accountant);

    List<Accountant> findAll();

    Accountant findByName(String name);
}