package io.github.iluuwnvi.code_analysis;

import com.intellij.codeInspection.AbstractBaseJavaLocalInspectionTool;
import com.intellij.codeInspection.ProblemsHolder;
import com.intellij.psi.*;
import org.jetbrains.annotations.NotNull;

import java.util.Arrays;

public class EmptyLoopBody extends AbstractBaseJavaLocalInspectionTool {

    /**
     * Called by the inspection engine when analyzing a file; returns the visitor that checks each element.
     * The visitor walks over the PSI nodes.
     * @param holder A ProblemHolder used to report problems to user.
     * @param isOnTheFly A parameter that determines if the check executes at runtime or live.
     * @return A new instance of the EmptyMethodBodyVisitor with a holder.
     */
    @Override
    public @NotNull PsiElementVisitor buildVisitor(@NotNull ProblemsHolder holder, boolean isOnTheFly) {
        // The IDE asks for a visitor, then shows it every element in the file.
        return new EmptyLoopBody.EmptyLoopBodyVisitor(holder);
    }

    /**
     * This class is responsible for finding methods that contain empty bodies.
     */
    private static class EmptyLoopBodyVisitor extends JavaElementVisitor {

        private final ProblemsHolder holder;

        /**
         * Constructor for the holder.
         * @param holder Type: ProblemHolder, it stores and outputs any problems we encounter
         */
        public EmptyLoopBodyVisitor(@NotNull ProblemsHolder holder) {
            this.holder = holder;
        }

        /**
         * Function to check if a for method has an empty body.
         * @param forStatement The current for statement we are looking at.
         */
        @Override
        public void visitForStatement(@NotNull PsiForStatement forStatement) {
            PsiStatement body = forStatement.getBody();
            char[] bodyCharArray;
            if (body != null) {
                bodyCharArray = body.textToCharArray();

                if (isArrayEmpty(bodyCharArray)) {
                    // Tell the IDE to underline the catch clause with a message.
                    holder.registerProblem(forStatement, "For statement has an empty body");
                }
            }
        }

        /**
         * Function to check if a while statement has an empty body.
         * @param whileStatement The current while statement we are looking at.
         */
        @Override
        public void visitWhileStatement(@NotNull PsiWhileStatement whileStatement) {
            PsiStatement body = whileStatement.getBody();
            char[] bodyCharArray;
            if (body != null) {
                bodyCharArray = body.textToCharArray();

                if (isArrayEmpty(bodyCharArray)) {
                    // Tell the IDE to underline the catch clause with a message.
                        holder.registerProblem(whileStatement, "While statement has an empty body");
                }
            }
        }

        /**
         * Function to check if the body of a method is empty i.e. does not have any text inside.
         * @param chars The array of characters that make up the body.
         * @return Boolean.
         */
        private boolean isArrayEmpty(char[] chars) {
            System.out.println(Arrays.toString(chars));
            for (char aChar : chars) {
                if (!(Character.toString(aChar).equals(" "))
                        && !(Character.toString(aChar).equals("{"))
                        && !(Character.toString(aChar).equals("}"))
                        && !(Character.toString(aChar).equals("\n"))) {
                    System.out.println("The found char is " + aChar);
                    return false;
                }
            }
            return true;
        }

    }
}
