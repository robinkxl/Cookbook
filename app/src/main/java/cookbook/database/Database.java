package cookbook.database;

import cookbook.model.Dinner;
import cookbook.model.Recipe;
import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.time.DayOfWeek;
import java.time.LocalDate;
import java.time.temporal.TemporalAdjusters;
import java.util.ArrayList;
import java.util.List;
import java.util.Arrays;


/**
 * Handler for the database connection.
 */
public class Database {
  private Connection connection;

  /**
   * Database Constructor.
   * Opes the connection with the database.
   */
  public Database() {
    try {
      connection = DriverManager.getConnection(
        "jdbc:mysql://localhost/cookbook?user=root&password=12345678&useSSL=false");
    } catch (SQLException e) {
      System.out.println(e.getMessage());
    }
  }
    
  /**
   * Get the connection with the database.
   */
  public Connection getConnection() {
    return connection;
  }


  /**
   * Check if the username exists in the database.
   */
  public boolean checkIfUserNameExists(String userName) {
    try (
        PreparedStatement stmt = connection.prepareStatement(
            "SELECT * FROM users WHERE username = ?"
        )
    ) {
      stmt.setString(1, userName);
      ResultSet rs = stmt.executeQuery();
      
      // If there is a record in the result set, then the username exists
      if (rs.next()) {
        return true;
      }
    } catch (SQLException e) {
      System.out.println(e.getMessage());
    }
    // If there is no record in the result set or an exception occurs, the username does not exist
    return false;
  }

  /**
   *  list all users in the database.
   */
  public List<String> listAllUsers() {
    List<String> users = new ArrayList<>();
    try (
        Statement stmt = connection.createStatement();
        ResultSet rs = stmt.executeQuery("SELECT username FROM users")
    ) {
      while (rs.next()) {
        users.add(rs.getString("username"));
      }
    } catch (SQLException e) {
      System.out.println(e.getMessage());
    }
    return users;
  }

  /**
   * Add a new user to the database.
   * true if the user was added, false otherwise.
   * used by the admin.
   */
  public boolean addUser(String userName) {
    if (checkIfUserNameExists(userName)) {
      return false;
    }
    try (
        PreparedStatement stmt = connection.prepareStatement(
            "INSERT INTO users (username, password_hash, displayname) VALUES (?, ?, ?)"
        )
    ) {
      stmt.setString(1, userName);
      stmt.setString(2, "");
      stmt.setString(3, "");
      int rowsAffected = stmt.executeUpdate();
      return rowsAffected == 1;
    } catch (SQLException e) {
      System.out.println(e.getMessage());
      return false;
    }
  }

  /**
   * Delete a user from the database.
   * used by the admin.
   */
  public boolean deleteUser(String userName) {
    try (
        PreparedStatement stmt = connection.prepareStatement(
            "DELETE FROM users WHERE username = ?"
        )
    ) {
      stmt.setString(1, userName);
      int rowsAffected = stmt.executeUpdate();
      return rowsAffected == 1;
    } catch (SQLException e) {
      System.out.println(e.getMessage());
      return false;
    }
  }
  
  /**
   * Sign up a new user in the database.
   */
  public boolean userSignUp(String userName, String password, String displayName) {
    try (
        PreparedStatement stmt = connection.prepareStatement(
            "INSERT INTO users (username, password_hash, displayname ) VALUES (?, ?, ?)"
        )
    ) {
      stmt.setString(1, userName);
      stmt.setString(2, hashPassword(password));
      stmt.setString(3, displayName);
      stmt.executeUpdate();
      return true;
    } catch (SQLException e) {
      System.out.println(e.getMessage());
    }
    return false;
  }

  /**
   * User logs in to the application.
   */
  public boolean userLogin(String userName, String password) {
    try (
        PreparedStatement stmt = connection.prepareStatement(
            "SELECT * FROM users WHERE username = ? AND password_hash = ?"
        )
    ) {
      stmt.setString(1, userName);
      stmt.setString(2, hashPassword(password));
      ResultSet rs = stmt.executeQuery();
      if (rs.next()) {
        return true;
      }
    } catch (SQLException e) {
      System.out.println(e.getMessage());
    }
    return false;
  }

  /**
   * Get the user id.
   */
  public int getUserId(String userName) {
    try (
        PreparedStatement stmt = connection.prepareStatement(
            "SELECT id FROM users WHERE username = ?"
        )
    ) {
      stmt.setString(1, userName);
      ResultSet rs = stmt.executeQuery();
      if (rs.next()) {
        return rs.getInt("id");
      }
    } catch (SQLException e) {
      System.out.println(e.getMessage());
    }
    return -1;
  }


  /**
   * Get the display name of the user.
   */
  public String getUserDisplayName(String userName) {
    try (
        PreparedStatement stmt = connection.prepareStatement(
            "SELECT displayname FROM users WHERE username = ?"
        )
    ) {
      stmt.setString(1, userName);
      ResultSet rs = stmt.executeQuery();
      if (rs.next()) {
        return rs.getString("displayname");
      }
    } catch (SQLException e) {
      System.out.println(e.getMessage());
    }
    return null;
  }

  /**
   * Method to hash the password.
   */
  public static String hashPassword(String password) {
    try {
      // Create a MessageDigest instance for SHA-256
      MessageDigest messageDigest = MessageDigest.getInstance("SHA-256");

      // Hash the password as bytes
      byte[] passwordBytes = password.getBytes(StandardCharsets.UTF_8);
      byte[] hashedBytes = messageDigest.digest(passwordBytes);

      // Convert the hashed bytes to a hexadecimal string
      StringBuilder hexString = new StringBuilder();
      for (byte b : hashedBytes) {
        hexString.append(String.format("%02x", b));
      }

      // Return the hashed password as a hexadecimal string
      return hexString.toString();
    } catch (NoSuchAlgorithmException e) {
      // Handle the exception if the hashing algorithm is not supported
      throw new RuntimeException("SHA-256 is not supported", e);
    }
  }

  /**
   * Save a recipe to the database and associate tags with the recipe.
   */
  public boolean saveRecipeToDatabase(String[] recipe, ArrayList<String[]> ingredients, ArrayList<String> tags,
      String userName) {
    try {
      // Get the user id
      int userId = getUserId(userName);
      // Insert the recipe into the recipes table
      String query = "INSERT INTO recipes (name, description, instructions) VALUES (?, ?, ?)";
      try (PreparedStatement statement = connection.prepareStatement(query, Statement.RETURN_GENERATED_KEYS)) {
        statement.setString(1, recipe[0]); // name
        statement.setString(2, recipe[1]); // description
        statement.setString(3, recipe[2]); // instructions
        statement.executeUpdate();
        ResultSet generatedKeys = statement.getGeneratedKeys();
        if (generatedKeys.next()) {
          int recipeId = generatedKeys.getInt(1);

          // Insert ingredients into the ingredients table
          for (String[] ingredient : ingredients) {
            String name = ingredient[0];
            String quantity = ingredient[1];
            String measurementUnit = ingredient[2];
            insertIngredient(recipeId, name, quantity, measurementUnit);
          }

          // Define the predefined tags
          List<String> predefinedTags = Arrays.asList("vegan", "vegetarian", "lactose free",
              "gluten free", "starter", "main course", "dessert and sweets");

          // Add tags to the database
          for (String tag : tags) {
            int tagId = getTagId(tag);
            if (tagId == -1) {
              // If the tag doesn't exist, insert it into the tags table
              tagId = insertTag(tag);
            }
            // If the tag is a predefined tag, insert it into the recipe_tags table,
            // otherwise insert it into the PersonalTags table
            if (predefinedTags.contains(tag.toLowerCase())) {
              insertRecipeTag(recipeId, tagId);
            } else {
              insertPersonalTag(userId, recipeId, tagId);
            }
          }
          return true;
        }
      }
    } catch (SQLException e) {
      System.out.println("Error while saving recipe to the database: " + e.getMessage());
    }
    return false;
  }

  /**
   * Insert an ingredient into the ingredients table and associate it with a
   * recipe.
   */
  /**
   * Insert an ingredient into the ingredients table and associate it with a
   * recipe.
   */
  private void insertIngredient(int recipeId, String name, String quantity, String measurementUnit) {
    try {
      String query = "INSERT INTO ingredients (recipe_id, name, quantity, measurementUnit) VALUES (?, ?, ?, ?)";
      try (PreparedStatement statement = connection.prepareStatement(query)) {
        statement.setInt(1, recipeId); // recipe_id
        statement.setString(2, name); // name
        statement.setString(3, quantity); // quantity
        statement.setString(4, measurementUnit); // measurementUnit
        statement.executeUpdate();
      }
    } catch (SQLException e) {
      System.out.println("Error while inserting ingredient into the database: " + e.getMessage());
    }
  }

  /**
   * Load recipes from the database and return arraylist of Recipe (from model) objects.
   */
  public ArrayList<Recipe> loadAllRecipes(String userName) {
    ArrayList<Recipe> recipes = new ArrayList<>();     
    try (
        PreparedStatement stmt = connection.prepareStatement(
            "SELECT r.id, r.name, r.description, r.instructions FROM recipes r")) {
      ResultSet rs = stmt.executeQuery();
      while (rs.next()) {
        Integer recipeId = rs.getInt(1);
        String name = rs.getString(2);
        String description = rs.getString(3);
        String instructions = rs.getString(4);

        // load ingredients and tags
        ArrayList<String[]> ingredients = loadIngredientsForRecipe(recipeId);
        ArrayList<String> tags = loadTagsForRecipe(recipeId, userName);

        // create the recipe objects with ingredients and tags
        Recipe recipe = new Recipe(name, description, instructions, ingredients, tags);
        recipes.add(recipe);
      }
      rs.close();
    } catch (SQLException e) {
      System.out.println(e.getMessage());
    }
    return recipes;
  }
    
  /**
  * Load the ingredients of recipes from the database and 
  * return them in an arraylist of string arrays.
  */
  private ArrayList<String[]> loadIngredientsForRecipe(int recipeId) {
    ArrayList<String[]> ingredients = new ArrayList<>();
    
    try (
        PreparedStatement stmt = connection.prepareStatement(
              "SELECT i.name, i.quantity, i.measurementUnit "
                + "FROM ingredients i "
                + "WHERE i.recipe_id = ?")) {
      stmt.setInt(1, recipeId);
      ResultSet rs = stmt.executeQuery();
    
      while (rs.next()) {
        String ingredientName = rs.getString(1);
        String quantity = rs.getString(2);
        String measurementUnit = rs.getString(3);
        ingredients.add(new String[]{ingredientName, quantity, measurementUnit});
      }
    
      rs.close();
    } catch (SQLException e) {
      System.out.println(e.getMessage());
    }
    return ingredients;
  }


  /**
   * Load the tags of recipes from the database and return them in an arraylist of String Objects.
   */
  private ArrayList<String> loadTagsForRecipe(int recipeId, String username) {
    ArrayList<String> tags = new ArrayList<>();
    try {
      int userId = getUserId(username);
      
      // Fetch tags from recipe_tags table
      String query = "SELECT name FROM tags INNER JOIN recipe_tags ON tags.id = recipe_tags.tag_id WHERE recipe_tags.recipe_id = ?";
      try (PreparedStatement statement = connection.prepareStatement(query)) {
        statement.setInt(1, recipeId);
        ResultSet resultSet = statement.executeQuery();
        while (resultSet.next()) {
          tags.add(resultSet.getString("name"));
        }
      }
  
      // Fetch personal tags for the given username from PersonalTags table
      query = "SELECT name FROM tags INNER JOIN PersonalTags ON tags.id = PersonalTags.tag_id WHERE PersonalTags.recipe_id = ? AND PersonalTags.user_id = ?";
      try (PreparedStatement statement = connection.prepareStatement(query)) {
        statement.setInt(1, recipeId);
        statement.setInt(2, userId);
        ResultSet resultSet = statement.executeQuery();
        while (resultSet.next()) {
          tags.add(resultSet.getString("name"));
        }
      }
  
    } catch (SQLException e) {
      e.printStackTrace();
    }
    return tags;
  }
    
  /**
   * Load recipes from the database and return arraylist of Recipe (from model) objects.
   */
  public void updateTagToDatabase(ArrayList<String> tags, String recipeName, String userName) {
    try {
      // Get the user and recipe IDs
      int userId = getUserId(userName);
      int recipeId = getRecipeId(recipeName);

      // Delete existing personal tags for the user and recipe
      deletePersonalTags(userId, recipeId);

      // Define the predefined tags
      List<String> predefinedTags = Arrays.asList("vegan", "vegetarian", "lactose free",
              "gluten free", "starter", "main course", "dessert and sweets");

      // Add new personal tags to the database
      for (String tag : tags) {
        int tagId = getTagId(tag);
        if (tagId == -1) {
          // If the tag doesn't exist, insert it into the tags table
          tagId = insertTag(tag);
        }
        // If the tag is a predefined tag, insert it into the recipe_tags table, 
        //otherwise insert it into the PersonalTags table
        if (predefinedTags.contains(tag.toLowerCase())) {
          insertRecipeTag(recipeId, tagId);
        } else {
          insertPersonalTag(userId, recipeId, tagId);
        }
      }
    } catch (SQLException e) {
      e.printStackTrace();
    }
  }
  
  

  private int getRecipeId(String recipeName) throws SQLException {
    String query = "SELECT id FROM recipes WHERE name = ?";
    try (PreparedStatement statement = connection.prepareStatement(query)) {
      statement.setString(1, recipeName);
      ResultSet resultSet = statement.executeQuery();
      return resultSet.next() ? resultSet.getInt("id") : -1;
    } catch (SQLException e) {
      System.out.println("Error while getting recipe id: " + e.getMessage());
      return -1;
    }
  }

  private int getTagId(String tagName) throws SQLException {
    String query = "SELECT id FROM tags WHERE name = ?";
    try (PreparedStatement statement = connection.prepareStatement(query)) {
      statement.setString(1, tagName);
      ResultSet resultSet = statement.executeQuery();
      return resultSet.next() ? resultSet.getInt("id") : -1;
    } catch (SQLException e) {
      System.out.println("Error while getting tag id: " + e.getMessage());
      return -1;
    }
  }

  private int insertTag(String tagName) throws SQLException {
    String query = "INSERT IGNORE INTO tags (name) VALUES (?)";
    try (PreparedStatement statement = connection.prepareStatement(query, Statement.RETURN_GENERATED_KEYS)) {
      statement.setString(1, tagName);
      statement.executeUpdate();
      ResultSet generatedKeys = statement.getGeneratedKeys();
      return generatedKeys.next() ? generatedKeys.getInt(1) : -1;
    }
  }

  private void deletePersonalTags(int userId, int recipeId) throws SQLException {
    String query = "DELETE FROM PersonalTags WHERE user_id = ? AND recipe_id = ?";
    try (PreparedStatement statement = connection.prepareStatement(query)) {
      statement.setInt(1, userId);
      statement.setInt(2, recipeId);
      statement.executeUpdate();
    } catch (SQLException e) {
      System.out.println("Error while deleting personal tags: " + e.getMessage());
    }
  }

  private void insertPersonalTag(int userId, int recipeId, int tagId) throws SQLException {
    String query = "INSERT IGNORE INTO PersonalTags (user_id, recipe_id, tag_id) VALUES (?, ?, ?)";
    try (PreparedStatement statement = connection.prepareStatement(query)) {
      statement.setInt(1, userId);
      statement.setInt(2, recipeId);
      statement.setInt(3, tagId);
      statement.executeUpdate();
    } catch (SQLException e) {
      System.out.println("Error while inserting personal tag: " + e.getMessage());
    }
  }

  private void insertRecipeTag(int recipeId, int tagId) throws SQLException {
    String query = "INSERT IGNORE INTO recipe_tags (recipe_id, tag_id) VALUES (?, ?)";
    try (PreparedStatement statement = connection.prepareStatement(query)) {
      statement.setInt(1, recipeId);
      statement.setInt(2, tagId);
      statement.executeUpdate();
    } catch (SQLException e) {
      System.out.println("Error while inserting recipe tag: " + e.getMessage());
    }
  }

  /**
   * Get the private tags for the given user.
   */
  public ArrayList<String> getPrivateTagsForUser(String username) {
    ArrayList<String> privateTags = new ArrayList<>();
    int userId = getUserId(username);
    try {
      String query = "SELECT DISTINCT tags.name FROM tags INNER JOIN PersonalTags ON tags.id = PersonalTags.tag_id WHERE PersonalTags.user_id = ?";
      try (PreparedStatement statement = connection.prepareStatement(query)) {
        statement.setInt(1, userId);
        ResultSet resultSet = statement.executeQuery();
        while (resultSet.next()) {
          privateTags.add(resultSet.getString("name"));
        }
      }
    } catch (SQLException e) {
      e.printStackTrace();
    }
    return privateTags;
  }

  /**
   * Get the predefined tags for the given recipe.
   */
  public ArrayList<Recipe> getFavoriteRecipes(String userName) {
    ArrayList<Recipe> favoriteRecipes = new ArrayList<>();
    int userId = getUserId(userName);
    try (
        PreparedStatement stmt = connection.prepareStatement(
            "SELECT r.id, r.name, r.description, r.instructions FROM recipes r " 
            + "INNER JOIN favorites f ON r.id = f.recipe_id " 
            + "WHERE f.user_id = ?"
        )
    ) {
      stmt.setInt(1, userId);
      ResultSet rs = stmt.executeQuery();
      while (rs.next()) {
        Integer recipeId = rs.getInt(1);
        String name = rs.getString(2);
        String description = rs.getString(3);
        String instructions = rs.getString(4);

        ArrayList<String[]> ingredients = loadIngredientsForRecipe(recipeId);
        ArrayList<String> tags = loadTagsForRecipe(recipeId, userName);

        Recipe recipe = new Recipe(name, description, instructions, ingredients, tags);
        favoriteRecipes.add(recipe);
      }
      rs.close();
    } catch (SQLException e) {
      System.out.println(e.getMessage());
    }
    return favoriteRecipes;
  }

  /**
    * add Recipe To Favorites method.
    */
  public boolean addRecipeToFavorites(String userName, Recipe recipe) throws SQLException {
    int userId = getUserId(userName);
    int recipeId = getRecipeId(recipe.getName());

    if (userId == -1 || recipeId == -1) {
      return false;
    }

    try (
        PreparedStatement stmt = connection.prepareStatement(
            "INSERT INTO favorites (user_id, recipe_id) VALUES (?, ?)"
        )
    ) {
      stmt.setInt(1, userId);
      stmt.setInt(2, recipeId);
      stmt.executeUpdate();
      return true;
    } catch (SQLException e) {
      System.out.println(e.getMessage());
    }
    return false;
  }

  /**
    * remove Recipe From Favorites method.
    */
  public boolean removeRecipeFromFavorites(String userName, Recipe recipe) throws SQLException {
    int userId = getUserId(userName);
    int recipeId = getRecipeId(recipe.getName());

    if (userId == -1 || recipeId == -1) {
      return false;
    }

    try (
        PreparedStatement stmt = connection.prepareStatement(
            "DELETE FROM favorites WHERE user_id = ? AND recipe_id = ?"
        )
    ) {
      stmt.setInt(1, userId);
      stmt.setInt(2, recipeId);
      stmt.executeUpdate();
      return true;
    } catch (SQLException e) {
      System.out.println(e.getMessage());
    }
    return false;
  }

  /**
    * is Recipe Favorite method.
    */
  public boolean isRecipeFavorite(String userName, Recipe recipe) throws SQLException {
    int userId = getUserId(userName);
    int recipeId = getRecipeId(recipe.getName());

    if (userId == -1 || recipeId == -1) {
      return false;
    }

    try (
        PreparedStatement stmt = connection.prepareStatement(
            "SELECT * FROM favorites WHERE user_id = ? AND recipe_id = ?"
        )
    ) {
      stmt.setInt(1, userId);
      stmt.setInt(2, recipeId);
      ResultSet rs = stmt.executeQuery();
      if (rs.next()) {
        return true;
      }
    } catch (SQLException e) {
      System.out.println(e.getMessage());
    }
    return false;
  }

  /**　
   * Get the recipe with the given id.
   */
  public Recipe getRecipeById(int recipeId) {
    Recipe recipe = null;
    try (
        PreparedStatement stmt = connection.prepareStatement(
            "SELECT name, description, instructions FROM recipes WHERE id = ?"
        )
    ) {
      stmt.setInt(1, recipeId);
      ResultSet rs = stmt.executeQuery();
      if (rs.next()) {
        String name = rs.getString(1);
        String description = rs.getString(2);
        String instructions = rs.getString(3);

        ArrayList<String[]> ingredients = loadIngredientsForRecipe(recipeId);
        ArrayList<String> tags = loadTagsForRecipe(recipeId, null);

        recipe = new Recipe(name, description, instructions, ingredients, tags);
      }
      rs.close();
    } catch (SQLException e) {
      System.out.println(e.getMessage());
    }
    return recipe;
  }

  /**
   * save weekly dinner to the database.
   */
  public void saveWeeklyDinnerToDatabase(ArrayList<Dinner> weeklyDinnerList, String username) {
    try {
        // Prepare a SQL statement to insert records into the WeekMenuRecipe table
        String sql = "INSERT INTO WeekMenuRecipe (weekmenu_id, recipe_id, day_of_week) VALUES (?, ?, ?)";
        PreparedStatement statement = connection.prepareStatement(sql);
        
        // Get the user ID from the username
        int userId = getUserId(username);
        
        // Loop through each Dinner object in the weeklyDinnerList
        for (Dinner dinner : weeklyDinnerList) {
            // Get the date and day of the week for this Dinner
            LocalDate date = dinner.getDate();
            String dayOfWeek = date.getDayOfWeek().toString();
            
            // Loop through each Recipe in the Dinner
            for (Recipe recipe : dinner.getRecipes()) {
                // Get the recipe ID from the recipe name
                int recipeId = getRecipeId(recipe.getName());
                
                // Set the values in the prepared statement
                statement.setInt(1, userId);
                statement.setInt(2, recipeId);
                statement.setString(3, dayOfWeek);
                
                // Execute the SQL statement to insert the record
                statement.executeUpdate();
            }
        }
        
        // Close the prepared statement
        statement.close();
    } catch (SQLException e) {
        System.out.println(e.getMessage());
    }
  }

  /**
   * load weekly dinner from the database.
   */
  public ArrayList<Dinner> loadWeeklyDinnerListFromDatabase(String username) {
    ArrayList<Dinner> weeklyDinnerList = new ArrayList<>();

    try {
        // Get the user ID from the username
        int userId = getUserId(username);

        // Prepare a SQL statement to select records from the WeekMenuRecipe table
        String sql = "SELECT recipe_id, day_of_week FROM WeekMenuRecipe WHERE weekmenu_id = " + userId;
        Statement statement = connection.createStatement();

        // Execute the SQL statement and get the result set
        ResultSet result = statement.executeQuery(sql);

        // Loop through each row in the result set
        while (result.next()) {
            // Get the recipe ID and day of the week for this row
            int recipeId = result.getInt("recipe_id");
            String dayOfWeek = result.getString("day_of_week");

            // Get the Recipe object for this recipe ID
            Recipe recipe = getRecipeById(recipeId);

            // Check if there is already a Dinner object for this day of the week
            Dinner dinner = null;
            for (Dinner d : weeklyDinnerList) {
                if (d.getDate().getDayOfWeek().toString().equals(dayOfWeek)) {
                    dinner = d;
                    break;
                }
            }

            // If there is no Dinner object for this day of the week, create a new one
            if (dinner == null) {
                LocalDate date = LocalDate.now().with(TemporalAdjusters.next(DayOfWeek.valueOf(dayOfWeek.toUpperCase())));
                dinner = new Dinner(date, recipe);
                weeklyDinnerList.add(dinner);
            }

            // Add the Recipe object to the Dinner object
            dinner.addRecipe(recipe);
        }

        // Close the result set and statement
        result.close();
        statement.close();
    } catch (SQLException e) {
        System.out.println("Error loading weekly dinner list from database: " + e.getMessage());
    }

    return weeklyDinnerList;
}

  public void test() {
    ArrayList<Dinner> weeklyDinnerList = new ArrayList<>();

    // Create a new Dinner for Monday with two recipes
    Recipe recipe1 = new Recipe("Spaghetti", "Classic Italian pasta dish", "Boil spaghetti and add sauce", new ArrayList<>(), new ArrayList<>());
    Recipe recipe2 = new Recipe("Caesar Salad", "Classic salad with romaine lettuce, croutons, and parmesan cheese", "Mix lettuce, croutons, and parmesan cheese with dressing", new ArrayList<>(), new ArrayList<>());
    Dinner dinner1 = new Dinner(LocalDate.now().with(TemporalAdjusters.next(DayOfWeek.MONDAY)), recipe1);
    dinner1.addRecipe(recipe2);
    weeklyDinnerList.add(dinner1);

    // Create a new Dinner for Wednesday with one recipe
    Recipe recipe3 = new Recipe("Tacos", "Mexican dish with seasoned meat, lettuce, tomatoes, and cheese in a tortilla shell", "Cook meat and assemble ingredients in a tortilla shell", new ArrayList<>(), new ArrayList<>());
    Dinner dinner2 = new Dinner(LocalDate.now().with(TemporalAdjusters.next(DayOfWeek.WEDNESDAY)), recipe3);
    weeklyDinnerList.add(dinner2);

    // Save the weekly dinner list to the database
    saveWeeklyDinnerToDatabase(weeklyDinnerList, "testuser");

    // Load the weekly dinner list from the database
    ArrayList<Dinner> loadedDinnerList = loadWeeklyDinnerListFromDatabase("testuser");

    // Print the loaded dinner list
    for (Dinner dinner : loadedDinnerList) {
      System.out.println(dinner);
    }

    // Get the recipe with ID 1 from the database
    Recipe recipe = getRecipeById(1);
    System.out.println(recipe);
  }

  


  /**
     * Close the connection with the database.
     */
  public void disconnect() {
    // disconnect from the database
    try {
      if (connection != null) {
        connection.close();
      }
    } catch (SQLException ex) {
      System.out.println(ex.getMessage());
    }
  }
}

