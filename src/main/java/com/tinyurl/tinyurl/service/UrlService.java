package com.tinyurl.tinyurl.service;
import org.springframework.stereotype.Service;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicLong;

import com.tinyurl.tinyurl.exception.NotFoundException;
import com.tinyurl.tinyurl.util.Base62;



@Service //it is used to separate business logic from controller layer
public class UrlService { //logic class

    private ConcurrentHashMap<String, String> db = new ConcurrentHashMap<>(); //Thread safe version of Hashmap->in-memory database (code,longurl)
    private AtomicLong counter = new AtomicLong(1); //Thread safe counter ->generates unique Ids id1,id2,id3..

    public String shortenUrl(String longUrl)
    {
        long id = counter.getAndIncrement(); //generate unique short code atomic operation on counter
        String code = Base62.encode(id);
        db.put(code, longUrl);//store mapping
        return code;//return shortcode
    }

    public String getOriginalUrl(String code)
    {
        String url = db.get(code);
        if (url == null)
        {
            throw new NotFoundException("URL not found");
        }
        return url;

    }
    
    //currently using in-memory HashMap for simplicity.
    // In production,this mapping is stored in a distributed database with caching layer
    
    
}
/*Interview Questions You Can Answer Now
⸻
❓ Why service layer?
“To separate business logic from controller and make system scalable and testable”
⸻
❓ How do you generate short URLs?
“Currently using incremental counter, but in production we use distributed ID generators like Snowflake”
⸻
❓ Why Map used?
“For quick O(1) lookup; in real systems replaced by DB + cache”
 */