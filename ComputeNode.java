/**
 * A compute-focused cloud resource, optimized for inference workloads.
 */
public class ComputeNode extends CloudResource {

    private int cpuCores;

    public ComputeNode(String resourceId, int cpuCores) {
        super(resourceId);
        this.cpuCores = cpuCores;
    }

    @Override
    public void allocateMemory(int gigabytes) {
        System.out.println("Allocating " + gigabytes + " GB RAM for compute inference tasks.");
    }

    @Override
    public String generateHealthReport() {
        return isActive
                ? "ComputeNode " + resourceId + " (" + cpuCores + " cores): Healthy"
                : "ComputeNode " + resourceId + " (" + cpuCores + " cores): Offline";
    }

    @Override
    public int getUptime() {
        return 24;
    }

    public int getCpuCores() {
        return cpuCores;
    }
}
