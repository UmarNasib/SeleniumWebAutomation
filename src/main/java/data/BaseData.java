package data;

import com.univocity.parsers.annotations.Parsed;
import lombok.Getter;
import lombok.ToString;

/**
 * @author Abdullah Umar Nasib
 * @since 12/02/2026
 */
@Getter
@ToString
public class BaseData {
    @Parsed(field = "Test Case ID", defaultNullRead = "")
    private String testCaseId;
}