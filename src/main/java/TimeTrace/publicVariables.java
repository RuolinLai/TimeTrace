package TimeTrace;

import java.util.ArrayList;
import java.util.prefs.Preferences;

public class publicVariables {
    private static taskInfo currentTaskInfo;
    // Settings are remembered between runs (stored per Windows user, like the API key).
    private static final Preferences PREFS = Preferences.userNodeForPackage(publicVariables.class);
    private static final String INTERVAL_PREF = "reminderTimeInterval";
    private static final String VOLUME_PREF = "volume";

    private static double reminder_time_interval = PREFS.getDouble(INTERVAL_PREF, 10);
    private static ArrayList<ArrayList<String>> timeBarData;
    public static ArrayList<Object> data_for_AI = new ArrayList<>();
    private static double volume = PREFS.getDouble(VOLUME_PREF, 1);

    public static void setVolume(Double v){
        volume = v;
        PREFS.putDouble(VOLUME_PREF, v);
        savePrefs();
    }

    public static double getVolume(){
        return volume;
    }

    public static void setTimeBarData(ArrayList<ArrayList<String>> tD) {
        timeBarData = tD;
    }

    public static void setCurrentTaskInfo(taskInfo t) {
        currentTaskInfo = t;
    }

    public static taskInfo getCurrentTaskInfo() {
        return currentTaskInfo;
    }

    public static double getReminderTimeInterval() {
        return reminder_time_interval;
    }

    public static ArrayList<ArrayList<String>> getTimeBarData(){
        return timeBarData;
    }

    public static void setReminderTimeInterval(double interval) {
        reminder_time_interval = interval;
        PREFS.putDouble(INTERVAL_PREF, interval);
        savePrefs();
    }

    private static void savePrefs() {
        try {
            PREFS.flush();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }


    private static menuController mainMenuController;

    public static menuController getMainMenuController() {
        return mainMenuController;
    }

    public static void setMainMenuController(menuController controller) {
        mainMenuController = controller;
    }
}