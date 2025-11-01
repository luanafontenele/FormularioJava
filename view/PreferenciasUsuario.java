package br.edu.fatecpg.Forms.view;

import java.awt.EventQueue;

import br.edu.fatecpg.Forms.view.Usuario;
import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;
import javax.swing.JLabel;
import javax.swing.JComboBox;
import javax.swing.JCheckBox;
import javax.swing.JSlider;
import javax.swing.JButton;
import javax.swing.JTextArea;
import java.awt.Color;
import java.awt.Font;
import javax.swing.DefaultComboBoxModel;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;

public class PreferenciasUsuario extends JFrame {
	
	

	private static final long serialVersionUID = 1L;
	private JPanel lbl_notificacoes;
	private Usuario usuario;
	
	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					PreferenciasUsuario frame = new PreferenciasUsuario();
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
	public PreferenciasUsuario() {
		
		super("Preferência do Usuário");

		usuario = new Usuario("Claro", true, 50);
		
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 100, 559, 460);
		lbl_notificacoes = new JPanel();
		lbl_notificacoes.setBackground(new Color(106, 90, 205));
		lbl_notificacoes.setBorder(new EmptyBorder(5, 5, 5, 5));
		setContentPane(lbl_notificacoes);
		lbl_notificacoes.setLayout(null);
		
		JLabel lbl_tema = new JLabel("Tema:");
		lbl_tema.setFont(new Font("Tahoma", Font.PLAIN, 16));
		lbl_tema.setBounds(40, 76, 77, 14);
		lbl_notificacoes.add(lbl_tema);
		
		JLabel lbl_ligar = new JLabel("Notificações:");
		lbl_ligar.setFont(new Font("Tahoma", Font.PLAIN, 16));
		lbl_ligar.setBounds(40, 133, 110, 21);
		lbl_notificacoes.add(lbl_ligar);
		
		JLabel lbl_volume = new JLabel("Volume:");
		lbl_volume.setFont(new Font("Tahoma", Font.PLAIN, 16));
		lbl_volume.setBounds(40, 196, 93, 14);
		lbl_notificacoes.add(lbl_volume);
		
		JComboBox combo_opcoes = new JComboBox();
		combo_opcoes.setModel(new DefaultComboBoxModel(new String[] {"Claro", "Escuro"}));
		combo_opcoes.setSelectedIndex(0);
		combo_opcoes.setBackground(new Color(255, 165, 0));
		combo_opcoes.setBounds(156, 72, 102, 22);
		lbl_notificacoes.add(combo_opcoes);
		
		JCheckBox check_ligar = new JCheckBox("habilitar/desabilitar");
		check_ligar.setFont(new Font("Tahoma", Font.PLAIN, 16));
		check_ligar.setBackground(new Color(255, 165, 0));
		check_ligar.setBounds(156, 131, 185, 34);
		lbl_notificacoes.add(check_ligar);
		
		JSlider slider_volume = new JSlider();
		slider_volume.setBackground(new Color(255, 165, 0));
		slider_volume.setBounds(156, 184, 200, 26);
		lbl_notificacoes.add(slider_volume);
		
		
		
		JTextArea area_usuario = new JTextArea();
		area_usuario.setBackground(new Color(255, 165, 0));
		area_usuario.setBounds(142, 298, 252, 87);
		lbl_notificacoes.add(area_usuario);
		
		JLabel lbl_usuario = new JLabel("Área do usuário");
		lbl_usuario.setFont(new Font("Tahoma", Font.PLAIN, 20));
		lbl_usuario.setBounds(185, 11, 200, 39);
		lbl_notificacoes.add(lbl_usuario);
		
		JButton btnSalvar = new JButton("Salvar");
		btnSalvar.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				usuario.setTema(combo_opcoes.getSelectedItem().toString());
				usuario.setNotificacao(check_ligar.isSelected());
				usuario.setVolume(slider_volume.getValue()); 
				
				area_usuario.setText(lbl_usuario.toString());	
				
				area_usuario.setText(
				        "Tema: " + usuario.getTema() +
				        "\nNotificações: " + (usuario.isNotificacao() ? "Ativadas" : "Desativadas") +
				        "\nVolume: " + usuario.getVolume()
				    );
				 
				    
				    if (usuario.getTema().equals("Escuro")) {
				        getContentPane().setBackground(Color.DARK_GRAY);
				        area_usuario.setForeground(Color.WHITE);
				        lbl_usuario.setForeground(Color.WHITE);
				        lbl_volume.setForeground(Color.WHITE);
				        lbl_ligar.setForeground(Color.WHITE);
				        lbl_tema.setForeground(Color.WHITE);
				        
				    } else {
				        getContentPane().setBackground(Color.LIGHT_GRAY);
				        area_usuario.setForeground(Color.BLACK);
				        lbl_usuario.setForeground(Color.BLACK);
				        lbl_volume.setForeground(Color.BLACK);
				        lbl_ligar.setForeground(Color.BLACK);
				        lbl_tema.setForeground(Color.BLACK);
				    }
			}
		});
		btnSalvar.setFont(new Font("Tahoma", Font.PLAIN, 16));
		btnSalvar.setBackground(new Color(255, 165, 0));
		btnSalvar.setBounds(202, 236, 109, 34);
		lbl_notificacoes.add(btnSalvar);

	}
}
