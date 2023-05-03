package cookbook.view;

import cookbook.model.Recipe;

public interface FavoriteViewObserver {
  void handleStarButtonClicked(Recipe recipe);
  void handleBackButtonClicked();
  boolean isRecipeFavorite(Recipe recipe);
}

