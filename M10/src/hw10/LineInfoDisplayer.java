package hw10;
import javafx.scene.shape.Line;

public interface LineInfoDisplayer {

    String getInfo(Line line);

    public static enum InfoType {
        DISTANCE, MIDPOINT, VERT_HORZ;
    }
    
     /**Implement the factory method to return three different possible 
          * LineInfoDisplayer objects based on the requested type passed in as a parameter.
          * Requirement: use lambdas.
    */
    public static LineInfoDisplayer createLineInfoDisplayer(InfoType type) {
    	
         switch (type) {
             case DISTANCE:
                 return line -> {
                     double distance = Math.sqrt(Math.pow(line.getEndX() - line.getStartX(), 2) + Math.pow(line.getEndY() - line.getStartY(), 2));
                     return String.format("Distance: %.2f", distance);
                 };
             case MIDPOINT:
                 return line -> {
                     double midX = (line.getStartX() + line.getEndX()) / 2;
                     double midY = (line.getStartY() + line.getEndY()) / 2;
                     return String.format("Midpoint: (%.2f, %.2f)", midX, midY);
                 };
             case VERT_HORZ:
                 return line -> {
                     if (line.getStartX() == line.getEndX()) {
                         return "Line is vertical";
                     } else if (line.getStartY() == line.getEndY()) {
                         return "Line is horizontal";
                     } else {
                         return "Line is neither vertical nor horizontal";
                     }
                 };
             default:
                 throw new IllegalArgumentException("Invalid InfoType");
         }
    }



 

}
