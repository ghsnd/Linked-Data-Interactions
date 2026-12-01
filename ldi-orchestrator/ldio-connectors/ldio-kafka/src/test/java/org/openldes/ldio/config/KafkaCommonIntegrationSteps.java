package org.openldes.ldio.config;

import io.cucumber.java.en.Given;
import org.springframework.kafka.test.EmbeddedKafkaBroker;
import org.springframework.kafka.test.EmbeddedKafkaKraftBroker;

public class KafkaCommonIntegrationSteps extends KafkaIntegrationTest  {
	public static String topic;
	public static final String bootstrapServer;
	private static final EmbeddedKafkaBroker embeddedKafkaBroker;
	static {
		// The KRaft broker listens on a random port, so the bootstrap address is only known after startup
		embeddedKafkaBroker = new EmbeddedKafkaKraftBroker(1, 1);
		embeddedKafkaBroker.afterPropertiesSet();
		bootstrapServer = embeddedKafkaBroker.getBrokersAsString();
	}

	@Given("^I create a topic for my scenario: (.*)$")
	public void iCreateATopic(String topic) {
		this.topic = topic;
		embeddedKafkaBroker.addTopics(topic);
	}

}
