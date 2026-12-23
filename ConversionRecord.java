package UniversalConveter;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.math.BigInteger;

public class ConversionRecord {

    private final String originalNumber;
    private final String result;

    private final NumberSystem source;
    private final NumberSystem destination;

    private final BigInteger decimalValue;
    private final LocalDateTime timestamp;

    // Constructor untuk konversi baru
    public ConversionRecord(
            String originalNumber,
            String result,
            NumberSystem source,
            NumberSystem destination,
            BigInteger decimalValue) {

        this(
                originalNumber,
                result,
                source,
                destination,
                decimalValue,
                LocalDateTime.now());
    }

    // Constructor untuk membaca data CSV
    public ConversionRecord(
            String originalNumber,
            String result,
            NumberSystem source,
            NumberSystem destination,
            BigInteger decimalValue,
            LocalDateTime timestamp) {

        this.originalNumber = originalNumber;
        this.result = result;
        this.source = source;
        this.destination = destination;
        this.decimalValue = decimalValue;
        this.timestamp = timestamp;
    }

    public String getOriginalNumber() {
        return originalNumber;
    }

    public String getResult() {
        return result;
    }

    public NumberSystem getSource() {
        return source;
    }

    public NumberSystem getDestination() {
        return destination;
    }

    public BigInteger getDecimalValue() {
        return decimalValue;
    }

    public String getTimestamp() {

        DateTimeFormatter formatter = DateTimeFormatter.ofPattern(
                "dd-MM-yyyy HH:mm:ss");

        return timestamp.format(formatter);
    }

    @Override
    public String toString() {

        return "Waktu          : " + getTimestamp() +
                "\nBilangan Asal  : " + originalNumber +
                "\nBasis Asal     : " + source.getInformation() +
                "\nNilai Desimal  : " + decimalValue +
                "\nBasis Tujuan   : " + destination.getInformation() +
                "\nHasil          : " + result;
    }
}