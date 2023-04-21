package cookbook.view;

import java.util.ArrayList;
import java.util.List;


import javafx.scene.Node;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.geometry.Pos;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.geometry.Insets;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.control.ListView;
import javafx.scene.control.ScrollPane;
import javafx.scene.control.TextArea;
import javafx.scene.control.TextField;
import javafx.scene.text.Font;
import javafx.scene.text.FontPosture;
import javafx.scene.text.FontWeight;
import javafx.scene.text.Text;
import cookbook.model.Ingredient;
import cookbook.model.Recipe;


public class RecipeView {
  private RecipeViewObserver observer;
  private BorderPane view;
  private Recipe recipe;
  private GridPane grid;
  private VBox vbox;
  private ComboBox<String> tagComboBox;

  public RecipeView(Recipe recipe) {
    this.recipe = recipe;
    this.view = new BorderPane();
    initLayout();
  }

  public void setObserver(RecipeViewObserver observer) {
    this.observer = observer;
  }

  public void setRecipe(Recipe recipe) {
    this.recipe = recipe;
  }

  public Node getView() {
    return view;
  }
  
  public void initLayout() {
    vbox = new VBox();
    vbox.setAlignment(Pos.TOP_LEFT);
    vbox.setSpacing(10);
    vbox.setPadding(new Insets(20, 20, 20, 20));
    
    // Add the VBox to a scroll pane
    ScrollPane scrollPane = new ScrollPane();
    scrollPane.setContent(vbox);
    scrollPane.setFitToWidth(true);
    scrollPane.setPadding(new Insets(10));
    vbox.prefWidthProperty().bind(scrollPane.widthProperty().subtract(20));
            
    // Add scroll pane to view
    view.setCenter(scrollPane);

    // Add a back to broswer button
    Button backButton = new Button("Back to Browser");
    backButton.setOnAction(e -> {
      if (observer != null) {
          observer.handleBackToBrowserClicked();
      }
    });
    HBox topBar = new HBox();
    topBar.setAlignment(Pos.TOP_RIGHT);
    topBar.setPadding(new Insets(10));
    topBar.getChildren().add(backButton);
    view.setTop(topBar);

    // Add a title (recipe name)
    Text title = new Text(recipe.getName());
    title.setFont(Font.font("Arial", FontWeight.BOLD, 30));
    vbox.getChildren().add(title);

    // Add short description with italics
    Text shortDescription = new Text(recipe.getShortDesc()); 
    shortDescription.setFont(Font.font("Arial", FontPosture.ITALIC, 24));
    vbox.getChildren().add(shortDescription);

    // Add ingredients as a list
    Text ingredientsTitle = new Text("Ingredients:");
    ingredientsTitle.setFont(Font.font("Arial", FontWeight.BOLD, 22));
    vbox.getChildren().add(ingredientsTitle);

    for (Ingredient ingredient : recipe.getIngredients()) {
        Text ingredientText = new Text(ingredient.toString());
        vbox.getChildren().add(ingredientText);
    }



    // Display directions
    Text directionsTitle = new Text("Directions:");
    directionsTitle.setFont(Font.font("Arial", FontWeight.BOLD, 20));
    vbox.getChildren().add(directionsTitle);

    Text directions = new Text(recipe.getDirections());
    vbox.getChildren().add(directions);


    // Display tags
    Text tagsTitle = new Text("Tags:");
    tagsTitle.setFont(Font.font("Arial", FontWeight.BOLD, 20));
    vbox.getChildren().add(tagsTitle);

    for (String tag : recipe.getTags()) {
        Text tagText = new Text(tag);
        vbox.getChildren().add(tagText);
    }

    // Add a dropdown menu to select tags from distinct tags
    tagComboBox = new ComboBox<>();
    tagComboBox.setPromptText("Select a tag");
    tagComboBox.getItems().addAll();
    vbox.getChildren().add(tagComboBox);

    // Add tags
    Label addTagLabel = new Label("Add Tag:");
    vbox.getChildren().add(addTagLabel);

    TextField addTagField = new TextField();
    vbox.getChildren().add(addTagField);

    Button addTagButton = new Button("Add");
    addTagButton.setOnAction(e -> {
      if (observer != null) {
          String newTag = addTagField.getText().trim();
          if (!newTag.isEmpty()) {
              observer.handleAddTag(newTag);
              updateTags(newTag); // Update the view with the new tag
              addTagField.clear();
          }
      }
    });
    vbox.getChildren().add(addTagButton);

    // Display comments
    Text commentsTitle = new Text("Comments:");
    commentsTitle.setFont(Font.font("Arial", FontWeight.BOLD, 20));
    vbox.getChildren().add(commentsTitle);

    

    TextArea commentsArea = new TextArea();
    commentsArea.setWrapText(true);
    commentsArea.setEditable(false);
    commentsArea.setText(recipe.getComments());
    vbox.getChildren().add(commentsArea);

    // Add comment
    Label addCommentLabel = new Label("Add Comment:");
    vbox.getChildren().add(addCommentLabel);

    TextArea addCommentField = new TextArea();
    addCommentField.setWrapText(true);
    vbox.getChildren().add(addCommentField);


    Button addCommentButton = new Button("Add");
    addCommentButton.setOnAction(e -> {
      if (observer != null) {
          String newComment = addCommentField.getText().trim();
          if (!newComment.isEmpty()) {
              observer.handleAddComment(newComment);
              updateComments(newComment); // Update the view with the new comment
              addCommentField.clear();
          }
      }
  });
    vbox.getChildren().add(addCommentButton);

    view.setCenter(scrollPane);
    view.setBottom(vbox);

    }

  
  // Method to update the view when a new tag is added
  public void updateTags(String tag) {
    recipe.getTags().add(tag); // Add the new tag to the recipe object
    Text tagText = new Text(tag);
    vbox.getChildren().add(tagText);
}


  // Method to update the view when a new comment is added
  public void updateComments(String comment) {
    TextArea commentsArea = (TextArea)vbox.lookup(".text-area");
    if (commentsArea != null) {
        String updatedComments = commentsArea.getText() + "\n" + comment;
        commentsArea.setText(updatedComments);
        recipe.setComments(updatedComments); // Update the comments in the recipe object
    }
}

}

  
