import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Scanner;


public class AssetTrackerDriver {

    public static void main(String[] args) {
        List<AssetEvent> assetList = new LinkedList<>();
        Map<String, List<AssetEvent>> dataMap = new HashMap<>();

        fillList(assetList, dataMap);

        System.out.println("Total number of asset events in the list: " + assetList.size());
        System.out.println("Total number of departments in the map: " + dataMap.size());

        


        // QUESTION : What is the department with the most and fewest asset event entries?
        String maxDept = null;
        String minDept = null;
        int maxAssets = -1;
        int minAssets = Integer.MAX_VALUE;

        for (Map.Entry<String, List<AssetEvent>> entry : dataMap.entrySet()) {
            int size = entry.getValue().size();
            if (size > maxAssets) {
                maxAssets = size;
                maxDept   = entry.getKey();
            }
            if (size < minAssets) {
                minAssets = size;
                minDept   = entry.getKey();
            }
            

        }

        System.out.println("Most by published department event entries:  " + maxDept + " (" + maxAssets + ")");
        System.out.println("Fewest by published department event entries: " + minDept + " (" + minAssets + ")");
        
     // QUESTION 1: What is the most common access type across all asset events?
        Map<String, Integer> accessTypeCount = new HashMap<>();
        for (AssetEvent event : assetList) {
            String type = event.getAccessType();
            accessTypeCount.put(type, accessTypeCount.getOrDefault(type, 0) + 1);
        }

        String mostCommonType = null;
        int mostCommonCount = -1;
        for (Map.Entry<String, Integer> entry : accessTypeCount.entrySet()) {
            if (entry.getValue() > mostCommonCount) {
                mostCommonCount = entry.getValue();
                mostCommonType = entry.getKey();
            }
        }
        System.out.println("Most common access type: " + mostCommonType + " (" + mostCommonCount + " events)");
 


//        for (Map.Entry<String, Integer> entry : accessTypeCount.entrySet()) {
//            System.out.println(" -> " + entry.getKey() + ": " + entry.getValue());
//        }
        
        
     // QUESTION 2: Which department gets the most API reads?
        Map<String, Integer> apiReadsByDept = new HashMap<>();
        for (AssetEvent event : assetList) {
            if ("API read".equals(event.getAccessType())) {
                String dept = event.getPublishingDepartment() != null 
                              ? event.getPublishingDepartment() : "UNKNOWN";
                apiReadsByDept.put(dept, apiReadsByDept.getOrDefault(dept, 0) + 1);
            }
        }

        String topApiDept = null;
        int topApiCount = -1;
        for (Map.Entry<String, Integer> entry : apiReadsByDept.entrySet()) {
            if (entry.getValue() > topApiCount) {
                topApiCount = entry.getValue();
                topApiDept = entry.getKey();
            }
        }




        System.out.println("Department with most API reads: " + topApiDept + " (" + topApiCount + ")");
        
        
        
        
        
        
        
        
        
    }

    
//     Reads the CSV file and populates both the flat list and the department map. 
//     This CSV contains:
//       Quoted fields:  "some value"
//       Empty fields:   two consecutive commas  ,,
//       accessCount values with embedded commas: "1,656"  
//     So we have to handle all three by splitting on commas that are NOT inside quotes.
     
    private static void fillList(List<AssetEvent> list,
                                 Map<String, List<AssetEvent>> dataMap) {

        // Swap file name here as needed:
        // SMALL: "Small50Test.csv"  or  BIG: "Public_Dataset_Access_and_Usage_20260312.csv"
        String fileName = "Small50Test.csv";

        try (Scanner fileScan = new Scanner(new FileReader(new File(fileName)))) {

            // Skip the header row
            if (fileScan.hasNextLine()) fileScan.nextLine();

            int count = 0;
            while (fileScan.hasNextLine()) {
                String line = fileScan.nextLine().trim();
                if (line.isEmpty()) continue;
                count++;

                // Split on commas that are outside double-quotes.
                // This correctly handles values like "1,656" and empty fields.
                String[] fields = splitCsvLine(line);

                if (fields.length < 10) {
                    System.err.println("Skipping malformed line " + count + ": " + line);
                    continue;
                }

                String eventTime            = clean(fields[0]);
                String assetUid             = clean(fields[1]);
                String publishingDepartment = clean(fields[2]);
                String name                 = clean(fields[3]);
                String accessType           = clean(fields[4]);
                String assetType            = clean(fields[5]);
                String accessCount          = clean(fields[6]);
                String department           = clean(fields[7]);
                String dataAsOf             = clean(fields[8]);
                String dataLoadedAt         = clean(fields[9]);

                AssetEvent asset = new AssetEvent.Builder()
                        .eventTime(eventTime)
                        .assetUid(assetUid)
                        .publishingDepartment(publishingDepartment)
                        .name(name)
                        .accessType(accessType)
                        .assetType(assetType)
                        .accessCount(accessCount)   // parsed to int inside Builder
                        .department(department)
                        .dataAsOf(dataAsOf)
                        .dataLoadedAt(dataLoadedAt)
                        .build();

                // Add to the flat list
                list.add(asset);

                // Group by publishingDepartment in the map.
                // Using "UNKNOWN Dept" as the key when publishingDepartment is blank.
                String mapKey = (publishingDepartment == null || publishingDepartment.isEmpty())
                        ? "UNKNOWN Dept" : publishingDepartment;

                // computeIfAbsent creates a new list for new keys automatically.
                dataMap.computeIfAbsent(mapKey, k -> new ArrayList<>()).add(asset);
            }

            

        } catch (FileNotFoundException e) {
            System.err.println("File not found: " + fileName);
            e.printStackTrace();
        }
    }


    
    
    
    
    private static String[] splitCsvLine(String line) {
        List<String> tokens = new ArrayList<>();
        StringBuilder current = new StringBuilder();
        boolean inQuotes = false;

        for (int i = 0; i < line.length(); i++) {
            char c = line.charAt(i);
            if (c == '"') {
                inQuotes = !inQuotes;
                current.append(c);
            } else if (c == ',' && !inQuotes) {
                tokens.add(current.toString());
                current.setLength(0);
            } else {
                current.append(c);
            }
        }
        tokens.add(current.toString()); // last field
        return tokens.toArray(new String[0]);
    }

    
//     Strips surrounding quotes and extra whitespace from a CSV field.
//     Returns null for empty/blank fields so callers can distinguish missing data.
     
    private static String clean(String field) {
        if (field == null) return null;
        String result = field.trim().replace("\"", "").trim();
        return result.isEmpty() ? null : result;
    }
}