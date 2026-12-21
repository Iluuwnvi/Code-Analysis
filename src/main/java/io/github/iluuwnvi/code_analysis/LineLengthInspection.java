package io.github.iluuwnvi.code_analysis;

import com.intellij.codeInspection.AbstractBaseJavaLocalInspectionTool;
import com.intellij.codeInspection.ProblemsHolder;
import com.intellij.openapi.util.TextRange;
import com.intellij.psi.JavaElementVisitor;
import com.intellij.psi.PsiElementVisitor;
import com.intellij.psi.PsiFile;
import org.jetbrains.annotations.NotNull;

public class LineLengthInspection extends AbstractBaseJavaLocalInspectionTool {

    private static int MAX_LINE_LENGTH = 90;

    @Override
    public @NotNull PsiElementVisitor buildVisitor(@NotNull ProblemsHolder holder, boolean isOnTheFly) {
        return new JavaElementVisitor() {

            // Called once for the whole file, not for individual statements.
            @Override
            public void visitFile(@NotNull PsiFile file) {
                //Returns the file
                String text = file.getText();
                int lineStart = 0;

                //Iterate over the file
                while (lineStart <= text.length()) {
                    int lineEnd = text.indexOf('\n', lineStart);
                    if (lineEnd == -1) {
                        lineEnd = text.length(); // last line has no newline
                    }

                    int length = lineEnd - lineStart;
                    if (length > MAX_LINE_LENGTH) {
                        // Underline only the part that goes over the limit.
                        TextRange tooLong = new TextRange(lineStart + MAX_LINE_LENGTH, lineEnd);
                        holder.registerProblem(file, tooLong,
                                "Line is " + length + " characters long (maximum is " + MAX_LINE_LENGTH + ")"
                        );
                    }

                    lineStart = lineEnd + 1;
                }
            }
        };

    }
}