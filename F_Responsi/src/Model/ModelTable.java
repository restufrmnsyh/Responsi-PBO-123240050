
package Model;
import java.util.List;
import javax.swing.table.AbstractTableModel;

public class ModelTable extends AbstractTableModel {

    List<ModelKaryawan> daftarKaryawan;
    String namaKolom[]={
        "ID",
        "Nama",
        "Divisi",
        "Target",
        "Disiplin",
        "Inovasi",
        "Nilai Akhir",
        "Status"
    };
    
    public ModelTable(List<ModelKaryawan>dafKaryawan){
        this.daftarKaryawan = daftarKaryawan;
    }
    
    @Override
    public int getRowCount() {
        return daftarKaryawan.size();
    }

    @Override
    public int getColumnCount() {
        return namaKolom.length;
    }
    
    @Override
    public String getColumnName(int column){
        return namaKolom[column];
    }

    @Override
    public Object getValueAt(int row, int column) {
        ModelKaryawan karyawan = daftarKaryawan.get(row);
        switch (column) {
            case 1:
                return karyawan.getID();
            case 2:
                return karyawan.getNama();
            case 3:
                return karyawan.getDivisi();
            case 4:
                return karyawan.getNilaiTarget();
            case 5:
                return karyawan.getNilaiDisiplin();
            case 6:
                return karyawan.getNilaiInovasi();
            case 7:
                return String.format("%.2f", karyawan.getNilaiAkhir());
            case 8:
                return karyawan.getStatus();    
            default:
                return null;
        }
    }
    
}
