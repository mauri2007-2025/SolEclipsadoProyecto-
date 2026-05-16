package com.example.soleclipsadoproyecto;

import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.scene.text.Font;
import javafx.scene.effect.DropShadow;
import javafx.scene.paint.Color;
import javafx.stage.Stage;
import javafx.scene.Scene;
import javafx.geometry.Pos;
import java.util.Arrays;
import java.util.Objects;

public class HelloController {
    @FXML
    private VBox root;
    @FXML
    private VBox panelInicio;
    @FXML
    private VBox panelJuego;
    @FXML
    private Font fuentePixel;
    @FXML
    private Label lblTitulo;
    @FXML
    private HBox hboxLetras;
    @FXML
    private Label lblIntentos;
    @FXML
    private Label lblComodines;

    @FXML
    private TextField txtPalabraSecreta;

    @FXML
    private Label lblMensaje;

    @FXML
    private Button btnComodin;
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
    public void initialize() {
        Image logo = new Image(
                Objects.requireNonNull(getClass().getResourceAsStream("/com/example/soleclipsadoproyecto/Logosoleclipsado.2-removebg-preview.png"))
        );
        imgLogo.setImage(logo);

        imgLogo.sceneProperty().addListener((obs, oldScene, newScene) -> {
            if (newScene != null) {
                newScene.getRoot().setStyle(
                        "-fx-background-image: url('" +
                                getClass().getResource("/com/example/soleclipsadoproyecto/fondosoleclipsadojuego.png").toExternalForm() +
                                "');" +
                                "-fx-background-size: cover;" +
                                "-fx-background-position: center;"
                );
            }
        });
        // Ocultar panel de juego
        panelJuego.setVisible(false);
        panelJuego.setManaged(false);

        lblIntentos.setText("Intentos: " + intentos);
        lblComodines.setText("Comodines: " + comodines);

        fuentePixel = Font.loadFont(
                getClass().getResourceAsStream("/com/example/soleclipsadoproyecto/PressStart2P.ttf"),
                20
        );
        System.out.println(getClass().getResource("/com/example/soleclipsadoproyecto/PressStart2P.ttf"));
        DropShadow glow1 = new DropShadow(140, Color.RED);
        DropShadow glow2 = new DropShadow(230, Color.DARKRED);

        glow1.setInput(glow2);

        imgLogo.setEffect(glow1);

        DropShadow glow = new DropShadow();
        glow.setColor(Color.WHITE);
        glow.setRadius(15);
        glow.setSpread(0.6);

        lblTitulo.setEffect(glow);

    }

    @FXML
    private void actualizarPalabra() {

        if (hboxLetras.getChildren().isEmpty()) return;

        for (int i = 0; i < progreso.length; i++) {

            if (i >= hboxLetras.getChildren().size()) break;

            TextField campo = (TextField) hboxLetras.getChildren().get(i);

            if (progreso[i] != '_' && campo.getText().isEmpty()) {
                campo.setText(String.valueOf(progreso[i]).toLowerCase());
            }
        }
    }

    private void actualizarSol() {
        String ruta = switch (intentos) {
            case 5 -> "soleclipsado.0.jpeg";
            case 4 -> "soleclipsado.1.jpeg";
            case 3 -> "soleclipsado.2.jpeg";
            case 2 -> "soleclipsado.3.jpeg";
            case 1 -> "soleclipsado.4.jpeg";
            case 0 -> "soleclipsado.5.jpeg";
            default -> "";
        };

        Image imagen = new Image(
                Objects.requireNonNull(getClass().getResourceAsStream("/com/example/soleclipsadoproyecto/" + ruta))
        );

        imgSol.setImage(imagen);
    }

    @FXML
    public void iniciarJuego() {

        palabraSecreta = txtPalabraSecreta.getText().toUpperCase();

        if (palabraSecreta.contains(" ")) {
            lblMensaje.setText("¡No se permiten espacios!");
            return;
        }

        if (palabraSecreta.length() < 6 || palabraSecreta.length() > 12) {
            lblMensaje.setText("¡Debe tener entre 6 y 12 letras!");
            return;
        }

        if (!palabraSecreta.matches("\"[a-zA-Z\\\\u00E1\\\\u00E9\\\\u00ED\\\\u00F3\\\\u00FA\\\\u00C1\\\\u00C9\\\\u00CD\\\\u00D3\\\\u00DAñÑ]+\"+")) {
            lblMensaje.setText("¡Solo se permiten letras, no se permiten números!");
            return;
        }

        lblMensaje.setText("");

        progreso = new char[palabraSecreta.length()];

        Arrays.fill(progreso, '_');

        intentos = 5;
        comodines = 3;

        lblIntentos.setText("Intentos: " + intentos);
        lblComodines.setText("Comodines: " + comodines);

        hboxLetras.getChildren().clear();
        hboxLetras.setSpacing(15);

        for (int i = 0; i < palabraSecreta.length(); i++) {

            TextField campo = new TextField();

            campo.setPrefWidth(50);
            campo.setPrefHeight(40);


            campo.setFont(fuentePixel);
            campo.setAlignment(javafx.geometry.Pos.CENTER);
            campo.setStyle(
                    "-fx-background-color: transparent;" +
                            "-fx-text-fill: white;" +
                            "-fx-border-color: red;" +
                            "-fx-border-width: 0 0 3 0;"
            );

            DropShadow glowCampo = new DropShadow();
            glowCampo.setColor(Color.RED);
            glowCampo.setRadius(10);
            campo.setEffect(glowCampo);

            int index = i;

            campo.textProperty().addListener((obs, oldText, newText) -> {

                if (newText.length() > 1) {
                    campo.setText(newText.substring(0, 1));
                    return;
                }

                if (!newText.matches("\"[a-zA-Z\\\\u00E1\\\\u00E9\\\\u00ED\\\\u00F3\\\\u00FA\\\\u00C1\\\\u00C9\\\\u00CD\\\\u00D3\\\\u00DAñÑ]+\"")) {
                    campo.clear();
                    return;
                }

                char letra = newText.toUpperCase().charAt(0);
                boolean acierto = false;

                if (normalizar(palabraSecreta.charAt(index)) == normalizar(letra)) {
                    progreso[index] = palabraSecreta.charAt(index);
                    acierto = true;
                } else {
                    campo.clear();
                }

                if (acierto) {
                    campo.setEditable(false);
                }

                if (!acierto) {
                    intentos--;
                    lblIntentos.setText("Intentos: " + intentos);
                    actualizarSol();
                }

                actualizarPalabra();


                if (new String(progreso).equals(palabraSecreta)) {
                    mostrarPopup("GANASTE", "¡Has ganado, lograste acertar la palabra secreta!");
                    terminarJuego();
                    return;
                }

                if (intentos == 0) {
                    mostrarPopup("PERDISTE", "La palabra era: " + palabraSecreta);
                    terminarJuego();
                }
            });

            hboxLetras.getChildren().add(campo);
        }

        actualizarPalabra();
        actualizarSol();

        panelInicio.setVisible(false);
        panelInicio.setManaged(false);

        panelJuego.setVisible(true);
        panelJuego.setManaged(true);

        txtPalabraSecreta.clear();

        root.setStyle("-fx-background-color: black;");
    }

    @FXML
    public void usarComodin() {

        if (comodines <= 0) return;

        int posicion;
        if (!new String(progreso).contains("_")) return;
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

        System.out.println("Reiniciando...");

        palabraSecreta = "";
        progreso = null;

        intentos = 5;
        comodines = 3;

        lblIntentos.setText("Intentos: " + intentos);
        lblComodines.setText("Comodines: " + comodines);

        hboxLetras.getChildren().clear();

        btnComodin.setDisable(false);

        panelInicio.setVisible(true);
        panelInicio.setManaged(true);

        panelJuego.setVisible(false);
        panelJuego.setManaged(false);

        root.setStyle(
                "-fx-background-image: url('" +
                        getClass().getResource("/com/example/soleclipsadoproyecto/fondosoleclipsadojuego.png").toExternalForm() +
                        "');" +
                        "-fx-background-size: cover;" +
                        "-fx-background-position: center;"
        );
    }

    private void terminarJuego() {

        for (var nodo : hboxLetras.getChildren()) {
            ((TextField) nodo).setEditable(false);
        }

        btnComodin.setDisable(true);

        btnReiniciar.setVisible(true);
    }

    private char normalizar(char c) {
        c = Character.toLowerCase(c);

        if (c == '\u00E1') return 'a';
        if (c == '\u00E9') return 'e';
        if (c == '\u00ED') return 'i';
        if (c == '\u00F3') return 'o';
        if (c == '\u00FA') return 'u';


        return c;

    }

    private void mostrarPopup(String tituloTexto, String mensajeTexto) {

        Stage stage = new Stage();
        stage.setTitle(tituloTexto);
        VBox root = new VBox(20);

        Label titulo = new Label(tituloTexto);
        Label texto = new Label(mensajeTexto);
        Button btn = new Button("Reintentar");

        titulo.setStyle("-fx-font-size: 30px; -fx-text-fill: red;");
        texto.setStyle("-fx-font-size: 20px; -fx-text-fill: white;");
        btn.setStyle("-fx-font-size: 18px;");

        // 🎮 usar tu fuente pixel
        titulo.setFont(fuentePixel);
        texto.setFont(fuentePixel);
        btn.setFont(fuentePixel);

        root.setStyle("-fx-background-color: black; -fx-padding: 30;");
        root.setAlignment(Pos.CENTER);

        btn.setOnAction(e -> {
            stage.close();
            reiniciarJuego();
        });

        root.getChildren().addAll(titulo, texto, btn);

        Scene scene = new Scene(root, 400, 250);

        stage.setScene(scene);

        stage.initModality(javafx.stage.Modality.APPLICATION_MODAL);

        stage.show();
    }

}