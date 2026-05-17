package ar.edu.unrn.seminario.accesos;

public class TestConexion {
    public static void main(String[] args) {
        ConnectionManager.connect();
        ConnectionManager.disconnect();
    }
}