package br.com.luiz.dtojsf.bean;

import java.io.Serializable;
import java.util.List;

import javax.annotation.PostConstruct;
import javax.faces.application.FacesMessage;
import javax.faces.context.FacesContext;
import javax.faces.view.ViewScoped;
import javax.inject.Named;

import br.com.luiz.dtojsf.dto.FuncionarioListaDTO;
import br.com.luiz.dtojsf.bo.FuncionarioBO;

@Named
@ViewScoped//Enquanto estiver aberta  vida util vive 
public class FuncionarioBean implements Serializable {
	//Na telaFuncionarios #{funcionarioBean}
	private static final long serialVersionUID = 1L;

	private FuncionarioListaDTO funcionario;
	private List<FuncionarioListaDTO> lista;

	private FuncionarioBO service;

	/*
	 *Construtores 
	 */
	public FuncionarioBean() {
		this.service = new FuncionarioBO();
	}

	/*
	 * Init
	 */
	@PostConstruct//Ao abrir a tela essa aplicação roda os dados 
	public void init() {

		funcionario = new FuncionarioListaDTO();

		carregarLista();
	}

	//Salvar
	public void salvar() {

		try {

			service.salvar(funcionario);

			adicionarMensagem("Salvo com sucesso!");

			funcionario = new FuncionarioListaDTO();

			carregarLista();

		} catch (Exception e) {

			adicionarMensagemErro(e.getMessage());
		}
	}

	// Excluir
	public void excluir(Long id) {

		try {

			service.excluir(id);

			adicionarMensagem("Excluído com sucesso!");

			carregarLista();

		} catch (Exception e) {

			adicionarMensagemErro(e.getMessage());
		}
	}

	// Listanto
	private void carregarLista() {

		lista = service.listar();
	}

	// Mensagem
	private void adicionarMensagem(String msg) {

		FacesContext.getCurrentInstance().addMessage(null, new FacesMessage(FacesMessage.SEVERITY_INFO, msg, null));
	}

	private void adicionarMensagemErro(String msg) {

		FacesContext.getCurrentInstance().addMessage(null, new FacesMessage(FacesMessage.SEVERITY_ERROR, msg, null));
	}

	public FuncionarioListaDTO getFuncionario() {
		return funcionario;
	}

	public void setFuncionario(FuncionarioListaDTO funcionario) {
		this.funcionario = funcionario;
	}

	public List<FuncionarioListaDTO> getLista() {
		return lista;
	}

	public void setLista(List<FuncionarioListaDTO> lista) {
		this.lista = lista;
	}
}
