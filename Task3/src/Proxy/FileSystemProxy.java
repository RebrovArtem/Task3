package Proxy;

public class FileSystemProxy implements FileSystem{
    private RealFileSystem realFileSystem;
    private String user;

    public FileSystemProxy(String user) {
        this.user = user;
        this.realFileSystem = new RealFileSystem();
    }

    @Override
    public void readFile(String name) {
        System.out.println("Checking");
        if (user.equals("admin")){
            realFileSystem.readFile(name);
        } else {
            System.out.println("No rights");
        }
    }

    @Override
    public void writeFile(String name, String data) {
        System.out.println("Checking");
        if (user.equals("admin")){
            realFileSystem.writeFile(name,data);
        } else {
            System.out.println("No rights");
        }
    }
}
