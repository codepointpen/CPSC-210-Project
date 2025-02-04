package model;

public class Note {
    private String title;
    private String content;

    // EFFECTS: constructs a note with given title and content 
    public Note(String title, String content){
        this.title = title;
        this.content = content;
    }

    public String getTitle(){
        return title;
    }

    public String getContent(){
        return content;
    }

    // MODIFIES: this 
    // EFFECTS: adds newContent to content by adding a bullet point to the note
    public void addContent(String newContent){
        content = content + " " + newContent;
    }

    // MODIFIES: this
    // EFFECTS: title is replaced with newTitle
    public void replaceTitle(String newTitle){
        title = newTitle;
    }

    // MODIFIES: this
    // EFFECTS: content is replaced with newContent
    public void replaceContent(String newContent){
        content = newContent;
    }

    public void addNote(String string, String string2) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'addNote'");
    }
    
}
