package guilherme.calc;

import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class MathController {

    // 0. Soma (Original)
    @RequestMapping(value = "/soma/{n1}/{n2}", method = RequestMethod.GET)
    public double soma(@PathVariable(value = "n1") String n1, @PathVariable(value = "n2") String n2) throws Exception {
        if (!isNumeric(n1) || !isNumeric(n2)) throw new Exception("Parâmetros inválidos.");
        return convertToDouble(n1) + convertToDouble(n2);
    }

    // 1. Subtração
    @RequestMapping(value = "/subtracao/{n1}/{n2}", method = RequestMethod.GET)
    public double subtracao(@PathVariable(value = "n1") String n1, @PathVariable(value = "n2") String n2) throws Exception {
        if (!isNumeric(n1) || !isNumeric(n2)) throw new Exception("Parâmetros inválidos.");
        return convertToDouble(n1) - convertToDouble(n2);
    }

    // 2. Multiplicação
    @RequestMapping(value = "/multiplicacao/{n1}/{n2}", method = RequestMethod.GET)
    public double multiplicacao(@PathVariable(value = "n1") String n1, @PathVariable(value = "n2") String n2) throws Exception {
        if (!isNumeric(n1) || !isNumeric(n2)) throw new Exception("Parâmetros inválidos.");
        return convertToDouble(n1) * convertToDouble(n2);
    }

    // 3. Divisão
    @RequestMapping(value = "/divisao/{n1}/{n2}", method = RequestMethod.GET)
    public double divisao(@PathVariable(value = "n1") String n1, @PathVariable(value = "n2") String n2) throws Exception {
        if (!isNumeric(n1) || !isNumeric(n2)) throw new Exception("Parâmetros inválidos.");
        double divisor = convertToDouble(n2);
        if (divisor == 0) throw new Exception("Impossível dividir por zero.");
        return convertToDouble(n1) / divisor;
    }

    // 4. Raiz Quadrada
    @RequestMapping(value = "/raiz-quadrada/{n1}", method = RequestMethod.GET)
    public double raizQuadrada(@PathVariable(value = "n1") String n1) throws Exception {
        if (!isNumeric(n1)) throw new Exception("Parâmetro inválido.");
        double num = convertToDouble(n1);
        if (num < 0) throw new Exception("Não existe raiz quadrada real de número negativo.");
        return Math.sqrt(num);
    }

    // 5. Raiz Cúbica
    @RequestMapping(value = "/raiz-cubica/{n1}", method = RequestMethod.GET)
    public double raizCubica(@PathVariable(value = "n1") String n1) throws Exception {
        if (!isNumeric(n1)) throw new Exception("Parâmetro inválido.");
        return Math.cbrt(convertToDouble(n1));
    }

    // 6. Potência
    @RequestMapping(value = "/potencia/{n1}/{n2}", method = RequestMethod.GET)
    public double potencia(@PathVariable(value = "n1") String n1, @PathVariable(value = "n2") String n2) throws Exception {
        if (!isNumeric(n1) || !isNumeric(n2)) throw new Exception("Parâmetros inválidos.");
        return Math.pow(convertToDouble(n1), convertToDouble(n2));
    }

    // 7. Binário (Retorna String pois a representação binária é um texto de 0s e 1s)
    @RequestMapping(value = "/binario/{n1}", method = RequestMethod.GET)
    public String binario(@PathVariable(value = "n1") String n1) throws Exception {
        if (!isNumeric(n1)) throw new Exception("Parâmetro inválido.");
        // Converte para Long (pegando a parte inteira) para fazer a conversão binária
        long num = (long) convertToDouble(n1);
        return Long.toBinaryString(num);
    }

    // 8. Potência de 10
    @RequestMapping(value = "/potencia-de-dez/{n1}", method = RequestMethod.GET)
    public double potenciaDeDez(@PathVariable(value = "n1") String n1) throws Exception {
        if (!isNumeric(n1)) throw new Exception("Parâmetro inválido.");
        return Math.pow(10, convertToDouble(n1));
    }

    // 9. Fatorial
    @RequestMapping(value = "/fatorial/{n1}", method = RequestMethod.GET)
    public double fatorial(@PathVariable(value = "n1") String n1) throws Exception {
        if (!isNumeric(n1)) throw new Exception("Parâmetro inválido.");
        long num = (long) convertToDouble(n1);
        if (num < 0) throw new Exception("Fatorial não definido para números negativos.");
        
        double fact = 1;
        for (long i = 1; i <= num; i++) {
            fact *= i;
        }
        return fact;
    }

    // 10. Valor de Pi
    @RequestMapping(value = "/pi", method = RequestMethod.GET)
    public double pi() {
        return Math.PI;
    }

    // --- MÉTODOS AUXILIARES ---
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