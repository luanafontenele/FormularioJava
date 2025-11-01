package br.edu.fatecpg.Forms.view;

import java.awt.EventQueue;

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JTextField;
import javax.swing.JSpinner;
import javax.swing.JRadioButton;
import javax.swing.ButtonGroup;
import javax.swing.JButton;
import java.awt.Font;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;
import java.awt.Color;

public class Cliente extends JFrame {

	private static final long serialVersionUID = 1L;
	private JPanel contentPane;
	private JTextField txt__nome;

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					Cliente frame = new Cliente();
					frame.setVisible(true);
				} catch (Exception e) {
					e.printStackTrace();
				}
			}
		});
	}

	/**
	 * Create the frame.
	 */
	public Cliente() {
		setBackground(new Color(221, 160, 221));
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 100, 547, 523);
		contentPane = new JPanel();
		contentPane.setBackground(new Color(255, 182, 193));
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
		setContentPane(contentPane);
		contentPane.setLayout(null);
		
		JLabel lbl_nome = new JLabel("Nome:");
		lbl_nome.setFont(new Font("Tahoma", Font.PLAIN, 16));
		lbl_nome.setBounds(111, 110, 61, 14);
		contentPane.add(lbl_nome);
		
		txt__nome = new JTextField();
		txt__nome.setBounds(205, 101, 272, 29);
		contentPane.add(txt__nome);
		txt__nome.setColumns(10);
		
		JLabel lbl_idade = new JLabel("Idade:");
		lbl_idade.setFont(new Font("Tahoma", Font.PLAIN, 16));
		lbl_idade.setBounds(111, 157, 46, 14);
		contentPane.add(lbl_idade);
		
		JSpinner spin_idade = new JSpinner();
		spin_idade.setBounds(205, 148, 79, 29);
		contentPane.add(spin_idade);
		
		JLabel lbl_sexo = new JLabel("Sexo:");
		lbl_sexo.setFont(new Font("Tahoma", Font.PLAIN, 16));
		lbl_sexo.setBounds(111, 219, 46, 14);
		contentPane.add(lbl_sexo);
		
		JRadioButton rdbtnFem = new JRadioButton("Feminino");
		rdbtnFem.setFont(new Font("Tahoma", Font.PLAIN, 16));
		rdbtnFem.setBounds(205, 215, 100, 23);
		contentPane.add(rdbtnFem);
		
		JRadioButton rdbtnMasc = new JRadioButton("Masculino");
		rdbtnMasc.setFont(new Font("Tahoma", Font.PLAIN, 16));
		rdbtnMasc.setBounds(318, 215, 109, 23);
		contentPane.add(rdbtnMasc);
		
		
		JLabel lblNewLabel_3 = new JLabel("Cadastro");
		lblNewLabel_3.setFont(new Font("Tahoma", Font.PLAIN, 20));
		lblNewLabel_3.setBounds(231, 28, 162, 23);
		contentPane.add(lblNewLabel_3);
		
		JLabel lblInfo = new JLabel("Resumo das informações: ");
		lblInfo.setBackground(new Color(221, 160, 221));
		lblInfo.setFont(new Font("Tahoma", Font.PLAIN, 16));
		lblInfo.setBounds(48, 302, 363, 122);
		contentPane.add(lblInfo);
		
		JButton btn_enviar = new JButton("Enviar");
		btn_enviar.setBackground(new Color(255, 182, 193));
		btn_enviar.setFont(new Font("Tahoma", Font.PLAIN, 16));
		btn_enviar.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				
				 
				ButtonGroup sexo = new ButtonGroup();
				sexo.add(rdbtnMasc);
				sexo.add(rdbtnFem);
				 
				String nome = txt__nome.getText().trim();
				int idade = (Integer) spin_idade.getValue();
				String valor = null;
				 
				if (rdbtnMasc.isSelected()) {
				    valor = "Masculino";
				} else if (rdbtnFem.isSelected()) {
				    valor = "Feminino";
				}
				 
				if (!nome.isEmpty() && valor != null) {
				    lblInfo.setText("<html>Nome: " + nome +
				                    "<br>Idade: " + idade +
				                    "<br>Sexo: " + valor + "</html>");
				} else {
				    JOptionPane.showMessageDialog(btn_enviar, "Preencha todos os campos!");
				}
				 
				 
			}
		});
		btn_enviar.setBounds(204, 269, 89, 36);
		contentPane.add(btn_enviar);
		

	}
}
