package cookbook.controller;

import cookbook.view.View;
import cookbook.model.CookbookFacade;
import cookbook.database.Database;

public class Controller {

  private View view;
  private CookbookFacade model;
  private Database database;
  private HomePageController homePage;

  /**
   * Controller Constructor.
   *
   * @param view the cookbook's main view
   * @param model the cookbook's model
   * @param database the cookbook's database
   */
  public Controller(View view, CookbookFacade model, Database database) {
    // Initialize model, and database
    this.view = view;
    this.model = model;
    this.database = database;

    // Initialize the home page controller
    homePage = new HomePageController(view, model);
  }

  public void runCookbook() {
    // Animation & login

    // Load data from the database
    model.setRecipes(database.loadAllRecipes());

    // Home Page
    homePage.goToHomePage();

    // Quit
    quitCookbook();

  }

  public void quitCookbook() {
    // put stuff back to the database
    view.closeView();
    System.exit(0);
  }

}
