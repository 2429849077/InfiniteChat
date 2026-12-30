package com.shanyangcode.realtimeservice.websocket;

import io.netty.bootstrap.ServerBootstrap;
import io.netty.channel.ChannelInitializer;
import io.netty.channel.ChannelPipeline;
import io.netty.channel.nio.NioEventLoopGroup;
import io.netty.channel.socket.SocketChannel;
import io.netty.channel.socket.nio.NioServerSocketChannel;
import io.netty.handler.codec.http.HttpObjectAggregator;
import io.netty.handler.codec.http.HttpServerCodec;
import io.netty.handler.codec.http.websocketx.WebSocketServerProtocolHandler;
import io.netty.handler.timeout.IdleStateHandler;
import io.netty.util.NettyRuntime;
import jakarta.annotation.PostConstruct;
import jakarta.annotation.PreDestroy;
import lombok.RequiredArgsConstructor;
import org.springframework.context.annotation.Configuration;
import org.springframework.data.redis.core.StringRedisTemplate;
import org.springframework.kafka.core.KafkaTemplate;

@Configuration
@RequiredArgsConstructor
public class NettyService {


    private final int port = 9101;


    private final NioEventLoopGroup bossGroup = new NioEventLoopGroup(1);


    private final NioEventLoopGroup workerGroup = new NioEventLoopGroup(NettyRuntime.availableProcessors() * 2);

    private final StringRedisTemplate stringRedisTemplate;

    private final KafkaTemplate<String, String> kafkaTemplate;


    @PostConstruct
    public void start() throws InterruptedException {
        run();
    }


    public void run() throws InterruptedException {

        ServerBootstrap serverBootstrap = new ServerBootstrap();
        serverBootstrap.group(bossGroup, workerGroup)   //设置线程组
                .channel(NioServerSocketChannel.class)  //使用NIO传输
                .childHandler(new ChannelInitializer<SocketChannel>() {

                    @Override
                    protected void initChannel(SocketChannel socketChannel) {
                        //管道处理器链
                        ChannelPipeline channelPipeline = socketChannel.pipeline();
                        channelPipeline.addLast(new IdleStateHandler(6000, 0, 0));
                        channelPipeline.addLast(new HttpServerCodec());                 //Http请求编解码器

                        channelPipeline.addLast(new HttpObjectAggregator(65536));   //聚合Http请求，最大长度64KB
                        channelPipeline.addLast(new WebSocketAuthHeader(stringRedisTemplate));  //验证
                        channelPipeline.addLast(new WebSocketServerProtocolHandler("/ws/netty"));   //处理WebSocket握手和帧，路径
                        channelPipeline.addLast(new WebSocketHandler(kafkaTemplate,stringRedisTemplate));        //自己的业务处理器
                    }
                });

        serverBootstrap.bind(port).sync();  //绑定短裤，等待客户端连接
    }


    @PreDestroy
    public void destroy() {
        bossGroup.shutdownGracefully();
        workerGroup.shutdownGracefully();
    }
}