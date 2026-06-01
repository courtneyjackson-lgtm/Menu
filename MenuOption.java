package MenuOption;

import javafx.application.Application;
import javafx.stage.Stage;
import javafx.scene.Scene;
import javafx.scene.paint.Color;
import javafx.scene.layout.BorderPane;
import javafx.scene.control.Menu;
import javafx.scene.control.MenuBar;
import javafx.scene.control.MenuItem;
import javafx.scene.control.TextField;


import java.io.FileWriter;
import java.io.IOException;
import java.time.format.DateTimeFormatter;
import java.time.LocalDateTime;
import java.util.Random;


public class MenuOption extends Application {
	
	public static void main(String[] args) {
		launch(args);
	}
	@SuppressWarnings("unused")
	@Override
	public void start(Stage primaryStage) {
		primaryStage.setTitle("Menu Guide");
		try {
			MenuBar menuBar = new MenuBar();
			Menu menu = new Menu("Menu");
		
			MenuItem m1 = new MenuItem("Date/Time");
			MenuItem m2 = new MenuItem("Log Text");
			MenuItem m3 = new MenuItem("Change Frame Color");
			MenuItem m4 = new MenuItem("Close");
		
			menu.getItems().add(m1);
			menu.getItems().add(m2);
			menu.getItems().add(m3);
			menu.getItems().add(m4);
		
			menuBar.getMenus().add(menu);
		
			TextField textField = new TextField();
			textField.setPrefWidth(500);
			textField.setPrefWidth(400);
		
			m1.setOnAction(event -> {
				LocalDateTime now = LocalDateTime.now();
				DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");
				textField.appendText(formatter.format(now) + "");
			});
		
			m2.setOnAction(event -> {
			try { 
				FileWriter writer = new FileWriter("log.txt", true);
				writer.write(textField.getText());
				writer.close();
			} catch (IOException e) {
				e.printStackTrace();
			}
			});
		
			m3.setOnAction(event -> {
			Random random = new Random();
			Color randomColor = Color.color(random.nextDouble(), 1.0, random.nextDouble());
			textField.setStyle("-fx-background-color: " + toHex(randomColor) + ";");	
			});
		
			m4.setOnAction(event -> {
			primaryStage.close();
			});
		
			BorderPane root = new BorderPane();
			root.setTop(menuBar);
			root.setCenter(textField);
		
			Scene scene = new Scene(root, 500, 300);
			primaryStage.setScene(scene);
			primaryStage.show(); 
			}
		
			private String toHex(Color color) {
				int r = (int) (Color.getRed() * 255);
				int g = (int) (Color.getGreen() * 255);
				int b = (int) (Color.getBlue() * 255); 
				return String.format("#%02X%02X%02X",r, g, b);
			}
	}

	




	

