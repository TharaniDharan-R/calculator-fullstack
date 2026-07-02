package com.example.sam.controller;
import com.example.sam.service.CalculatorService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import com.example.sam.model.CalculatorRequest;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.CrossOrigin;
@CrossOrigin(origins = "http://localhost:5173")

@RestController
public class CalculatorController {
    @Autowired
    private CalculatorService calculatorService;
    @GetMapping("/add")
    public int add(@RequestParam int a, @RequestParam int b) {
        return calculatorService.add(a, b);
    }
    @GetMapping("/sub")
    public int sub(@RequestParam int a, @RequestParam int b){
        return calculatorService.sub(a,b);
    }
    @GetMapping("/mul")
    public int mul(@RequestParam int a,@RequestParam int b){
        return calculatorService.mul(a,b);
    }
    @GetMapping("/div")
    public int div(@RequestParam int a,@RequestParam int b){
        return calculatorService.div(a,b);
    }
    @PostMapping("/add")
    public int addPost(@RequestBody CalculatorRequest request){
        return calculatorService.add(request.getA(), request.getB());
    }
    @PostMapping("/sub")
    public int subPost(@RequestBody CalculatorRequest request){
        return calculatorService.sub(request.getA(), request.getB());
    }
    @PostMapping("/mul")
    public int mulPost(@RequestBody CalculatorRequest request){
        return calculatorService.mul(request.getA(), request.getB());
    }
    @PostMapping("/div")
    public int divPost(@RequestBody CalculatorRequest request){
        return calculatorService.div(request.getA(), request.getB());
    }
    @GetMapping("/add/{a}/{b}")
    public int addPath(@PathVariable int a, @PathVariable int b){
        return calculatorService.add(a,b);
    }
    @GetMapping("/sub/{a}/{b}")
    public int subPath(@PathVariable int a, @PathVariable int b){
        return calculatorService.sub(a,b);
    }
    @GetMapping("/mul/{a}/{b}")
    public int mulPath(@PathVariable int a, @PathVariable int b){
        return calculatorService.mul(a,b);
    }
    @GetMapping("/div/{a}/{b}")
    public int divPath(@PathVariable int a, @PathVariable int b){
        return calculatorService.div(a,b);
    }

}
