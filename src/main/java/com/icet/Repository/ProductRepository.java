package com.icet.Repository;

import com.icet.entity.PrductEntity;
import org.springframework.data.repository.CrudRepository;

import java.util.List;

public interface ProductRepository extends CrudRepository<PrductEntity,Integer> {
        PrductEntity findByName(String name);
}
