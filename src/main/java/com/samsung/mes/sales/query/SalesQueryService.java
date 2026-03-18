package com.samsung.mes.sales.query;

import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.samsung.mes.sales.orderline.SalesOrderLineDTO;
import com.samsung.mes.sales.orderline.SalesOrderLineRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class SalesQueryService {

    private final SalesOrderLineRepository lineRepo;

    public List<SalesOrderLineDTO> getOrderLines(SalesOrderLineQueryRequest req) {
        return lineRepo.findRows();
    }
}
