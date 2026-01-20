package Data;

import java.util.ArrayList;

public class CharacterMovement 
{
	private final int step = 24;
	private Vector2D currVect;
	private BoundingBox box;
	private boolean inAnimation;
	private String currMovement;
	private String direction = "";
	private int currIndex;
	private ArrayList<String> rightMovement, leftMovement, upwardMovement, downwardMovement = new ArrayList<>();
	
	private Vector2D prevVect;
	private BoundingBox prevBox;
	
	public CharacterMovement()
	{
		currVect = new Vector2D(500, 500);
		inAnimation = false;
		currMovement = "down0";
		box = new BoundingBox(540, 610, 540 + 36, 505 + 128);
		currIndex = 0;
		
		prevVect = new Vector2D(currVect.getX(), currVect.getY());
		prevBox = new BoundingBox(box.getX1(), box.getY1(), box.getX2(), box.getY2());
		
		rightMovement = new ArrayList<>();
		leftMovement = new ArrayList<>();
		downwardMovement = new ArrayList<>();
		upwardMovement = new ArrayList<>();
		
		loadMovement(upwardMovement, "up");
		loadMovement(downwardMovement, "down");
		loadMovement(leftMovement, "left");
		loadMovement(rightMovement, "right");
	}
	// Getter Function
	public int getX()
	{
		return currVect.getX();
	}
	
	public int getY()
	{
		return currVect.getY();
	}
	
	public String getCurrMovement()
	{
		return currMovement;
	}
	
	public BoundingBox getBox()
	{
		return box;
	}
	
	public String getDirection()
	{
		return direction;
	}
	// End of Getter Function
	
	public boolean isAnimation()
	{
		return inAnimation;
	}
	
	public void setAnimation(boolean b)
	{
		inAnimation = b;
	}
	
	public void setDirection(String direction)
	{
		this.direction = direction;
	}
	
	public void reset()
	{
		this.currIndex = 0;
	}
	
	public void goUp()
	{
		box.addY(-step/8);
		currVect.adjustY(-step/8);
		performAnimation(upwardMovement);
	}
	
	public void goDown()
	{
		currVect.adjustY(step/8);
		box.addY(step/8);
		performAnimation(downwardMovement);
	}
	
	public void goLeft()
	{
		currVect.adjustX(-step/8);
		box.addX(-step/8);
		performAnimation(leftMovement);
	}
	
	public void goRight()
	{
		currVect.adjustX(step/8);
		box.addX(step/8);
		performAnimation(rightMovement);
	}
	
	public void updateMovement()
	{
		switch(direction)
		{
			case "up":
				goUp();
				break;
			case "down":
				goDown();
				break;
			case "left":
				goLeft();
				break;
			case "right":
				goRight();
				break;
		}
	}
	
	public void performAnimation(ArrayList<String> movementList)
	{
		currIndex ++;
		if(currIndex > movementList.size() - 1) 
		{
			this.inAnimation = false;
			currIndex = 0;
		}
		else currMovement = movementList.get(currIndex);
	}
	
	private void loadMovement(ArrayList<String> movementList, String movementName)
	{
		for(int i = 0; i <= 3; i++)
			movementList.add(movementName + i);
		for(int i = 2; i >= 0; i--)
			movementList.add(movementName + i);
	}

	public boolean isInAnimation() {
		return inAnimation;
	}
	
	public void savePreviousState() {
	    prevVect = new Vector2D(currVect.getX(), currVect.getY());
	    prevBox = new BoundingBox(box.getX1(), box.getY1(), box.getX2(), box.getY2());
	}

	public void rollback() {
	    currVect = new Vector2D(prevVect.getX(), prevVect.getY());
	    box = new BoundingBox(prevBox.getX1(), prevBox.getY1(), prevBox.getX2(), prevBox.getY2());
	    inAnimation = false;
	    currMovement = getIdleFrame();
	}

	private String getIdleFrame() {
	    switch (direction) {
	        case "up": return "up0";
	        case "down": return "down0";
	        case "left": return "left0";
	        case "right": return "right0";
	        default: return "down0";
	    }
	}

}
