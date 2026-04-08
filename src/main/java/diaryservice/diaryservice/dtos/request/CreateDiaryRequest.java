package diaryservice.diaryservice.dtos.request;

import java.time.LocalDateTime;

public class CreateDiaryRequest {
    private String diaryId;
    private String title;
    private String content;
    private LocalDateTime date;
}
