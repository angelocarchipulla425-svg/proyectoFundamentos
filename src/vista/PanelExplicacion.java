package vista;

import javax.swing.*;
import java.awt.*;

public class PanelExplicacion extends JPanel {
    private final JTextArea txtExplicacionDetallada = new JTextArea(10, 30);

    public PanelExplicacion() {
        super(new BorderLayout());
        setBorder(BorderFactory.createTitledBorder("Explicación"));
        txtExplicacionDetallada.setEditable(false);
        txtExplicacionDetallada.setLineWrap(true);
        txtExplicacionDetallada.setWrapStyleWord(true);
        add(new JScrollPane(txtExplicacionDetallada), BorderLayout.CENTER);
    }

    public void mostrar(String texto) {
        txtExplicacionDetallada.setText(texto);
        txtExplicacionDetallada.setCaretPosition(0);
    }
}
