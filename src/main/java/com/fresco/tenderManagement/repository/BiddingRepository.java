package com.fresco.tenderManagement.repository;

import com.fresco.tenderManagement.model.BiddingModel;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface BiddingRepository extends JpaRepository<BiddingModel,Integer> {

    List<BiddingModel> findByBidAmountGreaterThan(Double amount);
}
