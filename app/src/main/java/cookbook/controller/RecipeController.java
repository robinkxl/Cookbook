package cookbook.controller;

import javafx.scene.Node;
import cookbook.view.RecipeView;
import cookbook.view.RecipeViewObserver;

import java.util.Arrays;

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

  public String getTitle() {
    return "Recipe for" + this.recipe.getName();
  }

  public Node getView() {
    return this.recipeView.getView();
  }

  public void handleBackToBrowserClicked() {
    this.controllerManager.showBrowserView();
  }


  @Override
  public void handleBackToHomeClicked() {
    this.controllerManager.showHomePageView();
  }
  @Override
  public void handleAddTag(String tag) {
      // Add the tag to the Recipe object
      recipe.getTags().add(tag);

      // Update the RecipeView
      recipeView.updateTags(recipe.getTags());
  }

  @Override
  public void handleAddComment(String comment) {
      // Add the comment to the Recipe object
      String currentComments = recipe.getComments();
      String updatedComments = currentComments.isEmpty() ? comment : currentComments + "\n" + comment;
      recipe.setComments(updatedComments);

      // Update the RecipeView
      recipeView.updateComments(comment);
  }
  
}
