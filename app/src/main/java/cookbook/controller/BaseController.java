package cookbook.controller;

import javafx.scene.Node;

/**
 * The interface for all the controllers that handle all the functionalities.
 */
public interface BaseController {

  /**
   * Get the title of the function the controller is responsible for.
   */
  String getTitle();

  /**
   * Get the view of the funciton the controller is responsible for.
   */
  Node getView();
}
