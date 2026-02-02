package br.com.luiz.dtojsf.dao;

import java.util.List;

import javax.persistence.EntityManager;
import javax.persistence.TypedQuery;

import br.com.luiz.dtojsf.entity.Funcionario;
import br.com.luiz.dtojsf.util.JPAUtil;

public class FuncionarioDAO {

    private EntityManager em; //init : ponto de partida 

    public FuncionarioDAO() {
        this.em = JPAUtil.getEntityManager();
    }

    //Salvar e atualizar 
    public void salvar(Funcionario funcionario) {
    	//Begin commit : Alteração no banco 

        try {
            em.getTransaction().begin();

            if (funcionario.getId() == null) {
                em.persist(funcionario); // INSERT
            } else {
                em.merge(funcionario); // UPDATE
            }

            em.getTransaction().commit();

        } catch (Exception e) {

            if (em.getTransaction().isActive()) {
                em.getTransaction().rollback();
            }

            throw e;
        }
    }

    //Listar
    public List<Funcionario> listar() {

        String jpql = "SELECT f FROM Funcionario f ORDER BY f.nome";

        TypedQuery<Funcionario> query =
                em.createQuery(jpql, Funcionario.class);

        return query.getResultList();
    }

    //Buscar ID
    public Funcionario buscarPorId(Long id) {

        return em.find(Funcionario.class, id);
    }

    //Excluir
    public void excluir(Long id) {

        try {
            em.getTransaction().begin();

            Funcionario f = em.find(Funcionario.class, id);

            if (f != null) {
                em.remove(f);
            }

            em.getTransaction().commit();

        } catch (Exception e) {

            if (em.getTransaction().isActive()) {
                em.getTransaction().rollback();
            }

            throw e;
        }
    }
}
