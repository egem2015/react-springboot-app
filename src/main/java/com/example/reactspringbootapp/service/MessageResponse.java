package com.example.reactspringbootapp.service;/*
 * Adem Yilmaz
 *
 */

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class MessageResponse {
    private String message;
/*
	public MessageResponse() {
		super();
		// TODO Auto-generated constructor stub
	}
	
	

	public MessageResponse(String message) {
		super();
		this.message = message;
	}
*/


	public String getMessage() {
		return message;
	}

	public void setMessage(String message) {
		this.message = message;
	}
    
    
}