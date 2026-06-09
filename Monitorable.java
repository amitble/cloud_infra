/**
 * Contract for every observable piece of hardware in the data center.
 * Implementations must expose a way to report health and report uptime
 * so monitoring tooling can guarantee low latency and high availability.
 */
public interface Monitorable {

    String generateHealthReport();

    int getUptime();
}
