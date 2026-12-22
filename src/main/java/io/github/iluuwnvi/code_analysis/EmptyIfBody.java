package io.github.iluuwnvi.code_analysis;

import com.intellij.codeInspection.AbstractBaseJavaLocalInspectionTool;
import com.intellij.codeInspection.ProblemsHolder;
import com.intellij.psi.*;
import org.jetbrains.annotations.NotNull;
import com.intellij.codeInspection.LocalQuickFix;


import java.util.Arrays;

public class EmptyIfBody extends AbstractBaseJavaLocalInspectionTool {

    /** Called by the inspection engine when analyzing a file; returns the visitor that checks each element.
     * The visitor walks over the PSI nodes.
     * @param holder A ProblemHolder used to report problems to user.
     * @param isOnTheFly A parameter that determines if the check executes at runtime or live.
     * @return A new instance of the EmptyMethodBodyVisitor with a holder.
     */
    @Override
    public @NotNull PsiElementVisitor buildVisitor(@NotNull ProblemsHolder holder, boolean isOnTheFly) {
        // The IDE asks for a visitor, then shows it every element in the file.
        return new EmptyIfBody.EmptyIfBodyVisitor(holder);
    }

    /**
     * This class is responsible for finding if statements that contain empty bodies.
     */
    private static class EmptyIfBodyVisitor extends JavaElementVisitor {

        private final ProblemsHolder holder;

        /**
         * Constructor for the ProblemsHolder.
         * @param holder Type: ProblemHolder, it stores and outputs any problems we encounter
         */
        public EmptyIfBodyVisitor(@NotNull ProblemsHolder holder) {
            this.holder = holder;
        }

        /**
         * Function to check if there is an if statement that has an empty body.
         * @param ifStatement The current if statement we are looking at.
         */
        @Override
        public void visitIfStatement(@NotNull PsiIfStatement ifStatement) {
            String text = ifStatement.getText();
            System.out.println("If statment:" + text);

            // Defining an array of characters to store the body of the if statement.
            // The size of the array is the length of the text variable with the index of the first { + 2
            // subtracted from it this is because the text also contains the condition.
            // We only want to check if the body of the if statement is blank. As a result we
            // start from the index of the first { as everything after that is
            // the main body of the if statement. We also do not want the last } as
            // that closes the statement. Therefor we subtract the index of the { + 2 - We don't
            // need to store the opening and closing brackets.
            // We are left with an array the size of the number of characters between
            // the opening and closing brackets in the if statement.
            char[] charArray = new char[text.length() - (text.indexOf("{") + 2)];

            // Only do a check if a complete if statement exists
            if (text.contains("{") && text.contains("}")) {
                // We add 1 as we want to take the characters from the position after the first {
                text.getChars(text.indexOf("{") + 1, text.lastIndexOf("}"), charArray, 0);
                System.out.println("Char array: " + Arrays.toString(charArray));

                if (isEmpty(charArray)) {
                    holder.registerProblem(ifStatement, "Statement has an empty body");
                }
            }
        }

        /**
         * Function to check if the body of an if statement is empty i.e. does not have any text inside.
         * @param charArray The array of characters that make up the body.
         * @return Boolean.
         */
        private boolean isEmpty(char[] charArray) {
            for (char aChar : charArray) {
                if (!(Character.toString(aChar).equals(" "))
                        && !(Character.toString(aChar).equals("\n"))) {
                    return false;
                }
            }
            return true;
        }

    }

}
