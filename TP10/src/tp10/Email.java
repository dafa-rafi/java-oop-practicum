/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package tp10;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
/**
 *
 * @author acer
 */
public class Email {
    private int id;
    private String sender;
    private String subject;
    private String content;
    private LocalDate date;
    private boolean starred;

    public Email(int id, String sender, String subject, String content, LocalDate date, boolean starred) {
        this.id = id;
        this.sender = sender;
        this.subject = subject;
        this.content = content;
        this.date = date;
        this.starred = starred;
    }

    public int getId() {
        return id;
    }

    public String getSender() {
        return sender;
    }

    public String getSubject() {
        return subject;
    }

    public String getContent() {
        return content;
    }

    public LocalDate getDate() {
        return date;
    }

    public boolean isStarred() {
        return starred;
    }

    public void setId(int id) {
        this.id = id;
    }

    public void setSender(String sender) {
        this.sender = sender;
    }

    public void setSubject(String subject) {
        this.subject = subject;
    }

    public void setContent(String content) {
        this.content = content;
    }

    public void setDate(LocalDate date) {
        this.date = date;
    }

    public void setIsStarred(boolean starred) {
        this.starred = starred;
    }
    
    public void display() {
        if (isStarred()){
            System.out.println("ID: "+ this.id);
            System.out.println("Sender: "+ this.sender);
            System.out.println("Subject: "+ this.subject);
            System.out.println("Content: "+ this.content);
            System.out.println("Date: "+ DateTimeFormatter.ofPattern("dd MMM, yyyy").format(this.date));
            System.out.println("=============================================");
            
        }
    }
    
}
