package io.github.iluuwnvi.code_analysis;

import com.intellij.codeInspection.AbstractBaseJavaLocalInspectionTool;
import com.intellij.codeInspection.ProblemsHolder;
import com.intellij.psi.JavaElementVisitor;
import com.intellij.psi.PsiCatchSection;
import com.intellij.psi.PsiCodeBlock;
import com.intellij.psi.PsiElementVisitor;
import org.jetbrains.annotations.NotNull;

public class EmptyCatchInspection extends AbstractBaseJavaLocalInspectionTool {

    // Called by the inspection engine when analyzing a file; returns the visitor that checks each element.
    // The visitor walks over the PSI nodes
    @Override
    public @NotNull PsiElementVisitor buildVisitor(@NotNull ProblemsHolder holder, boolean isOnTheFly) {
        // The IDE asks for a visitor, then shows it every element in the file.
        return new EmptyCatchVisitor(holder);
    }

    // The visitor lives in its own class instead of being written inline.
    private static class EmptyCatchVisitor extends JavaElementVisitor {

        //Points to a ProblemsHolder instance to log problems with .registerProblem
        private final ProblemsHolder holder;

        //Constructor to initialise the holder
        EmptyCatchVisitor(ProblemsHolder holder) {
            this.holder = holder;
        }

        // Called once for every catch clause in the file.
        @Override
        public void visitCatchSection(@NotNull PsiCatchSection catchSection) {
            PsiCodeBlock body = catchSection.getCatchBlock();
            System.out.println(body);

            if (isEmpty(body)) {
                // Tell the IDE to underline the catch clause with a message.
                holder.registerProblem(catchSection, "Empty catch block");
            }
        }

        // The rule: a catch body with no statements is empty.
        private boolean isEmpty(PsiCodeBlock body) {
            if (body == null) {
                return false; // code is incomplete so dont return anything
            } else if (body.getStatementCount() == 0) {
                return true; // Nothing in the catch statement
            } else {
                return false; // Something in the catch statement
            }
        }
    }
}