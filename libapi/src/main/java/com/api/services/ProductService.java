package com.api.services;

import java.io.IOException;
import java.io.InputStream;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import com.api.entities.Product;
import com.api.helper.Helper;
import com.api.repositories.ProductRepository;

@Service
public class ProductService {

	@Autowired
	private ProductRepository productRepository;

	public void save(MultipartFile file) {

		try {
			List<Product> products = Helper.convertExcelToListOfProduct(file.getInputStream());
			productRepository.saveAll(products);
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}

	public List<Product> getAllProducts() {
		return productRepository.findAll()
	}
}
