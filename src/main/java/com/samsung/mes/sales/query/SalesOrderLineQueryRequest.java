package com.samsung.mes.sales.query;

import java.time.LocalDate;

import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

@Getter
@Setter
@ToString
public class SalesOrderLineQueryRequest {

    /** 통합 검색 키워드(품목코드/품목명/비고 등) */
    private String keyword;

    /** 주문 헤더 ID로 라인만 보고 싶을 때 */
    private Long orderId;

    /** 납기일 기준 필터 */
    private LocalDate deliveryDateFrom;
    private LocalDate deliveryDateTo;

    /** 페이징 (Pageable로 받으면 없어도 되는데, 단순히 쓰고 싶으면 유지) */
    private Integer page;   // 0-base
    private Integer size;   // default 20

    public int getPageOrDefault() {
        return page == null || page < 0 ? 0 : page;
    }

    public int getSizeOrDefault() {
        return size == null || size <= 0 ? 20 : size;
    }

    public String getKeywordTrim() {
        return keyword == null ? null : keyword.trim();
    }
}
