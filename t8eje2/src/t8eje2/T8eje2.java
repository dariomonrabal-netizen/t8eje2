package t8eje2;

import java.awt.EventQueue;
import java.sql.*;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JComboBox;
import java.awt.event.ItemListener;
import java.awt.event.ItemEvent;
class ConnectionSingleton {

	private static Connection con;

	public static Connection getConnection() throws SQLException {
		String url = "jdbc:mysql://127.0.0.1:3307/eje5";
		String user = "alumno";
		String password = "alumno";
		if (con == null || con.isClosed()) {
			con = DriverManager.getConnection(url, user, password);
		}
		return con;
		// Connection con= ConnectionSingleton.getConnection(); PARA LLAMARLO
	}
}

public class T8eje2 {

	private JFrame frame;

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					T8eje2 window = new T8eje2();
					window.frame.setVisible(true);
				} catch (Exception e) {
					e.printStackTrace();
				}
			}
		});
	}

	/**
	 * Create the application.
	 */
	public T8eje2() {
		initialize();
	}

	/**
	 * Initialize the contents of the frame.
	 */
	private void initialize() {

		String url = "jdbc:mysql://127.0.0.1:3307/comunidad";
		String user = "alumno";
		String password = "alumno";

		frame = new JFrame();
		frame.setBounds(100, 100, 450, 236);
		frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		frame.getContentPane().setLayout(null);

		JLabel lblComunidadAutonoma = new JLabel("Comunidad Autónoma:");
		lblComunidadAutonoma.setBounds(53, 52, 142, 17);
		frame.getContentPane().add(lblComunidadAutonoma);

		JComboBox comboBoxProvincia = new JComboBox();
		comboBoxProvincia.setBounds(246, 81, 142, 24);
		frame.getContentPane().add(comboBoxProvincia);

		JComboBox comboBoxComunidad = new JComboBox();
		comboBoxComunidad.setBounds(53, 81, 142, 24);
		frame.getContentPane().add(comboBoxComunidad);

		
		comboBoxComunidad.addItemListener(new ItemListener() {
			public void itemStateChanged(ItemEvent e) {

					try {
						Connection con = DriverManager.getConnection(url, user, password);
						PreparedStatement sel_pstmt = con
								.prepareStatement("SELECT nombre FROM provincia WHERE codc = ?");

						sel_pstmt.setInt(1, comboBoxComunidad.getSelectedIndex() + 1);
						ResultSet rs_sel = sel_pstmt.executeQuery();
						comboBoxProvincia.removeAllItems();

						while (rs_sel.next()) {
							String nomp = rs_sel.getString("nombre");
							comboBoxProvincia.addItem(nomp);
						}

						rs_sel.close();
						sel_pstmt.close();
						con.close();

					} catch (SQLException ex) {
						ex.printStackTrace();
						System.err.println(ex.getMessage());
					}
				}
		});

		try { // para que nada más iniciar se vea
			Connection con = DriverManager.getConnection(url, user, password);
			Statement stmt = con.createStatement();
			ResultSet rs = stmt.executeQuery("SELECT * FROM comunidad_autonoma");

			comboBoxComunidad.removeAllItems();

			while (rs.next()) {
				String nomp = rs.getString("nombre");
				comboBoxComunidad.addItem(nomp);
			}

			rs.close();
			stmt.close();
			con.close();

		} catch (SQLException ex) {
			ex.printStackTrace();
			System.err.println(ex.getMessage());
		}

		
		try {
			Connection con = DriverManager.getConnection(url, user, password);
			PreparedStatement sel_pstmt = con.prepareStatement("SELECT nombre FROM provincia WHERE codc = ?");

			sel_pstmt.setInt(1, comboBoxComunidad.getSelectedIndex() + 1);
			ResultSet rs_sel = sel_pstmt.executeQuery();
			comboBoxProvincia.removeAllItems();

			while (rs_sel.next()) {
				String nomp = rs_sel.getString("nombre");
				comboBoxProvincia.addItem(nomp);
			}

			rs_sel.close();
			sel_pstmt.close();
			con.close();

		} catch (SQLException ex) {
			ex.printStackTrace();
			System.err.println(ex.getMessage());
		}
	}
}