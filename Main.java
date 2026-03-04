class Banner {
    void showBanner() {
        System.out.println("=============================");
        System.out.println("      OOPS BANNER APP        ");
        System.out.println("      Created by Janani      ");
        System.out.println("=============================");
    }
}

public class Main {
    public static void main(String[] args) {
        Banner obj = new Banner();
        obj.showBanner();
    }
}