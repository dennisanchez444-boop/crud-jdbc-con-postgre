package com.krakdev.jdbc;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class InsertVehiculo {

	private static final Logger log = LogManager.getLogger(InsertVehiculo.class);

	public static void main(String[] args) {

		Connection con = null;
		PreparedStatement ps = null;

		String sql = """
				INSERT INTO vehiculos
				(placa, marca, modelo, anio, precio, color, disponible, kilometraje)
				VALUES (?, ?, ?, ?, ?, ?, ?, ?)
				""";

		try {

			con = ConexionSQL.getConnection();

			ps = con.prepareStatement(sql);

			ps.setString(1, "PBX-3242");
			ps.setString(2, "Toyota");
			ps.setString(3, "Yaris");
			ps.setInt(4, 2023);
			ps.setDouble(5, 18500.00);
			ps.setString(6, "Rojo");
			ps.setBoolean(7, true);
			ps.setInt(8,20000);

			int filas = ps.executeUpdate();

			log.info("Vehículo insertado correctamente. Filas: " + filas);

		} catch (SQLException e) {

			log.error("Error al insertar vehículo: " + e.getMessage());

		} finally {
			try {
				con.close();
			} catch (SQLException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
		}
	}
}