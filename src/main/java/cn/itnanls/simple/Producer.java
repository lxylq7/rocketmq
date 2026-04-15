package cn.itnanls.simple;

import org.apache.rocketmq.client.exception.MQBrokerException;
import org.apache.rocketmq.client.exception.MQClientException;
import org.apache.rocketmq.client.producer.DefaultMQProducer;
import org.apache.rocketmq.client.producer.SendResult;
import org.apache.rocketmq.common.message.Message;
import org.apache.rocketmq.remoting.exception.RemotingException;

public class Producer {
    public static void main(String[] args) throws Exception {
        //谁来发
        DefaultMQProducer producer = new DefaultMQProducer("group1");
        //发给 namesrv
        producer.setNamesrvAddr("localhost:9876");
        producer.start();
        //怎么发 发什么
        String msg = "Hello RocketMQ";
        Message message = new Message("topic1", "tag1", msg.getBytes());
        SendResult sendResult = producer.send(message);
        //发的结果
        System.out.println(sendResult);
        //打扫战场
        producer.shutdown();
    }
}
