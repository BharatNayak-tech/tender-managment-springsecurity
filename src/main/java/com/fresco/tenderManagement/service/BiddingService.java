package com.fresco.tenderManagement.service;

import com.fresco.tenderManagement.model.BiddingModel;
import com.fresco.tenderManagement.model.UserModel;
import com.fresco.tenderManagement.repository.BiddingRepository;
import com.fresco.tenderManagement.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Service;

import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.*;


@Service
public class BiddingService {

    @Autowired
    BiddingRepository repo;

    @Autowired
    UserRepository userRepo;

    // ---------- ADD BIDDING ----------
    public ResponseEntity<Object> add(BiddingModel model) {

        // logged user details
        User principal = (User) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
        UserModel current = userRepo.findByEmail(principal.getUsername()).get();

        // Fill required values
        model.setStatus("pending");
        model.setDateOfBidding(new SimpleDateFormat("dd/MM/yyyy").format(new Date()));
        model.setBidderId(current.getId());

        BiddingModel saved = repo.save(model);

        return ResponseEntity.status(201).body(saved);
    }

    // ---------- LIST BIDDINGS ----------
    public ResponseEntity<Object> list(double amount) {

        List<BiddingModel> list = repo.findByBidAmountGreaterThan(amount);

        if (list.isEmpty())
            return ResponseEntity.badRequest().build();

        return ResponseEntity.ok(list);
    }

    // ---------- UPDATE ----------
    public ResponseEntity<Object> update(int id, BiddingModel input) {

        Optional<BiddingModel> op = repo.findById(id);

        if (op.isEmpty())
            return ResponseEntity.badRequest().build();

        BiddingModel b = op.get();
        b.setStatus(input.getStatus());

        repo.save(b);

        return ResponseEntity.ok(b);
    }

    // ---------- DELETE ----------
    public ResponseEntity<Object> delete(int id) {

        Optional<BiddingModel> op = repo.findById(id);
        if (op.isEmpty())
            return ResponseEntity.badRequest().build();

        BiddingModel b = op.get();

        User principal = (User) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
        UserModel user = userRepo.findByEmail(principal.getUsername()).get();

        // APPROVER can delete ANY
        if (user.getRole().getRolename().equals("APPROVER")) {
            repo.delete(b);
            return ResponseEntity.noContent().build();
        }

        // BIDDER must be owner
        if (user.getRole().getRolename().equals("BIDDER")) {
            if (b.getBidderId() != user.getId()) {
                return ResponseEntity.status(403).build();
            }
            repo.delete(b);
            return ResponseEntity.noContent().build();
        }

        return ResponseEntity.status(403).build();
    }
}
