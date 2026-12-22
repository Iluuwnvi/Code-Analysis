package io.github.iluuwnvi.code_analysis;

import com.intellij.codeInspection.AbstractBaseJavaLocalInspectionTool;
import com.intellij.codeInspection.ProblemsHolder;
import com.intellij.psi.*;
import org.jetbrains.annotations.NotNull;

public class EmptyMethodBody extends AbstractBaseJavaLocalInspectionTool {
    // Called by the inspection engine when analyzing a file; returns the visitor that checks each element.
    // The visitor walks over the PSI nodes
    @Override
    public @NotNull PsiElementVisitor buildVisitor(@NotNull ProblemsHolder holder, boolean isOnTheFly) {
        // The IDE asks for a visitor, then shows it every element in the file.
        return new EmptyCatchVisitor(holder);
    }

    private static class EmptyCatchVisitor extends JavaElementVisitor {

        private final ProblemsHolder holder;

        private EmptyCatchVisitor(ProblemsHolder holder) {
            this.holder = holder;
        }

        @Override
        public void visitMethod(@NotNull PsiMethod method) {
            PsiCodeBlock body = method.getBody();

            if (isEmpty(body)) {
                // Tell the IDE to underline the catch clause with a message.
                holder.registerProblem(method, "Method has an empty body");
            }
        }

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
