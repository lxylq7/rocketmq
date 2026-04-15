package cn.lxylq7.type;

import org.apache.rocketmq.client.producer.DefaultMQProducer;
import org.apache.rocketmq.client.producer.SendResult;
import org.apache.rocketmq.common.message.Message;

import java.util.ArrayList;
import java.util.List;

public class ProducerBatch {
    public static void main(String[] args) throws Exception {
        //谁来发
        DefaultMQProducer producer = new DefaultMQProducer("group1");
        //发给 namesrv
        producer.setNamesrvAddr("localhost:9876");
        producer.start();
        List<Message> msgList = new ArrayList<>();

        String msg1 = "Hello RocketMQ batch";
        Message message1 = new Message("topic7","tag1",msg1.getBytes());
        msgList.add(message1);
        String msg2 = "Hello RocketMQ batch";
        Message message2 = new Message("topic7","tag1",msg1.getBytes());
        msgList.add(message2);
        String msg3 = "Hello RocketMQ batch";
        Message message3 = new Message("topic7","tag1",msg1.getBytes());
        msgList.add(message3);

        SendResult sendResult = producer.send(msgList);
        System.out.println(sendResult);
    }
}
