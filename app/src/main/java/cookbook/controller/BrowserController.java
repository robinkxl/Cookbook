package cookbook.controller;

import javafx.collections.ObservableList;
import javafx.scene.Node;
import java.util.ArrayList;
import java.util.Arrays;
import cookbook.model.Recipe;
import cookbook.model.CookbookFacade;
import cookbook.view.BrowserView;
import cookbook.view.BrowserViewObserver;

/**
 * Controller for managing the browsing of recipes.
 */
public class BrowserController implements BrowserViewObserver, BaseController {

  private ControllerManager controllerManager;
  private ArrayList<Recipe> recipes;
  private BrowserView browserView;
  private CookbookFacade model;

  /**
   * Browser Controller Constructor.
   *
   * @param controllerManager the main controller (used to navigate to other controllers)
   */
  public BrowserController(ControllerManager controllerManager, CookbookFacade model) {
    // initialize attributes
    this.controllerManager = controllerManager;
    recipes = this.controllerManager.getCookbook().getRecipes();
    this.browserView = new BrowserView(recipes);
    this.browserView.setObserver(this);
    this.model = model;
  }

  /**
   * Add the main controller as an attribute.
   *
   * @param manager the main controller
   */
  public void setControllerManager(ControllerManager manager) {
    this.controllerManager = manager;
}


  public Node getView() {
    return this.browserView.getView();
  }

  /**
   * Display the recipe browser.
   */
  public void handleBrowseRecipesClicked() {
    this.controllerManager.showBrowserView();
  }

  @Override
  public void handleBackToHomeClicked() {
    this.browserView.resetSearchInputs();
    updateDisplayedRecipes(recipes);
    this.controllerManager.showHomePageView();
  }

  @Override
  public void handleGoToRecipeClicked(Recipe recipe) {
    this.controllerManager.showRecipeView(recipe);
  }

  @Override
  public void handleSearch(String searchTextByName, String searchTextByIngredient, ObservableList<String> selectedTags) {
    // Convert keywords string into an arraylist
    ArrayList<String> keywords = new ArrayList<>();
    if (!searchTextByName.isEmpty()) {
        keywords.addAll(Arrays.asList(searchTextByName.split(" ")));
    }

    // Convert ingredients string into an arraylist
    ArrayList<String> ingredients = new ArrayList<>();
    if (!searchTextByIngredient.isEmpty()) {
        ingredients.addAll(Arrays.asList(searchTextByIngredient.split(" ")));
    }

    // Convert tags observable list into an arraylist
    ArrayList<String> tags = new ArrayList<>(selectedTags);

    // Apply the filters and display the filtered recipes
    browserView.displayRecipes(model.getRecipesWithFilters(keywords, ingredients, tags));
  }

  /**
   * Update recipes with the new filters.
   */
  public void updateDisplayedRecipes(ArrayList<Recipe> filteredResults) {
    this.browserView.displayRecipes(filteredResults);
  }

  public void updateRecipeList(ArrayList<Recipe> updatedRecipeList) {
    browserView.updateRecipeList(updatedRecipeList);
  }

}
