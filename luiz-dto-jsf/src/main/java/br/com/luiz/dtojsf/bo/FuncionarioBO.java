package br.com.luiz.dtojsf.bo;

import java.util.ArrayList;
import java.util.List;

import br.com.luiz.dtojsf.dao.FuncionarioDAO;
import br.com.luiz.dtojsf.dto.FuncionarioListaDTO;
import br.com.luiz.dtojsf.entity.Funcionario;

public class FuncionarioBO {
	//injeção 
    private FuncionarioDAO dao;

    public FuncionarioBO() {
        this.dao = new FuncionarioDAO();
    }

    //Salvar 
    public void salvar(FuncionarioListaDTO dto) {

        validar(dto);

        Funcionario entity = converterDTOParaEntity(dto);

        dao.salvar(entity);
    }

    //Listar
    public List<FuncionarioListaDTO> listar() {

        List<Funcionario> lista = dao.listar();

        List<FuncionarioListaDTO> dtos = new ArrayList<>();

        for (Funcionario f : lista) {

            FuncionarioListaDTO dto =
                    converterEntityParaDTO(f);

            dtos.add(dto);
        }

        return dtos;
    }

    //Excluir 
    public void excluir(Long id) {

        if (id == null) {
            throw new RuntimeException("ID inválido");
        }

        dao.excluir(id);
    }

    //Buscar 
    public FuncionarioListaDTO buscarPorId(Long id) {

        Funcionario f = dao.buscarPorId(id);

        if (f == null) {
            return null;
        }

        return converterEntityParaDTO(f);
    }

    //Validação 
    private void validar(FuncionarioListaDTO dto) {

        if (dto == null) {
            throw new RuntimeException("DTO nulo");
        }

        if (dto.getNome() == null ||
            dto.getNome().trim().isEmpty()) {

            throw new RuntimeException("Nome obrigatório");
        }

        if (dto.getEmail() == null ||
            dto.getEmail().trim().isEmpty()) {

            throw new RuntimeException("Email obrigatório");
        }

        if (dto.getSalario() == null ||
            dto.getSalario().doubleValue() <= 0) {

            throw new RuntimeException("Salário inválido");
        }
    }

    //Converter

    private Funcionario converterDTOParaEntity(FuncionarioListaDTO dto) {

        Funcionario f = new Funcionario();

        f.setId(dto.getId());
        f.setNome(dto.getNome());
        f.setCargo(dto.getCargo());
        f.setSalario(dto.getSalario());
        f.setEmail(dto.getEmail());

        return f;
    }

    private FuncionarioListaDTO converterEntityParaDTO(Funcionario f) {

        FuncionarioListaDTO dto = new FuncionarioListaDTO();

        dto.setId(f.getId());
        dto.setNome(f.getNome());
        dto.setCargo(f.getCargo());
        dto.setSalario(f.getSalario());
        dto.setEmail(f.getEmail());

        return dto;
    }
}
