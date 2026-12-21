package io.github.iluuwnvi.code_analysis;

import com.intellij.codeInspection.AbstractBaseJavaLocalInspectionTool;
import com.intellij.codeInspection.ProblemsHolder;
import com.intellij.psi.JavaElementVisitor;
import com.intellij.psi.PsiElementVisitor;
import com.intellij.psi.PsiFile;
import org.jetbrains.annotations.NotNull;
import com.intellij.openapi.util.TextRange;


public class FileEndWithNewLineInspection extends AbstractBaseJavaLocalInspectionTool {

    @Override
    public @NotNull PsiElementVisitor buildVisitor(@NotNull ProblemsHolder holder, boolean isOnTheFly) {
        return new JavaElementVisitor() {

            @Override
            public void visitFile(@NotNull PsiFile file) {
                // Gets the text in the file
                String text = file.getText();

                // Splits the text
                String[] splitText = text.split("");

                // Finding the index of last character in file
                int endLine = splitText.length-1;
                String endLineText = splitText[endLine];

                // Make sure that the last char in the file is a new line.
                if (!(endLineText.equals("\n"))) {
                    TextRange errorLocation = new TextRange(text.length()-1, text.length());
                    holder.registerProblem(file, errorLocation, "The file should end with a new line");
                }


            }
        };

    }
}
