package com.example.toys.service;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicLong;

import org.springframework.stereotype.Service;

import com.example.toys.model.Toy;

@Service
public class ToyService {

    private final Map<Long, Toy> toyMap = new ConcurrentHashMap<>();
    private final AtomicLong idGenerator = new AtomicLong(0);


    public Toy add(Toy toy) {
        long id = idGenerator.incrementAndGet();
        toy.setId(id);
        toyMap.put(id, toy);
        return toy;
    }

    // UPDATE
    public Toy updateToy(Long id, Toy toy) {
    	toyMap.put(id, toy);
        return toy;
    }

    // DELETE
    public String deleteToy(Long id) {
    	toyMap.remove(id);
        return "Toy deleted successfully";
    }

    // GET ALL
    public List<Toy> getAllToys() {
        return new ArrayList<>(toyMap.values()); // ✅ all data
    }


    // GET BY ID
    public Toy getToyById(Long id) {
        return toyMap.get(id);
    }
}
