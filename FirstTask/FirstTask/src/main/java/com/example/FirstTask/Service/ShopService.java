package com.example.FirstTask.Service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.FirstTask.Model.Shop;
import com.example.FirstTask.Repository.Repos;

@Service
public class ShopService {
	@Autowired
	Repos repos;
	
	public String addProduct(Shop shp) {
		repos.save(shp);
		return "Added Successfully";
	}
	public List<Shop> getProduct() {
		return repos.findAll();
	}
	public String updateProduct(int Id, Shop shp) {
		repos.save(shp);
		return "Updated successfully";
	}
	public String deleteProduct(int Id) {
		repos.deleteById(Id);
		return "deleted successfully";
	}
	
}