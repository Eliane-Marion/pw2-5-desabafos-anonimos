
package Desabafos_anonimos.service;

import Desabafos_anonimos.model.Acolhimento;
import Desabafos_anonimos.repository.AcolhimentoRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDate;

@Service
public class AcolhimentoService {

    private final AcolhimentoRepository repository;

    public AcolhimentoService(AcolhimentoRepository repository) {
        this.repository = repository;
    }

    public Acolhimento cadastrar(Acolhimento mensagem) {

        mensagem.setDataEnvio(LocalDate.now());
        mensagem.setRespondida(false);

        String texto = mensagem.getConteudo().toLowerCase();

        if (texto.contains("urgente") ||
                texto.contains("socorro") ||
                texto.contains("crise")) {

            mensagem.setGrauUrgencia("ALTA");

        } else if (texto.contains("ansiedade") ||
                texto.contains("triste") ||
                texto.contains("conflito")) {

            mensagem.setGrauUrgencia("MEDIA");

        } else {
            mensagem.setGrauUrgencia("BAIXA");
        }

        return repository.save(mensagem);
    }
}
