module org.example.pt2025_30229_bozintan_carla_assignment1 {
    requires javafx.controls;
    requires javafx.fxml;
    requires java.desktop;


    opens org.example.pt2025_30229_bozintan_carla_assignment1 to javafx.fxml;
    exports org.example.pt2025_30229_bozintan_carla_assignment1;
}