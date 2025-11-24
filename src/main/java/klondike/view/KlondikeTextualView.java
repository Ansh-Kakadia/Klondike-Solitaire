package klondike.view;

import java.io.IOException;
import klondike.model.klondike.Card;
import klondike.model.klondike.KlondikeModel;

/**
 * a way to view a game of Klondike in a text format.
 * view is given as a string that can be called with {@code toString()}.
 * {@code Card} implementations must adhere to the interface for proper formatting.
 */
public class KlondikeTextualView implements TextualView {

  private final KlondikeModel<?> model;
  private Appendable out;

  /**
   * creates a new textual view for a klondike game.
   *
   * @param model the model to be viewed
   */
  public KlondikeTextualView(KlondikeModel<?> model) {
    this.model = model;
  }

  /**
   * creates a new texual view for the given game of klondike. game can be rendered through the
   * {@code  toString} method, or through the {@code render} method, which adds it to the given
   * appendable.
   *
   * @param model the model that's being viewed
   * @param out   the output to transmit to with the {@code render} method
   */
  public KlondikeTextualView(KlondikeModel<?> model, Appendable out) {
    this.model = model;
    this.out = out;
  }


  @Override
  public String toString() {
    return getDrawLine() + "\n"
        + getFoundationLine() + "\n"
        + getCascade();
  }

  private String getCascade() {
    String cascade = "";
    for (int column = 0; column < model.getNumRows(); column++) {

      for (int row = 0; row < model.getNumRows(); row++) {
        try {
          if (model.isCardVisible(row, column)) {
            String card = model.getCardAt(row, column).toString();
            if (card.length() == 2) {
              cascade += (" " + model.getCardAt(row, column).toString());
            } else {
              cascade += (model.getCardAt(row, column).toString());
            }

          } else {
            cascade += "  ?";
          }
        } catch (IllegalArgumentException e) {
          if (column == 0) {
            cascade += "  X";
          } else {
            cascade += "   ";
          }

        }
      }
      cascade += "\n";
    }
    return cascade;
  }

  private String getFoundationLine() {
    String foundationString = "Foundation: ";
    for (int i = 0; i < model.getNumFoundations(); i += 1) {
      Card foundationCard = model.getCardAt(i);
      if (foundationCard == null) {
        foundationString += "<none>, ";
      } else {
        foundationString += (foundationCard.toString() + ", ");
      }
    }
    return foundationString.substring(0, foundationString.length() - 2);
  }

  private String getDrawLine() {
    String drawLine = "Draw: ";
    if (model.getDrawCards().isEmpty()) {
      return drawLine;
    }
    for (Card card : model.getDrawCards()) {
      drawLine += (card.toString() + ", ");
    }
    return drawLine.substring(0, drawLine.length() - 2);
  }

  @Override
  public boolean equals(Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || !(o instanceof KlondikeTextualView)) {
      return false;
    }
    KlondikeTextualView other = (KlondikeTextualView) o;
    return model.equals(other.model);
  }

  @Override
  public void render() throws IOException {
    out.append(this.toString()).append(System.lineSeparator());
  }
}
