package cookbook.controller;

import javafx.scene.Node;
import cookbook.view.RecipeView;
import cookbook.view.RecipeViewObserver;
import cookbook.view.View;
import cookbook.model.Recipe;
import cookbook.model.CookbookFacade;

/**
 * Controller for managing the detailed view of a recipe.
 */
public class RecipeController {

  private RecipeView recipeView;
  private Recipe recipe;
  private CookbookFacade model;

  public RecipeController(View view, CookbookFacade model) {
    this.model = model;
    this.recipeView = new RecipeView(view);
  }

  public void goToRecipe(Recipe recipe) {
    recipeView.display(recipe);
  }

}
