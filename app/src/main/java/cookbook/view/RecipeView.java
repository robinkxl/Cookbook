package cookbook.view;

import javafx.scene.Node;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.scene.paint.Color;
import javafx.geometry.Pos;
import javafx.geometry.Insets;
import javafx.scene.control.Button;
import javafx.scene.control.ScrollPane;
import javafx.scene.text.Font;
import javafx.scene.text.FontPosture;
import javafx.scene.text.FontWeight;
import javafx.scene.text.Text;
import cookbook.model.Ingredient;
import cookbook.model.Recipe;

/**
 * The view class for displaying a recipe.
 */
public class RecipeView {

  private RecipeViewObserver observer;
  private BorderPane view;
  private VBox vbox;
  private View mainView;

  /**
   * Recipe View Constructor.
   *
   * @param mainView the main view
   */
  public RecipeView(View mainView) {
    this.view = new BorderPane();
    this.mainView = mainView;
  }

  /**
   * Set an observer of the recipe view
   */
  public void setObserver(RecipeViewObserver observer) {
    this.observer = observer;
  }

  /**
   * Display the given recipe.
   *
   * @param recipe the recipe to display
   */
  public void display(Recipe recipe) {
    initLayout(recipe);
    mainView.display(this.view, "Recipe: " + recipe.getName());
  }

  /**
   * Initialize the recipe layout.
   *
   * @param recipe the recipe to display
   */
public void initLayout(Recipe recipe) {
    vbox = new VBox();
    vbox.setAlignment(Pos.CENTER);
    vbox.setSpacing(30);
    vbox.setPadding(new Insets(20, 20, 20, 20));
    
    // Add the VBox to a scroll pane
    ScrollPane scrollPane = new ScrollPane();
    scrollPane.setContent(vbox);
    scrollPane.setFitToWidth(true);
    scrollPane.setPadding(new Insets(10));
    scrollPane.setVbarPolicy(ScrollPane.ScrollBarPolicy.AS_NEEDED);
    scrollPane.setHbarPolicy(ScrollPane.ScrollBarPolicy.AS_NEEDED);

    // Bind vbox width properties to scrollPane width properties
    vbox.prefWidthProperty().bind(scrollPane.widthProperty().subtract(20));

    // Add scroll pane to view
    view.setCenter(scrollPane);

    // Add a back to broswer button
    Button backButton = new Button("Back to Recipe Browser");
    backButton.setOnAction(e -> {
      if (observer != null) {
          return;
      }
    });
    HBox topBar = new HBox();
    topBar.setAlignment(Pos.CENTER);
    topBar.setPadding(new Insets(10));
    topBar.getChildren().add(backButton);
    view.setTop(topBar);

    // Add a title (recipe name)
    Text title = new Text(recipe.getName());
    title.setFont(Font.font("Arial", FontWeight.BOLD, 40));
    title.setFill(Color.GREEN);
    HBox titleBox = new HBox(title);
    titleBox.setAlignment(Pos.CENTER);
    vbox.getChildren().add(titleBox);

    // Add short description with italics
    Text shortDescription = new Text(recipe.getShortDesc());
    shortDescription.setFont(Font.font("Arial", FontPosture.ITALIC, 28));
    shortDescription.setFill(Color.DARKSLATEGREY);
    HBox shortDescriptionBox = new HBox(shortDescription);
    shortDescriptionBox.setAlignment(Pos.CENTER);
    shortDescriptionBox.setPadding(new Insets(0, 0, 20, 0));
    vbox.getChildren().add(shortDescriptionBox);

    // Add ingredients as a list
    Text ingredientsTitle = new Text("Ingredients:");
    ingredientsTitle.setFont(Font.font("Arial", FontWeight.BOLD, 24));
    ingredientsTitle.setFill(Color.GREEN);
    HBox ingredientsTitleBox = new HBox(ingredientsTitle);
    ingredientsTitleBox.setAlignment(Pos.CENTER_LEFT);
    vbox.getChildren().add(ingredientsTitleBox);

    // Add ingredients as a list with reduced spacing
    VBox ingredientsVBox = new VBox();
    ingredientsVBox.setSpacing(5); // Reduce the spacing between ingredients
    for (Ingredient ingredient : recipe.getIngredients()) {
      Text ingredientText = new Text(ingredient.toString());
      ingredientText.setFont(Font.font("Arial", 20));
      HBox ingredientBox = new HBox(ingredientText);
      ingredientBox.setAlignment(Pos.CENTER_LEFT);
      ingredientsVBox.getChildren().add(ingredientBox);
    }
    vbox.getChildren().add(ingredientsVBox);
    
    // Display directions
    Text directionsTitle = new Text("Directions:");
    directionsTitle.setFont(Font.font("Arial", FontWeight.BOLD, 24));
    directionsTitle.setFill(Color.GREEN);
    HBox directionsTitleBox = new HBox(directionsTitle);
    directionsTitleBox.setAlignment(Pos.CENTER_LEFT);
    vbox.getChildren().add(directionsTitleBox);

    Text directions = new Text(recipe.getDirections());
    directions.setFont(Font.font("Arial", 20));
    HBox directionsBox = new HBox(directions);
    directionsBox.setAlignment(Pos.CENTER_LEFT);
    vbox.getChildren().add(directionsBox);

    // Display tags
    Text tagsTitle = new Text("Tags:");
    tagsTitle.setFont(Font.font("Arial", FontWeight.BOLD, 24));
    tagsTitle.setFill(Color.GREEN);
    HBox tagsTitleBox = new HBox(tagsTitle);
    tagsTitleBox.setAlignment(Pos.CENTER_LEFT);
    vbox.getChildren().add(tagsTitleBox);

    // Display tags in a single line
    HBox tagsHBox = new HBox();
    tagsHBox.setSpacing(10); // Set spacing between tags
    tagsHBox.setAlignment(Pos.CENTER_LEFT);
    for (String tag : recipe.getTags()) {
      Text tagText = new Text("# " + tag);
      tagText.setFont(Font.font("Arial", FontPosture.ITALIC, 20));
      tagsHBox.getChildren().add(tagText);
    }
    vbox.getChildren().add(tagsHBox);
  }

}
