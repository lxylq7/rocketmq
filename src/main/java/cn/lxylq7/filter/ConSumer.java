package cn.lxylq7.filter;

import org.apache.rocketmq.client.consumer.DefaultMQPushConsumer;
import org.apache.rocketmq.client.consumer.MessageSelector;
import org.apache.rocketmq.client.consumer.listener.ConsumeConcurrentlyContext;
import org.apache.rocketmq.client.consumer.listener.ConsumeConcurrentlyStatus;
import org.apache.rocketmq.client.consumer.listener.MessageListenerConcurrently;
import org.apache.rocketmq.common.message.MessageExt;

import java.util.List;

public class ConSumer {
    public static void main(String[] args) throws Exception {
        //谁来收
        DefaultMQPushConsumer consumer = new DefaultMQPushConsumer("group1");
        //从哪里收消息
        consumer.setNamesrvAddr("localhost:9876");
        //监听哪个消息队列 按照tag过滤
        //consumer.subscribe("topic8","tag1 || vip");
        //消费者 sql 过滤想要的消息
        consumer.subscribe("topic9", MessageSelector.bySql("age > 18"));
        //处理业务流程 注册监听器
        consumer.registerMessageListener(new MessageListenerConcurrently() {
            @Override
            public ConsumeConcurrentlyStatus consumeMessage(List<MessageExt> list, ConsumeConcurrentlyContext consumeConcurrentlyContext) {
                //写业务，逻辑
                for (MessageExt msg : list) {
                    System.out.println(msg);
                    byte[] body = msg.getBody();
                    System.out.println(new String(body));
                }
                return ConsumeConcurrentlyStatus.CONSUME_SUCCESS;
            }
        });
        //启动消费者
        consumer.start();
        System.out.println("消费者启动成功");
    }
}
