package cookbook.controller;

import javafx.collections.ObservableList;
import javafx.scene.Node;
import java.util.ArrayList;
import java.util.Arrays;
import cookbook.model.Recipe;
import cookbook.model.CookbookFacade;
import cookbook.view.BrowserView;
import cookbook.view.BrowserViewObserver;
import cookbook.view.View;

/**
 * Controller for managing the browsing of recipes.
 */
public class BrowserController implements BrowserViewObserver {

  private BrowserView browserView;
  private CookbookFacade model;

  /**
   * Browser Controller Constructor.
   *
   * @param view the main view
   * @param model the facade to the model
   */
  public BrowserController(View view, CookbookFacade model) {
    // initialize attributes
    this.browserView = new BrowserView(view);
    this.model = model;

    // become an observer of the browser's view.
    this.browserView.setObserver(this);
  }

  public void displayView() {
    browserView.display(model.getRecipes());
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

}
