package cookbook.controller;

import javafx.scene.Node;
import cookbook.view.RecipeView;
import cookbook.view.RecipeViewObserver;


import cookbook.model.Recipe;

public class RecipeController implements RecipeViewObserver, BaseController {
  private ControllerManager controllerManager;
  private RecipeView recipeView;
  private Recipe recipe;
  

  public RecipeController(ControllerManager controllerManager, Recipe recipe) {
    this.controllerManager = controllerManager;
    this.recipe = recipe;
    this.recipeView = new RecipeView(recipe);
    this.recipeView.setObserver(this);
  }

  public void setRecipe(Recipe recipe) {
    this.recipe = recipe;
    this.recipeView.setRecipe(recipe);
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


  @Override
  public void handleBackToHomeClicked() {
    this.controllerManager.showHomePageView();
  }


  
}
