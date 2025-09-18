package nz.ac.wgtn.swen225.lc.recorder;
import org.json.JSONObject;

import java.util.ArrayList;
import java.util.List;

import org.json.JSONArray;

public class Recorder {
	private Recording current;
	
	public void startRecording(String gameId, int level) {
		this.current = new Recording(gameId, level);
	}
	
	public void recordAction(String actionType, int tick, String direction){
		Action action = new Action(actionType, tick, direction);
		current.addAction(action);
	}
	
	private JSONObject recordingToJson(Recording record) {
		JSONObject json = new JSONObject();
		
		json.put("gameId", record.getGameId());
		json.put("levelNumber",record.getLevel());
		
		JSONArray actions = new JSONArray();
		for(Action action : record.getActions()) {
			JSONObject jsonAction = new JSONObject();
			jsonAction.put("type", action.getType());
			jsonAction.put("tick", action.getTick());
			jsonAction.put("direction", action.getDirection());
			actions.put(jsonAction);
		}
		json.put("Actions", actions);
		return json;
	}
	
	private Recording jsonToRecording(JSONObject json) {
		Recording record = new Recording();
		
		record.setGameId(json.getString("gameId"));
		record.setLevel(json.getInt("levelNumber"));
		
		List<Action> actions = new ArrayList<>();
		JSONArray jsonActions = new JSONArray();
		for(int i = 0; i < jsonActions.length(); i++) {
			JSONObject jsonAction = jsonActions.getJSONObject(i);
			
			String type = jsonAction.getString("type");
			int tick = jsonAction.getInt("tick");
			String direction = jsonAction.getString("direction");
			
			actions.add(new Action(type, tick, direction));
		}
		
		record.setActions(actions);
		return record;
	}
}
