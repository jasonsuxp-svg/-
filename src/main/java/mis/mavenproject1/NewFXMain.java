package mis.mavenproject1;

import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.layout.GridPane;
import javafx.stage.Stage;

public class NewFXMain extends Application {

    @Override
    public void start(Stage stage) {
        NewClass tempCalc = new NewClass();

        // 建立畫面元件
        Label lblPrompt = new Label("攝氏溫度 (°C)：");
        TextField txtCelsius = new TextField();
        txtCelsius.setPromptText("請輸入數字");
        
        Button btnConvert = new Button("換算");
        Label lblResult = new Label("請輸入溫度後點擊換算");
        lblResult.getStyleClass().add("result-label");

        // 使用 GridPane 排版
        GridPane grid = new GridPane();
        grid.setAlignment(Pos.CENTER);
        grid.setHgap(10);
        grid.setVgap(15);
        grid.setPadding(new Insets(25));

        grid.add(lblPrompt, 0, 0);
        grid.add(txtCelsius, 1, 0);
        grid.add(btnConvert, 1, 1);
        grid.add(lblResult, 0, 2, 2, 1);

        // 按鈕事件與錯誤處理
        btnConvert.setOnAction(e -> {
            try {
                double c = Double.parseDouble(txtCelsius.getText().trim());
                tempCalc.setCelsius(c);
                double f = tempCalc.toFahrenheit();
                String status = tempCalc.suggest();
                
                lblResult.setText(String.format("%.1f °F，%s", f, status));
            } catch (NumberFormatException ex) {
                lblResult.setText("請輸入數字！");
            }
        });

        // 設定 Scene 並載入 CSS
        Scene scene = new Scene(grid, 350, 220);
        String css = getClass().getResource("style.css").toExternalForm();
        scene.getStylesheets().add(css);

        stage.setTitle("溫度換算小工具");
        stage.setScene(scene);
        stage.show();
    }

    public static void main(String[] args) {
        launch();
    }
}
