public class Inventaris {
    private String namaBarang;

    public Inventaris(String namaBarang) {
        this.namaBarang = namaBarang;
    }

    public String getNamaBarang() {
        return namaBarang.toUpperCase();
    }
}
