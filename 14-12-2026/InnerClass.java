
class CPU {

    double price;

    class Processor {

        double cores;
        String manufacturer;

        double getCache() {
            return 3.5;
        }
    }

    protected class RAM {

        double memory;
        String manufacturer;

        double getClockspeed() {
            return 6.3;
        }
    }
}

class InnerClass {

    public static void main(String[] args) {
        CPU cpu = new CPU();

        CPU.Processor proce = cpu.new Processor();
        CPU.RAM ram = cpu.new RAM();

        System.out.println("Processor Cache= " + proce.getCache());
        System.out.println("Ram Clock Speed= " + ram.getClockspeed());
    }

}
