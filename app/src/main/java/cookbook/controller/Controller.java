package cookbook.controller;

import cookbook.view.View;
import cookbook.view.ViewObserver;
import cookbook.model.Recipe;
import cookbook.model.CookbookFacade;
import cookbook.database.Database;

/**
 * The Main controller.
 * Manages the model, view, and all the other controllers.
 */
public class Controller implements ViewObserver {

  private View view;
  private CookbookFacade model;
  private Database database;
  private HomePageController homePage;
  private BrowserController browser;
  private RecipeController recipeViewer;
  private AddRecipeController addRecipe;

  /**
   * Controller Constructor.
   *
   * @param view the cookbook's main view
   * @param model the cookbook's model
   * @param database the cookbook's database
   */
  public Controller(View view, CookbookFacade model, Database database) {
    // Initialize view, model, and database
    this.view = view;
    this.model = model;
    this.database = database;

    // Set controller as an observer of the view
    view.setObserver(this);

    // Initialize controllers
    this.homePage = new HomePageController(view, model);
    this.browser = new BrowserController(view, model);
    this.recipeViewer = new RecipeController(view, model);
    this.addRecipe = new AddRecipeController(view, model);
  }

  public void runCookbook() {
    // Animation & login

    // Load data from the database
    model.setRecipes(database.loadAllRecipes());

    // Home Page
    goToHomePage();

    // Quit
    // quitCookbook();
  }

  @Override
  public void goToHomePage() {
    homePage.displayView();
  }

  @Override
  public void goToBrowser() {
    browser.displayView();
  }

  @Override
  public void goToRecipe(Recipe recipe) {
    recipeViewer.displayView(recipe);
  }

  @Override
  public void goToAddRecipe() {
    addRecipe.displayView();
  }

  public void quitCookbook() {
    // put stuff back to the database
    view.closeView();
    System.exit(0);
  }

}
