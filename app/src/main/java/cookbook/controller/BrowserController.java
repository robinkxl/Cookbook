package cookbook.controller;

import javafx.collections.ObservableList;
import javafx.scene.Node;
import java.util.ArrayList;
import java.util.Arrays;
import cookbook.model.Recipe;
import cookbook.view.BrowserView;
import cookbook.view.BrowserViewObserver;

/**
 * Controller for managing the browsing of recipes.
 */
public class BrowserController implements BrowserViewObserver, BaseController {

  private ControllerManager controllerManager;
  private BrowserView browserView;
  private ArrayList<Recipe> recipes;

  /**
   * Browser Controller Constructor.
   *
   * @param controllerManager the main controller (used to navigate to other controllers)
   */
  public BrowserController(ControllerManager controllerManager) {
    // initialize attributes
    this.controllerManager = controllerManager;
    recipes = this.controllerManager.getCookbook().getRecipes();
    this.browserView = new BrowserView(recipes);

    // become an observer of the browser's view.
    this.browserView.setObserver(this);
  }

  /**
   * Add the main controller as an attribute.
   *
   * @param manager the main controller
   */
  public void setControllerManager(ControllerManager manager) {
    this.controllerManager = manager;
}

  public String getTitle() {
    return "Recipe Browser";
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
    this.controllerManager.showRecipeView();
  }

  @Override
  public void handleSearch(String searchTextByName, String searchTextByIngredient, ObservableList<String> selectedTags) {

    ArrayList<Recipe> searchResults = new ArrayList<>();
    selectedTags = browserView.getSelectedTags();

    ArrayList<Recipe> nameSearchResults = new ArrayList<>();
    ArrayList<Recipe> ingredientSearchResults = new ArrayList<>();

    if (!searchTextByName.isEmpty()) {
        String[] names = searchTextByName.split(" ");
        ArrayList<String> nameList = new ArrayList<>(Arrays.asList(names));
        nameSearchResults.addAll(this.controllerManager.getCookbook().getRecipesWithName(nameList));
    }

    if (!searchTextByIngredient.isEmpty()) {
        String[] ingredients = searchTextByIngredient.split(" ");
        ArrayList<String> ingredientList = new ArrayList<>(Arrays.asList(ingredients));
        ingredientSearchResults.addAll(this.controllerManager.getCookbook().getRecipesWithIngredients(ingredientList));
    }

    if (!searchTextByName.isEmpty() && !searchTextByIngredient.isEmpty()) {
        for (Recipe recipe : nameSearchResults) {
            if (ingredientSearchResults.contains(recipe)) {
                searchResults.add(recipe);
            }
        }
    } else if (!searchTextByName.isEmpty()) {
        searchResults.addAll(nameSearchResults);
    } else if (!searchTextByIngredient.isEmpty()) {
        searchResults.addAll(ingredientSearchResults);
    } else {
        searchResults.addAll(this.controllerManager.getCookbook().getRecipes());
    }

    ArrayList<Recipe> filteredResults = new ArrayList<>();
    ArrayList<String> selectedTagList = new ArrayList<>(selectedTags);


    ArrayList<Recipe> recipeWithSelectedTags = this.controllerManager.getCookbook().getRecipesWithTags(selectedTagList);

    if (!selectedTags.isEmpty()) {
      for (Recipe recipe : searchResults) {
        if (recipeWithSelectedTags.contains(recipe)) {
          filteredResults.add(recipe);
        }
      }
    } else {
      filteredResults.addAll(searchResults);
    }
    updateDisplayedRecipes(filteredResults);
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
