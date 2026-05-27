package com.omerkayaalp.service;

import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.omerkayaalp.exception.BaseException;
import com.omerkayaalp.exception.ErrorMessage;
import com.omerkayaalp.exception.TypeMessage;
import com.omerkayaalp.model.Order;
import com.omerkayaalp.repository.OrderRepository;


@Service
public class OrderManager {

	@Autowired
	private OrderRepository orderRepository;
	
	@Autowired
	private ProductManager productManager;
	
	
	
	public String stockInformation(Long id,int quantity) {
		Optional<Order> optional = orderRepository.findById(id);
		
		if(optional.isEmpty()) {
			throw new BaseException(new TypeMessage(ErrorMessage.NO_VALUE, id.toString()));
		}
		Order dbOrder = optional.get();
		
				
	if(dbOrder.getProduct().getProductStock()<=0 || dbOrder.getProduct().getProductStock()<quantity) {
			throw new BaseException(new TypeMessage(ErrorMessage.NO_STOCK, id.toString()));
		}
		
	productManager.buyProduct(dbOrder.getProduct().getId(), quantity);
	
		return "The transaction was successful"+"\n";
	}

}
