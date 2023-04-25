package cookbook.view;

import cookbook.model.Recipe;
import javafx.collections.ObservableList;

/**
 * Interface for the BrowserView observer.
 */
public interface BrowserViewObserver {
  
  /**
   * Flow control for applying filters during search.
   */
  void handleSearch(String searchType, String searchText, ObservableList<String> selectedTags);

}
