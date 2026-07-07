package devops.example.observability_stack;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Random;

@RestController
public class DemoController {

    private final Random random = new Random();
    private final MetricsService metricsService;

    public DemoController(MetricsService metricsService) {
        this.metricsService = metricsService;
    }

    @GetMapping("/api/test")
    public ResponseEntity<String> test() throws InterruptedException {

        long start = System.nanoTime();

        metricsService.getRequestCounter().increment();

        metricsService.getActiveRequests().incrementAndGet();

        int latency = random.nextInt(2000);

        Thread.sleep(latency);

        int chance = random.nextInt(100);

        if (chance < 70) {
            metricsService.getRequestTimer()
                    .record(System.nanoTime() - start, java.util.concurrent.TimeUnit.NANOSECONDS);
            return ResponseEntity.ok("OK NEW VERSION");
        }

        if (chance < 85) {
            metricsService.getRequestTimer()
                    .record(System.nanoTime() - start, java.util.concurrent.TimeUnit.NANOSECONDS);
            return ResponseEntity.status(404).body("NOT FOUND");
        }

        if (chance < 95) {
            metricsService.getRequestTimer()
                    .record(System.nanoTime() - start, java.util.concurrent.TimeUnit.NANOSECONDS);
            return ResponseEntity.status(500).body("ERROR");
        }
        metricsService.getRequestTimer()
                .record(System.nanoTime() - start, java.util.concurrent.TimeUnit.NANOSECONDS);
        return ResponseEntity.status(503).body("UNAVAILABLE");
    }
}
