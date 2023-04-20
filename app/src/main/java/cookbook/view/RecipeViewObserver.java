package cookbook.view;

public interface RecipeViewObserver {
  void handleBackToHomeClicked();
  void handleBackToBrowserClicked();
  void handleAddTag(String newTag);
  void handleAddComment(String comment);
}
