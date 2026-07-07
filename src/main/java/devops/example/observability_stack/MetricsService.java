package devops.example.observability_stack;

import io.micrometer.core.instrument.Counter;
import io.micrometer.core.instrument.Gauge;
import io.micrometer.core.instrument.MeterRegistry;
import io.micrometer.core.instrument.Timer;
import org.springframework.stereotype.Service;

import java.util.concurrent.atomic.AtomicInteger;

@Service
public class MetricsService {

    private final Counter requestCounter;
    private final Timer requestTimer;

    private final AtomicInteger activeRequests = new AtomicInteger();

    public MetricsService(MeterRegistry registry) {

        requestCounter = Counter.builder("demo_requests_total")
                .description("Total processed requests")
                .register(registry);

        requestTimer = Timer.builder("demo_request_duration")
                .description("Request duration")
                .register(registry);

        Gauge.builder("demo_active_requests", activeRequests, AtomicInteger::get)
                .description("Currently active requests")
                .register(registry);
    }

    public Counter getRequestCounter() {
        return requestCounter;
    }

    public Timer getRequestTimer() {
        return requestTimer;
    }

    public AtomicInteger getActiveRequests() {
        return activeRequests;
    }
}
