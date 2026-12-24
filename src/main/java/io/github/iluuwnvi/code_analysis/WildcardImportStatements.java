package io.github.iluuwnvi.code_analysis;

import com.intellij.codeInspection.AbstractBaseJavaLocalInspectionTool;
import com.intellij.codeInspection.ProblemsHolder;
import com.intellij.psi.JavaElementVisitor;
import com.intellij.psi.PsiElementVisitor;
import com.intellij.psi.PsiImportStatement;
import org.jetbrains.annotations.NotNull;

public class WildcardImportStatements extends AbstractBaseJavaLocalInspectionTool {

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
        return new WildcardImportStatements.WildcardImportStatementsVisitor(holder);
    }

    /**
     * This class is responsible for finding wildcard import statements
     */
    private static class WildcardImportStatementsVisitor extends JavaElementVisitor {

        // Defining a holder
        private final ProblemsHolder holder;

        /**
         * Constructor for the holder
         * @param holder Type: ProblemHolder, it stores and outputs any problems we encounter
         */
        private WildcardImportStatementsVisitor(ProblemsHolder holder) {
            this.holder = holder;
        }

        /**
         * Function to check if there is a wildcard import
         * @param importStatement The current import statement we are looking at.
         */
        @Override
        public void visitImportStatement(@NotNull PsiImportStatement importStatement) {
            if (importStatement.isOnDemand()) {
                holder.registerProblem(importStatement, "Wildcard imports (*) should not be used");
            }

        }
    }
}
