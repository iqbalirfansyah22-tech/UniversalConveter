package UniversalConveter;

import java.math.BigInteger;

public class Converter {

    // Mengubah bilangan dari basis asal ke desimal
    public BigInteger toDecimal(
            String number, NumberSystem source) {

        return new BigInteger(
                number.trim(),
                source.getRadix());
    }

    // Mengubah desimal ke basis tujuan
    public String fromDecimal(
            BigInteger decimal,
            NumberSystem destination) {

        return decimal
                .toString(destination.getRadix())
                .toUpperCase();
    }

    // Melakukan konversi secara keseluruhan
    public String convert(
            String number,
            NumberSystem source,
            NumberSystem destination) {

        BigInteger decimal = toDecimal(number, source);

        return fromDecimal(decimal, destination);
    }

    // Menampilkan nilai perantara desimal
    public BigInteger getDecimalValue(
            String number, NumberSystem source) {

        return toDecimal(number, source);
    }

}
