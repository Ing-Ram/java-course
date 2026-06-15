package review;

public abstract class Alarm {
	private String name;
	private String id;
	private String location;
	private boolean signalOn;
	
	
	public Alarm(String name, String id, String location) {
		this.name = name;
		this.id = id;
		this.location = location;
		this.signalOn = false;
	}


	public String getName() {
		return name;
	}


	public void setName(String name) {
		this.name = name;
	}


	public String getId() {
		return id;
	}


	public void setId(String id) {
		this.id = id;
	}


	public String getLocation() {
		return location;
	}


	public void setLocation(String location) {
		this.location = location;
	}


	public boolean isSignalOn() {
		return signalOn;
	}


	public void setSignalOn(boolean signalOn) {
		this.signalOn = signalOn;
	}
	
	public String processSignal() {
		
		return signalOn ? "Signal on" : "Signal off"; 
	}
	
	public void triggerAlarm() {
		this.signalOn = true;
		System.out.println(getName() + " triggered!");
	}
	
	public void silenceAlarm() {
		this.signalOn = false;
		System.out.println(getName() + " silenced!");
	}
	
	@Override
	public String toString() {
		return "Alarm [" + name + ": id:" + id + " location: "
				+ location + " Signal: " + processSignal() +"]" ;
	}

}
