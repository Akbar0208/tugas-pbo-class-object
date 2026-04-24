public class HandPhone {

    String jenis_hp;
    int tahun_pembuatan;

    // Method untuk set data
    void setDataHP(String jenis_hp, int tahun_pembuatan) {
        this.jenis_hp = jenis_hp;
        this.tahun_pembuatan = tahun_pembuatan;
    }

    // Method untuk ambil jenis HP
    String getJenisHP() {
        return jenis_hp;
    }

    // Method untuk ambil tahun pembuatan
    int getTahunPembuatan() {
        return tahun_pembuatan;
    }

    public static void main(String[] args) {

        HandPhone hp = new HandPhone();

        hp.setDataHP("Android", 2022);

        System.out.println("Jenis HP: " + hp.getJenisHP());
        System.out.println("Tahun Pembuatan: " + hp.getTahunPembuatan());
    }
}