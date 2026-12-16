package br.com.agenda.contact_manager.service;

import br.com.agenda.contact_manager.DTO.RelatorioFiltro;
import br.com.agenda.contact_manager.exception.ContactNotFoundException;
import br.com.agenda.contact_manager.model.Contact;
import br.com.agenda.contact_manager.repository.ContactRepository;
import br.com.agenda.contact_manager.specification.RelatorioSpecification;

import com.lowagie.text.Document;
import com.lowagie.text.Element;
import com.lowagie.text.Font;
import com.lowagie.text.FontFactory;
import com.lowagie.text.PageSize;
import com.lowagie.text.Paragraph;
import com.lowagie.text.pdf.PdfPTable;
import com.lowagie.text.pdf.PdfWriter;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.io.ByteArrayOutputStream;
import java.nio.charset.StandardCharsets;
import java.util.List;

@Service
public class RelatorioService {

    private final ContactRepository repository;

    public RelatorioService(ContactRepository repository) {
        this.repository = repository;
    }

    // Busca única, usada pela tela, pelo CSV e pelo PDF
    @Transactional(readOnly = true)
    public List<Contact> buscarComFiltro(RelatorioFiltro filtro) {
        return repository.findAll(RelatorioSpecification.comFiltro(filtro));
    }

    // Exportação CSV
    @Transactional(readOnly = true)
    public byte[] gerarRelatorioCsv(RelatorioFiltro filtro) {

        List<Contact> contacts = buscarComFiltro(filtro);

        StringBuilder csv = new StringBuilder();

        csv.append("ID;Nome;Email;Telefone Principal;Telefone Secundario;Favorito;Criado Em\r\n");

        for (Contact c : contacts) {
            csv.append(c.getId()).append(";");
            csv.append(escapar(c.getName())).append(";");
            csv.append(escapar(c.getEmail())).append(";");
            csv.append(escapar(c.getPhone1())).append(";");
            csv.append(escapar(c.getPhone2())).append(";");
            csv.append(c.isFavorito() ? "Sim" : "Não").append(";");
            csv.append(c.getCriadoEm() == null ? "" : c.getCriadoEm().toString())
                    .append("\r\n");

        }

        byte[] bom = {(byte) 0xEF, (byte) 0xBB, (byte) 0xBF};
        byte[] conteudo = csv.toString().getBytes(StandardCharsets.UTF_8);

        byte[] resultado = new byte[bom.length + conteudo.length];
        System.arraycopy(bom, 0, resultado, 0, bom.length);
        System.arraycopy(conteudo, 0, resultado, bom.length, conteudo.length);

        return resultado;
    }

    // Exportação PDF
    @Transactional(readOnly = true)
    public byte[] gerarRelatorioPDF(RelatorioFiltro filtro) {

        List<Contact> contacts = buscarComFiltro(filtro);

        try (ByteArrayOutputStream out = new ByteArrayOutputStream()) {

            Document document = new Document(PageSize.A4);
            PdfWriter.getInstance(document, out);
            document.open();

            Font tituloFont = FontFactory.getFont(FontFactory.HELVETICA_BOLD, 16);
            Paragraph titulo = new Paragraph("Relatório de Contatos", tituloFont);
            titulo.setAlignment(Element.ALIGN_CENTER);
            titulo.setSpacingAfter(20);
            document.add(titulo);

            PdfPTable table = new PdfPTable(7);
            table.setWidthPercentage(100);

            table.addCell("ID");
            table.addCell("Nome");
            table.addCell("Email");
            table.addCell("Telefone Principal");
            table.addCell("Telefone Secundario");
            table.addCell("Favorito");
            table.addCell("Criado Em");

            for (Contact c : contacts) {
                table.addCell(String.valueOf(c.getId()));
                table.addCell(valorOuVazio(c.getName()));
                table.addCell(valorOuVazio(c.getEmail()));
                table.addCell(valorOuVazio(c.getPhone1()));
                table.addCell(valorOuVazio(c.getPhone2()));
                table.addCell(c.isFavorito() ? "Sim" : "Não");
                table.addCell(c.getCriadoEm() == null ? "" : c.getCriadoEm().toString());
            }

            document.add(table);
            document.close();

            return out.toByteArray();

        } catch (Exception e) {
            throw new ContactNotFoundException("Erro ao gerar PDF de contatos" + e);
        }
    }

    private String valorOuVazio(String valor) {
        return valor == null ? "" : valor;
    }

    // Evita quebrar o CSV quando o valor tem ; aspas ou quebra de linha
    private String escapar(String valor) {
        if (valor == null) return "";
        String v = valor.replace("\"", "\"\"");
        return (v.contains(";") || v.contains("\n") || v.contains("\""))
                ? "\"" + v + "\""
                : v;
    }
}