public class Elevator{
	private int currentFloor;
	private int travelledFloor;
	private int TopFloor;
	public Elevator(int floor){
		this.TopFloor = floor;
		this.currentFloor = 1;
		this.travelledFloor = 0;
	}
	public int getCurrentFloor(){
		return currentFloor;
	}
	public int getFloorsTravelled(){
		return travelledFloor;
	}
	public boolean goTo(int floor){
		if(floor >= 1 && floor < TopFloor && floor != currentFloor){
			if(floor == 1){
				int f = currentFloor - floor;
				travelledFloor += f;
			}
			else{
				currentFloor = floor;
				travelledFloor += floor;
			}
			return true;
		}
		else{
			return false;
		}
		
	}
	public String toString(){
		return "floor " + currentFloor + " of 12";
	}
}
