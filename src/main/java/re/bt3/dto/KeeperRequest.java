package re.bt3.dto;


import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
public class KeeperRequest {

    @NotBlank
    private String fullName;

    @NotBlank
    private String staffCode;
}
