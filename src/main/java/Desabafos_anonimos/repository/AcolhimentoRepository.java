
package Desabafos_anonimos.repository;

import Desabafos_anonimos.model.Acolhimento;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface AcolhimentoRepository
        extends JpaRepository<Acolhimento, Long> {
}
