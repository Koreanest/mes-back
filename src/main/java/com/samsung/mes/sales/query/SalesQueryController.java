package com.samsung.mes.sales.query;

import java.util.List;


import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.samsung.mes.sales.orderline.SalesOrderLineDTO;
import com.samsung.mes.sales.orderline.SalesOrderLineResponse;

import lombok.RequiredArgsConstructor;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/sales")
public class SalesQueryController {

    private final SalesQueryService queryService;

    @GetMapping("/order-lines")
    public List<SalesOrderLineDTO> listOrderLines(SalesOrderLineQueryRequest req) {
        return queryService.getOrderLines(req);
    }
}
