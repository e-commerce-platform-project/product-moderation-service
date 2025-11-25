package ru.ivanov.ecommerceplatformproject.requestmoderationservice.service;

import ru.ivanov.ecommerceplatformproject.sharedlibs.event.request.brand.BrandCreationRequestSubmitted;
import ru.ivanov.ecommerceplatformproject.sharedlibs.event.request.product.ProductCreationRequestSubmitted;

public interface ModerationService {
    void processProductCreationRequestSubmitted(ProductCreationRequestSubmitted event);

    void processBrandCreationRequestSubmitted(BrandCreationRequestSubmitted event);
}