import java.io.*;
import java.nio.charset.StandardCharsets;
import java.util.Arrays;
import java.util.Scanner;
import java.util.regex.Pattern;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {

    private static void parsLine(String str) {
        String name , address , phone;
        Scanner sc = new Scanner(str);
        sc.useDelimiter(",");
        while (sc.hasNext()) {
            name = sc.next();
            address = sc.next();
            phone = sc.next();

            System.out.println("name: " + name + " - address: " + address + " - phone: " + phone);
        }

        sc.close();

    }
    public static void main(String[] args) throws FileNotFoundException, IOException, ClassNotFoundException {

//        Student s1 = new Student(1111 , "ali" , 99);
//
        File file = new File("students.txt");
//        ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(  file) );
//
//        oos.writeObject(s1);

//        ObjectInputStream ois = new ObjectInputStream(new FileInputStream(file));
//        Student student  = (Student) ois.readObject();
//
//        System.out.println(student);










//        File file = new File("test.txt");
//
//        Scanner input = new Scanner(file);
////        Scanner input = new Scanner("AAA,BBB,CCC");
//
////        input.useDelimiter("\\D+");
////        input.useDelimiter(Pattern.compile(","));
//
//        while (input.hasNextLine()) {
//
//            parsLine(input.nextLine());
//        }




















//        FileWriter fr = new FileWriter("abc.txt", true);
//        PrintWriter pr = new PrintWriter(fr , true);
//
//        pr.println(98);
//        pr.write(98);
//        pr.flush();
//        pr.close();

//        BufferedReader br = new BufferedReader(new FileReader("test.txt"));
//
//        String line = br.readLine();
//        while (line != null) {
//
//            System.out.println(line);
//            line = br.readLine();
//        }

//        BufferedWriter bw = new BufferedWriter(new FileWriter("test.txt" , true ) ) ;
//        bw.write("I don't know to do ");
//        bw.newLine();
//        bw.write("I am messed up");
//        bw.flush();
//        bw.close();


//        File file = new File("output.txt");
//        FileReader fr = new FileReader(file);
//
//        char [] ch = new  char[(int) file.length()];
//        fr.read(ch);
//        for (char c : ch) {
//            System.out.print(c);
//        }
//        fr.close();


//        String s = "Hello file";
//
//        fw.write("AA");
//        fw.write("\n");
//        fw.write("BB");
//        fw.close();


//        File f = new File("folder" , "Aiysha.txt");

//        FileInputStream fis = new FileInputStream(f);
//        int input;
//
//        while (((input = fis.read()) != -1)) {
//            System.out.print((char)input);
//        }

//        FileOutputStream fos = new FileOutputStream(f);
//        fos.write("I love Ayisha".getBytes());



//        f.createNewFile();


//        for (String s : f.list()) {
//            System.out.println(s);
//        }


//        f.mkdirs();
//        f.delete();

//        File file = new File("D:\\abc.txt");
//        System.out.println(file.exists());
//        file.createNewFile();
//        System.out.println(file.exists());


//        FileOutputStream fos = new FileOutputStream("D:\\test .txt");
//        fos.write(" مرحب".getBytes());


//        FileInputStream fis = new FileInputStream("D:\\a.txt");
//
//        byte[] b = new byte[3];
//        fis.read(b);
//        String s = new String(b);
//        System.out.println(s);

//        int data ;
//        while ((data = fis.read()) != -1 ) {
//            System.out.println((char)data);
//        }

//        System.out.println( (char) fis.read());
//        System.out.println( (char) fis.read());
//        System.out.println( (char) fis.read());
//        System.out.println(  fis.read());

    }


}