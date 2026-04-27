import java.util.ArrayList;
import java.util.List;

public class DailyRecord {
    private List<Activity> activities;

    public DailyRecord() {
        this.activities = new ArrayList<>();
    }

    public Activity addActivity(String startT, String endT, String type, long activityID) {
        // Checking if startT is not greater than endT
        if (startT.compareTo(endT) > 0) {
            return null;
        }
        // Checking if the type is valid
        if (!isValidType(type)) {
            return null;
        }
        // Checking if activityID is unique
        if (!isUniqueID(activityID)) {
            return null;
        }
        Activity newActivity = new Activity(startT, endT, type, activityID);
        activities.add(newActivity);
        return newActivity;
    }

    // Method to check if the type is valid
    private boolean isValidType(String type) {
        // Valid types are "working", "off", and "holidays"
        return type.equals("working") || type.equals("off") || type.equals("holidays");
    }

    // Method to check if activityID is unique
    private boolean isUniqueID(long activityID) {
        for (Activity activity : activities) {
            if (activity.getActivityID() == activityID) {
                return false;
            }
        }
        return true;
    }
}
