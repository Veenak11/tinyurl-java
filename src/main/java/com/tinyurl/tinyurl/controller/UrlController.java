package com.tinyurl.tinyurl.controller;

import com.tinyurl.tinyurl.service.UrlService;
import org.springframework.web.bind.annotation.*;

import java.util.Map;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.GetMapping;

@RestController
public class UrlController {
    //Dependency Injection
    private final UrlService urlService; //controller depends on service // final means once assigned cant be changed //after constructor  we cant do this.urlservice=new urlservice();
    //final ensures dependency is fixed, thread safe design, no accidental reassignment same as const pointer in c++

    public UrlController(UrlService urlService) //spring injects service automatically
    {
        this.urlService = urlService;
    }

    @PostMapping("/shorten") //Api endpoint
    //@RequestBody maps incoming JSON to java object automatically
    public Map<String, String> shorten(@RequestBody Map<String, String> req)// parameter is input JSON eg: {"url":"https://google.com"}
    {
        String longUrl = req.get("url"); //extract input
        String code = urlService.shortenUrl(longUrl);//call business logic

        //Map.of create immutable map
        return Map.of("short_url", "http://localhost:9090/" + code); //retrurn reponse
    }
    //Annotation defines API
    @GetMapping("/{code}") //Dynamic path {code} is dynamic variable eg. /id1, /id2 , /idABC
    public String redirect(@PathVariable String code) //param is to extract from url eg. /id1
    {
        String url = urlService.getOriginalUrl(code);

        if (url == null) {
            return "Not found";
        }
        return url;
    }

}

// what is DI-> instead of creating object urself UrlService service = new Urlservice
//spring injects it automatically UrlController(UrlService urlService)
//without DI(tight coupling)
//class UrlController{ UrlService service =new UrlService} problem here is hardcoded dependency,difficult to test, not flecible
//above controller is saying i will create UrlService myself, you fixed the implementation
//new UrlService you cant cgange it easily,
//tommorrow if you want new RedisUrlService() -> you must modify controller
//you cant mock service easily// no flexibility-> controller is tighly tied to one class
//with DI below
/*class UrlController{
    private final urlservice urlService;
    public UrlController(UrlService urlService) //spring injects service automatically
    {
        this.urlService = urlService;
    }
*/

// now controller says someone else give me the service , spring framework gives it
//you can pass Urlservice,redisurlservice,mockurlservice
//each class has  one responsibility

//what spring does internally 
/*bcoz of @service
 spring
 1. creates Urlservice objkect
 2.stores it
 3.injects into the controller
*/

/*
Real world flow
Frontend → sends JSON
↓
Spring Controller → receives @RequestBody
↓
Converted into Java object (Map / DTO)
↓
Service uses it
*/
