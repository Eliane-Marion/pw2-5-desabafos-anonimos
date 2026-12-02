
package Desabafos_anonimos.controller;

import Desabafos_anonimos.model.Acolhimento;
import Desabafos_anonimos.repository.AcolhimentoRepository;
import Desabafos_anonimos.service.AcolhimentoService;

import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/acolhimento")
@CrossOrigin(origins = "*")
public class AcolhimentoController {

    private final AcolhimentoRepository repository;
    private final AcolhimentoService service;

    public AcolhimentoController(
            AcolhimentoRepository repository,
            AcolhimentoService service) {

        this.repository = repository;
        this.service = service;
    }

    // LISTAR TODOS OS DESABAFOS
    @GetMapping
    public List<Acolhimento> listar() {
        return repository.findAll();
    }

    // BUSCAR DESABAFO POR ID
    @GetMapping("/{id}")
    public Acolhimento buscar(@PathVariable Long id) {
        return repository.findById(id)
                .orElseThrow(() ->
                        new RuntimeException("Desabafo não encontrado"));
    }

    // CADASTRAR DESABAFO
    @PostMapping
    public Acolhimento salvar(@RequestBody Acolhimento acolhimento) {
        return service.cadastrar(acolhimento);
    }

    // ATUALIZAR DESABAFO
    @PutMapping("/{id}")
    public Acolhimento atualizar(
            @PathVariable Long id,
            @RequestBody Acolhimento dados) {

        Acolhimento acolhimento = repository.findById(id)
                .orElseThrow(() ->
                        new RuntimeException("Desabafo não encontrado"));

        acolhimento.setAssunto(dados.getAssunto());
        acolhimento.setConteudo(dados.getConteudo());
        acolhimento.setTurmaOrigem(dados.getTurmaOrigem());

        return repository.save(acolhimento);
    }

    // EXCLUIR DESABAFO
    @DeleteMapping("/{id}")
    public void excluir(@PathVariable Long id) {
        repository.deleteById(id);
    }

    // MARCAR COMO RESPONDIDO
    @PatchMapping("/{id}/atender")
    public Acolhimento atender(@PathVariable Long id) {

        Acolhimento acolhimento = repository.findById(id)
                .orElseThrow(() ->
                        new RuntimeException("Desabafo não encontrado"));

        acolhimento.setRespondida(true);

        return repository.save(acolhimento);
    }
}
