package com.example.FirstTask.Repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import com.example.FirstTask.Model.Shop;

@Repository
public interface Repos extends JpaRepository<Shop,Integer>{

}