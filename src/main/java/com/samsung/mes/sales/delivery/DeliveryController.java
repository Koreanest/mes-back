package com.samsung.mes.sales.delivery;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;



import lombok.RequiredArgsConstructor;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/deliveries")
@CrossOrigin(origins = "http://localhost:5173")
public class DeliveryController {

    private final DeliveryService deliveryService;

    // 납품 처리(1건)
    @PostMapping
    public ResponseEntity<DeliveryResponseDTO> process(@RequestBody DeliveryRequestDTO req) {
        return ResponseEntity.ok(deliveryService.process(req));
    }

    // 라인 기준 납품 이력 조회
    @GetMapping("/by-line/{orderLineId}")
    public ResponseEntity<List<DeliveryResponseDTO>> listByLine(@PathVariable Long orderLineId) {
        return ResponseEntity.ok(deliveryService.listByLine(orderLineId));
    }
}
