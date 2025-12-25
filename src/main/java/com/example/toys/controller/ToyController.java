package com.example.toys.controller;

import java.util.List;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.toys.model.Toy;
import com.example.toys.service.ToyService;

@RestController
@RequestMapping("/toys")
public class ToyController {

	private final ToyService toyService;

	public ToyController(ToyService toyService) {
		this.toyService = toyService;
	}

	@PostMapping("/add")
	public Toy addToy(@RequestBody Toy toy) {
		return toyService.add(toy);
	}

	@PutMapping("/update/{id}")
	public Toy updateToy(@PathVariable Long id, @RequestBody Toy toy) {
		toy.setId(id);
		return toyService.updateToy(id, toy);
	}

	@DeleteMapping("/delete/{id}")
	public String deleteToy(@PathVariable Long id) {
		return toyService.deleteToy(id);
	}

	@GetMapping("/all")
	public List<Toy> getAllToys() {
		return toyService.getAllToys();
	}

	@GetMapping("/get/{id}")
	public Toy getToysById(@PathVariable Long id) {
		return toyService.getToyById(id);
	}

	/**
	 * @GetMapping("/get/{id}")
    public List<Toy> getToysById(@PathVariable Long id) {
        return toyService.getToyById(id);
    }
	 */
}
