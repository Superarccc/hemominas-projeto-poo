package br.vianna.hemominas.util;

import java.io.IOException;
import java.io.InputStream;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.util.Properties;

public class ConnectionFactory {
    private static final String PROPERTIES_FILE = "database.properties";
    private static String url;
    private static String usuario;
    private static String senha;

    static {
        carregarPropriedades();
    }

    private static void carregarPropriedades() {
        Properties props = new Properties();
        try (InputStream input = ConnectionFactory.class.getClassLoader()
                .getResourceAsStream(PROPERTIES_FILE)) {
            if (input == null) {
                throw new IOException("Arquivo " + PROPERTIES_FILE + " não encontrado em resources/");
            }
            props.load(input);
            url = props.getProperty("db.url");
            usuario = props.getProperty("db.usuario");
            senha = props.getProperty("db.senha");

            if (url == null || usuario == null || senha == null) {
                throw new IllegalArgumentException(
                    "Propriedades db.url, db.usuario e db.senha devem estar definidas em " + PROPERTIES_FILE);
            }
        } catch (IOException e) {
            throw new RuntimeException("Erro ao carregar " + PROPERTIES_FILE + ": " + e.getMessage(), e);
        }
    }

    public static Connection obterConexao() throws SQLException {
        return DriverManager.getConnection(url, usuario, senha);
    }
}
