package rs.ac.bg.fon.polj_gazdinstvo_spring.controller;

import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import rs.ac.bg.fon.polj_gazdinstvo_spring.entity.impl.Status;
import rs.ac.bg.fon.polj_gazdinstvo_spring.entity.impl.TipAktivnosti;

@CrossOrigin(origins = "http://localhost:3000")
@RestController
@RequestMapping("/api/enums")
public class EnumController {
    
    @GetMapping("/statusi-setve")
    public Status [] getStatusSetve(){
        return Status.values();
    }
    
    @GetMapping("/tipovi-aktivnosti")
    public TipAktivnosti[] getTipoviAktivnosti(){
        return TipAktivnosti.values();
    }
}
