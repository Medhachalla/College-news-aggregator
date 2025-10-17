package com.cbit.aggregator.service;

import com.cbit.aggregator.model.Club;
import com.cbit.aggregator.repository.ClubRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class ClubService {
    private final ClubRepository repo;
    public ClubService(ClubRepository repo){ this.repo = repo; }

    public Club create(Club c){ return repo.save(c); }
    public List<Club> list(){ return repo.findAll(); }
    public Optional<Club> find(String id){ return repo.findById(id); }
    public void delete(String id){ repo.deleteById(id); }
}
