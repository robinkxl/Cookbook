package cookbook.view;

import cookbook.model.Recipe;

public interface ViewObserver {
    
  /**
   * Go to the home page.
   */
  void goToHomePage();

  /**
   * Go to the recipe browser.
   */
  void goToBrowser();

  /**
   * Go to the add recipe page.
   */
  void goToAddRecipe();

  /**
   * Go to the recipe page.
   *
   * @param recipe the chosen recipe
   */
  void goToRecipe(Recipe recipe);

}
