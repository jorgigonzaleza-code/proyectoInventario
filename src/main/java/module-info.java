module io.github.jorgigonzaleza_code.proyectoinventario {
    requires javafx.controls;
    requires javafx.fxml;


    opens io.github.jorgigonzaleza_code.proyectoinventario to javafx.fxml;
    exports io.github.jorgigonzaleza_code.proyectoinventario;

    opens io.github.jorgigonzaleza_code.proyectoinventario.controller to javafx.fxml;
    exports io.github.jorgigonzaleza_code.proyectoinventario.controller;
}