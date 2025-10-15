package com.example.FirstTask.Controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.example.FirstTask.Model.Shop;
import com.example.FirstTask.Service.ShopService;

@RestController
public class ShopController {
	@Autowired
	ShopService ser;
	@PostMapping("/post")
	public String addProduct(@RequestBody Shop shp) {
		return ser.addProduct(shp);
	}
	@GetMapping
	public List<Shop>getDetails() {
		return ser.getProduct();
	}
	@PutMapping("/{Id}")
	public String updated (@PathVariable int Id, @RequestBody Shop shp) {
		return ser.updateProduct(Id, shp);
	}
	@DeleteMapping("/delete/{Id}")
	public String removeProduct(@PathVariable int Id) {
		return ser.deleteProduct(Id);
	}

}