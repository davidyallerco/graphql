package net.yallerco.graphql.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.graphql.data.method.annotation.Argument;
import org.springframework.graphql.data.method.annotation.MutationMapping;
import org.springframework.graphql.data.method.annotation.QueryMapping;
import org.springframework.stereotype.Controller;

import net.yallerco.graphql.persistence.entity.Pais;
import net.yallerco.graphql.persistence.graphql.InputPais;
import net.yallerco.graphql.service.PaisService;

@Controller
public class PaisGraphqlController {
	

		@Autowired
		private PaisService paisService;

		// *************** Read ****************************

		@QueryMapping(name = "findPaisById")
		public Pais buscarPorId(@Argument(name = "paisId") String id) {
			Long idPais = Long.parseLong(id);
			return paisService.buscarPorId(idPais);
		}
		
		@QueryMapping(name = "findAllPaises")
		public List<Pais> buscarTodos() {
			return paisService.buscarTodos();
		}
		
		// *************** Registrar **************************
		@MutationMapping(name = "createPais")
		public Pais add(@Argument("inputPais") InputPais inputPais) {
			Pais pais = new Pais();
			pais.setPais(inputPais.getPais());
			pais.setCapital(inputPais.getCapital());
			pais.setCodigo(inputPais.getCodigo());
			return paisService.crear(pais);
		}
		
		@MutationMapping//como el metodo lleva el mismo nombre , no es necesario
		public String deletePaisPorId(@Argument("paisId") String paisId) {//paisId tambien es igual, no necesita especificar en argument
			Long idPais = Long.parseLong(paisId);
			paisService.eliminadoLogico(idPais);
			return "Pais con id " +idPais + " ha sido eliminado";
			
		}
		
		

}
