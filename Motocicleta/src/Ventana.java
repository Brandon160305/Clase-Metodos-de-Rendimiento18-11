import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.Optional;

public class Ventana {
    private JTabbedPane tabbedPane1;
    private JPanel panel;
    private JList lstTaller;
    private JButton btnOrdenarId;
    private JButton btnOrdenarPrecio;
    private Taller miTaller =new Taller();

    public void llenarJList(){
        DefaultListModel dlm=new DefaultListModel<>();
        for(Motocicleta m:miTaller.getTaller()){
            dlm.addElement(m);
        }
        lstTaller.setModel(dlm);
    }


    public Ventana() {
        btnOrdenarId.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                miTaller.ordenarID();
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
    }

    public static void main(String[] args) {
        JFrame frame = new JFrame("Ventana");
        frame.setContentPane(new Ventana().panel);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.pack();
        frame.setVisible(true);
    }



}
