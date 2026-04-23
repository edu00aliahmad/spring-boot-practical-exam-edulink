package com.example.AbdimalikSpringExam;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.Optional;

@Service
public class productsService {

    @Autowired
    ProductsRepository prodRepo;

    public ArrayList<products> findAllproducts() {
        return new ArrayList<>(prodRepo.findAll());
    }

    public void addProduct() {
        ArrayList<products> emp = new ArrayList<products>();
        emp.add(new products("prodNO.1", 10.00, 3));
        emp.add(new products("prodNO.2", 20.00, 6));
        emp.add(new products("prodNO.3", 30.00, 9));
        emp.add(new products("prodNO.4", 40.00, 12));
        for (products employee : emp) {
            prodRepo.save(employee);
        }
    }

    public void deleteProdByID(long id) {
        Optional<products> opt = prodRepo.findById(id);

        if (opt.isPresent()) {
            prodRepo.deleteById(id);
        } else {
            throw new RuntimeException("Product not found!");
        }
    }
}
