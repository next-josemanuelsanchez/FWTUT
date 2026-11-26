package es.iam.fwtut.lbcore.persistencia.dao;

import java.util.List;

import es.iam.fwtut.lbcore.persistencia.entidades.SaludosEntity;


public interface SaludoDao {
    List<SaludosEntity> findAll() ;
    void persist(SaludosEntity entity);
    SaludosEntity findById(Long id);
}