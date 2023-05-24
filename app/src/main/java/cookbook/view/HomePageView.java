package cookbook.view;

import java.time.LocalDate;
import java.time.temporal.WeekFields;
import java.util.Locale;
import javafx.geometry.Pos;
import javafx.scene.Node;
import javafx.scene.control.Label;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.VBox;
import javafx.scene.text.Font;

/**
 * The view for the home page.
 */
public class HomePageView {

  private HomePageViewObserver observer;
  private BorderPane view;
  private String displayName;
  boolean hasWeeklyDinner;
  boolean hasNextWeekShoppingList;
  private int numberUnreadMessages;
  
  /**
   * Home Page View Constructor.
   */
  public HomePageView(String displayName,
         boolean hasWeeklyDinner, boolean hasNextWeekShoppingList, int numberUnreadMessages) {
    this.view = new BorderPane();
    this.displayName = displayName;
    this.hasWeeklyDinner = hasWeeklyDinner;
    this.hasNextWeekShoppingList = hasNextWeekShoppingList;
    this.numberUnreadMessages = numberUnreadMessages;
    initLayout();
    
  }

  /**
   * Set an observer of the home page view..
   */
  public void setObserver(HomePageViewObserver observer) {
    this.observer = observer;
  }

  /** Get the view of the home page.
   *
   * @return the view of the home page
   */
  public Node getView() {
    return view;
  }

  /**
   * Initializes the layout of the home page.
   */
  public void initLayout() {
    createSidebar();
    createCenterView();
  }

  /**
   * Create a sidemenu for the home page.
   */
  public void createSidebar() {
    Sidebar sidebar = new Sidebar(displayName);
    sidebar.addButton("Home Page", e -> observer.goToHomePage(), "/images/home.png");
    sidebar.addButton("All Recipes", e -> observer.goToBrowser(), "/images/recipe.png");
    sidebar.addButton("Add a Recipe", e -> observer.goToAddRecipe(), "/images/add.png");
    sidebar.addButton("Weekly Dinner List", e -> observer.goToWeeklyDinner(), "/images/weekly.png");
    sidebar.addButton("My Favorites", e -> observer.goToMyFavorite(), "/images/favorite.png");
    sidebar.addButton("My Shopping List", e -> observer.goToShoppingList(),
        "/images/shoppinglist.png");
    sidebar.addButton("Messages", e -> observer.goToMessages(), "/images/messages.png");
    sidebar.addButton("My Account", e -> observer.goToAccount(), "/images/account.png");
    sidebar.addHyperlink("Help", e -> observer.goToHelp());
    sidebar.addHyperlink("Log Out", e -> observer.userLogout());
    
    sidebar.setActiveButton("Home Page");
    sidebar.finalizeLayout();
    view.setLeft(sidebar);
  }

  /**
   * Create the center view of the home page.
   */
  private void createCenterView() {
    VBox centerView = new VBox(50);
    centerView.setStyle("-fx-padding: 50px; -fx-background-color: #F9F8F3;"
        + "-fx-border-color: lightgrey;-fx-border-width: 1px;");
    centerView.setAlignment(Pos.TOP_LEFT);
    Label title = new Label("Home Page");
    title.setFont(Font.font("Roboto", 32));
    title.setStyle("-fx-text-fill: #3F6250;-fx-font-weight: bold;");
    centerView.getChildren().add(title);
    LocalDate currentDate = LocalDate.now();
  
    Label dateLabel = new Label("Today's Date: " + currentDate);
    Image dateIconImage = new Image(getClass().getResourceAsStream("/images/date.png"));
    ImageView dateIcon = new ImageView(dateIconImage);
    dateIcon.setFitHeight(30);
    dateIcon.setFitWidth(30);
    dateLabel.setGraphic(dateIcon);
  
    int weekNumber = getWeekNumber(currentDate);
    Label weekLabel = new Label("Current Week Number: " + weekNumber);
    Image weekIconImage = new Image(getClass().getResourceAsStream("/images/week.png"));
    ImageView weekIcon = new ImageView(weekIconImage);
    weekIcon.setFitHeight(30);
    weekIcon.setFitWidth(30);
    weekLabel.setGraphic(weekIcon);

    Label weeklyDinnerLabel;
    if (hasWeeklyDinner) {
      weeklyDinnerLabel = new Label("You have dinners planned for this week.");
    } else {
      weeklyDinnerLabel = new Label("You do not have dinners planned for this week.");
    }
    Image dinnerIconImage = new Image(getClass().getResourceAsStream("/images/dinner.png"));
    ImageView dinnerIcon = new ImageView(dinnerIconImage);
    dinnerIcon.setFitHeight(30);
    dinnerIcon.setFitWidth(30);
    weeklyDinnerLabel.setGraphic(dinnerIcon);

    Label shoppingListLabel;
    if (hasNextWeekShoppingList) {
      shoppingListLabel = new Label("You have a shopping list for next week.");
    } else {
      shoppingListLabel = new Label("You do not have a shopping list for next week.");
    }
    Image shoppingIconImage = new Image(getClass().getResourceAsStream("/images/shopping.png"));
    ImageView shoppingIcon = new ImageView(shoppingIconImage);
    shoppingIcon.setFitHeight(30);
    shoppingIcon.setFitWidth(30);
    shoppingListLabel.setGraphic(shoppingIcon);

    Label messagesLabel = new Label("You have " + numberUnreadMessages + " unread messages.");
    Image messageIconImage = new Image(getClass().getResourceAsStream("/images/mess.png"));
    ImageView messageIcon = new ImageView(messageIconImage);
    messageIcon.setFitHeight(30);
    messageIcon.setFitWidth(30);
    messagesLabel.setGraphic(messageIcon);

    dateLabel.setFont(Font.font("Roboto", 22));
    weekLabel.setFont(Font.font("Roboto", 22));
    weeklyDinnerLabel.setFont(Font.font("Roboto", 22));
    shoppingListLabel.setFont(Font.font("Roboto", 22));
    messagesLabel.setFont(Font.font("Roboto", 22));

    centerView.getChildren().addAll(dateLabel, weekLabel,
        weeklyDinnerLabel, shoppingListLabel, messagesLabel);

    // Set the center view of the BorderPane
    view.setCenter(centerView);
  }


  // Get the week number of the year.
  private int getWeekNumber(LocalDate date) {
    WeekFields weekFields = WeekFields.of(Locale.getDefault());
    return date.get(weekFields.weekOfWeekBasedYear());
  }
}
