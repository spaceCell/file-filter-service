package org.kirill;

import lombok.extern.slf4j.Slf4j;
import org.kirill.model.FilterResult;
import org.kirill.service.FileReaderService;
import org.kirill.service.FileWriterService;
import org.kirill.service.StatisticsService;
import picocli.CommandLine;

import java.io.File;
import java.io.IOException;
import java.util.List;

@Slf4j
@CommandLine.Command(
        name = "filter-string-util",
        version = "1.0",
        description = "Filter string"
)
public class FilterFileApp implements Runnable {

    @CommandLine.Option(names = "-o", description = "Output directory", defaultValue = ".")
    private File outputDir;

    @CommandLine.Option(names = "-p", description = "Prefix name files")
    private String prefix;

    @CommandLine.Option(names = "-a", description = "Add to file")
    private boolean append;

    @CommandLine.Option(names = "-s", description = "Short statistic")
    private boolean shortStats;

    @CommandLine.Option(names = "-f", description = "Full statistic")
    private boolean fullStats;

    @CommandLine.Parameters(arity = "1..*", description = "List input files")
    private List<File> inputFiles;

    private final FileReaderService fileReaderService = new FileReaderService();
    private final FileWriterService fileWriterService = new FileWriterService();
    private final StatisticsService statisticsService = new StatisticsService();

    @Override
    public void run() {
        log.info("Утилита запущена");
        log.debug("Утилита запущена с параметрами:");
        log.debug("- Входные файлы: {}", inputFiles);
        log.debug("- Каталог вывода: {}", outputDir.getAbsolutePath());
        log.debug("- Префикс: {}", prefix);
        log.debug("- Режим добавления: {}", append);
        log.debug("- Краткая статистика: {}", shortStats);
        log.debug("- Полная статистика: {}", fullStats);

        try {
            FilterResult result = fileReaderService.filterFileByContentType(inputFiles);
            fileWriterService.writeResult(result, outputDir, prefix, append);
            statisticsService.printStatistics(result, shortStats, fullStats);
            log.info("Утилита завершена успешно");
        } catch (NumberFormatException e) {
            log.error("Ошибка преобразования числа: {}", e.getMessage(), e);
        } catch (IOException e) {
            log.error("Ошибка чтения или записи файла: {}", e.getMessage(), e);
        } catch (IllegalArgumentException e) {
            log.error("Ошибка аргументов: {}", e.getMessage(), e);
        } catch (ArithmeticException e) {
            log.error("Ошибка при вычислении статистики: {}", e.getMessage(), e);
        }
    }

    public static void main(String[] args) {
        int exitCode = new CommandLine(new FilterFileApp()).execute(args);
        System.exit(exitCode);
    }
}
