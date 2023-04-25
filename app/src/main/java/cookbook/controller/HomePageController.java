package cookbook.controller;

import javafx.scene.Node;
import cookbook.view.HomePageView;
import cookbook.view.View;
import cookbook.model.CookbookFacade;

/**
 * Controller for managing the home page.
 */
public class HomePageController {

    private HomePageView homePageView;
    private CookbookFacade model;

    /**
     * Home Page Controller Constructor.
     *
     * @param view the main view
     * @param model the facade to the model
     */
    public HomePageController(View view, CookbookFacade model) {
        this.model = model;
        this.homePageView = new HomePageView(view);
    }

    public void displayView() {
        homePageView.display();
    }

}
