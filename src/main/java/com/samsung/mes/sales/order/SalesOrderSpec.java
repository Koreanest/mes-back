package com.samsung.mes.sales.order;



import static com.samsung.mes.common.SpecUtil.lowerSafe;

import org.springframework.data.jpa.domain.Specification;

public class SalesOrderSpec {

    public static Specification<SalesOrder> keywordLike(String keyword) {
        return (root, query, cb) -> {
            if (keyword == null || keyword.trim().isEmpty()) return cb.conjunction();

            String k = "%" + keyword.trim().toLowerCase() + "%";

            return cb.or(
                    cb.like(lowerSafe(cb, root.get("customerCode")), k),
                    cb.like(lowerSafe(cb, root.get("customerName")), k),
                    cb.like(lowerSafe(cb, root.get("itemCode")), k),
                    cb.like(lowerSafe(cb, root.get("itemName")), k),
                    cb.like(lowerSafe(cb, root.get("remark")), k)
            );
        };
    }
}
