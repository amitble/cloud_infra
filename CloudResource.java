/**
 * Shared blueprint for any cloud-managed hardware resource.
 * Cannot be deployed directly; concrete node types must extend this class
 * and decide how memory is allocated for their workload.
 */
public abstract class CloudResource implements Monitorable {

    protected String resourceId;
    protected boolean isActive;

    public CloudResource(String resourceId) {
        this.resourceId = resourceId;
        this.isActive = false;
    }

    /**
     * Flips the active state of the resource and logs the new power status.
     */
    public void togglePower() {
        this.isActive = !this.isActive;
        String state = this.isActive ? "ON" : "OFF";
        System.out.println("Resource " + this.resourceId + " is now " + state);
    }

    /**
     * Each concrete resource type knows how to allocate memory for its own
     * workload (inference, indexing, etc.), so subclasses must implement this.
     */
    public abstract void allocateMemory(int gigabytes);
}
