package cookbook.view;

import javafx.application.Application;
import javafx.scene.Node;
import javafx.stage.Stage;
import javafx.scene.Scene;
import javafx.scene.layout.BorderPane;
import cookbook.model.Recipe;

public class View {

  private Stage primaryStage;
  private BorderPane root;
  private ViewObserver observer;
  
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
  }

  public void setObserver(ViewObserver observer) {
    this.observer = observer;
  }

  /**
   * Display the view and set the title of the stage.
   *
   * @param view the view to display
   * @param title the title of the stage
   */
  public void display(BorderPane view, String title) {
    primaryStage.setTitle("Cookbook " + title);   
    root.setTop(view.getTop());
    root.setCenter(view.getCenter());
    Scene scene = new Scene(root);
    this.primaryStage.setScene(scene);
    this.primaryStage.show();
  }

  /**
   * Go to the home page from any view.
   */
  public void goToHomePage() {
    observer.goToHomePage();
  }

  /**
   * Go to the recipe browser from any view.
   */
  public void goToBrowser() {
    observer.goToBrowser();
  }

  /**
   * Go to the add recipe page from any view.
   */
  public void goToAddRecipe() {
    observer.goToAddRecipe();
  }

  /**
   * Go to the recipe page from any view.
   *
   * @param recipe the chosen recipe
   */
  public void goToRecipe(Recipe recipe) {
    observer.goToRecipe(recipe);
  }

  /**
   * Close the primary stage of the view.
   */
  public void closeView() {
    primaryStage.close();
  }

}
