package org.example;
import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

public class FormularioValidacion extends Application{
    @Override
    public void start(Stage stage){
        TextField nombre = new TextField();
        nombre.setPromptText("Nombre");

        TextField correo = new TextField();
        correo.setPromptText("Correo");

        PasswordField password = new PasswordField();
        password.setPromptText("Password");

        Label etiqueta = new Label();

        Button boton = new Button("Validar");
        boton.setOnAction(e -> {
            if(nombre.getText().trim().equals("") || correo.getText().trim().equals("") || password.getText().trim().equals("")){
                etiqueta.setText("Campos vacios");
            }else{
                etiqueta.setText("Formulario valido");
            }
        });

        VBox root = new VBox(10, nombre, correo, password, boton, etiqueta);

        Scene scene = new Scene(root, 350, 250);

        stage.setScene(scene);
        stage.setTitle("Ejercicio 11");
        stage.show();
    }
    public static void main(String[] args) {
        launch();
    }
}