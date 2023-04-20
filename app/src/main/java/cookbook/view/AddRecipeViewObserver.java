package cookbook.view;

import java.util.ArrayList;

/**
 * Interface for the Add Recipe view.
 */
public interface AddRecipeViewObserver {
  void handleBackToBrowserClicked();

  void handleSaveRecipeClicked(String[] recipeData, 
      ArrayList<String[]> ingredientsData, ArrayList<String> tagsData);
}


