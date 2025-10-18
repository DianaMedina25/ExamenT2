package com.jpa.interfaces;

import java.util.List;

import com.jpa.modelo.TblProducto;

public interface IProducto {

	void registrarProducto (TblProducto tblproducto);
	void actualizarProducto (TblProducto tblproducto);
	void eliminarProducto (TblProducto tblproducto);
	List<TblProducto> listadoProducto();
	TblProducto buscarProdudcto (TblProducto tblproducto);

}
