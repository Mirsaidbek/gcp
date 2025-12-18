package dev.said.gcp.configuration.props;

import lombok.Data;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.context.annotation.Configuration;

@Data
@Configuration
@ConfigurationProperties(prefix = "rest-client")
public class RestClientProps {

    private long readTimeoutOfMillis;
    private long connectionTimeoutOfMillis;
}