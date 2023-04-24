package cookbook.view;

import cookbook.model.Ingredient;
import java.util.ArrayList;
import javafx.beans.property.SimpleStringProperty;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Node;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;

/**
 * View for adding a new recipe to the cookbook.
 */
public class AddRecipeView {
  private AddRecipeViewObserver observer;
  private BorderPane view;

  private TextField nameField;
  private TextField descField;
  private TextArea directionsArea;
  private TextField ingredientNameField;
  private TextField quantityField;
  private TextField measureUnitField;
  private TextField directionLineField;
  private TableView<Ingredient> ingredientsTable;
  private ListView<String> tagsList;
  private ListView<String> directionsList;

  public AddRecipeView() {
    view = new BorderPane();
    initLayout();
  }

  public void setObserver(cookbook.view.AddRecipeViewObserver addRecipeViewObserver) {
    this.observer = addRecipeViewObserver;
  }

  public Node getView() {
    return view;
  }


  private void initLayout() {
    VBox root = new VBox(10);
    root.setPadding(new Insets(10));

    // Add Recipe title
    Label titleLabel = new Label("Add Recipe");
    titleLabel.setFont(Font.font("Arial", FontWeight.BOLD, 24));
    root.getChildren().add(titleLabel);

    // Back to Browser button
    Button backButton = new Button("Back");
    backButton.setOnAction(e -> {
      if (observer != null) {
        observer.handleBackToBrowserClicked();
      }

      // Clear all fields
      nameField.clear();
      descField.clear();
      directionLineField.clear();
      directionsList.getItems().clear();
      ingredientNameField.clear();
      quantityField.clear();
      measureUnitField.clear();
      ingredientsTable.getItems().clear();
      tagsList.getItems().clear();
    });

    root.getChildren().add(backButton);

    // Recipe name
    Label nameLabel = new Label("Recipe Name:");
    nameField = new TextField();
    root.getChildren().addAll(nameLabel, nameField);

    // Short description
    Label descLabel = new Label("Short Description:");
    descField = new TextField();
    root.getChildren().addAll(descLabel, descField);

    // Directions
    Label directionsLabel = new Label("Directions:");

    // Input for a single direction line
    directionLineField = new TextField();
    directionLineField.setPromptText("Add direction line");

    // Button to add a new direction line
    Button addDirectionLineButton = new Button("Add Direction Line");

    //ListView for displaying added direction lines
    directionsList = new ListView<>();
    ObservableList<String> directionLines = FXCollections.observableArrayList();
    directionsList.setItems(directionLines);

    // Add event handler for add direction line button
    addDirectionLineButton.setOnAction(e -> {
      String directionLine = directionLineField.getText();
      if (!directionLine.isEmpty()) {
        directionsList.getItems().add(directionLine);
        directionLineField.clear();
      }
    });

    root.getChildren().addAll(directionsLabel, directionLineField, 
        addDirectionLineButton, directionsList);

    // Ingredients
    Label ingredientsLabel = new Label("Ingredients:");
    HBox ingredientsInput = new HBox(5);
    ingredientNameField = new TextField();
    ingredientNameField.setPromptText("Ingredient name");
    quantityField = new TextField();
    quantityField.setPromptText("Quantity");
    measureUnitField = new TextField();
    measureUnitField.setPromptText("Measure unit");
    Button addIngredientButton = new Button("Add Ingredient");

    // Add event handler for add ingredient button
    addIngredientButton.setOnAction(e -> {
      String ingredientName = ingredientNameField.getText();
      String quantity = quantityField.getText();
      String measureUnit = measureUnitField.getText();
      if (!ingredientName.isEmpty() && !quantity.isEmpty() && !measureUnit.isEmpty()) {
        Ingredient newIngredient = new Ingredient(ingredientName,
            Float.parseFloat(quantity), measureUnit);
        ingredientsTable.getItems().add(newIngredient);
            
        // Clear fields
        ingredientNameField.clear();
        quantityField.clear();
        measureUnitField.clear();
      }
    });

    ingredientsInput.getChildren().addAll(ingredientNameField, 
        quantityField, measureUnitField, addIngredientButton);

    ingredientsTable = new TableView<>();

    TableColumn<Ingredient, String> ingredientNameColumn = new TableColumn<>("Ingredient");
    ingredientNameColumn.setCellValueFactory(cellData -> new SimpleStringProperty(cellData.getValue().getName()));
    TableColumn<Ingredient, String> quantityColumn = new TableColumn<>("Quantity");
    quantityColumn.setCellValueFactory(cellData -> new SimpleStringProperty(String.valueOf(cellData.getValue().getQuantity())));
    TableColumn<Ingredient, String> measureUnitColumn = new TableColumn<>("Measure Unit");
    measureUnitColumn.setCellValueFactory(cellData -> new SimpleStringProperty(cellData.getValue().getMeasurementUnit()));
    ingredientsTable.getColumns().addAll(ingredientNameColumn, quantityColumn, measureUnitColumn);
    ObservableList<Ingredient> ingredients = FXCollections.observableArrayList();
    ingredientsTable.setItems(ingredients);
    root.getChildren().addAll(ingredientsLabel, ingredientsInput, ingredientsTable);

    // Tags
    Label tagsLabel = new Label("Tags:");
    HBox tagsInput = new HBox(5);

    ComboBox<String> tagComboBox = new ComboBox<>();
    tagComboBox.setEditable(true);
    tagComboBox.setPromptText("Enter or Choose a Tag");

    // You can add existing tags to the combo box here
    ObservableList<String> existingTags = FXCollections.observableArrayList("Vegan", "vegetarian", "lactose free", "gluten free", "starter", "main course", "dessert and sweets");
    tagComboBox.setItems(existingTags);

    Button addTagButton = new Button("Add Tag");

    // Define tagslist
    tagsList = new ListView<>();
    ObservableList<String> tags = FXCollections.observableArrayList();
    tagsList.setItems(tags);

    // Add event handler for add tag button
    addTagButton.setOnAction(e -> {
      // Get tag from combo box
      String tag = tagComboBox.getEditor().getText();

      if (!tag.isEmpty() && !tagsList.getItems().contains(tag)) {
        tagsList.getItems().add(tag);
        tagComboBox.getEditor().clear();
      }
    });

    tagsInput.getChildren().addAll(tagComboBox, addTagButton);
    root.getChildren().addAll(tagsLabel, tagsInput, tagsList);

    // Save Recipe button
    Button saveButton = new Button("Save Recipe");
    saveButton.setFont(Font.font("Arial", FontWeight.BOLD, 14));
    saveButton.setOnAction(e -> {
      if (observer != null) {
        String name = nameField.getText();
        String description = descField.getText();
        StringBuilder directionsBuilder = new StringBuilder();
        for (String line : directionsList.getItems()) {
          directionsBuilder.append(line).append(System.lineSeparator());
        }
        String directions = directionsBuilder.toString().trim();
      
        ObservableList<Ingredient> ingredientsList = ingredientsTable.getItems();
        ObservableList<String> tagsListItems = tagsList.getItems();
        
        ArrayList<String[]> ingredientsData = new ArrayList<>();
        for (Ingredient ingredient : ingredientsList) {
          ingredientsData.add(new String[]{ingredient.getName(), String.valueOf(ingredient.getQuantity()), ingredient.getMeasurementUnit()});
        }
        
        ArrayList<String> tagsData = new ArrayList<>(tagsListItems);
        
        String[] recipeData = new String[]{name, description, directions};
        observer.handleSaveRecipeClicked(recipeData, ingredientsData, tagsData);
      }

      // Clear all fields
      nameField.clear();
      descField.clear();
      directionLineField.clear();
      directionsList.getItems().clear();
      ingredientNameField.clear();
      quantityField.clear();
      measureUnitField.clear();
      ingredientsTable.getItems().clear();
      tagsList.getItems().clear();
    });
    root.setAlignment(Pos.CENTER);
    root.getChildren().add(saveButton);

    // Set view
    view.setCenter(root);
  }
}

