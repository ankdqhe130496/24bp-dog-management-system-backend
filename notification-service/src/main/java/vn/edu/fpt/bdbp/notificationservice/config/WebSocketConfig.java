package vn.edu.fpt.bdbp.notificationservice.config;

import org.springframework.context.annotation.Configuration;
import org.springframework.messaging.simp.config.MessageBrokerRegistry;
import org.springframework.web.socket.config.annotation.EnableWebSocketMessageBroker;
import org.springframework.web.socket.config.annotation.StompEndpointRegistry;
import org.springframework.web.socket.config.annotation.WebSocketMessageBrokerConfigurer;

@Configuration
@EnableWebSocketMessageBroker
public class WebSocketConfig implements WebSocketMessageBrokerConfigurer {

    @Override
    public void registerStompEndpoints(StompEndpointRegistry registry) {
        // Điểm kết nối dành cho Client (React)
        // Dùng SockJS để hỗ trợ các trình duyệt cũ không có WebSocket
        registry.addEndpoint("/ws")
                .setAllowedOriginPatterns("*") // Cho phép React gọi vào
                .withSockJS();
    }

    @Override
    public void configureMessageBroker(MessageBrokerRegistry registry) {
        // Cấu hình tiền tố để client lắng nghe (Subscribe)
        registry.enableSimpleBroker("/topic");

        // Cấu hình tiền tố để client gửi tin lên server (nếu cần)
        registry.setApplicationDestinationPrefixes("/app");
    }
}