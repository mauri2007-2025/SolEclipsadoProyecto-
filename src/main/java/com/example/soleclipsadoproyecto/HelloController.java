package com.example.soleclipsadoproyecto;

import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.image.ImageView;
import javafx.scene.image.Image;
import javafx.scene.control.Button;


public class HelloController {

    @FXML
    private Label lblPalabra;

    @FXML
    private TextField txtLetra;

    @FXML
    private Label lblIntentos;

    @FXML
    private Label lblComodines;

    @FXML
    private ImageView imgSol;

    @FXML
    private TextField txtPalabraSecreta;

    @FXML
    private Button btnClave;

    @FXML
    private Button btnComodin;

    @FXML
    private Button btnIniciar;

    @FXML
    private Button btnReiniciar;

    private String palabraSecreta = "";
    private char[] progreso = {'_', '_', '_'};

    private int intentos = 5;
    private int comodines = 3;

    private void actualizarPalabra() {
        String texto = "";

        for (char c : progreso) {
            texto += c + " ";
        }

        lblPalabra.setText(texto);
    }

    private void actualizarSol() {
        String ruta = "";

        switch (intentos) {
            case 5:
                ruta = "soleclipsado.0.jpeg";
                break;
            case 4:
                ruta = "soleclipsado.1.jpeg";
                break;
            case 3:
                ruta = "soleclipsado.2.jpeg";
                break;
            case 2:
                ruta = "soleclipsado.3.jpeg";
                break;
            case 1:
                ruta = "soleclipsado.4.jpeg";
                break;
            case 0:
                ruta = "soleclipsado.5.jpeg";
                break;
        }

        Image imagen = new Image(
                getClass().getResourceAsStream("/com/example/soleclipsadoproyecto/" + ruta)
        );
        imgSol.setImage(imagen);
    }

    @FXML
    public void initialize() {
        actualizarPalabra();
        lblIntentos.setText("Intentos: " + intentos);
        lblComodines.setText("Comodines: " + comodines);
        actualizarSol();
        txtLetra.setVisible(false);
        lblPalabra.setVisible(false);
        lblIntentos.setVisible(false);
        lblComodines.setVisible(false);
        imgSol.setVisible(false);
        btnReiniciar.setVisible(false);
        btnReiniciar.setManaged(false);
        btnClave.setVisible(false);
        btnComodin.setVisible(false);
    }

    @FXML
    protected void intentarLetra() {

        String texto = txtLetra.getText().toUpperCase();

        if (texto.isEmpty()) return;

        char letra = texto.charAt(0);
        boolean acierto = false;

        for (int i = 0; i < palabraSecreta.length(); i++) {
            if (palabraSecreta.charAt(i) == letra) {
                progreso[i] = letra;
                acierto = true;
            }
        }

        if (!acierto) {
            intentos--;
            lblIntentos.setText("Intentos: " + intentos);
            actualizarSol();
        }
        actualizarPalabra();

        txtLetra.clear();
        if (new String(progreso).equals(palabraSecreta)) {
            lblPalabra.setText("¡Has acertado, felicidades!");
            terminarJuego();
        }

        if (intentos == 0) {
            lblPalabra.setText("¿A donde se fue la luz?");
            terminarJuego();
        }
    }

    @FXML
    public void reiniciarJuego() {

        palabraSecreta = "";
        progreso = new char[]{'_','_','_'};

        intentos = 5;
        comodines = 3;

        lblIntentos.setText("Intentos: " + intentos);
        lblComodines.setText("Comodines: " + comodines);
        lblPalabra.setText("");

        txtLetra.clear();
        txtPalabraSecreta.clear();

        txtPalabraSecreta.setVisible(true);
        btnIniciar.setVisible(true);

        txtLetra.setVisible(false);
        lblIntentos.setVisible(false);
        lblComodines.setVisible(false);
        btnComodin.setVisible(false);
        btnClave.setVisible(false);
        btnReiniciar.setVisible(false);

        txtLetra.setDisable(false);
        btnClave.setDisable(false);
        btnComodin.setDisable(false);

        actualizarSol();
    }

    @FXML
    public void iniciarJuego() {

        palabraSecreta = txtPalabraSecreta.getText().toUpperCase();

        progreso = new char[palabraSecreta.length()];

        for (int i = 0; i < progreso.length; i++) {
            progreso[i] = '_';
        }

        intentos = 5;

        lblIntentos.setText("Intentos: " + intentos);

        actualizarPalabra();
        actualizarSol();

        imgSol.setVisible(true);
        lblPalabra.setVisible(true);
        txtLetra.setVisible(true);
        lblIntentos.setVisible(true);
        lblComodines.setVisible(true);
        btnClave.setVisible(true);
        btnComodin.setVisible(true);
        txtPalabraSecreta.setVisible(false);
        btnIniciar.setVisible(false);
        txtPalabraSecreta.clear();
    }

    @FXML
    public void usarComodin() {

        if (comodines <= 0) return;

        // Buscar posiciones ocultas
        int totalOcultas = 0;
        for (char c : progreso) {
            if (c == '_') totalOcultas++;
        }

        if (totalOcultas == 0) return;

        // Elegir una posición oculta al azar
        int posicion;
        do {
            posicion = (int) (Math.random() * palabraSecreta.length());
        } while (progreso[posicion] != '_');

        // Revelar letra
        progreso[posicion] = palabraSecreta.charAt(posicion);

        comodines--;
        lblComodines.setText("Comodines: " + comodines);

        if (comodines == 0) {
            btnComodin.setDisable(true);
        }
        actualizarPalabra();
    }

        private void terminarJuego() {
            // bloquear entrada
            txtLetra.setDisable(true);

            // desactivar botones
            btnClave.setDisable(true);
            btnComodin.setDisable(true);

            // mostrar reiniciar
            btnReiniciar.setVisible(true);
            btnReiniciar.setManaged(true);

    }
}

