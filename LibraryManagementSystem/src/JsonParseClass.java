
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;
import java.util.Iterator;

import org.json.simple.JSONArray;
import org.json.simple.JSONObject;
import org.json.simple.parser.JSONParser;
import org.json.simple.parser.ParseException;

import java.util.*;
//Notes
//Important to have the lib json-simple-1.1.1.jar
//
public class JsonParseClass {
    private ArrayList<Book> arrayOfBooks;
    //private Book[] arrayOfBooks;

    public JsonParseClass(String filepath) {

        try {
            FileReader filereader = new FileReader(filepath); //file reader stream of characters
            JSONParser jsonParser = new JSONParser(); //parser is the translator it returns a type Object
            JSONObject jsonObject = (JSONObject) jsonParser.parse(filereader); //We transform the type Object to JSON Object since its the format of the JSON file data, the other type it could be is Array
            JSONArray allBooks = (JSONArray) jsonObject.get("books"); //We get the value from the key of the JSONObject, we assign the array to allBooks

            arrayOfBooks = new ArrayList<>(); //create the new array with the correct size

            Iterator<?> it = allBooks.iterator();
            //int counter = 0;
            while (it.hasNext()) {
                JSONObject currentJson = (JSONObject) it.next();
                //int id = (int)Math.ceil(Double.parseDouble(currentJson.get("id").toString()));
                int id = Integer.valueOf(currentJson.get("id").toString());
                String title = currentJson.get("title").toString();
                String author = currentJson.get("author").toString();
                int availableCopies = Integer.valueOf(currentJson.get("availableCopies").toString());

                Book book = new Book(id,title, author, availableCopies);

                arrayOfBooks.add(book);
                //arrayOfBooks[counter++]  = book;
            }

        } catch (IOException e) {
            throw new RuntimeException(e);
        } catch (ParseException e) {
            e.printStackTrace();
        }
    }

    public ArrayList<Book> getArrayOfBooks(){
        return arrayOfBooks;
    }


}
