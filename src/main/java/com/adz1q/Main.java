package com.adz1q;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.Background;
import javafx.scene.layout.Pane;
import javafx.scene.paint.Color;
import javafx.stage.Stage;

public class Main extends Application {
    public static void main(String[] args) {
        launch();
    }

    @Override
    public void start(Stage stage) throws Exception {
        Pane pane = new Pane();
        Scene scene = new Scene(pane, 600, 400);

        Label lblInfo = new Label("Lablel");
        lblInfo.setLayoutX(100);
        lblInfo.setLayoutY(100);

        Button btnClickMe = new Button("Click me!");
        btnClickMe.setLayoutX(260);
        btnClickMe.setLayoutY(300);
        btnClickMe.setPrefSize(80, 80);
        btnClickMe.setOnAction(e -> lblInfo.setText("Wojciech nowocien ulica koscielna 51 furmany"));

        pane.getChildren().addAll(btnClickMe, lblInfo);
        pane.setBackground(Background.fill(Color.RED));
        stage.setScene(scene);
        stage.show();
    }

    @Override
    public void init() throws Exception {
        super.init();
        System.out.println("Init method");
    }

    @Override
    public void stop() throws Exception {
        super.stop();
        System.out.println("Stop method");
    }
}
