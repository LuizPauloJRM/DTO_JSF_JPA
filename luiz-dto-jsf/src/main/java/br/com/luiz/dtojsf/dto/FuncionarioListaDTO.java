package br.com.luiz.dtojsf.dto;

import java.io.Serializable;
import java.math.BigDecimal;

public class FuncionarioListaDTO implements Serializable {
	//DTO , joga tudo para o service ele não pensa 
	/*Não contem anotações para o banco poder entender
	 * Esse não é o papel do DTO 
	 * @Entity
	 * 
	 * @Table
	 * 
	 * @Column
	 * 
	 * @Id
	 * FuncionarioDTO so nasce no service 
	 */
    private static final long serialVersionUID = 1L;

    private Long id;
    private String nome;
    private String cargo;
    private BigDecimal salario;
    private String email;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getCargo() {
        return cargo;
    }

    public void setCargo(String cargo) {
        this.cargo = cargo;
    }

    public BigDecimal getSalario() {
        return salario;
    }

    public void setSalario(BigDecimal salario) {
        this.salario = salario;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }
}
