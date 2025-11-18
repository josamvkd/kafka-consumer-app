package com.josamtechie.kafka.consumer.api.consumer;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;

@Service
public class KafkaMessageListener
{
    Logger log = LoggerFactory.getLogger(KafkaMessageListener.class);

    @KafkaListener(topics = "josamtechie-demo3")
    public void consumeMessageFromTopic(String message)
    {
        log.info("Consumer1 consume the message {} ",message);
    }
    // To demonstrate multiple consumer instances consuming the same topic
    @KafkaListener(topics = "josamtechie-demo3")
    public void consumeMessageFromTopic1(String message)
    {
        log.info("Consumer2 consume the message {} ",message);
    }

    @KafkaListener(topics = "josamtechie-demo3")
    public void consumeMessageFromTopic2(String message)
    {
        log.info("Consumer3 consume the message {} ",message);
    }

    @KafkaListener(topics = "josamtechie-demo3")
    public void consumeMessageFromTopic3(String message)
    {
        log.info("Consumer4 consume the message {} ",message);
    }

    @KafkaListener(topics = "josamtechie-demo3")
    public void consumeMessageFromTopic4(String message)
    {
        log.info("Consumer5 consume the message {} ",message);
    }

    @KafkaListener(topics = "josamtechie-demo3")
    public void consumeMessageFromTopic5(String message)
    {
        log.info("Consumer6 consume the message {} ",message);
    }


}
