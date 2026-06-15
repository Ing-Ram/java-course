package review;

public class PanicAlarm extends Alarm{

	public PanicAlarm(String name, String id, String location) {
		super(name, id, location);
		//this.setSignalOn(true);
		// TODO Auto-generated constructor stub
	}

	@Override
	public String toString() {
		return "Panic Alarm [Name: " + getName() + ", Id:" + getId() + ", Location: " + getLocation()
		+", Signal: " + processSignal() +"]";
	}
	
	
	@Override
	public boolean equals(Object obj) {
		if(obj instanceof PanicAlarm) {
			PanicAlarm otherPanicAlarm = (PanicAlarm) obj;
			return otherPanicAlarm.getId().equals(super.getId()) && 
					otherPanicAlarm.getName().equals(super.getName());  //Compare by id and name
		}
		return false;
	}
	
	
	
	
	

}
