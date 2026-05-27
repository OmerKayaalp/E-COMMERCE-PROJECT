package com.omerkayaalp.service;

import java.util.Optional;

import org.hibernate.query.NativeQuery.ReturnableResultNode;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.omerkayaalp.exception.BaseException;
import com.omerkayaalp.exception.ErrorMessage;
import com.omerkayaalp.exception.TypeMessage;
import com.omerkayaalp.model.Product;
import com.omerkayaalp.model.User;
import com.omerkayaalp.repository.ProductRepository;
import com.omerkayaalp.repository.UserRepository;


@Service
public class UserManager  {

	
	@Autowired
	private UserRepository userRepository;
	
	@Autowired
	private ProductRepository productRepository;
	
  public String orderProduct(Long userId,Long productId,int quantity) {	
		
		Optional<User> optional = userRepository.findById(userId);
		
		Optional<Product> productopOptional = productRepository.findById(productId);
		if(optional.isEmpty()) {
			throw new BaseException(new TypeMessage(ErrorMessage.NO_VALUE, userId.toString()));
		}
		
		if(productopOptional.isEmpty()) {
			throw new BaseException(new TypeMessage(ErrorMessage.NO_VALUE, productId.toString()));
		}
		User dbUser = optional.get();
		Product product = productopOptional.get();
		
		if(product.getProductStock()<quantity) {
			throw new BaseException(new TypeMessage(ErrorMessage.NO_STOCK, productId.toString()));
		}	
		dbUser.getOrderedProduct().add(product);
		product.setProductStock(product.getProductStock()-quantity);
		userRepository.save(dbUser);
		return "Product successfully added to orders:"+ product.getProductName()+"\n";
		
	}
  
    public String addFavorite(Long userId, Long productId) {
		Optional<User> optional = userRepository.findById(userId);
		
		Optional<Product> productopOptional = productRepository.findById(productId);
		if(optional.isEmpty()) {
			throw new BaseException(new TypeMessage(ErrorMessage.NO_VALUE, userId.toString()));
		}
		if(productopOptional.isEmpty()) {
			throw new BaseException(new TypeMessage(ErrorMessage.NO_VALUE, productId.toString()));
		}
		
		User dbUser = optional.get();		
	    Product product = productopOptional.get();
	    
	    if(dbUser.getFavoriteProducts().contains(product)) {
	    	throw new BaseException(new TypeMessage(ErrorMessage.ALREADY_IN_LIST, productId.toString()));
	    }
		dbUser.getFavoriteProducts().add(product);
		userRepository.save(dbUser);
		return "The product has been successfully added to favorites:" + product.getProductName()+"\n";
	}

}
