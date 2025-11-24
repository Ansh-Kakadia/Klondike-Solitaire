package klondike;

import klondike.model.whitehead.WhiteheadKlondike;

/**
 * tests for checking if the construct of the {@link WhiteheadKlondike} class tests for valid decks.
 */
public class ValidWhiteHeadStartGameTests extends ValidBasicStartGamesTests {

  @Override
  protected void setUp() {
    super.setUp();
    this.model = new WhiteheadKlondike();
  }
}
