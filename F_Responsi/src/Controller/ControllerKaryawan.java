
package Controller;

import Model.DAOKaryawan;
import Model.InterfaceDAOKaryawan;
import Model.ModelKaryawan;
import Model.ModelTable;

import View.Karyawan.ViewData;
import java.util.List;
import javax.swing.JOptionPane;

public class ControllerKaryawan {
    ViewData halaman;
    InterfaceDAOKaryawan daoKaryawan;
    List<ModelKaryawan> daftarKaryawan;
    
    public ControllerKaryawan(ViewData halaman){
        this.halaman  = halaman;
        daoKaryawan = new DAOKaryawan();
    }
    
    public Integer getIdByBaris(Integer baris){
        return daftarKaryawan.get(baris).getID();
    }
    
    public void showAllKaryawan(){
        daftarKaryawan = daoKaryawan.getAll();
        ModelTable model = new ModelTable(daftarKaryawan);
        model.fireTableDataChanged();
    }
    
    public void InsertKaryawan(){
        try {
            ModelKaryawan karyawan = new ModelKaryawan();
            String nama = halaman.getInputNama();
            String divisi = halaman.getInputDivisi();
            double nilai_target = Double.parseDouble(halaman.getInputNilaiTarget);
            double nilai_disiplin = Double.parseDouble(halaman.getInputNilaiDisiplin);
            double nilai_Inovasi = Double.parseDouble(halaman.getInputNilaiInovasi);
        } catch (Exception e) {
        }
    }
}
