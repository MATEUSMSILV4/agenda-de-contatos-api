package br.com.agenda.contact_manager.DTO;

import java.time.LocalDate;

public record RelatorioFiltro(
        LocalDate dataInicio,
        LocalDate dataFim,
        boolean favoritados



) {
}
