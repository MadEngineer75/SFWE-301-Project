package backend;

import java.util.ArrayList;
import java.io.Serializable;
import java.io.*;

public class ApplicationFormRepository {

    // file name where applications will be saved to
    private static final String FILE_NAME = "applicationForms.dat";

    // private-only accessible within the class, static-can be shared across the app, final-can't reassign the collection
    private static final ArrayList<ApplicationFormDefinition> savedForms = new ArrayList<>();

    // to load a form after the app closes, call this loader
    static {
        loadFromFile();
    }
    // to save a form, append it to the private savedForms
    public static void saveForm(ApplicationFormDefinition form) {
            savedForms.add(form);
            saveToFile();
    }

    // write saved forms to persistent storage
    public static ArrayList<ApplicationFormDefinition> getSavedForms() {
        return new ArrayList<>(savedForms);
    }

    //saveToFile function implemented here
    public static void saveToFile() {

        try(ObjectOutputStream output = new ObjectOutputStream(new FileOutputStream(FILE_NAME))) {
            output.writeObject(savedForms);
        } catch (IOException e) {
            System.err.println("System encountered error while saving files" + e.getMessage());
        }
    }
    @SuppressWarnings("unchecked") // it's okay that types aren't verified at compile time by the JVM
    public static void loadFromFile() {

        //create file object
        File file = new File(FILE_NAME);

        //exit if it DNE
        if(!file.exists()) {
            return;
        }

        // otherwise, enter this try-catch block that streams the .dat file contents to savedForms
        try(ObjectInputStream input = new ObjectInputStream(new FileInputStream(FILE_NAME))) {
            savedForms.addAll((ArrayList<ApplicationFormDefinition>) input.readObject());
        } catch (IOException | ClassNotFoundException e) {
            System.err.println("There was an error loading the file" + e.getMessage());
        }
    }
}
