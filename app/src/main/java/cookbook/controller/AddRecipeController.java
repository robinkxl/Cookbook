package cookbook.controller;

import javafx.scene.Node;
import cookbook.view.AddRecipeView;
import cookbook.view.AddRecipeViewObserver;
import cookbook.model.Recipe;
import java.util.ArrayList;
import cookbook.model.Ingredient;

public class AddRecipeController implements BaseController {
    private ControllerManager controllerManager;
    private AddRecipeView addRecipeView;

    public AddRecipeController(ControllerManager controllerManager) {
        this.controllerManager = controllerManager;
        this.addRecipeView = new AddRecipeView();
        this.addRecipeView.setObserver(new AddRecipeViewObserver() {
            @Override
            public void handleBackToBrowserClicked() {
                controllerManager.showBrowserView();
            }

            @Override
            public void handleSaveRecipeClicked(String[] recipeData, ArrayList<String[]> ingredientsData, ArrayList<String> tagsData) {
              Recipe recipe = new Recipe(recipeData[0], recipeData[1], recipeData[2], ingredientsData, tagsData);
              controllerManager.getCookbook().addRecipe(recipe);
              controllerManager.showBrowserView();
          }

        });
    }

    public String getTitle() {
        return "Add Recipe";
    }

    public Node getView() {
        return this.addRecipeView.getView();
    }
}