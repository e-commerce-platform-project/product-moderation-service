package ru.ivanov.ecommerceplatformproject.requestmoderationservice.event.listener;

import lombok.RequiredArgsConstructor;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.messaging.handler.annotation.Payload;
import org.springframework.stereotype.Component;
import ru.ivanov.ecommerceplatformproject.requestmoderationservice.service.ModerationService;
import ru.ivanov.ecommerceplatformproject.sharedlibs.event.request.brand.BrandCreationRequestSubmitted;
import ru.ivanov.ecommerceplatformproject.sharedlibs.event.request.product.ProductCreationRequestSubmitted;

@Component
@RequiredArgsConstructor
public class EventListener {

    private final ModerationService moderationService;

    @KafkaListener(topics = "product.request.submitted")
    public void handleProductCreationRequestSubmitted(@Payload ProductCreationRequestSubmitted event) {
        moderationService.processProductCreationRequestSubmitted(event);
    }

    @KafkaListener(topics = "brand.request.submitted")
    public void handleBrandCreationRequestSubmitted(@Payload BrandCreationRequestSubmitted event) {
        moderationService.processBrandCreationRequestSubmitted(event);
    }
}