package com.pharmacy.service;

import com.pharmacy.dto.BillDTO;
import com.pharmacy.entity.Bill;
import com.pharmacy.entity.BillItem;
import com.pharmacy.entity.Medicine;
import com.pharmacy.exception.InsufficientStockException;
import com.pharmacy.repository.BillRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

/**
 * Service layer — contains all billing logic from original createBill() method.
 *
 * Original logic preserved:
 *   - Search medicine by ID → throw if not found
 *   - Check qty <= available stock → throw InsufficientStockException if not
 *   - Deduct stock: m.setQuantity(m.getQuantity() - q) + inventory.saveToFile()
 *   - Add BillItem to Bill, accumulate total
 *   - Print bill (now returned as JSON response)
 */
@Service
public class BillService {

    @Autowired
    private BillRepository billRepository;

    @Autowired
    private MedicineService medicineService;

    @Transactional
    public BillDTO.Response createBill(BillDTO.Request request) {

        Bill bill = new Bill();
        bill.setCustomerName(request.customerName);
        bill.setCustomerId(request.customerId);
        bill.setCustomerPhone(request.customerPhone);

        for (BillDTO.BillItemRequest itemReq : request.items) {

            // ---- Original: inventory.searchMedicine(mid) ----
            Medicine medicine = medicineService.getMedicineEntity(itemReq.medId);

            // ---- Original: if(q <= m.getQuantity()) ... else "Insufficient Stock!" ----
            if (itemReq.qty > medicine.getQuantity()) {
                throw new InsufficientStockException(
                    medicine.getName(), medicine.getQuantity(), itemReq.qty
                );
            }

            // ---- Original: m.setQuantity(m.getQuantity()-q); inventory.saveToFile(); ----
            medicine.setQuantity(medicine.getQuantity() - itemReq.qty);
            medicineService.saveMedicine(medicine);

            // ---- Original: bill.addItem(new BillItem(m, q)); ----
            BillItem billItem = new BillItem(medicine, itemReq.qty);
            bill.addItem(billItem);  // addItem() also accumulates total (same as original)
        }

        Bill saved = billRepository.save(bill);
        return toResponse(saved);
    }

    public List<BillDTO.Response> getAllBills() {
        return billRepository.findAll()
            .stream()
            .map(this::toResponse)
            .collect(Collectors.toList());
    }

    // ---- Mapper — mirrors original Bill.printBill() output ----
    private BillDTO.Response toResponse(Bill bill) {
        List<BillDTO.ItemResponse> itemResponses = bill.getItems().stream()
            .map(item -> new BillDTO.ItemResponse(
                item.getMedicine().getName(),
                item.getQty(),
                item.subTotal()   // same subTotal() method as original
            ))
            .collect(Collectors.toList());

        return new BillDTO.Response(
            bill.getBillNo(),
            bill.getCustomerName(),
            bill.getCustomerId(),
            bill.getCustomerPhone(),
            itemResponses,
            bill.getTotal()
        );
    }
}
