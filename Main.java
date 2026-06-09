import java.util.Arrays;
import java.util.List;

public class Main {

    public static void main(String[] args) {
        DatacenterConfig.printSop();
        System.out.println();

        ComputeNode node1 = new ComputeNode("C-01", 16);
        DatabaseNode node2 = new DatabaseNode("D-01", 1024);

        CloudResource[] resources = { node1, node2 };

        System.out.println("--- Powering on all nodes ---");
        for (CloudResource resource : resources) {
            resource.togglePower();
        }
        System.out.println();

        System.out.println("--- Allocating memory ---");
        for (CloudResource resource : resources) {
            resource.allocateMemory(32);
        }
        System.out.println();

        System.out.println("--- Health reports ---");
        List<Monitorable> monitored = Arrays.asList(node1, node2);
        for (Monitorable m : monitored) {
            System.out.println(m.generateHealthReport() + " | uptime: " + m.getUptime() + "h");
        }
        System.out.println();

        System.out.println("--- Powering off all nodes ---");
        for (CloudResource resource : resources) {
            resource.togglePower();
        }
    }
}
