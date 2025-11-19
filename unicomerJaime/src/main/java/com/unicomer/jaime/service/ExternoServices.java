package com.unicomer.jaime.service;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import com.unicomer.jaime.dto.ApiResponse;

import jakarta.annotation.PostConstruct;

@Service
public class ExternoServices {
	
	private final RestTemplate restTemplate  = new RestTemplate();
	//---Url de la api definida en properties
	@Value("${url.consumir}")
	private String apiUrl;	
	private Logger logger = LoggerFactory.getLogger(ExternoServices.class);
	private ApiResponse respuestaCache;
	 
	@PostConstruct
	public void inicializar() {
		logger.info("==INICIO URL a consumir {}",apiUrl);
		try {
			//---Llamado de api
		 	ResponseEntity<ApiResponse> response = restTemplate.getForEntity(apiUrl, ApiResponse.class);	
		 	if(response!=null)
		 	{
		 	   logger.info("==FIN servicio exito");
		 	  respuestaCache=  response.getBody();
		 	}		 	
		} catch (Exception e) {
			logger.info("==ERROR servicio {}",e);
		}
	}
	
	public ApiResponse obtenerDatosApi() {
        return respuestaCache;
    }
	

}
