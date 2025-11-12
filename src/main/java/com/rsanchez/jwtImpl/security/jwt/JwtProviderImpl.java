package com.rsanchez.jwtImpl.security.jwt;

import com.rsanchez.jwtImpl.model.User;
import com.rsanchez.jwtImpl.security.UserPrincipal;
import com.rsanchez.jwtImpl.utils.SecurityUtils;
import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;
import io.jsonwebtoken.security.Keys;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Component;

import java.nio.charset.StandardCharsets;
import java.util.Arrays;
import java.util.Date;
import java.util.Set;
import java.util.stream.Collectors;
import java.security.Key;

@Component
public class JwtProviderImpl implements  JwtProvider{
    @Value("${app.jwt.secret}")
    private String JWT_SECRET;

    @Value("${app.jwt.expiration-in-ms}")
    private Long JWT_EXPIRATION_IN_MS;

    @Override
    public String generateToken(UserPrincipal auth){
        System.out.println("From generateToken==>" + auth.getUsername()) ;
        System.out.println("From generateToken==>" + auth.getPassword());
        String authorities = auth.getAuthorities().stream()
                 .map(GrantedAuthority::getAuthority)
                 .collect(Collectors.joining(","));

        Key key = Keys.hmacShaKeyFor(JWT_SECRET.getBytes(StandardCharsets.UTF_8));

        System.out.println("From generateToken EXPIRATION DATE==>" + new java.util.Date(System.currentTimeMillis()+JWT_EXPIRATION_IN_MS)) ;
        return Jwts.builder()
                 .setSubject(auth.getUsername())
                 .claim("roles", authorities)
                 .claim("userId", auth.getId())
                 .setExpiration(new java.util.Date(System.currentTimeMillis()+JWT_EXPIRATION_IN_MS))
                 .signWith(key, SignatureAlgorithm.HS512)
                 .compact();
     }
    //Este es para generar el Token cuando se ingresa un  nuevo usuario.
    @Override
    public String generateToken(User user){
        Key key = Keys.hmacShaKeyFor(JWT_SECRET.getBytes(StandardCharsets.UTF_8));
        return Jwts.builder()
                .setSubject(user.getUsername())
                .claim("roles", user.getRole())
                .claim("userId", user.getId())
                .setExpiration(new java.util.Date(System.currentTimeMillis()+JWT_EXPIRATION_IN_MS))
                .signWith(key, SignatureAlgorithm.HS512)
                .compact();
    }
     @Override
     public Authentication getAuthentication(HttpServletRequest request){
        System.out.println("FROM getAuthentication==> claims PRE" );
        Claims claims = extractClaims(request);
        System.out.println("From getAuthentication==> claims POST" );
        if(claims==null){
            return null;
        }

        String username = claims.getSubject();
        Long userId = claims.get("userId", Long.class);
        Set<GrantedAuthority> authorities  = Arrays.stream(claims.get("roles").toString().split(","))
                .map(SecurityUtils::convertToAuthority)
                .collect(Collectors.toSet());
         UserDetails userDetails = UserPrincipal.builder()
                 .username(username)
                 .authorities(authorities)
                 .id(userId)
                 .build();

         if (username== null){
             return null;
         }

         return new UsernamePasswordAuthenticationToken(userDetails,null,authorities);
     }

     //Claims valores de las propiedades dentro del token
     private Claims extractClaims(HttpServletRequest request){
        System.out.println("From extractClaims extractAuthTokenFromRequest==> claims PRE" );
        String token = SecurityUtils.extractAuthTokenFromRequest(request);
        System.out.println("From extractClaims extractAuthTokenFromRequest==> claims POST" );
        if(token==null){
            System.out.println("From extractClaims==> claims TOKEN NULL" );
           return null;
        }
        System.out.println("From extractClaims==> claims TOKEN VALOR" + token);
        Key key = Keys.hmacShaKeyFor(JWT_SECRET.getBytes(StandardCharsets.UTF_8));

        return Jwts.parserBuilder()
                 .setSigningKey(key)
                 .build()
                 .parseClaimsJws(token)
                 .getBody();
     }
     @Override
     public boolean isTokenValid(HttpServletRequest request){
        Claims claims = extractClaims(request);
        if(claims==null){
            return false;
        }
        if(claims.getExpiration().before(new Date())) {
            return false;
        }
        return true;
     }
}
