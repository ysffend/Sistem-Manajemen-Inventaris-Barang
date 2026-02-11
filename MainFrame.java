package view;

import dao.BarangDAO;
import model.Barang;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.List;

public class MainFrame extends JFrame {

    private JTextField txtNama, txtKategori, txtHarga, txtStok;
    private JTable table;
    private DefaultTableModel model;
    private BarangDAO dao = new BarangDAO();
    private int selectedId = -1;

    public MainFrame() {
        setTitle("Sistem Inventaris Barang");
        setSize(700, 500);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        initUI();
        loadData();
    }

    private void initUI() {
        JPanel panel = new JPanel(new BorderLayout());

        JPanel form = new JPanel(new GridLayout(5,2,10,10));
        form.setBorder(BorderFactory.createEmptyBorder(10,10,10,10));

        txtNama = new JTextField();
        txtKategori = new JTextField();
        txtHarga = new JTextField();
        txtStok = new JTextField();

        form.add(new JLabel("Nama Barang"));
        form.add(txtNama);
        form.add(new JLabel("Kategori"));
        form.add(txtKategori);
        form.add(new JLabel("Harga"));
        form.add(txtHarga);
        form.add(new JLabel("Stok"));
        form.add(txtStok);

        JButton btnTambah = new JButton("Tambah");
        JButton btnUpdate = new JButton("Update");
        JButton btnHapus = new JButton("Hapus");
        JButton btnReset = new JButton("Reset");

        form.add(btnTambah);
        form.add(btnUpdate);

        panel.add(form, BorderLayout.NORTH);

        model = new DefaultTableModel(new String[]{"ID","Nama","Kategori","Harga","Stok"},0);
        table = new JTable(model);
        panel.add(new JScrollPane(table), BorderLayout.CENTER);

        JPanel bottom = new JPanel();
        bottom.add(btnHapus);
        bottom.add(btnReset);
        panel.add(bottom, BorderLayout.SOUTH);

        add(panel);

        // Action
        btnTambah.addActionListener(e -> tambahData());
        btnUpdate.addActionListener(e -> updateData());
        btnHapus.addActionListener(e -> hapusData());
        btnReset.addActionListener(e -> resetForm());

        table.getSelectionModel().addListSelectionListener(e -> {
            int row = table.getSelectedRow();
            if(row >= 0){
                selectedId = Integer.parseInt(model.getValueAt(row,0).toString());
                txtNama.setText(model.getValueAt(row,1).toString());
                txtKategori.setText(model.getValueAt(row,2).toString());
                txtHarga.setText(model.getValueAt(row,3).toString());
                txtStok.setText(model.getValueAt(row,4).toString());
            }
        });
    }

    private void loadData(){
        model.setRowCount(0);
        List<Barang> list = dao.getAll();
        for(Barang b : list){
            model.addRow(new Object[]{
                    b.getId(), b.getNama(), b.getKategori(),
                    b.getHarga(), b.getStok()
            });
        }
    }

    private boolean validasi(){
        if(txtNama.getText().isEmpty() || txtKategori.getText().isEmpty()){
            JOptionPane.showMessageDialog(this,"Nama dan kategori tidak boleh kosong!");
            return false;
        }
        try{
            double harga = Double.parseDouble(txtHarga.getText());
            int stok = Integer.parseInt(txtStok.getText());
            if(harga < 0 || stok < 0){
                JOptionPane.showMessageDialog(this,"Harga dan stok tidak boleh minus!");
                return false;
            }
        }catch(Exception e){
            JOptionPane.showMessageDialog(this,"Harga dan stok harus angka!");
            return false;
        }
        return true;
    }

    private void tambahData(){
        if(!validasi()) return;

        Barang b = new Barang(0,
                txtNama.getText(),
                txtKategori.getText(),
                Double.parseDouble(txtHarga.getText()),
                Integer.parseInt(txtStok.getText()));

        dao.insert(b);
        loadData();
        resetForm();
    }

    private void updateData(){
        if(selectedId == -1) return;
        if(!validasi()) return;

        Barang b = new Barang(selectedId,
                txtNama.getText(),
                txtKategori.getText(),
                Double.parseDouble(txtHarga.getText()),
                Integer.parseInt(txtStok.getText()));

        dao.update(b);
        loadData();
        resetForm();
    }

    private void hapusData(){
        if(selectedId == -1) return;
        dao.delete(selectedId);
        loadData();
        resetForm();
    }

    private void resetForm(){
        txtNama.setText("");
        txtKategori.setText("");
        txtHarga.setText("");
        txtStok.setText("");
        selectedId = -1;
    }
}
