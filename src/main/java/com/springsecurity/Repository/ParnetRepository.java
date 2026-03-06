package com.springsecurity.Repository;

import com.springsecurity.Entity.ParnetEntity;
import org.springframework.data.repository.CrudRepository;

import java.math.BigInteger;
import java.util.Optional;

public interface ParnetRepository  extends CrudRepository<ParnetEntity, BigInteger> {

    Optional<ParnetEntity> findByClientId(String id);
}
