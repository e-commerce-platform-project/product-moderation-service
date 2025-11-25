package ru.ivanov.ecommerceplatformproject.requestmoderationservice.event.publisher;

import lombok.RequiredArgsConstructor;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Component;
import ru.ivanov.ecommerceplatformproject.sharedlibs.event.request.brand.BrandCreationRequestApproved;
import ru.ivanov.ecommerceplatformproject.sharedlibs.event.request.product.ProductCreationRequestApproved;

@Component
@RequiredArgsConstructor
public class EventPublisher {

    private final KafkaTemplate<String, Object> kafkaTemplate;

    public void sendProductCreationRequestApproved(ProductCreationRequestApproved event) {
        kafkaTemplate.send("product.request.approved", event);
    }

    public void sendBrandCreationRequestApproved(BrandCreationRequestApproved event) {
        kafkaTemplate.send("brand.request.approved", event);
    }
}