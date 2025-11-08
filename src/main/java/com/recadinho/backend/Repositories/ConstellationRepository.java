package com.recadinho.backend.Repositories;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.recadinho.backend.Models.Constellation.Constellation;
import com.recadinho.backend.Models.Order.Order;

public interface ConstellationRepository extends JpaRepository<Constellation, String> {

    Optional<Constellation> findByOrder(Order orderToUpdate);

}
