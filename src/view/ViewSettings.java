package view;

/**
 * Interface of the settings part of the application.
 */
public interface ViewSettings extends View {

    /**
     * Method that shows a JDialog to warn the user that there are no custom
     * pieces to use during the game.
     */
    void noCustomPiecesPresent();

}
