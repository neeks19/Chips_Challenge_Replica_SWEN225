package nz.ac.wgtn.swen225.lc.recorder;

import java.io.FileWriter;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

import javax.swing.JFileChooser;

import com.google.gson.JsonArray;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;

/**
 * Recorder class to save player actions as recordings.
 * Provides methods to convert recordings to JSON and vice versa,
 * and to save/load recordings from files.
 * author Nikko Aragona, Student ID: 300665363
 */
public class Recorder {
  private Recording current;
  private boolean isRecording;

  /**
   * Constructs a new Recorder object.
   * Recording is inactive by default.
   */
  public Recorder() {
    isRecording = false;
  }

  /**
   * Starts recording for the specified level.
   *
   * @param level the level number to associate with this recording
   */
  public void startRecording(int level) {
    this.current = new Recording(level);
    isRecording = true;
  }

  /** Stops the current recording. */
  public void stopRecording() {
    isRecording = false;
  }

  /** Continues recording if it was previously stopped. */
  public void continueRecording() {
    isRecording = true;
  }

  /**
   * Clears the current recording and starts a new one for the specified level.
   *
   * @param level the level number to associate with the new recording
   */
  public void clearCurrent(int level) {
    this.current = new Recording(level);
  }

  /**
   * Records an action during gameplay.
   *
   * @param act the key code representing the action
   * @param tick the tick number at which the action occurred
   */
  public void recordAction(int act, int tick) {
    if (isRecording) {
      Action action = new Action(act, tick);
      current.addAction(action);
      System.out.println(action.toString());
    }
  }

  /** Prints the current recording in JSON format to the console. */
  public void printRecording() {
    if (current != null) {
      System.out.println(recordingToJson(current).toString());
    } else {
      System.out.println("No recording available.");
    }
  }

  /**
   * Returns the current recording.
   *
   * @return the recording currently stored
   */
  public Recording getCurrent() {
    return current;
  }

  /**
   * Sets the current recording.
   *
   * @param record the recording to set as current
   */
  public void setCurrent(Recording record) {
    current = record;
  }
  
  /**
   * Returns if it is recording
   *
   * @return isRecording boolean
   */
  public boolean getIsRecording() {
    return isRecording;
  }

  /**
   * Converts a recording to a jsonObject.
   *
   * @param record the recording to convert
   * @return a jsonObject representing the recording
   */
  private JsonObject recordingToJson(Recording record) {
    JsonObject json = new JsonObject();
    json.addProperty("level", record.getLevel());

    JsonArray actions = new JsonArray();
    
    //Creates each action into own jsonObject
    for (Action action : record.getActions()) {
      JsonObject jsonAction = new JsonObject();
      jsonAction.addProperty("type", action.getType());
      jsonAction.addProperty("tick", action.getTick());
      actions.add(jsonAction);
    }

    json.add("Actions", actions);
    return json;
  }

  /**
   * Converts a jsonObject to a recording.
   *
   * @param json the JSON object representing a recording
   * @return the {@code Recording} created from the JSON object
   */
  private static Recording jsonToRecording(JsonObject json) {
    Recording record = new Recording();
    List<Action> actions = new ArrayList<>();
    record.setLevel(json.get("level").getAsInt());

    JsonArray jsonActions = json.getAsJsonArray("Actions");
    
    //Parses each action and adds it to the record
    for (int i = 0; i < jsonActions.size(); i++) {
      JsonObject jsonAction = jsonActions.get(i).getAsJsonObject();
      int type = jsonAction.get("type").getAsInt();
      int tick = jsonAction.get("tick").getAsInt();
      actions.add(new Action(type, tick));
    }

    record.setActions(actions);
    return record;
  }

  /** Saves the current recording to a JSON file selected by the user. */
  public void saveRecordingToFile() {
    if (current == null) {
      System.out.print("No recording available.");
      return;
    }

    JFileChooser fileChooser = new JFileChooser();
    fileChooser.setDialogTitle("Save recording");

    int userSelection = fileChooser.showSaveDialog(null);
    if (userSelection == JFileChooser.APPROVE_OPTION) {
      String filePath = fileChooser.getSelectedFile().getAbsolutePath().trim();

      if (!filePath.toLowerCase().endsWith(".json")) {
        filePath += ".json";
      }

      String jsonString = recordingToJson(current).toString();

      try (FileWriter writer = new FileWriter(filePath)) {
        writer.write(jsonString);
        System.out.println("Recording saved to " + filePath);
      } catch (IOException e) {
        System.out.println("Error saving recording: " + e.getMessage());
      }
    } else {
      System.out.println("Saving cancelled.");
    }
  }

  /**
   * Loads a recording from a JSON file selected by the user.
   *
   * @return the recording loaded from the file, or null if loading failed
   */
  public static Recording loadRecordingFromFile() {
    JFileChooser fileChooser = new JFileChooser();
    fileChooser.setDialogTitle("Open recording");

    int userSelection = fileChooser.showOpenDialog(null);
    if (userSelection == JFileChooser.APPROVE_OPTION) {
      String filePath = fileChooser.getSelectedFile().getAbsolutePath().trim();

      try (FileReader reader = new FileReader(filePath)) {
        JsonObject json = JsonParser.parseReader(reader).getAsJsonObject();
        Recording record = jsonToRecording(json);
        System.out.println("Recording loaded from " + filePath);
        return record;
      } catch (IOException e) {
        System.out.println("Error loading recording: " + e.getMessage());
      }
    } else {
      System.out.println("Loading cancelled.");
    }

    return null;
  }
}
