package com.jpa.test;

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;

import com.jpa.dao.ClassCrudProducto;
import com.jpa.modelo.TblProducto;

public class TestProducto {

	public static void main(String[] args) {
		ClassCrudProducto crud = new ClassCrudProducto();
		TblProducto prod = new TblProducto();
		
		Date fecha = new Date();
		Date fechasql = new Date(fecha.getTime());
	
		//insertando datos
		prod.setNombret2("Arroz");
		prod.setPreciot2(5.20);
		prod.setCantidadt2(10);
		prod.setNrolotet2("A258741");
		prod.setDescripciont2("Arroz costeño balnco 1kg");
		prod.setEstadot2("Activo");	
		prod.setFechavencimt2(fechasql);
		prod.setFechafabrit2(fechasql);
         crud.registrarProducto(prod);
         
/*
        prod.setIdproductot2(1);
        //invocamos el metodo eliminar...
       crud.eliminarProducto(prod);





		List<TblProducto> listaproducto=crud.listadoProducto();
			SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy");
			 	//aplicamos un bucle....
			for(TblProducto lista : listaproducto){
				//imprimimos por pantalla
				System.out.println(
						"Nombre "+lista.getNombret2()+"|"+
						" Precio "+lista.getPreciot2()+"|"+
						" Cantidad "+lista.getCantidadt2()+"|"+
						" NroLote "+lista.getNrolotet2()+"|"+
						" Descripcion "+lista.getDescripciont2()+"|"+
						" Estado "+lista.getEstadot2()+"|"+
						" Fecha_Venci "+sdf.format(lista.getFechavencimt2())+	
						" Fecha_Fabri "+sdf.format(lista.getFechafabrit2()));	
		}
			*/	
		
	}

}
