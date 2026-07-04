package org.unifacisa.turma6.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class LoanFormDto {
    private Long userId;
    private Long bookId;
}
