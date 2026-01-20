package Main;

import java.util.ArrayList;
import logic.Control;
import timer.stopWatchX;
import Data.CharacterMovement;
import Data.BoundingBox;

public class Main
{
	// Fields (Static) below...
	public static stopWatchX timer = new stopWatchX(50);

	public static CharacterMovement charMove = new CharacterMovement();
	
	public static boolean collid = false;

	public static BoundingBox topBorder = new BoundingBox(0, 0, 1279, 36);
	public static BoundingBox bottomBorder = new BoundingBox(0, 670, 1279, 719);
	public static BoundingBox leftBorder = new BoundingBox(0, 0, 40, 719);
	public static BoundingBox rightBorder = new BoundingBox(1229, 0, 1279, 719);
	public static BoundingBox chestBorder = new BoundingBox(144, 205, 163, 208);
	public static BoundingBox skellyBorder = new BoundingBox(651, 593, 680, 610);
	
	public static ArrayList<BoundingBox> listOfBoundingBox = new ArrayList<>();
	public static ArrayList<BoundingBox> listOfInteractiveObject = new ArrayList<>();
	public static ArrayList<String> speech = new ArrayList<>();
	public static boolean interact = false;
	public static String text = "";
	// End Static fields...
	
	public static void main(String[] args)
	{
		Control ctrl = new Control();				// Do NOT remove!
		ctrl.gameLoop();							// Do NOT remove!
	}
	
	/* This is your access to things BEFORE the game loop starts */
	public static void start()
	{
		// TODO: Code your starting conditions here...NOT DRAW CALLS HERE! (no addSprite or drawString)
		listOfBoundingBox.add(bottomBorder);
		listOfBoundingBox.add(topBorder);
		listOfBoundingBox.add(leftBorder);
		listOfBoundingBox.add(rightBorder);
		listOfBoundingBox.add(chestBorder);
		listOfBoundingBox.add(skellyBorder);
		
		listOfInteractiveObject.add(chestBorder);
		listOfInteractiveObject.add(skellyBorder);
		
		speech.add("chestSign");
		speech.add("skellySign");
	}
	
	/* This is your access to the "game loop" (It is a "callback" method from the Control class (do NOT modify that class!))*/
	public static void update(Control ctrl) 
	{
		while(timer.isTimeUp() && charMove.isAnimation())
		{
			charMove.updateMovement();
			timer.resetWatch();
		}
		
		ctrl.addSpriteToFrontBuffer(0, 0, "background");
		ctrl.addSpriteToFrontBuffer(90, 90, "chest");
		ctrl.addSpriteToFrontBuffer(600, 500, "skelly");
		
		ctrl.addSpriteToFrontBuffer(charMove.getX(), charMove.getY(), charMove.getCurrMovement());
		if(interact) ctrl.addSpriteToFrontBuffer(200, 0, text);
		
	}
	
	// Additional Static methods below...(if needed)
	public static boolean isCollid()
	{
		for(BoundingBox b : listOfBoundingBox)
		{
			if(isCollid(b, charMove.getBox())) return true;
		}
		
		return false;
	}
	
	private static boolean isCollid(BoundingBox box, BoundingBox box2)
	{
		return !(box.getX1() > box2.getX2() || 
				 box.getX2() < box2.getX1() ||
				 box.getY1() > box2.getY2() ||
				 box.getY2() < box2.getY1()
				);
	}
	
	public static boolean isInteractable() {
	    BoundingBox charBox = charMove.getBox();
	    String direction = charMove.getDirection();
	    int buffer = 20; // interaction range

	    for (int i = 0; i < listOfInteractiveObject.size(); i++) {
	    	BoundingBox b = listOfInteractiveObject.get(i);
	    	text = speech.get(i);
	        switch (direction) {
	            case "up":
	                if (charBox.getY1() >= b.getY2() &&
	                    charBox.getY1() - b.getY2() <= buffer &&
	                    charBox.getX2() >= b.getX1() &&
	                    charBox.getX1() <= b.getX2()) {
	                    return true;
	                }
	                break;
	            case "down":
	                if (b.getY1() >= charBox.getY2() &&
	                    b.getY1() - charBox.getY2() <= buffer &&
	                    charBox.getX2() >= b.getX1() &&
	                    charBox.getX1() <= b.getX2()) {
	                    return true;
	                }
	                break;
	            case "left":
	                if (charBox.getX1() >= b.getX2() &&
	                    charBox.getX1() - b.getX2() <= buffer &&
	                    charBox.getY2() >= b.getY1() &&
	                    charBox.getY1() <= b.getY2()) {
	                    return true;
	                }
	                break;
	            case "right":
	                if (b.getX1() >= charBox.getX2() &&
	                    b.getX1() - charBox.getX2() <= buffer &&
	                    charBox.getY2() >= b.getY1() &&
	                    charBox.getY1() <= b.getY2()) {
	                    return true;
	                }
	                break;
	        }
	    }

	    return false;
	}


}
