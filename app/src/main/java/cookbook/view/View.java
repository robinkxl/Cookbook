package cookbook.view;

import javafx.application.Application;
import javafx.scene.Node;
import javafx.stage.Stage;
import javafx.scene.Scene;
import javafx.scene.layout.BorderPane;

public class View {

  private Stage primaryStage;
  private BorderPane root;
  
  /**
   * View Constructor.
   *
   * @param primaryStage the view's main stage
   */
  public View(Stage primaryStage) {
    // Initialize the view's main stage
    this.primaryStage = primaryStage;

    // Initialize the border pane
    this.root = new BorderPane();

    // Initialize the scene
    Scene scene = new Scene(this.root, 1024.0, 768.0);
    this.primaryStage.setScene(scene);
    this.primaryStage.show();
  }

  /**
   * Display the view and set the title of the stage.
   *
   * @param view the view to display
   * @param title the title of the stage
   */
  public void display(BorderPane view, String title) {
    primaryStage.setTitle("Cookbook " + title);   
    root.setCenter(view.getCenter());
    Scene scene = new Scene(root);
    this.primaryStage.setScene(scene);
    this.primaryStage.show();
  }

  /**
   * Close the primary stage of the view.
   */
  public void closeView() {
    primaryStage.close();
  }

}
