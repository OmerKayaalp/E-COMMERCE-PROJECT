package com.omerkayaalp.exception;



public enum ErrorMessage {

	NO_STOCK("Current stock is insufficient"),
	NO_VALUE("Id value could not be found"),
	ALREADY_IN_LIST("The product is already in your favorites list.");
	
	
	private String message;
	

	private ErrorMessage(String message) {
		this.message = message;
	}

	public String getMessage() {
		return message;
	}

	
	
	
	
	
	
	
}
