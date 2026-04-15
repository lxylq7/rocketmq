package cn.lxylq7.one2many;

import org.apache.rocketmq.client.consumer.DefaultMQPushConsumer;
import org.apache.rocketmq.client.consumer.listener.ConsumeConcurrentlyContext;
import org.apache.rocketmq.client.consumer.listener.ConsumeConcurrentlyStatus;
import org.apache.rocketmq.client.consumer.listener.MessageListenerConcurrently;
import org.apache.rocketmq.common.message.MessageExt;
import org.apache.rocketmq.common.protocol.heartbeat.MessageModel;

import java.util.List;

public class ConSumerone2many {
    public static void main(String[] args) throws Exception {
        //谁来收
        DefaultMQPushConsumer consumer = new DefaultMQPushConsumer("group1");
        //从哪里收消息
        consumer.setNamesrvAddr("localhost:9876");
        //消息的消费模式 默认使用的是clustering模式 负载均衡模式
        //consumer.setMessageModel(MessageModel.CLUSTERING);
        //设置广播模式
        consumer.setMessageModel(MessageModel.BROADCASTING);
        //监听哪个消息队列
        consumer.subscribe("topic3","*");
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
