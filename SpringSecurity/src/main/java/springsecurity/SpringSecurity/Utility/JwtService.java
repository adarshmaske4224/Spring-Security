package springsecurity.SpringSecurity.Utility;

import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.security.Keys;
import lombok.Getter;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Component;

import java.security.Key;
import java.util.Date;

@Component
public class JwtService {

    private final String jwtKey = "sfhdsufiheifeyt89rujrsgkfjlidouhdoifuer89rutrjdkghdsogoeuedheidhedeyd7bbdghdyegetefdtgdhhwdhdhewfhewifuhfuirhrihriugrhiurhrryhryrehfewhfehferuifheruighrghri";
    private final long expirationTime = 24 * 60 * 60 * 1000; // 24 hours
    private final Key secrateKey = Keys.hmacShaKeyFor(jwtKey.getBytes());



    public String generateJwtToken(UserDetails userDetails) {

        String username = userDetails.getUsername();

        return Jwts.builder()
                .setSubject(username)
                .setIssuedAt(new Date())
                .setExpiration(new Date(System.currentTimeMillis() + expirationTime))
                .signWith(secrateKey)
                .compact();

    }

}
