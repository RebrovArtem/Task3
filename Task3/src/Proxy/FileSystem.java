package Proxy;

public interface FileSystem {
    void readFile(String name);
    void writeFile(String name, String data);
}
