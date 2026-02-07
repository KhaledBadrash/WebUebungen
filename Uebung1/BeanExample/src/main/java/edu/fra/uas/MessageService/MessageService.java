package edu.fra.uas.MessageService;

import org.springframework.stereotype.Component;

@Component //--> dadurch wird es zu einer Bean-Klasse Objekt wird zu einem Bean
           // mit einem eindeutigen Namen
public class MessageService {

    private String message;
    public String getMessage() {
        return message;
    }

    public void setMessage(){
        this.message = message;
    }
}
