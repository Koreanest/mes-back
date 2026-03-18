package com.samsung.mes.sales.delivery;

import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;



import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
@Transactional
public class DeliveryService {

    private final DeliveryRepository deliveryRepository;

    public DeliveryResponseDTO process(DeliveryRequestDTO req) {
        if (req == null) throw new IllegalArgumentException("req is null");
        if (req.getOrderLineId() == null) throw new IllegalArgumentException("orderLineId is required");
        if (req.getDeliverQty() == null || req.getDeliverQty() <= 0) {
            throw new IllegalArgumentException("deliverQty must be > 0");
        }

        Delivery saved = deliveryRepository.save(
            Delivery.builder()
                .orderLineId(req.getOrderLineId())
                .deliverQty(req.getDeliverQty())
                .deliveryDate(req.getDeliveryDate()) // null이면 @PrePersist가 오늘로
                .warehouse(req.getWarehouse())
                .remark(req.getRemark())
                .build()
        );

        return toDto(saved);
    }

    @Transactional(readOnly = true)
    public List<DeliveryResponseDTO> listByLine(Long orderLineId) {
        if (orderLineId == null) throw new IllegalArgumentException("orderLineId is required");
        return deliveryRepository.findByOrderLineIdOrderByCreatedAtDesc(orderLineId)
            .stream()
            .map(this::toDto)
            .toList();
    }

    private DeliveryResponseDTO toDto(Delivery d) {
        return DeliveryResponseDTO.builder()
            .id(d.getId())
            .orderLineId(d.getOrderLineId())
            .deliverQty(d.getDeliverQty())
            .deliveryDate(d.getDeliveryDate())
            .warehouse(d.getWarehouse())
            .remark(d.getRemark())
            .createdAt(d.getCreatedAt())
            .build();
    }
}
