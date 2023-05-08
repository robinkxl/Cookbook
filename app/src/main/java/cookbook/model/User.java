package cookbook.model;

import java.util.ArrayList;

/**
 * The User class.
 */
public class User {

  private int id;
  private String username;
  private String displayName;
  private ShoppingList shoppingList;

  /**
   * User Constructor.
   *
   * @param username the unique username of the user
   * @param displayName the display name of the user
   */
  public User(int id, String username, String displayName) {
    this.id = id;
    this.username = username;
    this.displayName = displayName;
    this.shoppingList = new ShoppingList();
  }

  /**
   * Modify the username of the user.
   *
   * @param username the new username
   */
  public void modifyUsername(String username) {
    this.username = username;
  }

  /**
   * Modify the display name of the user.
   *
   * @param displayName the new display name
   */
  public void modifyDisplayName(String displayName) {
    this.displayName = displayName;
  }

  /**
   * Get the username of the user.
   *
   * @return the username
   */
  public String getUsername() {
    return username;
  }

  /**
   * Get the display naem of the user.
   *
   * @return the display name
   */
  public String getDisplayName() {
    return displayName;
  }

  /**
   * Get the shopping list of the user.
   *
   * @return an arraylist with the ingredients from the shopping list
   */
  public ArrayList<Ingredient> getShoppingList() {
    return shoppingList.getIngredients();
  }

  /**
   * Add ingredients to the user's shopping list.
   *
   * @param ingredients an arraylist of ingredients
   */
  public void addIngredientsToShoppingList(ArrayList<Ingredient> ingredients) {
    for (Ingredient ingredient : ingredients) {
      shoppingList.addIngredient(ingredient);
    }
  }

  /**
   * Delete the user.
   */
  public void deleteUser() {
    // delete user from the db
  }

}
