package Proxy;

public class RealFileSystem implements FileSystem{
    @Override
    public void readFile(String name) {
        System.out.println("Reading file " + name);
    }

    @Override
    public void writeFile(String name, String data) {
        System.out.println("Write to file " + name);
    }
}
