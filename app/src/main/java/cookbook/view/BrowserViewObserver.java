package cookbook.view;

import cookbook.model.Recipe;
import javafx.collections.ObservableList;

/**
 * Interface for the Browser view.
 */
public interface BrowserViewObserver {
  void handleBackToHomeClicked();

  void handleGoToRecipeClicked(Recipe recipe);

  void handleSearch(String searchType, String searchText, ObservableList<String> selectedTags);
  
}
