package cn.lxylq7.type;

import org.apache.rocketmq.client.producer.DefaultMQProducer;
import org.apache.rocketmq.client.producer.SendCallback;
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
        /*
        for (int i = 0; i < 10; i++) {
            //同步发送
            String msg = "Hello RocketMQ" + i;
            Message message = new Message("topic3", "tag1", msg.getBytes());
            SendResult sendResult = producer.send(message);
            //发的结果
            System.out.println(sendResult);
        }
        */
        for (int i = 0; i < 10; i++) {
            //异步发送
            String msg = "Hello RocketMQ yibu" + i;
            Message message = new Message("topic3", "tag1", msg.getBytes());
            /*
            producer.send(message, new SendCallback() {
                //发送成功的回调方法
                @Override
                public void onSuccess(SendResult sendResult) {
                    System.out.println("发送成功");
                }
                //发送失败的回调方法
                @Override
                public void onException(Throwable throwable) {
                    //业务逻辑
                    System.out.println(throwable);
                }
                */

            //单向消息
            //producer.sendOneway(message);

            //延时消息 分别设置每一条消息的延时时间
            message.setDelayTimeLevel(3);
            SendResult sendResult = producer.send(message);
        };
            //先执行的是
            //System.out.println("异步发送完成");



        //打扫战场后，关闭生产者
        //producer.shutdown();
    }
}
