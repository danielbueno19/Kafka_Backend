package com.kafka_backend.listener;

import lombok.extern.log4j.Log4j2;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.kafka.annotation.TopicPartition;
import org.springframework.stereotype.Component;

@Log4j2
@Component
public class ConsumidorListener {

    @KafkaListener(
            groupId = "grupo-1",
            topicPartitions = @TopicPartition(topic = "str-topic", partitions = {"0"}),
            containerFactory = "containerFactory"
    )
    public void listener_1 (String mensaje){
        log.info("LISTENER1 ::: Recibiendo un mensaje {}", mensaje);
    }

    @KafkaListener(
            groupId = "grupo-1",
            topicPartitions = @TopicPartition(topic = "str-topic", partitions = {"1"}),
            containerFactory = "containerFactory"
    )
    public void listener_2 (String mensaje){
        log.info("LISTENER2 ::: Recibiendo un mensaje {}", mensaje);
    }

    @KafkaListener(
            groupId = "grupo-2",
            topics = "str-topic",
            containerFactory = "containerFactory"
    )
    public void listener_4 (String mensaje){
        log.info("LISTENER3 ::: Recibiendo un mensaje {}", mensaje);
    }
}
