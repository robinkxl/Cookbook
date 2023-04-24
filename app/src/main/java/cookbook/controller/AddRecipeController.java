package cookbook.controller;

import javafx.scene.Node;
import java.util.ArrayList;
import cookbook.model.Recipe;
import cookbook.view.AddRecipeView;
import cookbook.view.AddRecipeViewObserver;

/**
 * Controller for managing adding a new recipe to the cookbook.
 */
public class AddRecipeController implements BaseController, AddRecipeViewObserver {
  private AddRecipeView addRecipeView;
  private ControllerManager controllerManager; 

  /**
   * Add Recipe Controller Constructor.
   *
   * @param controllerManager the main controller (used to navigate to other controllers)
   */
  public AddRecipeController(ControllerManager controllerManager) {
    this.controllerManager = controllerManager; 
    this.addRecipeView = new AddRecipeView();
    this.addRecipeView.setObserver(this);
  }

  public String getTitle() {
    return "Add Recipe";
  }

  public Node getView() {
    return this.addRecipeView.getView();
  }

  // Implement the AddRecipeViewObserver methods
  @Override
  public void handleBackToBrowserClicked() {
    controllerManager.showBrowserView(); 
  }

  @Override
  public void handleSaveRecipeClicked(String[] recipeData, 
      ArrayList<String[]> ingredientsData, ArrayList<String> tagsData) {
    
    System.out.println("handleSaveRecipeClicked called");
    Recipe recipe = new Recipe(recipeData[0], recipeData[1], 
        recipeData[2], ingredientsData, tagsData);
    controllerManager.getCookbook().addRecipe(recipe); 
    controllerManager.updateBrowserView();
    controllerManager.showBrowserView(); 
  }
}
