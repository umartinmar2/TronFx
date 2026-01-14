module edu.urkomartinez.ut5.tronfx {
    requires javafx.controls;
    requires javafx.fxml;


    opens edu.urkomartinez.ut5.tronfx to javafx.fxml;
    exports edu.urkomartinez.ut5.tronfx;
}