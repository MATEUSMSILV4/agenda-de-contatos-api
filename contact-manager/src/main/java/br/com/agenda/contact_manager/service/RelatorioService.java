
package br.com.agenda.contact_manager.service;

import br.com.agenda.contact_manager.model.Contact;
import br.com.agenda.contact_manager.repository.ContactRepository;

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

    // Exportação CSV
    @Transactional(readOnly = true)
    public byte[] gerarRelatorioCsv() {

        List<Contact> contacts = repository.findAll();

        StringBuilder csv = new StringBuilder();

        // Cabeçalho
        csv.append("ID;Nome;Email;Telefone Principal;Telefone Secundario;Criado Em\r\n");

        for (Contact c : contacts) {

            csv.append(c.getId()).append(";");
            csv.append(c.getName()).append(";");
            csv.append(c.getEmail()).append(";");
            csv.append(c.getPhone1()).append(";");
            csv.append(c.getPhone2()).append(";");
            csv.append(c.getCriadoEm()).append("\r\n");
        }

        // BOM para facilitar a leitura de caracteres especiais no Excel
        byte[] bom = {(byte) 0xEF, (byte) 0xBB, (byte) 0xBF};

        byte[] conteudo = csv.toString().getBytes(StandardCharsets.UTF_8);

        byte[] resultado = new byte[bom.length + conteudo.length];

        System.arraycopy(bom, 0, resultado, 0, bom.length);
        System.arraycopy(conteudo, 0, resultado, bom.length, conteudo.length);

        return resultado;
    }

    // Exportação PDF
    @Transactional(readOnly = true)
    public byte[] gerarRelatorioPDF() {

        List<Contact> contacts = repository.findAll();

        try (ByteArrayOutputStream out = new ByteArrayOutputStream()) {

            Document document = new Document(PageSize.A4);

            PdfWriter.getInstance(document, out);

            document.open();

            // Título
            Font tituloFont = FontFactory.getFont(
                    FontFactory.HELVETICA_BOLD, 16
            );

            Paragraph titulo = new Paragraph(
                    "Relatorio de Contatos", tituloFont
            );

            titulo.setAlignment(Element.ALIGN_CENTER);
            titulo.setSpacingAfter(20);

            document.add(titulo);

            // Tabela com 6 colunas
            PdfPTable table = new PdfPTable(6);

            table.setWidthPercentage(100);

            table.addCell("ID");
            table.addCell("Nome");
            table.addCell("Email");
            table.addCell("Telefone Principal");
            table.addCell("Telefone Secundario");
            table.addCell("Criado Em");

            for (Contact c : contacts) {

                table.addCell(String.valueOf(c.getId()));
                table.addCell(valorOuVazio(c.getName()));
                table.addCell(valorOuVazio(c.getEmail()));
                table.addCell(valorOuVazio(c.getPhone1()));
                table.addCell(valorOuVazio(c.getPhone2()));
                table.addCell(
                        c.getCriadoEm() == null
                                ? ""
                                : c.getCriadoEm().toString()
                );
            }

            document.add(table);

            document.close();

            return out.toByteArray();

        } catch (Exception e) {
            throw new RuntimeException(
                    "Erro ao gerar PDF de contatos", e
            );
        }
    }

    private String valorOuVazio(String valor) {
        return valor == null ? "" : valor;
    }
}
