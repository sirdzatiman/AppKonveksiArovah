/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package komponen;
import com.lowagie.text.Document;
import com.lowagie.text.DocumentException;
import com.lowagie.text.Element;
import com.lowagie.text.Font;
import com.lowagie.text.FontFactory;
import com.lowagie.text.PageSize;
import com.lowagie.text.Paragraph;
import com.lowagie.text.Phrase;
import com.lowagie.text.pdf.PdfPCell;
import com.lowagie.text.pdf.PdfPTable;
import com.lowagie.text.pdf.PdfWriter;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.math.BigDecimal;
import java.text.NumberFormat;
import java.text.SimpleDateFormat;
import java.util.List;
import java.util.Locale;


/**
 *
 * @author NADIRA
 */
public class cetakLaporan {
    private static final java.awt.Color PINK = new java.awt.Color(223, 82, 127);
    private static final java.awt.Color ABU = new java.awt.Color(245, 245, 245);

    private static final Font F_JUDUL = FontFactory.getFont(FontFactory.HELVETICA_BOLD, 18);
    private static final Font F_SUB = FontFactory.getFont(FontFactory.HELVETICA, 11, java.awt.Color.DARK_GRAY);
    private static final Font F_BAB = FontFactory.getFont(FontFactory.HELVETICA_BOLD, 13);
    private static final Font F_HEAD = FontFactory.getFont(FontFactory.HELVETICA_BOLD, 9, java.awt.Color.WHITE);
    private static final Font F_ISI = FontFactory.getFont(FontFactory.HELVETICA, 9);
    private static final Font F_ISI_B = FontFactory.getFont(FontFactory.HELVETICA_BOLD, 9);

    private static final String[] HEAD_PEMASUKAN = {
        "No", "No Pesanan", "Pelanggan", "Tgl Pesan", "Deadline", "Status Pesanan", "Status Bayar"};
    private static final String[] HEAD_PENGELUARAN = {
        "No", "Tanggal", "Jenis Kain", "Jumlah", "Satuan", "Kebutuhan Lain", "Total Harga"};

    /**
     * @param dataPemasukan hasil modelLaporan.tabelPemasukan (kolom 0 =
     * id_pesanan, dilewati)
     * @param dataPengeluaran hasil modelLaporan.tabelPengeluaran
     */
    public static void buat(File file, String namaBulan, int tahun,
            long totalPemasukan, long totalPengeluaran, long laba,
            List<Object[]> dataPemasukan, List<Object[]> dataPengeluaran)
            throws DocumentException, IOException {

        Document doc = new Document(PageSize.A4, 36, 36, 40, 40);
        try (FileOutputStream out = new FileOutputStream(file)) {
            PdfWriter.getInstance(doc, out);
            doc.open();

            Paragraph judul = new Paragraph("LAPORAN TRANSAKSI", F_JUDUL);
            judul.setAlignment(Element.ALIGN_CENTER);
            doc.add(judul);

            Paragraph periode = new Paragraph("Periode: " + namaBulan + " " + tahun, F_SUB);
            periode.setAlignment(Element.ALIGN_CENTER);
            doc.add(periode);

            Paragraph dicetak = new Paragraph("Dicetak: "
                    + new SimpleDateFormat("dd/MM/yyyy HH:mm").format(new java.util.Date()), F_SUB);
            dicetak.setAlignment(Element.ALIGN_CENTER);
            dicetak.setSpacingAfter(14);
            doc.add(dicetak);

            doc.add(ringkasan(totalPemasukan, totalPengeluaran, laba));

            doc.add(bab("Rincian Pemasukan"));
            doc.add(tabelPemasukan(dataPemasukan));

            doc.add(bab("Rincian Pengeluaran"));
            doc.add(tabelPengeluaran(dataPengeluaran, totalPengeluaran));

            doc.close();
        }
    }

    private static PdfPTable ringkasan(long masuk, long keluar, long laba) {
        PdfPTable t = new PdfPTable(3);
        t.setWidthPercentage(100);
        t.setSpacingAfter(6);
        t.addCell(kartu("Total Pemasukan", masuk));
        t.addCell(kartu("Total Pengeluaran", keluar));
        t.addCell(kartu("Keuntungan", laba));
        return t;
    }

    private static PdfPCell kartu(String label, long nilai) {
        Phrase p = new Phrase();
        p.add(new com.lowagie.text.Chunk(label + "\n", F_ISI));
        p.add(new com.lowagie.text.Chunk(rupiah(nilai), FontFactory.getFont(FontFactory.HELVETICA_BOLD, 13)));
        PdfPCell c = new PdfPCell(p);
        c.setPadding(10);
        c.setBorderColor(PINK);
        c.setBackgroundColor(ABU);
        return c;
    }

    private static Paragraph bab(String teks) {
        Paragraph p = new Paragraph(teks, F_BAB);
        p.setSpacingBefore(14);
        p.setSpacingAfter(6);
        return p;
    }

    private static PdfPTable tabelPemasukan(List<Object[]> data) {
        PdfPTable t = buatTabel(HEAD_PEMASUKAN, new float[]{6, 14, 20, 13, 13, 17, 17});
        if (data.isEmpty()) {
            kosong(t, HEAD_PEMASUKAN.length);
            return t;
        }
        int no = 1;
        for (Object[] r : data) {
            t.addCell(sel(String.valueOf(no++), Element.ALIGN_CENTER, false));
            for (int i = 1; i < r.length; i++) {
                t.addCell(sel(teks(r[i]), Element.ALIGN_LEFT, false));
            }
        }
        return t;
    }

    private static PdfPTable tabelPengeluaran(List<Object[]> data, long total) {
        PdfPTable t = buatTabel(HEAD_PENGELUARAN, new float[]{6, 13, 19, 10, 10, 20, 18});
        if (data.isEmpty()) {
            kosong(t, HEAD_PENGELUARAN.length);
            return t;
        }
        int no = 1;
        for (Object[] r : data) {
            t.addCell(sel(String.valueOf(no++), Element.ALIGN_CENTER, false));
            for (int i = 0; i < r.length; i++) {
                boolean uang = (i == r.length - 1);
                boolean angka = (i == 2);
                String isi = uang ? rupiah(angkaLong(r[i])) : teks(r[i]);
                t.addCell(sel(isi, (uang || angka) ? Element.ALIGN_RIGHT : Element.ALIGN_LEFT, false));
            }
        }
        PdfPCell lbl = sel("TOTAL", Element.ALIGN_LEFT, true);
        lbl.setColspan(HEAD_PENGELUARAN.length - 1);
        t.addCell(lbl);
        t.addCell(sel(rupiah(total), Element.ALIGN_RIGHT, true));
        return t;
    }

    private static PdfPTable buatTabel(String[] head, float[] lebar) {
        PdfPTable t = new PdfPTable(head.length);
        t.setWidthPercentage(100);
        try {
            t.setWidths(lebar);
        } catch (DocumentException ignored) {
        }
        t.setHeaderRows(1); // header diulang tiap halaman
        for (String h : head) {
            PdfPCell c = new PdfPCell(new Phrase(h, F_HEAD));
            c.setBackgroundColor(PINK);
            c.setHorizontalAlignment(Element.ALIGN_CENTER);
            c.setPadding(5);
            t.addCell(c);
        }
        return t;
    }

    private static PdfPCell sel(String isi, int rata, boolean tebal) {
        PdfPCell c = new PdfPCell(new Phrase(isi, tebal ? F_ISI_B : F_ISI));
        c.setHorizontalAlignment(rata);
        c.setPadding(4);
        return c;
    }

    private static void kosong(PdfPTable t, int kolom) {
        PdfPCell c = sel("Tidak ada data pada periode ini", Element.ALIGN_CENTER, false);
        c.setColspan(kolom);
        c.setPadding(8);
        t.addCell(c);
    }

    private static String teks(Object o) {
        if (o == null) {
            return "-";
        }
        if (o instanceof java.util.Date) { 
            return new SimpleDateFormat("dd/MM/yyyy").format((java.util.Date) o);
        }
        if (o instanceof java.time.LocalDate) {
            return ((java.time.LocalDate) o).format(java.time.format.DateTimeFormatter.ofPattern("dd/MM/yyyy"));
        }
        if (o instanceof BigDecimal) {
            return ((BigDecimal) o).stripTrailingZeros().toPlainString();
        }
        String s = o.toString().trim();
        return s.isEmpty() ? "-" : s;
    }

    private static long angkaLong(Object o) {
        if (o instanceof Number) {
            return ((Number) o).longValue();
        }
        return 0;
    }

    private static String rupiah(long nominal) {
        NumberFormat nf = NumberFormat.getInstance(Locale.forLanguageTag("id-ID"));
        return "Rp " + nf.format(nominal);
    }
}
