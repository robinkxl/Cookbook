package cookbook.controller;

import javafx.scene.Node;
import cookbook.view.RecipeView;
import cookbook.model.Recipe;

/**
 * Controller for managing the detailed view of a recipe.
 */
public class RecipeController implements BaseController {

  private ControllerManager controllerManager;
  private RecipeView recipeView;
  private Recipe recipe;
  
  /**
   * Recipe Controller Constructor.
   *
   * @param controllerManager the main controller (used to navigate to other controllers)
   */
  public RecipeController(ControllerManager controllerManager) {
    this.controllerManager = controllerManager;
    this.recipe = this.controllerManager.getCookbook().getRecipes().get(0);
    this.recipeView = new RecipeView(this, recipe);
  }

  public String getTitle() {
    return "Recipe for" + this.recipe.getName();
  }

  public Node getView() {
    return this.recipeView.getView();
  }

  /**
   * Go back to the Home Page.
   */
  public void handleBackToBrowserClicked() {
    this.controllerManager.showBrowserView();
  }
  
}
