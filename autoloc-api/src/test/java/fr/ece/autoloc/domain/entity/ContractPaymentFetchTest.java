package fr.ece.autoloc.domain.entity;

import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.time.LocalDate;

import static org.junit.jupiter.api.Assertions.assertEquals;

@SpringBootTest
@Transactional
class ContractPaymentFetchTest {

    @PersistenceContext
    private EntityManager em;

    @Test
    void loadContractWithPayments() {
        Contract contract = new Contract();
        contract.setSignatureDate(LocalDate.now());
        contract.setTotalAmount(new BigDecimal("300.00"));
        contract.setValid(true);
        contract.addPayment(newPayment("100.00"));
        contract.addPayment(newPayment("200.00"));
        em.persist(contract);
        em.flush();
        em.clear();

        System.out.println(">>> STEP 1: em.find(Contract)");
        Contract loaded = em.find(Contract.class, contract.getContractId());

        System.out.println(">>> STEP 2: getPayments().size()");
        int size = loaded.getPayments().size();

        System.out.println(">>> STEP 3: done");
        assertEquals(2, size);
    }

    private Payment newPayment(String amount) {
        Payment payment = new Payment();
        payment.setAmount(new BigDecimal(amount));
        payment.setPaymentDate(LocalDate.now());
        payment.setPaymentMode(PaymentMode.CARTE);
        return payment;
    }
}
