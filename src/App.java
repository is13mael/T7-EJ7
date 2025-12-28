public class App {
    public static void main(String[] args) throws Exception {
        int[] num = new int[100];

        for(int i = 0; i < 100; i++){
            num[i] = (int)(Math.random()*21);
        }

        System.out.println("Números generados:");
        for(int i = 0; i < 100; i++){
            System.out.println(num[i] + " ");
        }

        System.out.println("Introduce los valores que quieres sustituir:");
        int buscar = Integer.parseInt(System.console().readLine());

        System.out.println("Introduce un nuevo valor:");
        int nuevo = Integer.parseInt(System.console().readLine());

        System.out.println("Resultado:");
        for(int i = 0; i < 100; i++){
            if (num[i] == buscar) {
                num[i] = nuevo;
                System.out.print("*" + nuevo + "* ");
            }else{
                System.out.print(num[i] + " ");
            }
        }
    }
}
