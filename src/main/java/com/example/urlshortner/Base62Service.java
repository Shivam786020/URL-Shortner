
package com.example.urlshortner;

import org.springframework.stereotype.Service;

@Service
public class Base62Service {

    private static final String BASE62 =
            "0123456789abcdefghijklmnopqrstuvwxyzABCDEFGHIJKLMNOPQRSTUVWXYZ";

    public String encode(long id) {

        if (id == 0) {
            return "0";
        }

        StringBuilder shortCode = new StringBuilder();

        while (id > 0) {
            int remainder = (int) (id % 62);
            shortCode.append(BASE62.charAt(remainder));
            id = id / 62;
        }

        return shortCode.reverse().toString();
    }
}
