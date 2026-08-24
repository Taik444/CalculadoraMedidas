package projeto2;
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
public class CalculadoraMedidas {

	public static void main(String[] args) {
         JFrame janela = new JFrame("janela");
         janela.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
         janela.setLayout(new BorderLayout());

         GridBagLayout gb1 = new GridBagLayout();
         GridBagConstraints gbc = new GridBagConstraints();
         janela.getContentPane().setLayout(gb1);
         gbc.insets = new Insets(5, 5, 5, 5); // um espacinho entre os componentes


         JLabel numero = new JLabel("número para converter: ");
         gbc.gridx = 0;
         gbc.gridy = 0;
         gbc.gridwidth = 4; // ocupa as 4 colunas
         gbc.fill = GridBagConstraints.NONE;
         janela.add(numero, gbc);

         JTextField t1 = new JTextField(10);
         gbc.gridx = 0;
         gbc.gridy = 1;
         gbc.gridwidth = 4;
         gbc.fill = GridBagConstraints.HORIZONTAL;
         janela.add(t1, gbc);

         JLabel cabeca = new JLabel("qual é a forma que quer converter esse número em forma de medida?");
         gbc.gridx = 0;
         gbc.gridy = 2;
         gbc.gridwidth = 4;
         gbc.fill = GridBagConstraints.NONE;
         janela.add(cabeca, gbc);

         // volta a ocupar só 1 coluna a partir daqui
         gbc.gridwidth = 1;
         gbc.weightx = 1.0; // distribui o espaço extra igualmente entre as 4 colunas

         JButton b1 = new JButton("mm");
         gbc.gridx = 0;
         gbc.gridy = 3;
         gbc.fill = GridBagConstraints.NONE;
         janela.add(b1, gbc);

         JButton b2 = new JButton("cm");
         gbc.gridx = 1;
         gbc.gridy = 3;
         gbc.fill = GridBagConstraints.NONE;
         janela.add(b2, gbc);

         JButton b3 = new JButton("m");
         gbc.gridx = 2;
         gbc.gridy = 3;
         gbc.fill = GridBagConstraints.NONE;
         janela.add(b3, gbc);

         JButton b4 = new JButton("KM");
         gbc.gridx = 3;
         gbc.gridy = 3;
         gbc.fill = GridBagConstraints.NONE;
         janela.add(b4, gbc);

         JLabel resultado = new JLabel(" ");
         gbc.gridx = 0;
         gbc.gridy = 4;
         gbc.gridwidth = 4;
         gbc.fill = GridBagConstraints.NONE;
         janela.add(resultado, gbc);

         // considera que o valor digitado em t1 está em METROS

         b1.addActionListener(new ActionListener() {
             public void actionPerformed(ActionEvent e) {
                 converterParaMM(t1, resultado);
             }
         });

         b2.addActionListener(new ActionListener() {
             public void actionPerformed(ActionEvent e) {
                 converterParaCM(t1, resultado);
             }
         });

         b3.addActionListener(new ActionListener() {
             public void actionPerformed(ActionEvent e) {
                 converterParaM(t1, resultado);
             }
         });

         b4.addActionListener(new ActionListener() {
             public void actionPerformed(ActionEvent e) {
                 converterParaKM(t1, resultado);
             }
         });

         janela.setBounds(0, 0, 600, 400);
         janela.setVisible(true);
	}


	static double lerValor(JTextField campo) {
		return Double.parseDouble(campo.getText().replace(",", "."));
	}
 
	static void converterParaMM(JTextField campo, JLabel resultado) {
		try {
			double valor = lerValor(campo);
			double convertido = valor * 1000;
			resultado.setText(valor + " m = " + convertido + " mm");
		} catch (NumberFormatException ex) {
			resultado.setText("digite um número válido!");
		}
	}
 
	static void converterParaCM(JTextField campo, JLabel resultado) {
		try {
			double valor = lerValor(campo);
			double convertido = valor * 100;
			resultado.setText(valor + " m = " + convertido + " cm");
		} catch (NumberFormatException ex) {
			resultado.setText("digite um número válido!");
		}
	}
 
	static void converterParaM(JTextField campo, JLabel resultado) {
		try {
			double valor = lerValor(campo);
			resultado.setText(valor + " m = " + valor + " m");
		} catch (NumberFormatException ex) {
			resultado.setText("digite um número válido!");
		}
	}
 
	static void converterParaKM(JTextField campo, JLabel resultado) {
		try {
			double valor = lerValor(campo);
			double convertido = valor / 1000;
			resultado.setText(valor + " m = " + convertido + " km");
		} catch (NumberFormatException ex) {
			resultado.setText("digite um número válido!");
		}
	}
 
}
