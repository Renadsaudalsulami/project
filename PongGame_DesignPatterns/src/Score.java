import java.awt.*;
import java.awt.event.*;
import java.util.*;
import javax.swing.*;

public class Score extends Rectangle {

	//this class keeps track of scores of both players 
	// CHANGED (Singleton): sizes come from GameSettings (no more static fields)
	GameSettings settings = GameSettings.getInstance();
	int player1;
	int player2;
	
	// CHANGED (Singleton): constructor no longer needs the sizes
	Score(){
	}
	public void draw(Graphics g) {			// displays the score to GUI window
		int GAME_WIDTH = settings.getGameWidth();
		int GAME_HEIGHT = settings.getGameHeight();
		g.setColor(Color.white);
		g.setFont(new Font("Consolas",Font.PLAIN,60));
		
		g.drawLine(GAME_WIDTH/2, 0, GAME_WIDTH/2, GAME_HEIGHT);
		
		g.drawString(String.valueOf(player1/10)+String.valueOf(player1%10),
				GAME_WIDTH/2-85, 50);
		g.drawString(String.valueOf(player2/10)+String.valueOf(player2%10),
				GAME_WIDTH/2+20, 50);
	}
}

