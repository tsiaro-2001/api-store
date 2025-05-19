package com.dhi.store.controller;


import com.dhi.store.model.Message;
import com.dhi.store.service.UserService;
import com.dhi.store.service.notification.NotificationManager;
import com.dhi.store.service.registration.UserRegistrationManager;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;


@RestController(value = "api")
@RequestMapping("/api")
public class Test {

    @Autowired
    UserService userService;

    @Autowired
    NotificationManager notificationManager;

    @Autowired
    UserRegistrationManager userRegistrationManager;

    private static final String VIEW = "index.html";

   // @GetMapping("/")
   // public String test() {
     //   userService.getUser();
       // String view1 = getView();
       // return view1;
    //}


    @GetMapping(value = "/file", consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
    public String getFile(MultipartFile multipartFile) {


        System.out.println("File name: " + multipartFile.getOriginalFilename());
        return "Io ilay fichier a";
    }

    public String getView() {
        return "index.html";
    }

    //@GetMapping("/sendNotification")
    //public User sendNotification(String name, String email, String password) {
      //  User user = new User(name, email, password);
        // return user;
        // notificationManager.sendNotification("kz aaa");
    //}

    @GetMapping("/registration/user")
    public void registerUser(String name, String email, String password) {
        userRegistrationManager.registerUser("tsiaro", "hifaliana0000@gmail.com", "test");
        // return Response.ok().build();
    }

    @GetMapping("/authentification/user")
    public Message authUser() {
        Message mess = new Message("Bonjour a tous");
        System.out.println(mess.getMessage());
        return mess ;
    }

}
