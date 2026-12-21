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
                String text = file.getText();
                String[] splitText = text.split("");
                int lineStart = 0;

                //Loop over file
                while (lineStart <= text.length()) {
                    int lineEnd = text.indexOf("\n", lineStart);
                    if (lineEnd == -1) {
                        lineEnd = text.length();
                    }

                    int spaceLocation = lineEnd - 1;

                    TextRange whiteSpace = new TextRange(spaceLocation, lineEnd);
                    // Registering a problem
                    if (splitText[spaceLocation].equals(" ")) {
                        holder.registerProblem(file,whiteSpace, "The line should not end with a space");
                    }
                    lineStart = lineEnd + 1;
//
                }
            }
        };
    }
}
