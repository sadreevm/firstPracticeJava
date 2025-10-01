interface Convertable{
    double convert(double temp);
}

class CelsiusToKelvin implements Convertable {
    public double convert(double celsius) {
        return celsius + 273.15;
    }
}

class CelsiusToFahrenheit implements Convertable {
    public double convert(double celsius) {
        return (celsius * 9/5) + 32;
    }
}

void main() {
    CelsiusToKelvin ctk = new CelsiusToKelvin();
    System.out.println(ctk.convert(47) + " kelvin");

    CelsiusToFahrenheit ctf = new CelsiusToFahrenheit();
    System.out.println(ctf.convert(47) + " fahrenheit" );
}
