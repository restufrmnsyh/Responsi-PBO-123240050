
package Model;


public class ModelKaryawan {
    private  int id;
    private String nama;
    private String divisi;
    private double nilai_target;
    private double nilai_disiplin;
    private double nilai_inovasi;
    private double nilai_akhir;
    private String status;
    
    public ModelKaryawan(){
    }
    
    public ModelKaryawan(int id, String nama, String divisi, double nilai_target, double nilai_disiplin, double nilai_inovasi, double nilai_akhir, String status){
        this.id = id;
        this.nama = nama;
        this.divisi = divisi;
        this.nilai_target = nilai_target;
        this.nilai_disiplin = nilai_disiplin;
        this.nilai_inovasi = nilai_inovasi;
        this.nilai_akhir = nilai_akhir;
        this.status = status;
    }
    
    
    //Getter Setter
    public int getID(){
        return id;
    }
    public void setID(int id){
        this.id = id;
    }
    public String getNama(){
        return nama;
    }
    public void setNama(String nama){
        this.nama = nama;
    }
    public String getDivisi(){
        return divisi;
    }
    public void setDivisi(String divisi){
        this.divisi = divisi;
    }
    public double  getNilaiTarget(){
        return nilai_target;
    }
    public void setNilaiTarget(double nilai_target){
        this.nilai_target = nilai_target;
    }
    public double getNilaiDisiplin(){
        return nilai_disiplin;
    }
    public void setNilaiDisiplin(double nilai_disiplin){
        this.nilai_disiplin = nilai_disiplin;
    }
    public double getNilaiInovasi(){
        return nilai_inovasi;
    }
    public void setNilaiInovasi(double nilai_inovasi){
        this.nilai_inovasi = nilai_inovasi;
    }
    public double getNilaiAkhir(){
        return nilai_akhir;
    }
    public void setNilaiAkhir(double nilai_akhir){
        this.nilai_akhir = nilai_akhir;
    }
    public String getStatus(){
        return status;
    }
    public void setStatus(String status){
        this.status = status;
    }
}
