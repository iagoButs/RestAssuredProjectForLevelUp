package utils;

import org.testcontainers.containers.GenericContainer;
import org.testcontainers.utility.DockerImageName;

import static com.github.tomakehurst.wiremock.client.WireMock.configureFor;


public class DockerController {
    public static final GenericContainer<?> wiremockContainer =
            new GenericContainer<>(DockerImageName.parse("wiremock/wiremock:latest"))
                    .withExposedPorts(8080);

    public static String getBaseUrl() {
        return "http://" + wiremockContainer.getHost() + ":" + wiremockContainer.getMappedPort(8080);
    }

    public static void startWireMock() {
        if (!wiremockContainer.isRunning()) {
            wiremockContainer.start();

            String host = wiremockContainer.getHost();
            Integer port = wiremockContainer.getMappedPort(8080);

            configureFor(host, port);
        }
    }

    public static void stopWireMock() {
        if (wiremockContainer.isRunning()) {
            wiremockContainer.stop();
        }
    }

}
