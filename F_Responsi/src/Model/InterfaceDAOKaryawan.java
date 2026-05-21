
package Model;

import java.util.List;

public interface InterfaceDAOKaryawan {
    public void insert(ModelKaryawan karyawan);
    public void update(ModelKaryawan karyawan);
    public void delete(int id);
    public List<ModelKaryawan>getAll();
}
