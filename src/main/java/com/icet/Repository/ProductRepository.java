package com.icet.Repository;

import com.icet.entity.PrductEntity;
import org.springframework.data.repository.CrudRepository;

public interface ProductRepository extends CrudRepository<PrductEntity,Integer> {
}
