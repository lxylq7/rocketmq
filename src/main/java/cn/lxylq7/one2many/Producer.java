package cn.lxylq7.one2many;

import org.apache.rocketmq.client.producer.DefaultMQProducer;
import org.apache.rocketmq.client.producer.SendResult;
import org.apache.rocketmq.common.message.Message;

public class Producer {
    public static void main(String[] args) throws Exception {
        //谁来发
        DefaultMQProducer producer = new DefaultMQProducer("group1");
        //发给 namesrv
        producer.setNamesrvAddr("localhost:9876");
        producer.start();
        //怎么发 发什么
        for (int i = 0; i < 10; i++) {
            String msg = "Hello RocketMQ" + i;
            Message message = new Message("topic3", "tag1", msg.getBytes());
            SendResult sendResult = producer.send(message);
            //发的结果
            System.out.println(sendResult);
        }
        //打扫战场后，关闭生产者
        producer.shutdown();
    }
}
