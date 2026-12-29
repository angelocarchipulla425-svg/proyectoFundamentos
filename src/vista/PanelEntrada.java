package vista;

import javax.swing.*;
import java.awt.*;

public class PanelEntrada extends JPanel {
    private final JTextField txtSecuencia = new JTextField("1,2,3,4,1,2,5,1,2,3,4,5", 30);
    private final JSpinner spinMarcos = new JSpinner(new SpinnerNumberModel(3, 1, 10, 1));
    private final JComboBox<String> cbAlgoritmo = new JComboBox<>(new String[]{"FIFO", "LRU", "Óptimo"});
    private final JButton btnSimular = new JButton("Simular");
    private final JButton btnComparar = new JButton("Comparar");
    private final JButton btnBelady = new JButton("Belady");

    public PanelEntrada() {
        super(new FlowLayout(FlowLayout.LEFT));
        setBorder(BorderFactory.createTitledBorder("Datos de entrada"));
        add(new JLabel("Secuencia:"));
        add(txtSecuencia);
        add(new JLabel("Marcos:"));
        add(spinMarcos);
        add(cbAlgoritmo);
        add(btnSimular);
        add(btnComparar);
        add(btnBelady);
    }

    public String getSecuencia() { return txtSecuencia.getText(); }
    public int getNumMarcos() { return (Integer) spinMarcos.getValue(); }
    public String getAlgoritmo() { return (String) cbAlgoritmo.getSelectedItem(); }
    public JButton getBtnSimular() { return btnSimular; }
    public JButton getBtnComparar() { return btnComparar; }
    public JButton getBtnBelady() { return btnBelady; }
}
