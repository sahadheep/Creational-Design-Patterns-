public class ClassicMain {

    public static void main(String[] args) {
        ClassicComputerBuilder builder = new ClassicDesktopComputerBuilder();
        ClassicComputerDirector director = new ClassicComputerDirector(builder);

        ClassicComputer computer = director.constructGamingDesktop();
        System.out.println(computer);
    }
}
