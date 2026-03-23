public class Param {
  public static void main(String args[]) {

    if (args.length == 0) return;

    for(int i = 0; i < args.length; i++) {
      System.out.println("Elemento: " + i + " = " + args[i]);
    }
  }
}
