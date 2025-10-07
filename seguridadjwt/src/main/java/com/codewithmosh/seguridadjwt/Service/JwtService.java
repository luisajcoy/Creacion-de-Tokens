package com.codewithmosh.seguridadjwt.Service;

import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Service;

import java.util.Date;

@Service
//Clase para generar y validar tokens
public class JwtService {
    //Inyectando valor desde aplication.properties
    @Value("${jwt.secret}")
    private String secret;

    @Value("${jwt.expiration}")
    private Long expiration;


    //Metodo para generar token al usuario que se acaba de autenticar
    //UserDetails -> Contiene la informacion del usuario
    public String generateToken(UserDetails userDetails){
        //Construccion del token usando la libreria jjwt
        return Jwts.builder()
                .setSubject(userDetails.getUsername()) //El nombre del usuario sera el dueño del token
                .setIssuedAt(new Date()) //Fecha y hora en la que el token fue creado
                .setExpiration(new Date(System.currentTimeMillis() + expiration)) //Fecha de expiracion del token
                .signWith(SignatureAlgorithm.HS256, secret) //Firma con algoritmo y clave secreta
                .compact(); //Genera el token como cadena de texto, lo convierte en un string
    }

    //Metodo para validar y extraer datos del token
    public String extractUsername(String token){
        //Parsear el token para extraer el nombre del usuario
        return Jwts.parser()
                .setSigningKey(secret) //clave secreta para validar el token
                .parseClaimsJws(token) //Verifica que el token es valido
                .getBody() //Obtiene el cuerpo del token (acceso a los datos del token
                .getSubject(); //Extrae el nombre del usuario
    }

    //Metodo para verificar si el token es valido
    public boolean isTokenValid(String token, UserDetails userDetails){
        String username = extractUsername(token);
        //Compara el nombre del usuario del token con el del usuario actual y verifica que el token no haya expirado
        return (username.equals(userDetails.getUsername()) && !isTokenExpired(token));
    }

    //Metodo que verifica si el token ha expirado
    private boolean isTokenExpired(String token){
        Date expiration = Jwts.parser()
                .setSigningKey(secret)
                .parseClaimsJws(token)
                .getBody()
                .getExpiration();
        //Si la fecha de expiracion es anterior a la fecha actual, el token ya no sirve
        return expiration.before(new Date());
    }
}
