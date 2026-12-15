package bigdecimaljava;

import java.math.BigDecimal;
import java.text.NumberFormat;
import java.util.Locale;

public class BigDecimalJava {
  public static void main(String[] args) {
    BigDecimal precio = new BigDecimal("12345.67");

    NumberFormat formatoEs = NumberFormat.getCurrencyInstance(Locale.of("es", "ES"));

    System.out.println(formatoEs.format(precio));

    // Formato para Chile ($)
    NumberFormat formatoCl = NumberFormat.getCurrencyInstance(Locale.of("es", "CL"));

    System.out.println(formatoCl.format(precio) + " clp " );
  }
}
