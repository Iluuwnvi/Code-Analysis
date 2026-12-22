package io.github.iluuwnvi.code_analysis;

import com.intellij.codeInspection.AbstractBaseJavaLocalInspectionTool;
import com.intellij.codeInspection.ProblemsHolder;
import com.intellij.psi.JavaElementVisitor;
import com.intellij.psi.PsiElementVisitor;
import com.intellij.psi.PsiFile;
import org.jetbrains.annotations.NotNull;
import com.intellij.openapi.util.TextRange;

public class MultipleBlankLines extends AbstractBaseJavaLocalInspectionTool {

    @Override
    public @NotNull PsiElementVisitor buildVisitor(@NotNull ProblemsHolder holder, boolean isOnTheFly) {
        return new JavaElementVisitor() {
            public void visitFile(@NotNull PsiFile file) {
                String text = file.getText();
                String[] splitText = text.split("\n");

                int lineStart = 0;
                boolean isPreviousLineEmpty = false;

                //Loop over text
                while (lineStart <= text.length()) {
                    int lineEnd = text.indexOf("\n", lineStart);
                    if (lineEnd == -1) { //Can't find a new line and so the end of the line is the end of the file
                        lineEnd = text.length();
                    }

                    // split the line we are currently looking at into an array of chars.
                    // We use this to see if the line is only comprised of spaces (no text)
                    char[] chars = new char[lineEnd - lineStart];
                    text.getChars(lineStart, lineEnd, chars, 0);

                    // Registering a problem if there is an empty line and the previous line is empty.
                    if (isLineEmpty(chars) && !isPreviousLineEmpty) {
                        isPreviousLineEmpty = true;
                    } else if (isLineEmpty(chars) && isPreviousLineEmpty) {
                        TextRange blankLines = new TextRange(lineStart, lineEnd);
                        holder.registerProblem(file, blankLines, "There should not be multiple blank lines in a row.");
                    } else {
                        isPreviousLineEmpty = false;
                    }

                    lineStart = lineEnd + 1;

                }
            }

            private boolean isLineEmpty(char[] chars) {
                for (int i = 0; i < chars.length; i++) {
                    if (!(Character.toString(chars[i]).equals(" "))) {
                        return false;
                    }
                }
                return true;
            }

//            // Works out the start and end index positions of a line in the overall file.
//            public int[] calculateIndexOfLine(String fileText, int line) {
//                int fileIndexStart = 0;
//                int lineEnd = 0;
//                for (int i = 0; i <= line; i++) {
//                    lineEnd = fileText.indexOf('\n', fileIndexStart);
//                    if (lineEnd == -1) {
//                        lineEnd = fileText.length(); // last line has no newline
//                    }
//                    fileIndexStart = lineEnd + 1;
//                }
//                int[] startAndEnd = {fileIndexStart, lineEnd};
//                return (startAndEnd);
//            }
        };

    }
}
