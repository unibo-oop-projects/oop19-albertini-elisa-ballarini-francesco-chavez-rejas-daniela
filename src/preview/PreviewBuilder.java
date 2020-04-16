package preview;

import GameLogic.*;

public interface PreviewBuilder {

	PreviewBuilder setGame(Game game);
	
	Preview builder();
}
