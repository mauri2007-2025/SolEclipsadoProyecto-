package com.example.soleclipsadoproyecto;

import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.input.MouseEvent;
import javafx.scene.layout.VBox;
import javafx.scene.text.Font;

public class HelloController {

    @FXML
    private VBox panelInicio;
    @FXML
    private VBox panelJuego;

    @FXML
    private Label lblTitulo;
    @FXML
    private Label lblPalabra;
    @FXML
    private Label lblIntentos;
    @FXML
    private Label lblComodines;

    @FXML
    private TextField txtLetra;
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

    @FXML
    private ImageView imgSol;
    @FXML
    private ImageView imgLogo;

    private String palabraSecreta = "";
    private char[] progreso;

    private int intentos = 5;
    private int comodines = 3;

    @FXML
    public void hoverOn(javafx.scene.input.MouseEvent e) {
        ((Button) e.getSource()).setStyle(
                "-fx-background-color: black; -fx-text-fill: #DC143C; -fx-font-family: 'Press Start 2P';"
        );
    }

    @FXML
    public void initialize() {

        // Logo
        Image logo = new Image(
                getClass().getResourceAsStream("/com/example/soleclipsadoproyecto/Logosoleclipsado.1.jpg")
        );
        imgLogo.setImage(logo);

        // Ocultar panel de juego
        panelJuego.setVisible(false);
        panelJuego.setManaged(false);

        lblIntentos.setText("Intentos: " + intentos);
        lblComodines.setText("Comodines: " + comodines);

        Font.loadFont(
                getClass().getResourceAsStream("/com/example/soleclipsadoproyecto/PressStart2P-Regular.ttf"),
                20
        );
    }

    private void actualizarPalabra() {
        StringBuilder texto = new StringBuilder();

        for (char c : progreso) {
            texto.append(c).append(" ");
        }

        lblPalabra.setText(texto.toString());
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
    public void iniciarJuego() {

        palabraSecreta = txtPalabraSecreta.getText().toUpperCase();

        if (palabraSecreta.isEmpty()) return;

        progreso = new char[palabraSecreta.length()];
        for (int i = 0; i < progreso.length; i++) {
            progreso[i] = '_';
        }

        intentos = 5;
        comodines = 3;

        lblIntentos.setText("Intentos: " + intentos);
        lblComodines.setText("Comodines: " + comodines);

        actualizarPalabra();
        actualizarSol();

        // Cambiar pantalla
        panelInicio.setVisible(false);
        panelInicio.setManaged(false);

        panelJuego.setVisible(true);
        panelJuego.setManaged(true);

        txtPalabraSecreta.clear();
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
            lblPalabra.setText("¡Has acertado!");
            terminarJuego();
        }

        if (intentos == 0) {
            lblPalabra.setText("¿A donde se fue la luz?");
            terminarJuego();
        }
    }

    @FXML
    public void usarComodin() {

        if (comodines <= 0) return;

        int posicion;
        do {
            posicion = (int) (Math.random() * palabraSecreta.length());
        } while (progreso[posicion] != '_');

        progreso[posicion] = palabraSecreta.charAt(posicion);

        comodines--;
        lblComodines.setText("Comodines: " + comodines);

        if (comodines == 0) {
            btnComodin.setDisable(true);
        }

        actualizarPalabra();
    }

    @FXML
    public void reiniciarJuego() {

        palabraSecreta = "";
        progreso = null;

        intentos = 5;
        comodines = 3;

        txtLetra.clear();
        txtPalabraSecreta.clear();

        btnComodin.setDisable(false);
        btnClave.setDisable(false);
        txtLetra.setDisable(false);

        // Volver a pantalla inicial
        panelInicio.setVisible(true);
        panelInicio.setManaged(true);

        panelJuego.setVisible(false);
        panelJuego.setManaged(false);
    }

    private void terminarJuego() {

        txtLetra.setDisable(true);
        btnClave.setDisable(true);
        btnComodin.setDisable(true);

        btnReiniciar.setVisible(true);
    }
}
