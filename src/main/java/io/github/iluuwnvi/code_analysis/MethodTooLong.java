package io.github.iluuwnvi.code_analysis;

import com.intellij.codeInspection.AbstractBaseJavaLocalInspectionTool;
import com.intellij.codeInspection.ProblemsHolder;
import com.intellij.openapi.util.TextRange;
import com.intellij.psi.JavaElementVisitor;
import com.intellij.psi.PsiCodeBlock;
import com.intellij.psi.PsiElementVisitor;
import com.intellij.psi.PsiMethod;
import org.jetbrains.annotations.NotNull;

public class MethodTooLong extends AbstractBaseJavaLocalInspectionTool {

    /**
     * Called by the inspection engine when analyzing a file; returns the visitor that checks each element.
     * The visitor walks over the PSI nodes
     * @param holder A ProblemHolder used to report problems to user
     * @param isOnTheFly A parameter that determines if the check executes at runtime or live
     * @return A new instance of the EmptyMethodBodyVisitor with a holder.
     */
    @Override
    public @NotNull PsiElementVisitor buildVisitor(@NotNull ProblemsHolder holder, boolean isOnTheFly) {
        // The IDE asks for a visitor, then shows it every element in the file.
        return new MethodTooLongVisitor(holder);
    }

    /**
     * This class is responsible for finding methods that contain empty bodies.
     */
    private static class MethodTooLongVisitor extends JavaElementVisitor {

        // Defining a holder
        private final ProblemsHolder holder;
        private int maxMethodLength = 14;

        /**
         * Constructor for the holder
         * @param holder Type: ProblemHolder, it stores and outputs any problems we encounter
         */
        private MethodTooLongVisitor(ProblemsHolder holder) {
            this.holder = holder;
        }

        /**
         * Function to check if a method is too long
         * @param method The current method we are looking at.
         */
        @Override
        public void visitMethod(@NotNull PsiMethod method) {
            PsiCodeBlock body = method.getBody();
            if (body != null) {
                System.out.println("body found");
                String[] splitBody = body.getText().split("\n");
                if (splitBody.length > maxMethodLength) {
                    System.out.println("error body found");
                    int startOfError = findIndexOfErrorStart(body);
                    TextRange blankLines = new TextRange(startOfError, body.getTextLength());
                    System.out.println(blankLines);
                    holder.registerProblem(method, blankLines, "Method should not exceed " + maxMethodLength + " lines");
                }
            }
        }

        /**
         * Works out where the method starts to exceed the max length to highlight
         * @param body the body of the method we are looking at
         * @return An integer which represents the start of the line which exceeds the max
         */
        private int findIndexOfErrorStart(PsiCodeBlock body) {
            int startIndex = 0;
            for (int i = 0; i < 150; i++) {
                int lineEnd = body.getText().indexOf("\n", startIndex);
                startIndex = lineEnd + 1;
            }
            return startIndex;
        }

        /**
         * getter for methodLength
         * @return int
         */
        public int getMaxMethodLength() {
            return maxMethodLength;
        }

        /**
         * Setter for methodLength
         * @param maxMethodLength The max length you want the method to be
         */
        public void setMaxMethodLength(int maxMethodLength) {
            this.maxMethodLength = maxMethodLength;
        }


    }

}
