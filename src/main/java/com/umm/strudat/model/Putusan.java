package com.umm.strudat.model;

import java.util.Objects;

/**
 * Model domain untuk satu record putusan pengadilan perkara narkotika.
 * Mempertahankan skema UTS: caseId unik, kode anonim terdakwa, serta catatan nilai kosong.
 */
public class Putusan {
    private final String caseId;
    private String nomorPerkara;
    private String pengadilan;
    private String kodeTerdakwa;
    private String jenisNarkotika;
    private Double beratGram;       // nullable jika tidak tercantum di amar putusan
    private String pasalTerbukti;
    private int vonisBulan;
    private Double dendaJuta;       // nullable jika tidak ada denda / kosong
    private int tahunPutusan;
    private String catatanKosong;

    public Putusan(
            String caseId,
            String nomorPerkara,
            String pengadilan,
            String kodeTerdakwa,
            String jenisNarkotika,
            Double beratGram,
            String pasalTerbukti,
            int vonisBulan,
            Double dendaJuta,
            int tahunPutusan,
            String catatanKosong) {
        if (caseId == null || caseId.trim().isEmpty()) {
            throw new IllegalArgumentException("caseId tidak boleh kosong.");
        }
        if (vonisBulan < 0) {
            throw new IllegalArgumentException("vonisBulan tidak boleh negatif.");
        }
        this.caseId = caseId.trim();
        this.nomorPerkara = nomorPerkara == null ? "" : nomorPerkara.trim();
        this.pengadilan = pengadilan == null ? "" : pengadilan.trim();
        this.kodeTerdakwa = kodeTerdakwa == null ? "" : kodeTerdakwa.trim();
        this.jenisNarkotika = jenisNarkotika == null ? "" : jenisNarkotika.trim();
        this.beratGram = beratGram;
        this.pasalTerbukti = pasalTerbukti == null ? "" : pasalTerbukti.trim();
        this.vonisBulan = vonisBulan;
        this.dendaJuta = dendaJuta;
        this.tahunPutusan = tahunPutusan;
        this.catatanKosong = catatanKosong == null ? "" : catatanKosong.trim();
    }

    public Putusan copy() {
        return new Putusan(
                caseId, nomorPerkara, pengadilan, kodeTerdakwa, jenisNarkotika,
                beratGram, pasalTerbukti, vonisBulan, dendaJuta, tahunPutusan, catatanKosong
        );
    }

    public String getCaseId() { return caseId; }
    public String getNomorPerkara() { return nomorPerkara; }
    public String getPengadilan() { return pengadilan; }
    public String getKodeTerdakwa() { return kodeTerdakwa; }
    public String getJenisNarkotika() { return jenisNarkotika; }
    public Double getBeratGram() { return beratGram; }
    public String getPasalTerbukti() { return pasalTerbukti; }
    public int getVonisBulan() { return vonisBulan; }
    public Double getDendaJuta() { return dendaJuta; }
    public int getTahunPutusan() { return tahunPutusan; }
    public String getCatatanKosong() { return catatanKosong; }

    public void setJenisNarkotika(String jenisNarkotika) {
        this.jenisNarkotika = jenisNarkotika == null ? "" : jenisNarkotika.trim();
    }

    public void setBeratGram(Double beratGram) {
        this.beratGram = beratGram;
    }

    public void setPasalTerbukti(String pasalTerbukti) {
        this.pasalTerbukti = pasalTerbukti == null ? "" : pasalTerbukti.trim();
    }

    public void setVonisBulan(int vonisBulan) {
        if (vonisBulan < 0) {
            throw new IllegalArgumentException("vonisBulan tidak boleh negatif.");
        }
        this.vonisBulan = vonisBulan;
    }

    public boolean isJenisKosong() { return jenisNarkotika == null || jenisNarkotika.isEmpty(); }
    public boolean isBeratKosong() { return beratGram == null; }
    public boolean isPasalKosong() { return pasalTerbukti == null || pasalTerbukti.isEmpty(); }

    public String toShortString() {
        String jenis = isJenisKosong() ? "N/A" : jenisNarkotika;
        String berat = isBeratKosong() ? "N/A" : String.format("%.2fg", beratGram);
        return String.format("%s[vonis=%dbln, %s, %s]", caseId, vonisBulan, jenis, berat);
    }

    @Override
    public String toString() {
        return String.format(
                "%s | %s | %s | Jenis=%s | Berat=%s | Pasal=%s | Vonis=%d bln | Tahun=%d",
                caseId, nomorPerkara, pengadilan,
                isJenisKosong() ? "(kosong)" : jenisNarkotika,
                isBeratKosong() ? "(kosong)" : String.format("%.2f g", beratGram),
                isPasalKosong() ? "(kosong)" : pasalTerbukti,
                vonisBulan, tahunPutusan
        );
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Putusan)) return false;
        Putusan putusan = (Putusan) o;
        return Objects.equals(caseId, putusan.caseId);
    }

    @Override
    public int hashCode() { return Objects.hash(caseId); }
}
