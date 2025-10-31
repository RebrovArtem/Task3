package Builder;

public class Worker {
    private String name;
    private String faculty;
    private boolean hasLaptop;
    private Worker(WorkerBuilder workerBuilder){
        name = workerBuilder.name;
        faculty = workerBuilder.faculty;
        hasLaptop = workerBuilder.hasLaptop;
    }

    public String getName() {
        return name;
    }
    public String getFaculty() {
        return faculty;
    }
    public boolean isHasLaptop() {
        return hasLaptop;
    }

    @Override
    public String toString() {
        return "Worker{" + "name='" + name + '\'' + ", faculty='" + faculty + '\'' + ", hasLaptop=" + hasLaptop + '}';
    }

    public static class WorkerBuilder {
        private String name;
        private String faculty;
        private boolean hasLaptop;
        public WorkerBuilder(String name, String faculty){
            this.name = name;
            this.faculty = faculty;
        }
        public WorkerBuilder setHasLaptop(boolean hasLaptop) {
            this.hasLaptop = hasLaptop;
            return this;
        }
        public Worker build() {
            return new Worker(this);
        }
    }
}
