package ru.ivanov.ecommerceplatformproject.requestmoderationservice.service.impl;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import ru.ivanov.ecommerceplatformproject.requestmoderationservice.event.publisher.EventPublisher;
import ru.ivanov.ecommerceplatformproject.requestmoderationservice.service.ModerationService;
import ru.ivanov.ecommerceplatformproject.sharedlibs.event.request.brand.BrandCreationRequestApproved;
import ru.ivanov.ecommerceplatformproject.sharedlibs.event.request.brand.BrandCreationRequestSubmitted;
import ru.ivanov.ecommerceplatformproject.sharedlibs.event.request.product.ProductCreationRequestApproved;
import ru.ivanov.ecommerceplatformproject.sharedlibs.event.request.product.ProductCreationRequestSubmitted;

import java.time.Instant;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class ModerationServiceImpl implements ModerationService {

    private final EventPublisher eventPublisher;

    @Override
    public void processProductCreationRequestSubmitted(ProductCreationRequestSubmitted productCreationRequestSubmitted) {

        if (true) {
            ProductCreationRequestApproved productCreationRequestApproved = new ProductCreationRequestApproved(
                    UUID.randomUUID(),
                    productCreationRequestSubmitted.requestId(),
                    productCreationRequestSubmitted.initiatorId(),
                    productCreationRequestSubmitted.name(),
                    productCreationRequestSubmitted.description(),
                    productCreationRequestSubmitted.basePrice(),
                    productCreationRequestSubmitted.categoryId(),
                    productCreationRequestSubmitted.brandId(),
                    productCreationRequestSubmitted.mainImageUrl(),
                    productCreationRequestSubmitted.additionalImageUrls(),
                    Instant.now()
            );

            eventPublisher.sendProductCreationRequestApproved(productCreationRequestApproved);
        }
    }

    @Override
    public void processBrandCreationRequestSubmitted(BrandCreationRequestSubmitted event) {

        if (true) {
            BrandCreationRequestApproved brandCreationRequestApproved = new BrandCreationRequestApproved(
                    UUID.randomUUID(),
                    event.requestId(),
                    event.initiatorId(),
                    event.name(),
                    event.logoImageUrl(),
                    event.websiteUrl(),
                    Instant.now()
            );

            eventPublisher.sendBrandCreationRequestApproved(brandCreationRequestApproved);
        }
    }
}