package nz.ac.wgtn.swen225.lc.recorder;

import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.io.FileReader; 

import javax.swing.JFileChooser;

import com.google.gson.JsonArray;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;

/**
 * Recorder class to save recordings from actions,
 * methods to convert Json to recording and vice versa
 * methods to save and load recording files
 */
public class Recorder {
	private Recording current;
	private boolean isRecording;
	private int level;
	
	public Recorder(){
		isRecording = false;
	}
	
	/**
	 * starts recording
	 * @param level, stores level to recording
	 */
	public void startRecording(int level) {
		this.current = new Recording(level);
		isRecording = true;
	}
	
	/**
	 * stop and start recording
	 */
	public void stopRecording() {
		isRecording = false;
	}
	public void continueRecording() {
		isRecording = true;
	}
	
	/**
	 * clears current recording and sets new one
	 * @param level, sets level for recording
	 */
	public void clearCurrent(int level) {
		this.current = new Recording(level);
	}

	/**
	 * stores actions into the Recording
	 * @param act, stores the keycode
	 * @param tick, stores when keycode was clicked
	 */
	public void recordAction(int act, int tick){
		if(isRecording) {
			Action action = new Action(act, tick);
			current.addAction(action);
			System.out.println(action.toString());
		}
	}
	
	/**
	 * Prints out the whole recording to a string
	 */
	public void printRecording() {
		if (current != null) {
	        System.out.println(recordingToJson(current).toString());
	    } else {
	        System.out.println("No recording available.");
	    }
	}

	/**
	 * setters and getters for recording
	 */
	public Recording getCurrent() {
		return current;
	}
	public void setCurrent(Recording record) {
		current = record;
	}
	
	/**
	 * convert recording to json format
	 * @param record, converts the recording to json format
	 * @return json format as a recording
	 */
	private JsonObject recordingToJson(Recording record) {
		JsonObject json = new JsonObject();
		json.addProperty("level", record.getLevel());
		
		JsonArray actions = new JsonArray();
		
		//saves each action into the jsonObject
		for(Action action : record.getActions()) {
			JsonObject jsonAction = new JsonObject();
			jsonAction.addProperty("type", action.getType());
			jsonAction.addProperty("tick", action.getTick());
			actions.add(jsonAction);
		}
		json.add("Actions", actions);
		return json;
	}
	
	/**
	 * convert json format to recording
	 * @param json, converts the jsonObject to a recording
	 * @return the recording from jsonObject
	 */
	private static Recording jsonToRecording(JsonObject json) {
		Recording record = new Recording();
		List<Action> actions = new ArrayList<>();
		System.out.println(json);
		record.setLevel(json.get("level").getAsInt());
		
		JsonArray jsonActions = json.getAsJsonArray("Actions");
		
		//converts each action in json to the recording
		for(int i = 0; i < jsonActions.size(); i++) {
			JsonObject jsonAction = jsonActions.get(i).getAsJsonObject();
			
			int type = jsonAction.get("type").getAsInt();
			int tick = jsonAction.get("tick").getAsInt();
			
			actions.add(new Action(type, tick));
		}
		
		record.setActions(actions);
		return record;
	}
	
	/**
	 * Saves the current recording to a file
	 */
	public void saveRecordingToFile() {
		if(current == null) {
			System.out.print("No recording available");
			return;
		}
		
		JFileChooser fileChooser = new JFileChooser();
		fileChooser.setDialogTitle("Save recording");
		
		int userSelection = fileChooser.showSaveDialog(null);
		if(userSelection == JFileChooser.APPROVE_OPTION) {
			String filePath = fileChooser.getSelectedFile().getAbsolutePath().trim();
			
			if (!filePath.toLowerCase().endsWith(".json")) {
	            filePath += ".json";
	        }
			
			String jsonString = recordingToJson(current).toString();
			
			try(FileWriter writer = new FileWriter(filePath)){
				writer.write(jsonString);
				System.out.println("Recording saved to " + filePath);
			}catch(IOException e) {
				System.out.println("Error saving recording " + e.getMessage());
			}
			
		}else {
			System.out.println("Saving cancelled");
		}
		
	}
	
	/**
	 * loads recording from file selected
	 * @return recording from file
	 */
	public static Recording loadRecordingFromFile() {
		JFileChooser fileChooser = new JFileChooser();
		fileChooser.setDialogTitle("Open recording");
		
		int userSelection = fileChooser.showOpenDialog(null);
		if(userSelection ==JFileChooser.APPROVE_OPTION) {
			String filePath = fileChooser.getSelectedFile().getAbsolutePath().trim();
			
			try(FileReader reader = new FileReader(filePath)){
				JsonObject json = JsonParser.parseReader(reader).getAsJsonObject();
				Recording record = jsonToRecording(json);
				System.out.println("Recording loaded from " + filePath);
				return record;
			}catch(IOException e) {
				System.out.println("Error loading recording: " + e.getMessage());
			}
		}else {System.out.println("Loading cancelled");}
		
		return null;
	}
	
}
