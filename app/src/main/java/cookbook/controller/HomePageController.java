package cookbook.controller;

import javafx.scene.Node;
import cookbook.view.HomePageView;
import cookbook.view.HomePageViewObserver;
import cookbook.view.View;
import cookbook.model.CookbookFacade;

/**
 * Controller for managing the home page.
 */
public class HomePageController implements HomePageViewObserver {

    private HomePageView homePageView;
    private CookbookFacade model;
    private BrowserController browser;
    private AddRecipeController addRecipe;

    /**
     * Home Page Controller Constructor.
     *
     * @param view the main view
     * @param model the facade to the model
     */
    public HomePageController(View view, CookbookFacade model) {
        this.model = model;
        this.homePageView = new HomePageView(view);
        this.homePageView.setObserver(this);

        browser = new BrowserController(view, model);
        addRecipe = new AddRecipeController(view, model);
    }

    public void goToHomePage() {
            homePageView.display();
    }

    @Override
    public void handleBrowseRecipesClicked() {
        browser.goToBrowser();
    }

    @Override
    public void handleAddRecipeClicked() {
        addRecipe.goToAddRecipe();
    }

}
