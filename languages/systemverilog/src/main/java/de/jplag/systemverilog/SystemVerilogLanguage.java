package de.jplag.systemverilog;

import java.io.File;
import java.util.List;
import java.util.Optional;
import java.util.Set;

import de.jplag.Language;
import de.jplag.ParsingException;
import de.jplag.Token;
import de.jplag.commentextraction.CommentExtractorSettings;
import de.jplag.commentextraction.EnvironmentDelimiter;

import com.google.auto.service.AutoService;

/**
 * Language facade for SystemVerilog (IEEE 1800-2017) and backward-compatible Verilog (IEEE 1364-2005) submissions.
 */
@AutoService(Language.class)
public class SystemVerilogLanguage implements Language {
    private static final int DEFAULT_MINIMUM_TOKEN_MATCH = 16;

    @Override
    public List<String> fileExtensions() {
        return List.of(".sv", ".svh", ".v", ".vh");
    }

    @Override
    public String getName() {
        return "SystemVerilog";
    }

    @Override
    public String getIdentifier() {
        return "systemverilog";
    }

    @Override
    public int minimumTokenMatch() {
        return DEFAULT_MINIMUM_TOKEN_MATCH;
    }

    @Override
    public boolean supportsNormalization() {
        return true;
    }

    @Override
    public boolean requiresCoreNormalization() {
        return false;
    }

    @Override
    public boolean hasPriority() {
        return true;
    }

    @Override
    public List<Token> parse(Set<File> files, boolean normalize) throws ParsingException {
        return new SystemVerilogParserAdapter().parse(files, normalize);
    }

    @Override
    public Optional<CommentExtractorSettings> getCommentExtractorSettings() {
        return Optional.of(new CommentExtractorSettings(List.of(new EnvironmentDelimiter("\"")), List.of("//"),
                List.of(new EnvironmentDelimiter("/*", "*/")), List.of("\\")));
    }
}
