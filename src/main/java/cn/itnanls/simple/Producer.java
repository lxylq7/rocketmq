package cn.itnanls.simple;

import org.apache.rocketmq.client.producer.DefaultMQProducer;

public class Producer {
    public static void main(String[] args) {
        //谁来发
        DefaultMQProducer producer = new DefaultMQProducer("group1");
        
    }
}
