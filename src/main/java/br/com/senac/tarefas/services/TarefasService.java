package br.com.senac.tarefas.services;

import br.com.senac.tarefas.dtos.TarefasFiltroDto;
import br.com.senac.tarefas.dtos.TarefasRequestDto;
import br.com.senac.tarefas.entidades.Tarefas;
import br.com.senac.tarefas.repositorios.TarefasRepositorio;
import org.springframework.stereotype.Service;


import java.util.List;

@Service
public class TarefasService {
    private TarefasRepositorio tarefasRepositorio;

    public TarefasService(TarefasRepositorio tarefasRepositorio) {
        this.tarefasRepositorio = tarefasRepositorio;
    }

    public List<Tarefas> listar (TarefasFiltroDto filtro) {
        if(filtro.getNome() != null) {
            return tarefasRepositorio.findByNomeContaining(filtro.getNome());
        }

        if(filtro.getDataInicio() != null) {
            return tarefasRepositorio.findByDataInicioGreaterThan(filtro.getDataInicio());
        }

        return tarefasRepositorio.findAll();
    }


    public Tarefas criar (TarefasRequestDto tarefa) {
        Tarefas tarefaPersist = this.tarefasRequestDtoParaTarefas(tarefa);

        return tarefasRepositorio.save(tarefaPersist);
    }

    public Tarefas atualizar (Long id, TarefasRequestDto endereco) {
        if(tarefasRepositorio.existsById(id)) {
            Tarefas tarefaPersist = this.tarefasRequestDtoParaTarefas(endereco);

            tarefaPersist.setId(id);

            return tarefasRepositorio.save(tarefaPersist);
        }

        throw new RuntimeException("Endereço Não encontrado");
    }

    public void deletar (Long id) {
        if(tarefasRepositorio.existsById(id)) {
            tarefasRepositorio.deleteById(id);
        }
        throw new RuntimeException("Endereço não encontrado");
    }

    private Tarefas tarefasRequestDtoParaTarefas(TarefasRequestDto entrada){
        Tarefas saida = new Tarefas();
        saida.setNome(entrada.getNome());
        saida.setDescricao(entrada.getDescricao());
        saida.setDataInicio(entrada.getDataInicio());
        saida.setDataFinal(entrada.getDataFinal());
        saida.setAutor(entrada.getAutor());

        return saida;
    }
}
