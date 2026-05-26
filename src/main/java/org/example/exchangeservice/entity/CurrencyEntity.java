package org.example.exchangeservice.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.SequenceGenerator;
import jakarta.persistence.Table;
import jakarta.persistence.UniqueConstraint;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.Objects;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;


@Getter
@Setter
@ToString
@AllArgsConstructor
@NoArgsConstructor
@Builder
@Entity
@Table(name = "currency",
    uniqueConstraints = {
        @UniqueConstraint(columnNames = {"code", "date"})
    }
)
public class CurrencyEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "currency_gen")
    @SequenceGenerator(name = "currency_gen", sequenceName = "currency_seq", allocationSize = 1)
    private Long id;

    @Column(name = "code", nullable = false)
    private String code;

    @Column(name = "name", nullable = false)
    private String name;

    @Column(name = "nominal", nullable = false)
    private Integer nominal;

    @Column(name = "rate", nullable = false, precision = 15, scale = 4)
    private BigDecimal rate;

    @Column(name = "date", nullable = false, updatable = false)
    private LocalDate date;

    @Override
    public boolean equals(Object o) {
        if (!(o instanceof CurrencyEntity currencyEntity)) {
            return false;
        }
        return Objects.equals(id, currencyEntity.id);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id);
    }
}
