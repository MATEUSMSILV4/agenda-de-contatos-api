package br.com.agenda.contact_manager.controller;

import br.com.agenda.contact_manager.service.RelatorioService;

import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/relatorios")

public class RelatorioController {

    private final RelatorioService relatorioService;

    public RelatorioController(RelatorioService relatorioService){
        this.relatorioService = relatorioService;
    }
    // Download csv
    @GetMapping("contatos/csv")
    public ResponseEntity<byte[]> gerarCsv(){
        byte[] arquivo = relatorioService.gerarRelatorioCsv();

        return ResponseEntity.ok()
                .header(HttpHeaders.CONTENT_DISPOSITION,
                        "attachment; filename=relatorio-contatos.csv")
                .contentType(MediaType.parseMediaType("text/csv"))
                .body(arquivo);
    }

    // Download PDF
    @GetMapping("/contatos/pdf")
    public ResponseEntity<byte[]> gerarPdf() {

        byte[] arquivo = relatorioService.gerarRelatorioPDF();

        return ResponseEntity.ok()
                .header(HttpHeaders.CONTENT_DISPOSITION,
                        "attachment; filename=relatorio-contatos.pdf")
                .contentType(MediaType.APPLICATION_PDF)
                .body(arquivo);
    }

}



