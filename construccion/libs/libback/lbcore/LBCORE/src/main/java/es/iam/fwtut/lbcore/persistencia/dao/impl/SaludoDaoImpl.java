package es.iam.fwtut.lbcore.persistencia.dao.impl;

import java.util.List;

import javax.enterprise.context.ApplicationScoped;
import javax.persistence.EntityManager;
import javax.persistence.PersistenceContext;
import javax.persistence.TypedQuery;
import javax.persistence.criteria.CriteriaBuilder;
import javax.persistence.criteria.CriteriaQuery;
import javax.persistence.criteria.Root;

import es.iam.fwtut.lbcore.persistencia.dao.SaludoDao;
import es.iam.fwtut.lbcore.persistencia.entidades.SaludosEntity;


@ApplicationScoped
public class SaludoDaoImpl implements SaludoDao {

	protected EntityManager entityManager;

	public EntityManager getEntityManager() {
		return entityManager;
	}

	@PersistenceContext(unitName = "FWTUT")
	public void setEntityManager(EntityManager entityManager) {
		this.entityManager = entityManager;
	}

	@Override
	public List<SaludosEntity> findAll() {
		CriteriaBuilder cb = this.entityManager.getCriteriaBuilder();
		CriteriaQuery<SaludosEntity> criteriaQuery = cb.createQuery(SaludosEntity.class);
		Root<SaludosEntity> root = criteriaQuery.from(SaludosEntity.class);
		criteriaQuery.select(root);
		TypedQuery<SaludosEntity> query = entityManager.createQuery(criteriaQuery);
		return query.getResultList();
	}

	@Override
	public void persist(SaludosEntity entity) {
		this.entityManager.persist(entity);
	}

	@Override
	public SaludosEntity findById(Long id) {
		return this.entityManager.find(SaludosEntity.class, id);
	}
}