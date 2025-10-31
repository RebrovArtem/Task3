package Proxy;

public class Test {
    public static void main(String[] args) {
        FileSystem user = new FileSystemProxy("user");
        FileSystem admin = new FileSystemProxy("admin");
        user.readFile("File.txt");
        System.out.println();
        admin.readFile("File.txt");

    }
}
