/**
 * Centralized configuration and standard operating procedures
 * for the data center. Not instantiable - acts purely as a utility holder.
 */
public final class DatacenterConfig {

    public static final String DEFAULT_REGION = "us-east-1";

    private DatacenterConfig() {
    }

    public static void printSop() {
        System.out.println("=== Datacenter Standard Operating Procedure ===");
        System.out.println("Default region: " + DEFAULT_REGION);
        System.out.println("1. All nodes must be toggled ON before memory allocation.");
        System.out.println("2. Health reports must be reviewed before scheduling workloads.");
        System.out.println("3. Nodes must be toggled OFF before decommissioning.");
        System.out.println("===============================================");
    }
}
