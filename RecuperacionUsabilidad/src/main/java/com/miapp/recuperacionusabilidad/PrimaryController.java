package com.miapp.recuperacionusabilidad;

import javafx.fxml.FXML;
import javafx.scene.control.TextArea;
import javafx.stage.Stage;
import javafx.scene.Node;
import javafx.event.ActionEvent;

public class PrimaryController {

    @FXML
    private TextArea areaContenido;

    
    @FXML
    public void initialize() {
        areaContenido.setText(
                "GUIA DE USABILIDAD\n" +
                "Bienvenido a la aplicación.\n\n" +
                "Pulsa uno de los botones del menú de la izquierda\n" +
                "para ver la información."
        );
    }

    @FXML
    private void mostrarConcepto() {
        areaContenido.setText(
                "¿QUÉ ES LA USABILIDAD?\n\n" +
                "La usabilidad es hacer que un programa sea fácil de usar.\n\n" +
                "Una aplicación usable es aquella que:\n" +
                "- Se entiende rápidamente\n" +
                "- No confunde al usuario\n" +
                "- Permite hacer las tareas sin dificultad\n\n" +
                "El objetivo es que cualquier persona pueda utilizar el programa sin frustrarse."
        );
    }

    @FXML
    private void mostrarCaracteristicas() {
        areaContenido.setText(
                "CARACTERÍSTICAS DE UN PROGRAMA FÁCIL DE USAR\n\n" +
                "- Es claro y sencillo\n" +
                "- Los botones están bien organizados\n" +
                "- Los textos se leen bien\n" +
                "- No tiene información innecesaria\n" +
                "- Da avisos cuando algo sale mal\n\n" +
                "Cuanto más simple y claro sea, mejor será su usabilidad."
        );
    }

    @FXML
    private void mostrarAtributos() {
        areaContenido.setText(
                "ASPECTOS IMPORTANTES DE LA USABILIDAD\n\n" +
                "1. Aprender a usarlo es fácil.\n" +
                "2. Funciona de manera rápida.\n" +
                "3. Si dejas de usarlo un tiempo, lo recuerdas.\n" +
                "4. No provoca muchos errores.\n" +
                "5. El usuario queda satisfecho."
        );
    }

    @FXML
    private void mostrarNormas() {
        areaContenido.setText(
                "NORMAS RELACIONADAS CON LA USABILIDAD\n\n" +
                "- ISO 25000 → Calidad del software\n" +
                "- ISO 9241 → Facilidad de uso\n\n" +
                "Estas normas ayudan a crear programas más claros y mejor organizados."
        );
    }

    @FXML
    private void mostrarMetricas() {
        areaContenido.setText(
                "¿CÓMO SE MIDE LA USABILIDAD?\n\n" +
                "- Si las personas completan las tareas.\n" +
                "- Cuánto tiempo tardan.\n" +
                "- Cuántos errores cometen.\n" +
                "- Si quedan satisfechas.\n\n" +
                "Cuantos menos errores y menos tiempo, mejor será la usabilidad."
        );
    }

    @FXML
    private void mostrarPruebas() {
        areaContenido.setText(
                "PRUEBAS DE USABILIDAD\n\n" +
                "- Se observa a personas usando el programa.\n" +
                "- Se les pide su opinión.\n" +
                "- Se analizan los errores.\n\n" +
                "Gracias a estas pruebas se puede mejorar la aplicación."
        );
    }

    @FXML
    private void mostrarDiseno() {
        areaContenido.setText(
                "CONSEJOS PARA UN BUEN DISEÑO\n\n" +
                "- Usar pocos colores.\n" +
                "- No llenar la pantalla de información.\n" +
                "- Usar letras fáciles de leer.\n" +
                "- Mantener el mismo estilo.\n" +
                "- Avisar cuando ocurre algo.\n\n" +
                "Un diseño simple suele ser mejor."
        );
    }

    @FXML
    private void salir(ActionEvent event) {
        Stage stage = (Stage) ((Node) event.getSource()).getScene().getWindow();
        stage.close();
    }
}
