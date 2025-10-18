package com.jpa.dao;

import java.util.List;

import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.Persistence;

import com.jpa.interfaces.IProducto;
import com.jpa.modelo.TblProducto;

public class ClassCrudProducto implements IProducto{

	@Override
	public void registrarProducto(TblProducto tblproducto) {
		EntityManagerFactory conex= Persistence.createEntityManagerFactory("Proyecto_Medina");
		EntityManager em=conex.createEntityManager();

		em.getTransaction().begin();
		em.persist(tblproducto);
		em.getTransaction().commit();
		em.close();

		
	}

	@Override
	public void actualizarProducto(TblProducto tblproducto) {
		EntityManagerFactory  conex=Persistence.createEntityManagerFactory("Proyecto_Medina");
		EntityManager em=conex.createEntityManager();

		em.getTransaction().begin();
		em.merge(tblproducto);
		em.getTransaction().commit();
		em.close();

		
	}

	@Override
	public void eliminarProducto(TblProducto tblproducto) {
		EntityManagerFactory  conex=Persistence.createEntityManagerFactory("Proyecto_Medina");
		EntityManager em=conex.createEntityManager();
		
		em.getTransaction().begin();
		TblProducto elim=em.merge(tblproducto);
		em.remove(elim);
		System.out.println("dato eliminado de la BD");
		em.getTransaction().commit();
		em.close();

		
	}

	@Override
	public List<TblProducto> listadoProducto() {
		EntityManagerFactory conex = Persistence.createEntityManagerFactory("Proyecto_Medina");
		EntityManager em = conex.createEntityManager();

		em.getTransaction().begin();
		List<TblProducto> listado = em.createQuery("select e from TblProducto e",TblProducto.class).getResultList();
		em.getTransaction().commit();
		em.close();
		return listado;

	}

	@Override
	public TblProducto buscarProdudcto(TblProducto tblproducto) {
		EntityManagerFactory conex=Persistence.createEntityManagerFactory("Proyecto_Medina");
		EntityManager em=conex.createEntityManager();

		em.getTransaction().begin();
		TblProducto buscar=em.find(TblProducto.class,tblproducto.getIdproductot2());
		em.getTransaction().commit();	
		em.close();				
		return buscar;

	}

}
