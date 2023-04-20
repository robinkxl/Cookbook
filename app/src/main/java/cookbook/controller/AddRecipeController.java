package cookbook.controller;

import javafx.scene.Node;
import cookbook.view.AddRecipeView;
import cookbook.view.AddRecipeViewObserver;
import cookbook.model.Recipe;
import java.util.ArrayList;

public class AddRecipeController implements BaseController, AddRecipeViewObserver {
    private AddRecipeView addRecipeView;
    private ControllerManager controllerManager; // Add this line

    public AddRecipeController(ControllerManager controllerManager) {
        this.controllerManager = controllerManager; // Add this line
        this.addRecipeView = new AddRecipeView();
        this.addRecipeView.setObserver(this);
    }

    public String getTitle() {
        return "Add Recipe";
    }

    public Node getView() {
        return this.addRecipeView.getView();
    }

    // Implement the AddRecipeViewObserver methods
    @Override
    public void handleBackToBrowserClicked() {
        controllerManager.showBrowserView(); // Modify this line
    }

    @Override
    public void handleSaveRecipeClicked(String[] recipeData, ArrayList<String[]> ingredientsData, ArrayList<String> tagsData) {
        Recipe recipe = new Recipe(recipeData[0], recipeData[1], recipeData[2], ingredientsData, tagsData);
        controllerManager.getCookbook().addRecipe(recipe); // Modify this line
        controllerManager.showBrowserView(); // Modify this line
    }
}
