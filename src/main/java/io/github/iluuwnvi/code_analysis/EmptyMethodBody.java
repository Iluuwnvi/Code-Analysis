package io.github.iluuwnvi.code_analysis;

import com.intellij.codeInspection.AbstractBaseJavaLocalInspectionTool;
import com.intellij.codeInspection.ProblemsHolder;
import com.intellij.psi.*;
import org.jetbrains.annotations.NotNull;

public class EmptyMethodBody extends AbstractBaseJavaLocalInspectionTool {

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
        return new EmptyMethodBodyVisitor(holder);
    }

    /**
     * This class is responsible for finding methods that contain empty bodies.
     */
    private static class EmptyMethodBodyVisitor extends JavaElementVisitor {

        // Defining a holder
        private final ProblemsHolder holder;

        /**
         * Constructor for the holder
         * @param holder Type: ProblemHolder, it stores and outputs any problems we encounter
         */
        private EmptyMethodBodyVisitor(ProblemsHolder holder) {
            this.holder = holder;
        }

        /**
         * Function to check if a method has an empty body
         * @param method The current method we are looking at.
         */
        @Override
        public void visitMethod(@NotNull PsiMethod method) {
            PsiCodeBlock body = method.getBody();

            if (isEmpty(body)) {
                // Tell the IDE to underline the catch clause with a message.
                holder.registerProblem(method, "Method has an empty body");
            }
        }

        /**
         * Function to check if the body of a method is empty.
         * @param body The body of the method we are checking.
         * @return Boolean.
         */
        private boolean isEmpty(PsiCodeBlock body) {
            if (body == null) {
                return true;
            } else if (body.getStatementCount() == 0) {
                return true;
            } else {
                return false;
            }
        }
    }
}
