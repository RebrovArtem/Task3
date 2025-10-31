package Builder;

public class Test {
    public static void main(String[] args) {
        Worker worker = new Worker.WorkerBuilder("Tom", "Mathematics").setHasLaptop(true).build();
        System.out.println(worker.toString());
    }
}
