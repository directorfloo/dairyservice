package diaryservice.diaryservice.data.model;

import java.time.LocalDateTime;
import lombok.Data;

@Data
public class Diary {
    private String diaryId;
    private String title;
    private String content;
    private LocalDateTime date;
}
