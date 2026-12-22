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
            String body = ifStatement.getText();
            System.out.println("If statment:" + body);

            // Defining an array of characters to store the body of the if statement in.
            // The size of the array is the length of the body with  the index of the first { + 2 subtracted
            // This is because the body also contains the condition. We only care if the body is blank
            // not including the condition. As a result we start from the index of the first { as
            // everything after that is the main body of the if statement. We also do not want the last } though as
            // that closes the statement. And so we subtract the index of the { with two added (the other brackets
            // we don't want to store). We are left with an array with the size of the number of characters between
            // the opening and closing brackets in the if statement.
            char[] charArray = new char[body.length() - (body.indexOf("{") + 2)];

            // Only do a check if a complete if statement exists
            if (body.contains("{") && body.contains("}")) {
                body.getChars(body.indexOf("{") + 1, body.lastIndexOf("}"), charArray, 0);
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
