package cookbook.view;

import java.util.ArrayList;


public interface AddRecipeViewObserver {
  void handleBackToBrowserClicked();
  void handleSaveRecipeClicked(String[] recipeData, ArrayList<String[]> ingredientsData, ArrayList<String> tagsData);
}


