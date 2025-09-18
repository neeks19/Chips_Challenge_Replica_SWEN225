package nz.ac.wgtn.swen225.lc.recorder;

import com.google.gson.JsonArray;
import com.google.gson.JsonObject;
import java.util.ArrayList;
import java.util.List;


public class Recorder {
	private Recording current;
	
	public void startRecording(String gameId, int level) {
		this.current = new Recording(gameId, level);
	}
	
	public void recordAction(String actionType, int tick, String direction){
		Action action = new Action(actionType, tick, direction);
		current.addAction(action);
	}
	
	private JsonObject recordingToJson(Recording record) {
		JsonObject json = new JsonObject();
		
		json.addProperty("gameId", record.getGameId());
		json.addProperty("levelNumber",record.getLevel());
		
		JsonArray actions = new JsonArray();
		for(Action action : record.getActions()) {
			JsonObject jsonAction = new JsonObject();
			jsonAction.addProperty("type", action.getType());
			jsonAction.addProperty("tick", action.getTick());
			jsonAction.addProperty("direction", action.getDirection());
			actions.add(jsonAction);
		}
		json.add("Actions", actions);
		return json;
	}
	
	private Recording jsonToRecording(JsonObject json) {
		Recording record = new Recording();
		
		record.setGameId(json.get("gameId").getAsString());
		record.setLevel(json.get("levelNumber").getAsInt());
		
		List<Action> actions = new ArrayList<>();
		JsonArray jsonActions = new JsonArray();
		for(int i = 0; i < jsonActions.size(); i++) {
			JsonObject jsonAction = jsonActions.get(i).getAsJsonObject();
			
			String type = jsonAction.get("type").getAsString();
			int tick = jsonAction.get("tick").getAsInt();;
			String direction = jsonAction.get("direction").getAsString();
			
			actions.add(new Action(type, tick, direction));
		}
		
		record.setActions(actions);
		return record;
	}
}
