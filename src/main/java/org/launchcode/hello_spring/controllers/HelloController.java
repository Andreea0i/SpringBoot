package org.launchcode.hello_spring.controllers;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;

@Controller
public class HelloController {

    // Handles requests at path /hello
    //@GetMapping("hello")//pt handle get requests, doar accept get requests
    //daca punem hello in @ nu mai merge pe pagina pt ca nu se mai foloseste de root path ci depath / hello, deaia in bara de cautare trebuie adaugat /hello sa mearga
//    @ResponseBody//spune lui springboot ca metoda returneazaun text http
//    public String hello() {
//        return "Hello, Spring!";
//    }

    @GetMapping("goodbye")
    @ResponseBody
    public String goodbye() {
        return "Goodbye, Spring!";
    }

    //handles requests of the form /hello?name=LaunchCode
   @GetMapping ("hello")
   @ResponseBody
   public String helloWithQueryParam(@RequestParam String name) {
       return "Hello, " + name + "!"; //dynamic response, ia o bucata de date din requestul nostru si da un raspuns diferit pe baza valorii acelei date
   }
   //Handles requests of the form /hello/LaunchCode
   @GetMapping("hello/{name}")
   @ResponseBody
   public String helloWithPathParam(@PathVariable String name) {
       return "Hello, " + name + "!";
   }

   @GetMapping("form")
   @ResponseBody
    public String helloForm() {
        return "<html>" +
                "<body>" +
                "<form action='hello'>" + //submit a request to hello
                /*parametrul identifier folosit in form*/
                "<input type = 'text' name = 'name'>" +
                "<input type = 'submit' value = 'Greet me!'>" +
                "</form>" +
                "</body>" +
                "</html>";
                //daca nu specific la form metoda si o las bydefault o sa fie trimis printr-un get request
   }

}
