package org.jordisem3.jordisemester3.Dtos;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class NotificationMessage {
    private String text;  // Message content
    private String to;    // Recipient (can be null or blank for broadcast)
}
