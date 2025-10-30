package visao;

import javax.swing.*;
import java.awt.*;

public class Botao extends JButton {

    public Botao (String texto, Color cor) {
        setText(texto);
        setOpaque(true); // para pintar
        setBackground(cor);
        setFont(new Font("courier", Font.PLAIN, 25));
        setForeground(Color.WHITE);
        setBorder(BorderFactory.createLineBorder(Color.black));
    }
}
