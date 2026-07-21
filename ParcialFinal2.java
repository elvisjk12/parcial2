package parcial2;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

// Hereda explícitamente de JFrame
public class ParcialFinal2 extends JFrame implements ActionListener {

    private final ParcialFinal servicio;

    // Componentes de Swing
    private JTextField txtNum1, txtNum2, txtResultado;
    private JButton btnSuma, btnResta, btnMulti, btnDiv;
    private JButton btnFtoC, btnCtoF, btnRaiz, btnExp, btnLimpiar;

    public ParcialFinal2() {
        // Inicializar objeto de lógica
        this.servicio = new ParcialFinal();

        // Configuración de la ventana JFrame
        setTitle("Calculadora y Conversor - JFrame");
        setSize(480, 430);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null); // Centrar en pantalla
        setLayout(new GridLayout(8, 2, 8, 8));

        // Campos de texto
        add(new JLabel(" Valor 1 / °F / °C / Base:"));
        txtNum1 = new JTextField();
        add(txtNum1);

        add(new JLabel(" Valor 2 / Exponente:"));
        txtNum2 = new JTextField();
        add(txtNum2);

        add(new JLabel(" Resultado:"));
        txtResultado = new JTextField();
        txtResultado.setEditable(false);
        add(txtResultado);

        // Botones
        btnSuma = new JButton("+ Sumar");
        btnResta = new JButton("- Restar");
        btnMulti = new JButton("× Multiplicar");
        btnDiv = new JButton("÷ Dividir");
        btnFtoC = new JButton("°F ➔ °C");
        btnCtoF = new JButton("°C ➔ °F");
        btnRaiz = new JButton("√ Raíz Cuadrada");
        btnExp = new JButton("x^y Potencia");
        btnLimpiar = new JButton("Limpiar");

        // Agregar botones a la ventana
        add(btnSuma);
        add(btnResta);
        add(btnMulti);
        add(btnDiv);
        add(btnFtoC);
        add(btnCtoF);
        add(btnRaiz);
        add(btnExp);
        add(btnLimpiar);

        // Eventos
        btnSuma.addActionListener(this);
        btnResta.addActionListener(this);
        btnMulti.addActionListener(this);
        btnDiv.addActionListener(this);
        btnFtoC.addActionListener(this);
        btnCtoF.addActionListener(this);
        btnRaiz.addActionListener(this);
        btnExp.addActionListener(this);
        btnLimpiar.addActionListener(this);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        try {
            if (e.getSource() == btnSuma) {
                double n1 = Double.parseDouble(txtNum1.getText());
                double n2 = Double.parseDouble(txtNum2.getText());
                txtResultado.setText(String.valueOf(servicio.sumar(n1, n2)));

            } else if (e.getSource() == btnResta) {
                double n1 = Double.parseDouble(txtNum1.getText());
                double n2 = Double.parseDouble(txtNum2.getText());
                txtResultado.setText(String.valueOf(servicio.restar(n1, n2)));

            } else if (e.getSource() == btnMulti) {
                double n1 = Double.parseDouble(txtNum1.getText());
                double n2 = Double.parseDouble(txtNum2.getText());
                txtResultado.setText(String.valueOf(servicio.multiplicar(n1, n2)));

            } else if (e.getSource() == btnDiv) {
                double n1 = Double.parseDouble(txtNum1.getText());
                double n2 = Double.parseDouble(txtNum2.getText());
                txtResultado.setText(String.valueOf(servicio.dividir(n1, n2)));

            } else if (e.getSource() == btnFtoC) {
                double val = Double.parseDouble(txtNum1.getText());
                txtResultado.setText(String.format("%.2f °C", servicio.fahrenheitACelsius(val)));

            } else if (e.getSource() == btnCtoF) {
                double val = Double.parseDouble(txtNum1.getText());
                txtResultado.setText(String.format("%.2f °F", servicio.celsiusAFahrenheit(val)));

            } else if (e.getSource() == btnRaiz) {
                double val = Double.parseDouble(txtNum1.getText());
                txtResultado.setText(String.valueOf(servicio.calcularRaiz(val)));

            } else if (e.getSource() == btnExp) {
                double base = Double.parseDouble(txtNum1.getText());
                double exp = txtNum2.getText().isEmpty() ? 1 : Double.parseDouble(txtNum2.getText());
                txtResultado.setText(String.valueOf(servicio.calcularPotencia(base, exp)));

            } else if (e.getSource() == btnLimpiar) {
                txtNum1.setText("");
                txtNum2.setText("");
                txtResultado.setText("");
            }

        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, 
                "Por favor, ingresa un número válido.", 
                "Error de Entrada", 
                JOptionPane.WARNING_MESSAGE);
        } catch (ArithmeticException | IllegalArgumentException ex) {
            JOptionPane.showMessageDialog(this, 
                ex.getMessage(), 
                "Error de Cálculo", 
                JOptionPane.ERROR_MESSAGE);
            txtResultado.setText("Error");
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new ParcialFinal2().setVisible(true));
    }
}