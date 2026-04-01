package guilherme.calc;

import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class MathController {

    @RequestMapping(value = "/soma/{n1}/{n2}", method = RequestMethod.GET)
    public double soma(
            @PathVariable(value = "n1") String n1,
            @PathVariable(value = "n2") String n2) throws Exception {

        if (!isNumeric(n1) || !isNumeric(n2)) {
            throw new Exception("Parâmetros inválidos: informe valores numéricos.");
        }
        return convertToDouble(n1) + convertToDouble(n2);
    }

    private double convertToDouble(String strNumber) throws Exception {
        if (strNumber == null) throw new Exception("Valor nulo.");
        String number = strNumber.replaceAll(",", ".");
        if (isNumeric(number)) {
            return Double.parseDouble(number);
        } else {
            throw new Exception("Não é possível converter para double.");
        }
    }

    private boolean isNumeric(String strNumber) {
        if (strNumber == null) {
            return false;
        }
        String number = strNumber.replaceAll(",", ".");
        return number.matches("[-+]?[0-9]*\\.?[0-9]+");
    }
}