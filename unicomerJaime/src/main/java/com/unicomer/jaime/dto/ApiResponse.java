package com.unicomer.jaime.dto;

import java.util.List;

public class ApiResponse {
	
	private String status;
    
    private List<DtoApi> data;

    public ApiResponse() {}

	public String getStatus() {
		return status;
	}

	public void setStatus(String status) {
		this.status = status;
	}

	public List<DtoApi> getData() {
		return data;
	}

	public void setData(List<DtoApi> data) {
		this.data = data;
	}
   
  
}
