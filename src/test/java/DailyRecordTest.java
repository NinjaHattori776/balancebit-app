import static org.junit.Assert.*;
import org.junit.Test;

public class DailyRecordTest {

    @Test
    public void testAddActivity_ValidParameters() {
        DailyRecord record = new DailyRecord();
        Activity activity = record.addActivity("08:00", "12:00", "working", 1);
        assertNotNull(activity);
    }

    @Test
    public void testAddActivity_InvalidTimeOrder() {
        DailyRecord record = new DailyRecord();
        Activity activity = record.addActivity("14:00", "12:00", "working", 1);
        assertNull(activity);
    }

    @Test
    public void testAddActivity_InvalidType() {
        DailyRecord record = new DailyRecord();
        Activity activity = record.addActivity("08:00", "12:00", "invalidType", 1);
        assertNull(activity);
    }

    @Test
    public void testAddActivity_NonUniqueID() {
        DailyRecord record = new DailyRecord();
        record.addActivity("08:00", "12:00", "working", 1);
        Activity activity = record.addActivity("13:00", "17:00", "off", 1);
        assertNull(activity);
    }
}
