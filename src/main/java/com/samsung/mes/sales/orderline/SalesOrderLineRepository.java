package com.samsung.mes.sales.orderline;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;



public interface SalesOrderLineRepository extends JpaRepository<SalesOrderLine, Long> {

	@Query("""
			select new com.samsung.mes.sales.orderline.SalesOrderLineDTO(
			  l.id,
			  l.orderId,
			  l.itemCode,
			  l.itemName,
			  l.orderQty,
			  l.price,
			  l.amount,
			  l.deliveredQty,
			  l.remainQty,
			  l.deliveryDate,
			  l.spec
			)
			from SalesOrderLine l
			""")
			List<SalesOrderLineDTO> findRows();
}
