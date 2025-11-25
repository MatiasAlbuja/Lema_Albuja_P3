import javax.swing.*;
import javax.swing.event.ListSelectionEvent;
import javax.swing.event.ListSelectionListener;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.List;

public class Ventana {
    private JPanel Principal;
    private JTabbedPane tabbedPane1;
    private JSpinner spnID;
    private JLabel spnEditarID;
    private JTextField txtNombre;
    private JComboBox cboCategoria;
    private JButton btnEditar;
    private JList lstListar;
    private JButton btnCambio;
    private JComboBox cboOrdenaerCategoria;
    private JSpinner spnOrdenarID;
    private JButton mostrarCategoriaButton;
    private JButton btnMostrarID;
    private JList lstMostrar;
    private JTextField txtCantidad;
    private InventarioProductos inventario = new InventarioProductos();
    int indice = 0;

    public Ventana() {
        inventario.agregarProductos();


        btnEditar.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                int id = Integer.parseInt(spnID.getValue().toString());
                String nombre = txtNombre.getText();
                String categoria = cboCategoria.getSelectedItem().toString();
                int cantidad = Integer.parseInt(txtCantidad.getText());
                Producto producto = new Producto(id,nombre,categoria,cantidad);
                inventario.editar(producto,id);

            }
        });
        lstListar.addListSelectionListener(new ListSelectionListener() {
            @Override
            public void valueChanged(ListSelectionEvent e) {


            }
        });

        btnCambio.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {

                int id = Integer.parseInt(spnID.getValue().toString());
                int indice = inventario.buscar(id).getId();
                List<Producto> productos = inventario.pr();
                if (id == indice){
                    Producto pro=inventario.pr().get(indice);
                    txtNombre.setText(pro.getNombre());
                    cboCategoria.setSelectedItem(pro.getCategoria());
                    spnID.setValue(pro.getId());
                    JOptionPane.showMessageDialog(null,"Revise la pantalla de ingreso");
                }

                /*DefaultListModel dlm = new DefaultListModel();
                List<Producto> productos = inventario.pr();
                for (Producto p : productos){
                    dlm.addElement(p.toString());
                }
                lstListar.setModel(dlm);*/
            }
        });
        mostrarCategoriaButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                String categoria = cboOrdenaerCategoria.getSelectedItem().toString();


            }
        });

        btnMostrarID.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                inventario.ordenar();
                DefaultListModel dlm = new DefaultListModel();
                List<Producto> productos = inventario.pr();
                for (Producto p : productos){
                    dlm.addElement(p.toString());
                }
                lstMostrar.setModel(dlm);
            }
        });
    }

    public static void main(String[] args) {
        JFrame frame = new JFrame("Ventana");
        frame.setContentPane(new Ventana().Principal);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.pack();
        frame.setVisible(true);
    }
}
