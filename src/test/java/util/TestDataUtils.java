package util;

import com.univocity.parsers.common.processor.BeanListProcessor;
import com.univocity.parsers.csv.CsvParser;
import com.univocity.parsers.csv.CsvParserSettings;
import java.io.InputStreamReader;
import java.io.Reader;
import java.nio.charset.StandardCharsets;
import java.util.List;
import static config.ConfigurationManager.configuration;

/**
 * @author Abdullah Umar Nasib
 * @since 12/02/2026
 */
public final class TestDataUtils {
    private TestDataUtils() {}

    public static <T> List<T> loadData(Class<T> beanClass, String fileName) {
        BeanListProcessor<T> rowProcessor = new BeanListProcessor<>(beanClass);
        CsvParserSettings settings = new CsvParserSettings();
        settings.getFormat().setLineSeparator("\n");
        settings.setProcessor(rowProcessor);
        settings.setHeaderExtractionEnabled(true);

        CsvParser parser = new CsvParser(settings);
        parser.parse(getReader(configuration().baseTestDataWebPath() + fileName));
        return rowProcessor.getBeans();
    }

    private static Reader getReader(String path) {
        return new InputStreamReader(
                TestDataUtils.class.getClassLoader().getResourceAsStream(path),
                StandardCharsets.UTF_8);
    }
}