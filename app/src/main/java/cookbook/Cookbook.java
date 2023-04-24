package cookbook;

import javafx.application.Application;
import javafx.stage.Stage;
import cookbook.view.View;
import cookbook.model.CookbookFacade;
import cookbook.database.Database;
import cookbook.controller.Controller;

//Main class and entry point for the JavaFX application
public class Cookbook extends Application {

    @Override
    public void start(Stage primaryStage) throws Exception {
      // Init controller manager to manage the user interface
      View view = new View(primaryStage);
      CookbookFacade model = new CookbookFacade();
      Database database = new Database();
      Controller controller = new Controller(view, model, database);

      controller.runCookbook();
    }

    /**
     * @param args the command line arguments
     */
    public static void main(String args[]) {
        // Init UI
        launch(args);
    }
}