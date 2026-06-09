/**
 * A storage-focused cloud resource, optimized for database indexing.
 */
public class DatabaseNode extends CloudResource {

    private int storageCapacityGb;

    public DatabaseNode(String resourceId, int storageCapacityGb) {
        super(resourceId);
        this.storageCapacityGb = storageCapacityGb;
    }

    @Override
    public void allocateMemory(int gigabytes) {
        System.out.println("Reserving " + gigabytes + " GB RAM for database indexing.");
    }

    @Override
    public String generateHealthReport() {
        return isActive
                ? "DatabaseNode " + resourceId + " (" + storageCapacityGb + " GB): Healthy"
                : "DatabaseNode " + resourceId + " (" + storageCapacityGb + " GB): Offline";
    }

    @Override
    public int getUptime() {
        return 48;
    }

    public int getStorageCapacityGb() {
        return storageCapacityGb;
    }
}
