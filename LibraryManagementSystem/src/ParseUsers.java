import java.util.*;
import java.io.FileReader;
import java.io.IOException;
import java.util.Iterator;

import org.json.simple.JSONArray;
import org.json.simple.JSONObject;
import org.json.simple.parser.JSONParser;
import org.json.simple.parser.ParseException;


public class ParseUsers {
    private ArrayList<User> arrayOfUsers;

    public ParseUsers(String FILEPATH){
        try {
            FileReader filereader = new FileReader(FILEPATH);
            JSONParser jsonparser = new JSONParser();
            JSONObject jsonObject = (JSONObject) jsonparser.parse(filereader);
            JSONArray allUsers = (JSONArray) jsonObject.get("users");
            arrayOfUsers = new ArrayList<>();
            Iterator<?> it = allUsers.iterator();

            while(it.hasNext()){
                JSONObject currentJson  = (JSONObject) it.next();
                int id = Integer.parseInt(currentJson.get("id").toString()) ;
                String name = currentJson.get("name").toString();
                String email = currentJson.get("email").toString();
                arrayOfUsers.add(new User(id, name, email));
            }

        } catch (IOException e) {
            throw new RuntimeException(e);
        } catch (ParseException e) {
            e.printStackTrace();
        }

    }

    public ArrayList<User> getArrayUsers(){
        return arrayOfUsers;
    }
}
