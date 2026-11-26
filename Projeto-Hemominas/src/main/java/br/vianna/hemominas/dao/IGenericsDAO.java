package br.vianna.hemominas.dao;

import java.sql.SQLException;
import java.util.List;

/**
 * @param <T> 
 */
public interface IGenericsDAO<T> {
    /**
     * @param objeto 
     * @throws SQLException 
     */
    void inserir(T objeto) throws SQLException;

    /**
     * @param id 
     * @return 
     * @throws SQLException 
     */
    T buscarPorId(int id) throws SQLException;

    /**
     * @return 
     * @throws SQLException 
     */
    List<T> listar() throws SQLException;

    /**
     * @param objeto 
     * @throws SQLException 
     */
    void atualizar(T objeto) throws SQLException;

    /**
     * @param id 
     * @throws SQLException 
     */
    void apagar(int id) throws SQLException;
}
