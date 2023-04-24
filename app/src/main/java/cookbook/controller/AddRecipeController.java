package cookbook.controller;

import javafx.scene.Node;
import java.util.ArrayList;
import cookbook.model.Recipe;
import cookbook.model.CookbookFacade;
import cookbook.view.AddRecipeView;
import cookbook.view.AddRecipeViewObserver;
import cookbook.view.View;

/**
 * Controller for managing adding a new recipe to the cookbook.
 */
public class AddRecipeController implements AddRecipeViewObserver {

  private AddRecipeView addRecipeView;
  private CookbookFacade model;

  public AddRecipeController(View view, CookbookFacade model) {
    this.model = model;
    this.addRecipeView = new AddRecipeView(view);
    this.addRecipeView.setObserver(this);
  }

  public void goToAddRecipe() {
    addRecipeView.display();
  }

  @Override
  public void handleSaveRecipeClicked(String[] recipeData, 
      ArrayList<String[]> ingredientsData, ArrayList<String> tagsData) {
    Recipe recipe = new Recipe(recipeData[0], recipeData[1], 
        recipeData[2], ingredientsData, tagsData);
    model.addRecipe(recipe);
  }
}
