package review;

public class DetectionAlarm extends Alarm {

	public DetectionAlarm(String name, String id, String location) {
		super(name, id, location);
		// TODO Auto-generated constructor stub
	}

	@Override
	public String toString() {
		return "Detection Alarm [Name: " + getName() + ", Id: " + getId() + ", Location: " + getLocation() 
		+", Signal: " + processSignal() +"]";
	}
	
	
	@Override
	public boolean equals(Object obj) {
		if(obj instanceof DetectionAlarm) {
			DetectionAlarm otherDetectionAlarm = (DetectionAlarm) obj;
			return otherDetectionAlarm.getId().equals(super.getId()) && 
					otherDetectionAlarm.getName().equals(super.getName());  //Compare by id and name
		}
		return false;
	}
	

}
