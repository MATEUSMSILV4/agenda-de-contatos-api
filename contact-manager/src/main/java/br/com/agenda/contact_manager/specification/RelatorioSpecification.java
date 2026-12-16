
package br.com.agenda.contact_manager.specification;

import br.com.agenda.contact_manager.DTO.RelatorioFiltro;
import br.com.agenda.contact_manager.model.Contact;


import org.springframework.data.jpa.domain.Specification;
import jakarta.persistence.criteria.Predicate;

import java.util.ArrayList;
import java.util.List;

public class RelatorioSpecification {

    public static Specification<Contact> comFiltro(RelatorioFiltro filtro) {
        return (root, query, cb) -> {

            List<Predicate> predicates = new ArrayList<>();

            if (filtro.dataInicio() != null) {
                predicates.add(
                        cb.greaterThanOrEqualTo(
                                root.get("criadoEm"),
                                filtro.dataInicio().atStartOfDay()
                        )
                );
            }

            if (filtro.dataFim() != null) {
                predicates.add(
                        cb.lessThan(
                                root.get("criadoEm"),
                                filtro.dataFim().plusDays(1).atStartOfDay()
                        )
                );
            }

            if (filtro.favoritados()) {
                predicates.add(cb.isTrue(root.get("favorito")));
            }


            return cb.and(predicates.toArray(new Predicate[0]));
        };
    }
}
