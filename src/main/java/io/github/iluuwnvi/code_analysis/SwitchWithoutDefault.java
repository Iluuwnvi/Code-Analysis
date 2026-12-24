package io.github.iluuwnvi.code_analysis;

import com.intellij.codeInspection.AbstractBaseJavaLocalInspectionTool;
import com.intellij.codeInspection.ProblemsHolder;
import com.intellij.psi.JavaElementVisitor;
import com.intellij.psi.PsiElementVisitor;
import com.intellij.psi.PsiMethod;
import com.intellij.psi.PsiSwitchStatement;
import org.jetbrains.annotations.NotNull;

import java.util.Arrays;

public class SwitchWithoutDefault extends AbstractBaseJavaLocalInspectionTool {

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
        return new SwitchWithoutDefault.SwitchWithoutDefaultVisitor(holder);
    }

    /**
     * This class is responsible for finding switch statements that do not contain a default
     */
    private static class SwitchWithoutDefaultVisitor extends JavaElementVisitor {

        // Defining a holder
        private final ProblemsHolder holder;

        /**
         * Constructor for the holder
         * @param holder Type: ProblemHolder, it stores and outputs any problems we encounter
         */
        private SwitchWithoutDefaultVisitor(ProblemsHolder holder) {
            this.holder = holder;
        }

        @Override
        public void visitSwitchStatement(@NotNull PsiSwitchStatement switchStatement) {
            String switchStatementText = switchStatement.getNode().getText();
            if (!switchStatementText.contains("default")) {
                holder.registerProblem(switchStatement, "Does not contain a default statement");
            }


        }
    }
}
