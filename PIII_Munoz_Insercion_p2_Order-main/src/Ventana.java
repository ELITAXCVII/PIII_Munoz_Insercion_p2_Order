import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class Ventana {
    private JTabbedPane tabbedPane1;
    private JPanel Principal;
    private JList lstTaller;
    private JButton btnOrdenarCodigo;
    private JButton btnOrdenarPrecio;
    private JButton btnOrdenarCilindraje;
    private JButton btnEiminar;
    private JButton btnEliminarIndex;

    private Taller miTaller = new Taller();

    public void llenarJList() {
        DefaultListModel dlm= new DefaultListModel<>();
        for (Motocicleta m: miTaller.getTaller()){
            dlm.addElement(m);
        }
        lstTaller.setModel(dlm);
    }

    public Ventana() {
        llenarJList();
        btnOrdenarCodigo.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                miTaller.ordenarId();
                llenarJList();
            }
        });
        btnOrdenarPrecio.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                miTaller.ordenarPrecio();
                llenarJList();
            }
        });
        btnOrdenarCilindraje.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                miTaller.ordenarCilindraje();
                llenarJList();
            }
        });
        btnEiminar.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {

                if(lstTaller.getSelectedIndex() != -1) {
                    Motocicleta aux = (Motocicleta) lstTaller.getSelectedValue();
                    /*for (Motocicleta m : miTaller.getTaller()) {
                        if (m.getCodigo() == aux.getCodigo()) {
                            aux=m; //en el aux ponemos la referncia de la m
                        }
                    }*/
                    miTaller.getTaller().remove(aux);//y como está como referencia ahora eliminamos x medio del aux (el remove toma ya el objeto, está programado ya para buscar)
                    llenarJList();
                }else {
                    JOptionPane.showMessageDialog(null , "Seleccione un elemento en la lista.");
                }
            }
        });
        btnEliminarIndex.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                if(lstTaller.getSelectedIndex() != -1) {
                    int aux = lstTaller.getSelectedIndex();
                    /*for (Motocicleta m : miTaller.getTaller()) {
                        if (m.getCodigo() == aux.getCodigo()) {
                            aux=m; //en el aux ponemos la referncia de la m
                        }
                    }*/
                    miTaller.getTaller().remove(aux);//y como está como referencia ahora eliminamos x medio del aux (el remove toma ya el objeto, está programado ya para buscar)
                    llenarJList();
                }else {
                    JOptionPane.showMessageDialog(null , "Seleccione un elemento en la lista.");
                }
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
