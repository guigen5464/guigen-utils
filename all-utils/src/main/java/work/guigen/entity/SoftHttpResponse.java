package work.guigen.entity;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class SoftHttpResponse {
    private Integer code;
    private String reasonPhrase;
    private String body;

}
