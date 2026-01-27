package br.com.vinicius.rest_with_spring_boot_and_java_erudio.controllers;

import com.sun.source.tree.DoWhileLoopTree;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/math")
public class MathController {

    @RequestMapping("/sum/{numberOne}/{numberTwo}")
    public Double sum(
            @PathVariable("numberOne") String numberOne,
            @PathVariable("numberTwo")String numberTwo
    ) throws Exception {
        // if(!isNumeric(numberOne) || !isNumeric(numberTwo)) throw new IllegalArgumentException(); // Exception generic
        if(!isNumeric(numberOne) || !isNumeric(numberTwo)) throw new UnsupportedOperationException("Please set a numeric Value");
        return convertToDouble(numberOne) + convertToDouble(numberTwo);
    }

    @RequestMapping("/subtraction/{numberOne}/{numberTwo}")
    public Double subtration(
            @PathVariable("numberOne") String numberOne,
            @PathVariable("numberTwo")String numberTwo
    ) throws Exception {
        // if(!isNumeric(numberOne) || !isNumeric(numberTwo)) throw new IllegalArgumentException(); // Exception generic
        if(!isNumeric(numberOne) || !isNumeric(numberTwo)) throw new UnsupportedOperationException("Please set a numeric Value");
        return convertToDouble(numberOne) - convertToDouble(numberTwo);
    }

    @RequestMapping("/multiplication/{numberOne}/{numberTwo}")
    public Double multiplication(
            @PathVariable("numberOne") String numberOne,
            @PathVariable("numberTwo")String numberTwo
    ) throws Exception {
        // if(!isNumeric(numberOne) || !isNumeric(numberTwo)) throw new IllegalArgumentException(); // Exception generic
        if(!isNumeric(numberOne) || !isNumeric(numberTwo)) throw new UnsupportedOperationException("Please set a numeric Value");
        return convertToDouble(numberOne) * convertToDouble(numberTwo);
    }

    @RequestMapping("/division/{numberOne}/{numberTwo}")
    public Double division(
            @PathVariable("numberOne") String numberOne,
            @PathVariable("numberTwo")String numberTwo
    ) throws Exception {
        if(!isNumeric(numberOne) || !isNumeric(numberTwo)) throw new UnsupportedOperationException("Please set a numeric Value");
        if(isGreaterthanZero(convertToDouble(numberTwo))) throw new UnsupportedOperationException("Division per Zero is not possible");
        return convertToDouble(numberOne) / convertToDouble(numberTwo);
    }

    @RequestMapping("/square/{numberOne}")
    public Double square(
            @PathVariable("numberOne") String numberOne
    ) throws Exception {
        if(!isNumeric(numberOne)) throw new UnsupportedOperationException("Please set a numeric Value");
        return Math.sqrt(convertToDouble(numberOne));
    }

    @RequestMapping("/mean/{numberOne}/{numberTwo}")
    public Double mean(
            @PathVariable("numberOne") String numberOne,
            @PathVariable("numberTwo")String numberTwo
    ) throws Exception {
        if(!isNumeric(numberOne) || !isNumeric(numberTwo)) throw new UnsupportedOperationException("Please set a numeric Value");
        return (convertToDouble(numberOne) + convertToDouble(numberTwo)) / 2;
    }


    private boolean isGreaterthanZero(Double strNumber) {
        return strNumber == 0;
    }

    private Double convertToDouble(String strNumber) throws Exception{
        if (strNumber == null || strNumber.isEmpty()) throw new UnsupportedOperationException("Please set a numeric Value");
        String number = strNumber.replace(",",".");
        return Double.parseDouble(number);
    }

    private boolean isNumeric(String strNumber) {
        if (strNumber == null || strNumber.isEmpty()) return false;
        String number = strNumber.replace(",",".");
        return number.matches("[-+]?[0-9]*\\.?[0-9]+");
    }



}
