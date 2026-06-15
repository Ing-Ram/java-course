package review;

import java.util.ArrayList;
import java.util.List;

public class AlarmTester {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Alarm genAlarm = new EntryAlarm("Garage Entry Alarm", "Gar001", "GARAGE DOOR");
		Alarm panicButton = new PanicAlarm("Panic Button1", "Pan001", "FRONT CLOSET");
		Alarm frontDetector = new DetectionAlarm("Motion Detector 1", "Mot001" , "FRONT PORCH" );
		
		
		System.out.println(genAlarm);
		System.out.println(panicButton);
		System.out.println();
		frontDetector.triggerAlarm();
		System.out.println(frontDetector);
		frontDetector.silenceAlarm();
		
		System.out.println();
		
		List<Alarm> alarms = new ArrayList<>();
		alarms.add(frontDetector);
		alarms.add(panicButton);
		alarms.add(genAlarm);
		alarms.add(new EntryAlarm("Window", "Win001", "Bay Window"));
		
		
		for(Alarm a: alarms) {
			System.out.println(a);
		}
		
	}

}
