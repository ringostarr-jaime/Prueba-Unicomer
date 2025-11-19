package com.unicomer.jaime.implement;

import java.util.Collections;
import java.util.List;
import java.util.Objects;
import java.util.stream.Collectors;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import com.unicomer.jaime.dto.ApiResponse;
import com.unicomer.jaime.dto.DtoApi;
import com.unicomer.jaime.interfaces.ExternoInterfaces;
import com.unicomer.jaime.service.ExternoServices;

@Component
public class ExternoImpl implements ExternoInterfaces{
	@Autowired
    private ExternoServices services;
    private Logger logger = LoggerFactory.getLogger(ExternoInterfaces.class);
	
	@Override
	public List<DtoApi> filtarExterno(String type, String extra, String title, Boolean inalienable, String date) {		
		logger.info("==INICIO datos a filtrar  type {} extra {} inalienable {} date {} ",type,extra,inalienable,date);
		ApiResponse apiResponse = services.obtenerDatosApi();
    	List<DtoApi> datosApi = apiResponse.getData();
    	
    	if (datosApi == null) {
    		logger.info("==Datos vacio desde la api");
	        return Collections.emptyList();
	    }
    	
	    if (type == null && extra == null && title == null && inalienable == null && date == null) {
	    	logger.info("==Retornando datos sin filtro");
	        return datosApi;
	    }

	    return datosApi.stream()
	        .filter(f -> type == null || Objects.equals(f.getType(), type))
	        .filter(f -> date == null || Objects.equals(f.getDate(), date))
	        .filter(f -> title == null || Objects.equals(f.getTitle(), title))
	        .filter(f -> inalienable == null || f.isInalienable() == inalienable)
	        .filter(f -> extra == null || Objects.equals(f.getExtra(), extra))
	        .collect(Collectors.toList());
	}

}
