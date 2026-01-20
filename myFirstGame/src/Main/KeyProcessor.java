/* This will handle the "Hot Key" system. */

package Main;

import logic.Control;
import timer.stopWatchX;

public class KeyProcessor{
	// Static Fields
	private static char last = ' ';			// For debouncing purposes
	private static stopWatchX sw = new stopWatchX(50);
	
	// Static Method(s)
	public static void processKey(char key){
		if(key == ' ')				return;
		// Debounce routine below...
		if(key == last)
			if(sw.isTimeUp() == false)			return;
		last = key;
		sw.resetWatch();
		
		/* TODO: You can modify values below here! */
		switch(key){
		case '%':								// ESC key
			System.exit(0);
			break;
		
		case 'w':
			if(!Main.interact) Wkey();
			break;

		case 's':
			if(!Main.interact) Skey();
			break;

		case 'a':
			if(!Main.interact) Akey();
			break;

		case 'd':
			if(!Main.interact) Dkey();
			break;
			
		case '$':
			if(!Main.charMove.isAnimation()) interaction();
			Main.timer.resetWatch();
			break;
		
		case 'x':
			Main.interact = false;
			Main.timer.resetWatch();
			break;
		
		case 'm':
			// For mouse coordinates
			Control.isMouseCoordsDisplayed = !Control.isMouseCoordsDisplayed;
			break;
		
		default:
			Main.charMove.reset();
			Main.timer.resetWatch();
		}	
	}
	
	private static void Wkey()
	{
		Main.charMove.savePreviousState();
		Main.charMove.goUp();
		Main.charMove.setDirection("up");
		if(Main.isCollid()) 
		{
			Main.charMove.rollback();
			return;
		}
		Main.charMove.setAnimation(true);
		Main.timer.resetWatch();
	}
	
	private static void Skey()
	{
		Main.charMove.savePreviousState();
		Main.charMove.goDown();
		Main.charMove.setDirection("down");
		if(Main.isCollid()) 
		{
			Main.charMove.rollback();
			return;
		}
		Main.charMove.setAnimation(true);
		Main.timer.resetWatch();
	}
	
	private static void Akey()
	{
		Main.charMove.savePreviousState();
		Main.charMove.goLeft();
		Main.charMove.setDirection("left");
		if(Main.isCollid()) 
		{
			Main.charMove.rollback();
			return;
		}
		Main.charMove.setAnimation(true);
		Main.timer.resetWatch();
	}
	
	private static void Dkey()
	{
		Main.charMove.savePreviousState();
		Main.charMove.goRight();
		Main.charMove.setDirection("right");
		if(Main.isCollid()) 
		{
			Main.charMove.rollback();
			return;
		}
		Main.charMove.setAnimation(true);
		Main.timer.resetWatch();
	}
	
	private static void interaction()
	{
		if(!Main.isInteractable()) Main.text = "";
		else Main.interact = true;
	}

	
}