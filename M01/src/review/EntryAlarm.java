package review;

public class EntryAlarm extends Alarm {

	public EntryAlarm(String name, String id, String location) {
		super(name, id, location);
		// TODO Auto-generated constructor stub
	}

	@Override
	public String toString() {
		return "Entry Alarm [Name: " + getName() + ", Id: " + getId() + ", Location: " + getLocation() 
		+", Signal: " + processSignal() +"]";
	}
	
	
	@Override
	public boolean equals(Object obj) {
		if(obj instanceof EntryAlarm otherEntryAlarm) {
			return otherEntryAlarm.getId().equals(super.getId()) && 
					otherEntryAlarm.getName().equals(super.getName());  //Compare by id and name
		}
		return false;
	}

}
