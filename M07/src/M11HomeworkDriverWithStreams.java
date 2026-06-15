import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Scanner;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class M11HomeworkDriverWithStreams {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		List<AssetEvent> assetList = new ArrayList<AssetEvent>();
		Map<String, List<AssetEvent>> dataMap = new HashMap<>();
		
		
		
		fillList(assetList, dataMap);
		
		System.out.println("Total number of assest events in the list: " + assetList.size());
		System.out.println("Total number of assest events in the Map: " + dataMap.size());
		
		// This is a map of what is being looked, or pulled from SF.gov
		// for(String data: dataMap.keySet()) {
		// 	System.out.println("keys: " + data);
		// }

		// QUESTION : What is the department with the most and fewest asset event entries?
        String mostAssetEventEntries = assetList.stream()
                .filter(e -> e.getPublishingDepartment() != null)
                .collect(Collectors.groupingBy(AssetEvent::getPublishingDepartment, Collectors.counting()))
                .entrySet().stream()
                .max(Map.Entry.comparingByValue())
                .map(Map.Entry::getKey)
                .orElse("UNKNOWN Dept");

        System.out.println("Most by published department event entries:  " + mostAssetEventEntries ); 
		
		String fewestAssetEventEntries = assetList.stream()
                .filter(e -> e.getPublishingDepartment() != null)
                .collect(Collectors.groupingBy(AssetEvent::getPublishingDepartment, Collectors.counting()))
                .entrySet().stream()
                .min(Map.Entry.comparingByValue())
                .map(Map.Entry::getKey)
                .orElse("UNKNOWN Dept");
        System.out.println("Fewest by published department event entries: " + fewestAssetEventEntries ); 

		
		// QUESTION 2: Which department gets the most API reads?
        String topApiDeptSupplier = assetList.stream()
                .filter(e -> e.getPublishingDepartment() != null)
                .collect(Collectors.groupingBy(AssetEvent::getPublishingDepartment, Collectors.counting()))
                .entrySet().stream()
                .max(Map.Entry.comparingByValue())
                .map(Map.Entry::getKey)
                .orElse("UNKNOWN Dept");
		
		
		System.out.println("Department with most API reads: " + topApiDeptSupplier); 
	}
	
	private static void fillList(List<AssetEvent> list,
			Map<String, List<AssetEvent>> dataMap) { // Public_Dataset_Access_and_Usage_20260312.csv
        try (Scanner fileScan = new Scanner(new FileReader(new File("Small50Test.csv")))) {
        	String line = fileScan.nextLine(); // read the column headers
        	int count = 0;
	             while (fileScan.hasNext()) {
	                line = fileScan.nextLine(); // one line of data
	                count++;
	                 // this code assumes perfectly formatted input data
	                line.replace("\"", "").trim();
	                Scanner lineScan = new Scanner(line);
	                 //System.out.println(line);
	                lineScan.useDelimiter(",");
	         		String eventTime = lineScan.next().replace("\"","");
	        		String assetUid= lineScan.next();
	                String publishingDepartment= lineScan.next();
	                String name= lineScan.next();
	                String accessType= lineScan.next();
	                String assetType= lineScan.next();
	                String accessCount= lineScan.next();
	                String department= lineScan.next();
	                String dataAsOf= lineScan.next();
	                String dataLoadedAt= lineScan.next();
	                
	                AssetEvent asset = new AssetEvent.Builder()
	                		.eventTime(eventTime) 
	                		.assetUid(assetUid)
	                		.publishingDepartment(publishingDepartment) 
	                		.name(name) 
	                		.accessType(accessType) 
	                		.assetType(assetType) 
	                		.accessCount(accessCount)
	                		.department(department)
	                		.dataAsOf(dataAsOf) 
	                		.dataLoadedAt(dataLoadedAt)
	                		.build();
	                list.add(asset);
	                dataMap.put(publishingDepartment, list);
//	                System.out.println(asset);
	            
	             }
                 System.out.println("Final count check: " + count); 
        } catch (FileNotFoundException e) {
					// TODO Auto-generated catch block
					e.printStackTrace();
				}
        
   }
        
        

    


}
