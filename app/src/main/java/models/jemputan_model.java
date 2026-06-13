package models;

public class jemputan_model {
    private String uid_pengguna;
    private String email_pengguna;
    private String alamat_penjemputan;
    private String jenis_sampah;
    private String status_jemput;
    private long waktu_order;
    private double latitude;
    private double longitude;

    // Konstruktor kosong (Wajib untuk Firebase)
    public jemputan_model() {
    }

    // Konstruktor utama
    public jemputan_model(String uid_pengguna, String email_pengguna, String alamat_penjemputan,
                          String jenis_sampah, String status_jemput, long waktu_order,
                          double latitude, double longitude) {
        this.uid_pengguna = uid_pengguna;
        this.email_pengguna = email_pengguna;
        this.alamat_penjemputan = alamat_penjemputan;
        this.jenis_sampah = jenis_sampah;
        this.status_jemput = status_jemput;
        this.waktu_order = waktu_order;
        this.latitude = latitude;
        this.longitude = longitude;
    }

    // Getter dan Setter
    public String getUid_pengguna() { return uid_pengguna; }
    public void setUid_pengguna(String uid_pengguna) { this.uid_pengguna = uid_pengguna; }

    public String getEmail_pengguna() { return email_pengguna; }
    public void setEmail_pengguna(String email_pengguna) { this.email_pengguna = email_pengguna; }

    public String getAlamat_penjemputan() { return alamat_penjemputan; }
    public void setAlamat_penjemputan(String alamat_penjemputan) { this.alamat_penjemputan = alamat_penjemputan; }

    public String getJenis_sampah() { return jenis_sampah; }
    public void setJenis_sampah(String jenis_sampah) { this.jenis_sampah = jenis_sampah; }

    public String getStatus_jemput() { return status_jemput; }
    public void setStatus_jemput(String status_jemput) { this.status_jemput = status_jemput; }

    public long getWaktu_order() { return waktu_order; }
    public void setWaktu_order(long waktu_order) { this.waktu_order = waktu_order; }

    public double getLatitude() { return latitude; }
    public void setLatitude(double latitude) { this.latitude = latitude; }

    public double getLongitude() { return longitude; }
    public void setLongitude(double longitude) { this.longitude = longitude; }
}