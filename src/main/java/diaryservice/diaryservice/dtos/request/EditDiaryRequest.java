package diaryservice.diaryservice.dtos.request;

import java.time.LocalDateTime;

public class EditDiaryRequest {
    private String diaryId;
    private String title;
    private String content;
    private LocalDateTime date;
}
