import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class JuegoDelGato extends JFrame implements ActionListener {

    JButton b1 = new JButton("");
    JButton b2 = new JButton("");
    JButton b3 = new JButton("");
    JButton b4 = new JButton("");
    JButton b5 = new JButton("");
    JButton b6 = new JButton("");
    JButton b7 = new JButton("");
    JButton b8 = new JButton("");
    JButton b9 = new JButton("");

    boolean turnoX = true;

    public JuegoDelGato() {

        setTitle("Juego del Gato");
        setSize(400, 400);
        setLayout(new GridLayout(3, 3));
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        Font fuente = new Font("Arial", Font.BOLD, 40);

        b1.setFont(fuente);
        b2.setFont(fuente);
        b3.setFont(fuente);
        b4.setFont(fuente);
        b5.setFont(fuente);
        b6.setFont(fuente);
        b7.setFont(fuente);
        b8.setFont(fuente);
        b9.setFont(fuente);

        add(b1);
        add(b2);
        add(b3);
        add(b4);
        add(b5);
        add(b6);
        add(b7);
        add(b8);
        add(b9);

        b1.addActionListener(this);
        b2.addActionListener(this);
        b3.addActionListener(this);
        b4.addActionListener(this);
        b5.addActionListener(this);
        b6.addActionListener(this);
        b7.addActionListener(this);
        b8.addActionListener(this);
        b9.addActionListener(this);

        setVisible(true);
    }

    public void actionPerformed(ActionEvent e) {

        JButton boton = (JButton)e.getSource();

        if (boton.getText().equals("")) {

            if (turnoX == true) {
                boton.setText("X");
                turnoX = false;
            } else {
                boton.setText("O");
                turnoX = true;
            }

            revisarGanador();
        }
    }

    public void revisarGanador() {

        // FILA 1
        if (
            b1.getText().equals("X") &&
            b2.getText().equals("X") &&
            b3.getText().equals("X")
        ) {
            JOptionPane.showMessageDialog(this, "Gana X");
            reiniciarJuego();
        }

        if (
            b1.getText().equals("O") &&
            b2.getText().equals("O") &&
            b3.getText().equals("O")
        ) {
            JOptionPane.showMessageDialog(this, "Gana O");
            reiniciarJuego();
        }

        // FILA 2
        if (
            b4.getText().equals("X") &&
            b5.getText().equals("X") &&
            b6.getText().equals("X")
        ) {
            JOptionPane.showMessageDialog(this, "Gana X");
            reiniciarJuego();
        }

        if (
            b4.getText().equals("O") &&
            b5.getText().equals("O") &&
            b6.getText().equals("O")
        ) {
            JOptionPane.showMessageDialog(this, "Gana O");
            reiniciarJuego();
        }

        // FILA 3
        if (
            b7.getText().equals("X") &&
            b8.getText().equals("X") &&
            b9.getText().equals("X")
        ) {
            JOptionPane.showMessageDialog(this, "Gana X");
            reiniciarJuego();
        }

        if (
            b7.getText().equals("O") &&
            b8.getText().equals("O") &&
            b9.getText().equals("O")
        ) {
            JOptionPane.showMessageDialog(this, "Gana O");
            reiniciarJuego();
        }

        // COLUMNA 1
        if (
            b1.getText().equals("X") &&
            b4.getText().equals("X") &&
            b7.getText().equals("X")
        ) {
            JOptionPane.showMessageDialog(this, "Gana X");
            reiniciarJuego();
        }

        if (
            b1.getText().equals("O") &&
            b4.getText().equals("O") &&
            b7.getText().equals("O")
        ) {
            JOptionPane.showMessageDialog(this, "Gana O");
            reiniciarJuego();
        }

        // COLUMNA 2
        if (
            b2.getText().equals("X") &&
            b5.getText().equals("X") &&
            b8.getText().equals("X")
        ) {
            JOptionPane.showMessageDialog(this, "Gana X");
            reiniciarJuego();
        }

        if (
            b2.getText().equals("O") &&
            b5.getText().equals("O") &&
            b8.getText().equals("O")
        ) {
            JOptionPane.showMessageDialog(this, "Gana O");
            reiniciarJuego();
        }

        // COLUMNA 3
        if (
            b3.getText().equals("X") &&
            b6.getText().equals("X") &&
            b9.getText().equals("X")
        ) {
            JOptionPane.showMessageDialog(this, "Gana X");
            reiniciarJuego();
        }

        if (
            b3.getText().equals("O") &&
            b6.getText().equals("O") &&
            b9.getText().equals("O")
        ) {
            JOptionPane.showMessageDialog(this, "Gana O");
            reiniciarJuego();
        }

        // DIAGONAL 1
        if (
            b1.getText().equals("X") &&
            b5.getText().equals("X") &&
            b9.getText().equals("X")
        ) {
            JOptionPane.showMessageDialog(this, "Gana X");
            reiniciarJuego();
        }

        if (
            b1.getText().equals("O") &&
            b5.getText().equals("O") &&
            b9.getText().equals("O")
        ) {
            JOptionPane.showMessageDialog(this, "Gana O");
            reiniciarJuego();
        }

        // DIAGONAL 2
        if (
            b3.getText().equals("X") &&
            b5.getText().equals("X") &&
            b7.getText().equals("X")
        ) {
            JOptionPane.showMessageDialog(this, "Gana X");
            reiniciarJuego();
        }

        if (
            b3.getText().equals("O") &&
            b5.getText().equals("O") &&
            b7.getText().equals("O")
        ) {
            JOptionPane.showMessageDialog(this, "Gana O");
            reiniciarJuego();
        }
    }

    public void reiniciarJuego() {

        b1.setText("");
        b2.setText("");
        b3.setText("");
        b4.setText("");
        b5.setText("");
        b6.setText("");
        b7.setText("");
        b8.setText("");
        b9.setText("");

        turnoX = true;
    }

    public static void main(String[] args) {
        new JuegoDelGato();
    }
}