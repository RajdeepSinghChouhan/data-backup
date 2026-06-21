package in.ashokit.config;

import java.util.HashMap;
import java.util.Map;

import org.apache.kafka.clients.consumer.ConsumerConfig;
import org.apache.kafka.common.serialization.StringDeserializer;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.kafka.config.ConcurrentKafkaListenerContainerFactory;
import org.springframework.kafka.core.ConsumerFactory;
import org.springframework.kafka.core.DefaultKafkaConsumerFactory;

import com.fasterxml.jackson.databind.JsonDeserializer;

import in.ashokit.constants.AppConstants;
import in.ashokit.model.Order;

@Configuration
public class MyConsumerConfig {

	
    @Bean
    public ConsumerFactory<String, Order> consumerFactory() {

        Map<String, Object> map = new HashMap<>();

        map.put(ConsumerConfig.BOOTSTRAP_SERVERS_CONFIG,AppConstants.BOOTSTRAP_SERVER_URL);

        map.put(ConsumerConfig.KEY_DESERIALIZER_CLASS_CONFIG ,StringDeserializer.class);

        map.put(ConsumerConfig.VALUE_DESERIALIZER_CLASS_CONFIG,JsonDeserializer.class);

        return new DefaultKafkaConsumerFactory<>(map);
    }
    
    @Bean
    public ConcurrentKafkaListenerContainerFactory<String, Order> kafkaListnerFactory()
    {
    	ConcurrentKafkaListenerContainerFactory<String, Order> factory = new ConcurrentKafkaListenerContainerFactory();
    	factory.setConsumerFactory(consumerFactory());
    	return factory;
    }
}
