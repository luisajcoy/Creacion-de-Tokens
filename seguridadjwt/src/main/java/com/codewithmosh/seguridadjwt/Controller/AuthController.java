package com.codewithmosh.seguridadjwt.Controller;

import com.codewithmosh.seguridadjwt.Dto.AuthRequest;
import com.codewithmosh.seguridadjwt.Dto.AuthResponse;
import com.codewithmosh.seguridadjwt.Service.JwtService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/auth")
public class AuthController {
    //Se usa para verificar las credenciales del usuario
    private final AuthenticationManager authenticationManager;
    //Clase que genera y valida el token
    private final JwtService service;

    public AuthController(AuthenticationManager authenticationManager, JwtService service) {
        this.authenticationManager = authenticationManager;
        this.service = service;
    }

    @PostMapping("/login")
    public ResponseEntity<AuthResponse> login (@RequestBody AuthRequest request){
        //Verifica si el usuario y la contraseña son correctos
        Authentication autenticacion = authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(request.getUsername(), request.getPassword())
        );
        //Obtiene el usuario autenticado
        UserDetails userDetails = (UserDetails) autenticacion.getPrincipal();
        //Se general el token usando la clase de service
        String token = service.generateToken(userDetails);
        //Devuelve el token en formato JSON
        return ResponseEntity.ok(new AuthResponse(token));
    }

    @GetMapping("/protected")
    public ResponseEntity<String> protegido(){
        return ResponseEntity.ok("Acceso autorizado");
    }
    
}
