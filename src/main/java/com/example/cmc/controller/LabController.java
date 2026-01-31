package com.example.cmc.controller;

import com.example.cmc.dto.LabOrderCreateDTO;
import com.example.cmc.dto.LabQueueItemDTO;
import com.example.cmc.dto.LabResultDTO;
import com.example.cmc.dto.LabResultSaveDTO;
import com.example.cmc.model.Admission;
import com.example.cmc.model.LabOrder;
import com.example.cmc.model.LabOrderItem;
import com.example.cmc.model.LabResult;
import com.example.cmc.model.labo.LabResultItem;
import com.example.cmc.repository.*;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/lab")
@RequiredArgsConstructor
public class LabController {

    @Autowired
    private  LabResultRepository repo;
    @Autowired
    private  AdmissionRepository admissionRepo;
    @Autowired
    private LabOrderRepository orderRepo;
    @Autowired
    private LabOrderItemRepository itemRepo;
    @Autowired
    private LabResultItemRepository resultRepo;

    // récupérer les résultats d'une admission
    @GetMapping("/results/{admissionId}")
    public ResponseEntity<LabResult> getByAdmission(@PathVariable Long admissionId) {
        return repo.findByAdmissionId(admissionId)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    // créer ou mettre à jour
/*    @PostMapping("/results")
    public LabResult save(@RequestBody LabResultDTO dto) {
        LabResult r = repo.findByAdmissionId(dto.getAdmissionId()).orElseGet(LabResult::new);
        r.setAdmissionId(dto.getAdmissionId());

        r.setGlycemie(dto.getGlycemie());
        r.setUree(dto.getUree());
        r.setCreatinine(dto.getCreatinine());
        r.setSodium(dto.getSodium());
        r.setPotassium(dto.getPotassium());
        r.setChlore(dto.getChlore());
        r.setCrp(dto.getCrp());
        r.setTroponine(dto.getTroponine());
        r.setHemoglobine(dto.getHemoglobine());
        r.setLeucocytes(dto.getLeucocytes());
        r.setPlaquettes(dto.getPlaquettes());
        r.setInr(dto.getInr());
        r.setTca(dto.getTca());
        r.setAsat(dto.getAsat());
        r.setAlat(dto.getAlat());


        Admission a = admissionRepo.findById(dto.getAdmissionId())
                .orElseThrow(() -> new RuntimeException("Admission not found"));

        a.setLabRequested(true);
        a.setLabStatus("DONE");
        admissionRepo.save(a);

        return repo.save(r);

    }

 */

    @GetMapping("/queue")
    public List<LabQueueItemDTO> queue(
            @RequestParam(defaultValue = "PENDING") String status
    ) {
        // adapte selon ton repo/patient relation
        return admissionRepo.findByLabRequestedTrueAndLabStatus(status)
                .stream()
                .map(a -> new LabQueueItemDTO(
                        a.getId(),
                        a.getPatient().getNom(), // adapte: nom patient
                        "a.getService()" ,            // adapte si tu as
                        a.getLabStatus(),
                        null             // adapte si tu as
                ))
                .toList();
    }

/*    @PostMapping("/orders")
    public ResponseEntity<?> create(@RequestBody LabOrderCreateDTO dto) {

        if (dto.getAdmissionId() == null) return ResponseEntity.badRequest().body("admissionId required");
        if (dto.getParams() == null || dto.getParams().isEmpty()) {
            return ResponseEntity.badRequest().body("Select at least 1 parameter");
        }

        // (optionnel) éviter doublon: si déjà une demande PENDING pour cette admission
        LabOrder order = new LabOrder();
        order.setAdmissionId(dto.getAdmissionId());
        order.setStatus("PENDING");
        order = orderRepo.save(order);

        for (String p : dto.getParams()) {
            LabOrderItem it = new LabOrderItem();
            it.setOrderId(order.getId());
            it.setParamCode(p);
            itemRepo.save(it);
        }

        // mettre flag sur admission
        Admission a = admissionRepo.findById(dto.getAdmissionId())
                .orElseThrow(() -> new RuntimeException("Admission not found"));
        a.setLabRequested(true);
        a.setLabStatus("PENDING");
        admissionRepo.save(a);

        return ResponseEntity.ok(Map.of("orderId", order.getId()));
    }

 */

/*    @GetMapping("/orders/{orderId}")
    public ResponseEntity<?> get(@PathVariable Long orderId) {
        LabOrder o = orderRepo.findById(orderId).orElseThrow();
        List<String> params = itemRepo.findByOrderId(orderId).stream().map(LabOrderItem::getParamCode).toList();
        return ResponseEntity.ok(Map.of(
                "id", o.getId(),
                "admissionId", o.getAdmissionId(),
                "status", o.getStatus(),
                "params", params,
                "createdAt", o.getCreatedAt()
        ));
    }

 */

    // Dashboard labo : liste des demandes PENDING
/*    @GetMapping("/orders")
    public List<LabOrder> list(@RequestParam(defaultValue="PENDING") String status) {
        return orderRepo.findByStatus(status);
    }

 */



    @PostMapping("/orders")
    public ResponseEntity<?> createOrder(@RequestBody LabOrderCreateDTO dto) {
        if (dto.getAdmissionId() == null) return ResponseEntity.badRequest().body("admissionId required");
        if (dto.getParams() == null || dto.getParams().isEmpty())
            return ResponseEntity.badRequest().body("Select at least 1 param");

        LabOrder order = new LabOrder();
        order.setAdmissionId(dto.getAdmissionId());
        order.setStatus("PENDING");
        order = orderRepo.save(order);

        for (String p : dto.getParams()) {
            LabOrderItem it = new LabOrderItem();
            it.setOrderId(order.getId());
            it.setParamCode(p);
            itemRepo.save(it);
        }

        return ResponseEntity.ok(Map.of("orderId", order.getId()));
    }

    // 2) dashboard agent labo : demandes en attente
    @GetMapping("/orders")
    public List<LabOrder> listOrders(@RequestParam(defaultValue="PENDING") String status) {
        return orderRepo.findByStatusOrderByCreatedAtDesc(status);
    }

    // 3) historique sur une admission
    @GetMapping("/admissions/{admissionId}/orders")
    public List<LabOrder> ordersByAdmission(@PathVariable Long admissionId) {
        return orderRepo.findByAdmissionIdOrderByCreatedAtDesc(admissionId);
    }

    // 4) détails d'une demande (params + résultats existants)
    @GetMapping("/orders/{orderId}")
    public ResponseEntity<?> getOrder(@PathVariable Long orderId) {
        LabOrder o = orderRepo.findById(orderId).orElseThrow();
        List<String> params = itemRepo.findByOrderId(orderId).stream().map(LabOrderItem::getParamCode).toList();
        Map<String, Double> values = resultRepo.findByOrderId(orderId).stream()
                .collect(Collectors.toMap(LabResultItem::getParamCode, LabResultItem::getValue));

        return ResponseEntity.ok(Map.of(
                "id", o.getId(),
                "admissionId", o.getAdmissionId(),
                "status", o.getStatus(),
                "params", params,
                "values", values,
                "createdAt", o.getCreatedAt()
        ));
    }

    // 5) sauvegarder résultats (par demande)
    @PostMapping("/results")
    public ResponseEntity<?> saveResults(@RequestBody LabResultSaveDTO dto) {
        LabOrder o = orderRepo.findById(dto.getOrderId()).orElseThrow();

        for (var e : dto.getValues().entrySet()) {
            String code = e.getKey();
            Double val = e.getValue();

            LabResultItem r = resultRepo.findByOrderIdAndParamCode(dto.getOrderId(), code)
                    .orElseGet(LabResultItem::new);

            r.setOrderId(dto.getOrderId());
            r.setParamCode(code);
            r.setValue(val);
            resultRepo.save(r);
        }

        o.setStatus("DONE");
        orderRepo.save(o);

        return ResponseEntity.ok().build();
    }

    @GetMapping("/admissions/{admissionId}/orders-summary")
    public List<Map<String, Object>> ordersSummary(@PathVariable Long admissionId) {

        List<LabOrder> orders = orderRepo.findByAdmissionIdOrderByCreatedAtDesc(admissionId);

        return orders.stream().map(o -> {
            List<String> params = itemRepo.findByOrderId(o.getId())
                    .stream().map(LabOrderItem::getParamCode).toList();

            Map<String, Double> values = resultRepo.findByOrderId(o.getId())
                    .stream().collect(Collectors.toMap(
                            LabResultItem::getParamCode,
                            LabResultItem::getValue
                    ));

            return Map.of(
                    "id", o.getId(),
                    "createdAt", o.getCreatedAt(),
                    "status", o.getStatus(),
                    "params", params,
                    "values", values
            );
        }).toList();
    }

}


