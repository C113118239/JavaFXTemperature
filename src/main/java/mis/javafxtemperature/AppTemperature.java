package mis.javafxtemperature; // 請改成你 NetBeans 專案實際的 package 名稱

import java.net.URL;
import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.layout.GridPane;
import javafx.stage.Stage;

public class AppTemperature extends Application {

    @Override
    public void start(Stage stage) {
        Temperature temp = new Temperature();

        // 建立畫面元件
        Label lblTitle = new Label("溫度換算");
        lblTitle.getStyleClass().add("title-label");

        Label lblInput = new Label("攝氏溫度 (°C)：");
        TextField txtCelsius = new TextField();
        txtCelsius.setPromptText("請輸入攝氏溫度，例如 25");

        Button btnConvert = new Button("換算");
        btnConvert.setDefaultButton(true);

        Label lblResult = new Label("請輸入溫度並按下換算");
        lblResult.getStyleClass().add("result-label");

        // 按鈕事件：交給 Temperature 類別計算，並以 try-catch 防止輸入文字當掉
        btnConvert.setOnAction(e -> {
            try {
                double c = Double.parseDouble(txtCelsius.getText().trim());
                temp.setCelsius(c);
                double f = temp.toFahrenheit();
                String mood = temp.suggest();

                lblResult.getStyleClass().remove("error-label");
                lblResult.setText(String.format("%.1f °F，%s", f, mood));
            } catch (NumberFormatException ex) {
                if (!lblResult.getStyleClass().contains("error-label")) {
                    lblResult.getStyleClass().add("error-label");
                }
                lblResult.setText("請輸入數字！");
            }
        });

        // 使用 GridPane 排版
        GridPane grid = new GridPane();
        grid.setAlignment(Pos.CENTER);
        grid.setHgap(12);
        grid.setVgap(14);
        grid.setPadding(new Insets(25));

        grid.add(lblTitle, 0, 0, 2, 1);
        grid.add(lblInput, 0, 1);
        grid.add(txtCelsius, 1, 1);
        grid.add(btnConvert, 1, 2);
        grid.add(lblResult, 0, 3, 2, 1);

        Scene scene = new Scene(grid, 380, 240);

        // 載入 style.css（支援放在同 package 資源夾或 resources 根目錄）
        URL cssUrl = getClass().getResource("style.css");
        if (cssUrl == null) {
            cssUrl = getClass().getResource("/style.css");
        }
        if (cssUrl != null) {
            scene.getStylesheets().add(cssUrl.toExternalForm());
        }

        stage.setTitle("溫度換算");
        stage.setScene(scene);
        stage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}