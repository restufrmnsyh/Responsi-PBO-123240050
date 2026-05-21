
package Model;

import Connection.Connector;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;


public class DAOKaryawan implements InterfaceDAOKaryawan {
    
    Connection conn;
    public DAOKaryawan(){
        conn = Connector.connect();
        if(conn == null){
            System.out.println("gagal Koneksi Database");
        }
    }

    @Override
    public void insert(ModelKaryawan karyawan) {
        String query = "INSERT INTO evaluasi(nama, divisi, nilai_target, nilai_disiplin, nilai_inovasi, nilai_akhir, status) VALUES (?, ?, ?, ?, ?, ?)";
        try {
            PreparedStatement statement;
            statement = conn.prepareStatement(query);
            statement.setString(1, karyawan.getNama());
            statement.setString(2, karyawan.getDivisi());
            statement.setDouble(3, karyawan.getNilaiTarget());
            statement.setDouble(4, karyawan.getNilaiDisiplin());
            statement.setDouble(5, karyawan.getNilaiInovasi());
            statement.setDouble(6, karyawan.getNilaiAkhir());
            statement.setString(7, karyawan.getStatus());
            
            statement.executeUpdate();
            System.out.println("Data berhasil Ditambahkan!");
        } catch (SQLException e) {
            System.out.println("Insert Failed: " + e.getMessage());
        }
    }

    @Override
    public void update(ModelKaryawan karyawan) {
        String query = "UPDATE evaluasi SET nama=?, divisi=?, nilai_target=?, nilai_disiplin=?, nilai_inovasi=?, nilai_akhir=?, status=? WHERE id = ?";
        try {
            PreparedStatement statement;
            statement = conn.prepareStatement(query);
            statement.setString(1, karyawan.getNama());
            statement.setString(2, karyawan.getDivisi());
            statement.setDouble(3, karyawan.getNilaiTarget());
            statement.setDouble(4, karyawan.getNilaiDisiplin());
            statement.setDouble(5, karyawan.getNilaiInovasi());
            statement.setDouble(6, karyawan.getNilaiAkhir());
            statement.setString(7, karyawan.getStatus());
            statement.setInt(8, karyawan.getID());
            
            statement.executeUpdate();
            System.out.println("Data Berhasil Diupdate!");
        } catch (SQLException e) {
            System.out.println("Update Failed: " + e.getMessage());
        }
    }

    @Override
    public void delete(int id) {
        String query = "DELETE FROM evaluasi WHERE id=?";
        try {
            PreparedStatement statement = conn.prepareStatement(query);
            statement.setInt(1, id);
            int hasil = statement.executeUpdate();
            if(hasil > 0){
                System.out.println("Data Berhasil Dihapus");
            }
        } catch(SQLException e){
            System.out.println("Delete Failed " + e.getMessage());
        }
    }

    @Override
    public List<ModelKaryawan> getAll() {
        List<ModelKaryawan> listKaryawan = new ArrayList<>();
        try {
            String query = "SELECT * FROM evaluasi";
            try(Statement statement = conn.createStatement(); ResultSet resultSet = statement.executeQuery(query)){
                while(resultSet.next()){
                    ModelKaryawan karyawan = new ModelKaryawan();
                    
                    karyawan.setID(resultSet.getInt("id"));
                    karyawan.setNama(resultSet.getString("nama"));
                    karyawan.setDivisi(resultSet.getString("id"));
                    karyawan.setNilaiTarget(resultSet.getDouble("nilai_target"));
                    karyawan.setNilaiDisiplin(resultSet.getDouble("nilai_disiplin"));
                    karyawan.setNilaiInovasi(resultSet.getDouble("nilai_inovasi"));
                    karyawan.setNilaiAkhir(resultSet.getDouble("nilai_akhir"));
                    karyawan.setStatus(resultSet.getString("status"));
                    listKaryawan.add(karyawan);
                }   
            }
        } catch (SQLException e) {
            System.out.println("ERROR" + e.getMessage());
        }
        return listKaryawan;
    }
    
}
