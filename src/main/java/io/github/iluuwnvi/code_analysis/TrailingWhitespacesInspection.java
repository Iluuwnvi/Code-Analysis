package io.github.iluuwnvi.code_analysis;

import com.intellij.codeInspection.AbstractBaseJavaLocalInspectionTool;
import com.intellij.codeInspection.ProblemsHolder;
import com.intellij.psi.JavaElementVisitor;
import com.intellij.psi.PsiElementVisitor;
import com.intellij.psi.PsiFile;
import org.jetbrains.annotations.NotNull;
import com.intellij.openapi.util.TextRange;

import java.util.ArrayList;
import java.util.Arrays;

public class TrailingWhitespacesInspection extends AbstractBaseJavaLocalInspectionTool {

    @Override
    public @NotNull PsiElementVisitor buildVisitor(@NotNull ProblemsHolder holder, boolean isOnTheFly) {
        return new JavaElementVisitor() {

            @Override
            //Gets the new file, iterates over it and identifies if there are any whitespaces at the end of a line
            public void visitFile(@NotNull PsiFile file) {
                // Getting file and splitting the contents
                String text = file.getText();
                String[] splitText = text.split("");
                int lineStart = 0;

                //Loop over text
                while (lineStart <= text.length()) {
                    int lineEnd = text.indexOf("\n", lineStart);
                    if (lineEnd == -1) { //Can't find a new line and so the end of the line is the end of the file
                        lineEnd = text.length();
                    }
                    // The location we check to see if there is a space
                    int spaceLocation = lineEnd - 1;

                    // split the line we are currently looking at into an array of chars.
                    // We use this to see if the line is only comprised of spaces (no text)
                    char[] chars = new char[lineEnd-lineStart];
                    text.getChars(lineStart, lineEnd, chars, 0);

                    // Registering a problem if there is a space and the line has some text in it.
                    if (splitText[spaceLocation].equals(" ") && !isLineEmpty(chars)) {
                        TextRange whiteSpace = new TextRange(spaceLocation, lineEnd);
                        holder.registerProblem(file,whiteSpace, "The line should not end with a space");
                    }
                    lineStart = lineEnd + 1;
//
                }

            }

            // Checks to see if a line is empty, takes in an array of chars
            // and checks to see if it is only comprised of spaces 
            private boolean isLineEmpty(char[] chars) {
                for (int i = 0; i < chars.length; i++) {
                    if (!(Character.toString(chars[i]).equals(" "))) {
                        return false;
                    }
                }
                return true;
            }
        };
    }
}
