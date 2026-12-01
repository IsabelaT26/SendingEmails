package org.example;

public class EmailEntry {

    private String userName;
    private String password;
    private String emailFrom;
    private String emailTo;
    private String subject;
    private String message;

    public EmailEntry(String userName,String password, String emailFrom, String emailTo, String subject, String message){
        this.userName = userName;
        this.password = password;
        this.emailFrom = emailFrom;
        this.emailTo = emailTo;
        this.subject = subject;
        this.message = message;
    }

    public String getUserName(){
        return userName;
    }

    public String getPassword(){
        return password;
    }

    public String getEmailFrom(){
        return emailFrom;
    }

    public String getEmailTo(){
        return emailTo;
    }

    public String getSubject(){
        return subject;
    }

    public String getMessage(){
        return message;
    }

}
