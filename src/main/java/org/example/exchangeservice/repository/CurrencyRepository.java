package org.example.exchangeservice.repository;

import java.math.BigDecimal;
import java.time.LocalDate;
import org.example.exchangeservice.entity.CurrencyEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;


@Repository
public interface CurrencyRepository extends JpaRepository<CurrencyEntity, Long> {

    @Query(value = """
        INSERT into currency(id, code, name, nominal, rate, date)
        VALUES (nextval('currency_seq'), :code, :name, :nominal, :rate, :date)
                ON CONFLICT (code, date)
                DO UPDATE SET 
                        name = excluded.name,
                        nominal = excluded.nominal,
                        rate = excluded.rate
                RETURNING *;
        """, nativeQuery = true)
    CurrencyEntity upsert(String code, String name, Integer nominal,
        BigDecimal rate, LocalDate date);
}
