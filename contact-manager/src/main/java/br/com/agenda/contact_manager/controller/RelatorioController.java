package br.com.agenda.contact_manager.controller;

import br.com.agenda.contact_manager.DTO.RelatorioFiltro;
import br.com.agenda.contact_manager.model.Contact;
import br.com.agenda.contact_manager.service.RelatorioService;
import br.com.agenda.contact_manager.specification.RelatorioSpecification;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/relatorios")
public class RelatorioController {

    private final RelatorioService relatorioService;

    public RelatorioController(RelatorioService relatorioService) {
        this.relatorioService = relatorioService;
    }

    @GetMapping("/contatos")
    public ResponseEntity<?> buscarRelatorio(
            @ModelAttribute RelatorioFiltro filtro,
            @RequestParam(defaultValue = "json") String formato) {



        switch (formato.toLowerCase()) {

            case "csv":
                return ResponseEntity.ok()
                        .header(HttpHeaders.CONTENT_DISPOSITION,
                                "attachment; filename=relatorio-contatos.csv")
                        .contentType(MediaType.parseMediaType("text/csv; charset=UTF-8"))
                        .body(relatorioService.gerarRelatorioCsv(filtro));

            case "pdf":
                return ResponseEntity.ok()
                        .header(HttpHeaders.CONTENT_DISPOSITION,
                                "attachment; filename=relatorio-contatos.pdf")
                        .contentType(MediaType.APPLICATION_PDF)
                        .body(relatorioService.gerarRelatorioPDF(filtro));

            default:
                return ResponseEntity.ok(relatorioService.buscarComFiltro(filtro));
        }
    }
}