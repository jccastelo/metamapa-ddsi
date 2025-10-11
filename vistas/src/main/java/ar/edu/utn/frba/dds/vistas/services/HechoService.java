package ar.edu.utn.frba.dds.vistas.services;

import ar.edu.utn.frba.dds.vistas.services.apiServices.AgregadorApiService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class HechoService {
  @Autowired
  private AgregadorApiService agregadorApiService;


}
