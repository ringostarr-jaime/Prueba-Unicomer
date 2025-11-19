package com.unicomer.jaime.interfaces;

import java.util.List;

import com.unicomer.jaime.dto.DtoApi;

public interface ExternoInterfaces {	
	List<DtoApi> filtarExterno(String type,String extra,String title, Boolean inalienable,String date);
}
