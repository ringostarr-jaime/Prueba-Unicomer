package com.unicomer.jaime.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.unicomer.jaime.dto.DtoApi;
import com.unicomer.jaime.implement.ExternoImpl;

@RestController
@RequestMapping("${version.servicio}") //---Url definida en properties
public class ConsumoController {
	@Autowired
	private ExternoImpl externoImpl;

    @GetMapping(value = "/obtenerDatos", produces = {"application/json", "application/xml"})
    public List<DtoApi> obtenerDatos(
    		@RequestParam(name = "type", required = false) String type,
    		@RequestParam(name = "date", required = false) String date,
    		@RequestParam(name = "title", required = false) String title,
    		@RequestParam(name = "inalienable", required = false) Boolean inalienable,
    		@RequestParam(name = "extra", required = false) String extra    		
    		)
    {  
    	return externoImpl.filtarExterno(type, extra, title, inalienable, date);
          
    }


}