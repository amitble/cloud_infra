public abstract class CloudResource implements Monitorable {

    protected String resourceId;
    protected boolean isActive;

    public CloudResource(String resourceId) {
        this.resourceId = resourceId;
        this.isActive = false;
    }

    public void togglePower() {
        this.isActive = !this.isActive;
        String state = this.isActive ? "ON" : "OFF";
        System.out.println("Resource " + this.resourceId + " is now " + state);
    }

    public abstract void allocateMemory(int gigabytes);
}
