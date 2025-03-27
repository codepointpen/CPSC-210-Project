package model;

// A simple note with a title and content. 
//
// Attributes:
// - title: The title of the note.
// - content: The content of the note, which can be modified or added to.
//
// Methods:
// - getTitle: Returns the title of the note.
// - getContent: Returns the content of the note.
// - addContent: Adds new content to the existing content, formatted as a bullet point.
// - replaceTitle: Replaces the note’s title with a new title.
// - replaceContent: Replaces the note’s content with new content.
public class Note {
    private String title;
    private String content;

    // EFFECTS: constructs a note with given title and content
    public Note(String title, String content) {
        this.title = title;
        this.content = content;
    }

    public String getTitle() {
        return title;
    }

    public String getContent() {
        return content;
    }

    // MODIFIES: this
    // EFFECTS: adds newContent to content by adding a bullet point to the note
    public void addContent(String newContent) {
        content = content + " " + newContent;
        EventLog.getInstance().logEvent(new Event("added content to note!"));
    }

    // MODIFIES: this
    // EFFECTS: title is replaced with newTitle
    public void replaceTitle(String newTitle) {
        title = newTitle;
        EventLog.getInstance().logEvent(new Event("replaced note title!"));
    }

    // MODIFIES: this
    // EFFECTS: content is replaced with newContent
    public void replaceContent(String newContent) {
        content = newContent;
        EventLog.getInstance().logEvent(new Event("content replaced with new content!"));
    }

}
