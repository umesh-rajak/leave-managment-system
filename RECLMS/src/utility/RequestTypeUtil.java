package utility;


import java.util.HashMap;
import java.util.Map;

public class RequestTypeUtil {

    private static final Map<String, String> requestTypeMap = new HashMap<>();

    static {
        requestTypeMap.put("1", "Cartridge Management");
        requestTypeMap.put("2", "ID Card Request Mgmt");
        requestTypeMap.put("3", "Vehicle Booking Mgmt");
        requestTypeMap.put("4", "Board Room Booking");
        requestTypeMap.put("5", "Visitor Card Request Mgmt");
        requestTypeMap.put("6", "Rubber Stamp Req Mgmt");
    }

    public static String getRequestTypeText(String id) {
        return requestTypeMap.getOrDefault(id, "Unknown Request Type");
    }
    
    public static void main(String args[]) {
    	
    	String typeText = RequestTypeUtil.getRequestTypeText("10");
    	System.out.println(typeText);  // Output: Vehicle Booking Mgmt
    	
    	
    	
    	
    }
}