package rs.ac.bg.fon.polj_gazdinstvo_spring.service;

import com.lowagie.text.Document;
import com.lowagie.text.FontFactory;
import com.lowagie.text.PageSize;
import com.lowagie.text.Paragraph;
import com.lowagie.text.Phrase;
import com.lowagie.text.pdf.PdfPCell;
import com.lowagie.text.pdf.PdfPTable;
import com.lowagie.text.pdf.PdfWriter;

import java.io.ByteArrayOutputStream;
import java.util.List;

import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

import org.springframework.stereotype.Service;

import rs.ac.bg.fon.polj_gazdinstvo_spring.entity.impl.Setva;
import rs.ac.bg.fon.polj_gazdinstvo_spring.entity.impl.StavkaSetve;
import rs.ac.bg.fon.polj_gazdinstvo_spring.repository.impl.SetvaRepository;

@Service
public class SetvaExportService {

    private final SetvaRepository setvaRepository;

    public SetvaExportService(SetvaRepository setvaRepository) {
        this.setvaRepository = setvaRepository;
    }

    private List<Setva> loadAllSetveWithStavke() {
        return setvaRepository.findAllWithStavke();
    }

   
    // Excel
   
    public byte[] exportXlsx() throws Exception {
        List<Setva> setve = loadAllSetveWithStavke();

        try (Workbook wb = new XSSFWorkbook(); ByteArrayOutputStream out = new ByteArrayOutputStream()) {
            Sheet sheet = wb.createSheet("Setve");

            int r = 0;

            // ✅ BITNO: full-qualify Row da ne bude ambiguous
            org.apache.poi.ss.usermodel.Row header = sheet.createRow(r++);
            String[] cols = {
                "SetvaID",
                "Parcela (naziv)",
                "Lokacija",
                "Povrsina(ha)",
                "Kultura (naziv)",
                "Sorta",
                "DatumPocetka",
                "DatumZavrsetka",
                "Status",
                "StavkaRb",
                "Naziv stavke",
                "Tip aktivnosti",
                "Datum aktivnosti",
                "Cena"
            };
            for (int i = 0; i < cols.length; i++) header.createCell(i).setCellValue(cols[i]);

            for (Setva s : setve) {
                if (s.getStavke() == null || s.getStavke().isEmpty()) {
                    org.apache.poi.ss.usermodel.Row row = sheet.createRow(r++);
                    fillSetvaColsNazivi(row, s);
                } else {
                    for (StavkaSetve st : s.getStavke()) {
                        org.apache.poi.ss.usermodel.Row row = sheet.createRow(r++);
                        fillSetvaColsNazivi(row, s);

                        row.createCell(9).setCellValue(st.getRb() != null ? st.getRb() : 0);
                        row.createCell(10).setCellValue(st.getNaziv() != null ? st.getNaziv() : "");
                        row.createCell(11).setCellValue(
                            st.getAktivnost() != null && st.getAktivnost().getTipAktivnosti() != null
                                ? st.getAktivnost().getTipAktivnosti().name()
                                : ""
                        );
                        row.createCell(12).setCellValue(st.getDatum() != null ? st.getDatum().toString() : "");
                        row.createCell(13).setCellValue(st.getCena() != null ? st.getCena() : 0);
                    }
                }
            }

            for (int i = 0; i < cols.length; i++) sheet.autoSizeColumn(i);

            wb.write(out);
            return out.toByteArray();
        }
    }

    private void fillSetvaColsNazivi(org.apache.poi.ss.usermodel.Row row, Setva s) {
        row.createCell(0).setCellValue(s.getSetvaID() != null ? s.getSetvaID() : 0);

        row.createCell(1).setCellValue(s.getParcela() != null ? safe(s.getParcela().getNaziv()) : "");
        row.createCell(2).setCellValue(s.getParcela() != null ? safe(s.getParcela().getLokacija()) : "");
        row.createCell(3).setCellValue(
            s.getParcela() != null && s.getParcela().getPovrsina() != null
                ? s.getParcela().getPovrsina()
                : 0
        );

        row.createCell(4).setCellValue(s.getKultura() != null ? safe(s.getKultura().getNaziv()) : "");
        row.createCell(5).setCellValue(s.getKultura() != null ? safe(s.getKultura().getSorta()) : "");

        row.createCell(6).setCellValue(s.getDatumPocetka() != null ? s.getDatumPocetka().toString() : "");
        row.createCell(7).setCellValue(s.getDatumZavrsetka() != null ? s.getDatumZavrsetka().toString() : "");
        row.createCell(8).setCellValue(s.getStatus() != null ? s.getStatus().name() : "");
    }

    
    // PDF 
    
    public byte[] exportPdf() throws Exception {
        List<Setva> setve = loadAllSetveWithStavke();

        ByteArrayOutputStream out = new ByteArrayOutputStream();
        Document doc = new Document(PageSize.A4.rotate(), 20, 20, 20, 20);
        PdfWriter.getInstance(doc, out);

        doc.open();
        doc.add(new Paragraph("Izvestaj - Setve", FontFactory.getFont(FontFactory.HELVETICA_BOLD, 16)));
        doc.add(new Paragraph(" "));

        PdfPTable table = new PdfPTable(14);
        table.setWidthPercentage(100);

        String[] headers = {
            "SetvaID","Parcela","Lokacija","Povrsina","Kultura","Sorta",
            "DatumPocetka","DatumZavrsetka","Status",
            "Rb","Naziv stavke","Tip aktivnosti","Datum","Cena"
        };

        for (String h : headers) {
            PdfPCell cell = new PdfPCell(new Phrase(h));
            cell.setBackgroundColor(new java.awt.Color(220, 240, 220));
            table.addCell(cell);
        }

        for (Setva s : setve) {
            if (s.getStavke() == null || s.getStavke().isEmpty()) {
                addPdfRowNazivi(table, s, null);
            } else {
                for (StavkaSetve st : s.getStavke()) {
                    addPdfRowNazivi(table, s, st);
                }
            }
        }

        doc.add(table);
        doc.close();
        return out.toByteArray();
    }

    private void addPdfRowNazivi(PdfPTable table, Setva s, StavkaSetve st) {
        table.addCell(val(s.getSetvaID()));

        table.addCell(s.getParcela() != null ? safe(s.getParcela().getNaziv()) : "");
        table.addCell(s.getParcela() != null ? safe(s.getParcela().getLokacija()) : "");
        table.addCell(s.getParcela() != null && s.getParcela().getPovrsina() != null ? String.valueOf(s.getParcela().getPovrsina()) : "");

        table.addCell(s.getKultura() != null ? safe(s.getKultura().getNaziv()) : "");
        table.addCell(s.getKultura() != null ? safe(s.getKultura().getSorta()) : "");

        table.addCell(s.getDatumPocetka() != null ? s.getDatumPocetka().toString() : "");
        table.addCell(s.getDatumZavrsetka() != null ? s.getDatumZavrsetka().toString() : "");
        table.addCell(s.getStatus() != null ? s.getStatus().name() : "");

        if (st == null) {
            table.addCell(""); table.addCell(""); table.addCell(""); table.addCell(""); table.addCell("");
        } else {
            table.addCell(st.getRb() != null ? String.valueOf(st.getRb()) : "");
            table.addCell(st.getNaziv() != null ? st.getNaziv() : "");
            table.addCell(
                st.getAktivnost() != null && st.getAktivnost().getTipAktivnosti() != null
                    ? st.getAktivnost().getTipAktivnosti().name()
                    : ""
            );
            table.addCell(st.getDatum() != null ? st.getDatum().toString() : "");
            table.addCell(st.getCena() != null ? String.valueOf(st.getCena()) : "0");
        }
    }

    private String safe(String s) { return s == null ? "" : s; }
    private String val(Long i) { return i == null ? "" : String.valueOf(i); }
}
