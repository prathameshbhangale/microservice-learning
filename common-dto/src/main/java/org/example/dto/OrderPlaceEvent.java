package org.example.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serializable;
import java.util.UUID;

@Data
@NoArgsConstructor  // <- needed by Jackson
@AllArgsConstructor
@Builder
public class OrderPlaceEvent implements Serializable {
    private UUID id;
    private String message = "Order Placed Successfully";
    private String email;
    private String username;
}
