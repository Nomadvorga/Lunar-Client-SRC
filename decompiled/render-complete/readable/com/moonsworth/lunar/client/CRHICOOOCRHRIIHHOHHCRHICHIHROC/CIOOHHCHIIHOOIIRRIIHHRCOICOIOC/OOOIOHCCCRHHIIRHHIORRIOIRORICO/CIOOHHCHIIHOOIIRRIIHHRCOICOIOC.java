/*
 * Decompiled with CFR 0.152.
 */
package com.moonsworth.lunar.client.CRHICOOOCRHRIIHHOHHCRHICHIHROC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.OOOIOHCCCRHHIIRHHIORRIOIRORICO;

import com.eliotlash.molang.ast.Accessible;
import com.eliotlash.molang.ast.Assignable;
import com.eliotlash.molang.ast.Evaluator;
import com.eliotlash.molang.ast.Expr;
import com.eliotlash.molang.ast.Stmt;
import com.eliotlash.molang.ast.StmtContext;
import com.eliotlash.molang.functions.Function;
import com.eliotlash.molang.functions.FunctionDefinition;
import com.eliotlash.molang.utils.MolangUtils;
import com.eliotlash.molang.variables.ExecutionContext;
import com.eliotlash.molang.variables.RuntimeVariable;

public class CIOOHHCHIIHOOIIRRIIHHRCOICOIOC
extends Evaluator {
    private final ExecutionContext RRRICIIHIHORICROHHOOHHCCRORIRH;
    private int depth = 0;

    public CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(ExecutionContext executionContext) {
        super();
        this.RRRICIIHIHORICROHHOOHHCCRORIRH = executionContext;
    }

    @Override
    public Void java_lang_Void_visitExpression(Stmt.Expression expression, StmtContext stmtContext) {
        System.out.println("  ".repeat(this.depth) + "Expression");
        return super.visitExpression(expression, stmtContext);
    }

    @Override
    public Void java_lang_Void_visitReturn(Stmt.Return return_, StmtContext stmtContext) {
        System.out.println("  ".repeat(this.depth) + "Return");
        return super.visitReturn(return_, stmtContext);
    }

    @Override
    public Void java_lang_Void_visitBreak(Stmt.Break break_, StmtContext stmtContext) {
        System.out.println("  ".repeat(this.depth) + "Break");
        return super.visitBreak(break_, stmtContext);
    }

    @Override
    public Void java_lang_Void_visitContinue(Stmt.Continue continue_, StmtContext stmtContext) {
        System.out.println("  ".repeat(this.depth) + "Continue");
        return super.visitContinue(continue_, stmtContext);
    }

    @Override
    public Void java_lang_Void_visitLoop(Stmt.Loop loop, StmtContext stmtContext) {
        double d = this.evaluate(loop.count());
        System.out.println("  ".repeat(this.depth) + "Loop(" + d + ")");
        ++this.depth;
        int n = 0;
        while ((double)n < d) {
            this.evaluate(loop.expr());
            ++n;
        }
        --this.depth;
        return null;
    }

    @Override
    public Double java_lang_Double_visitAssignment(Expr.Assignment assignment) {
        ++this.depth;
        double d = this.evaluate(assignment.expression());
        --this.depth;
        Assignable assignable = assignment.variable();
        if (assignable instanceof Expr.Access) {
            Expr.Access access = (Expr.Access)assignable;
            Accessible accessible = access.target();
            if (accessible instanceof Expr.Variable) {
                Expr.Variable variable = (Expr.Variable)accessible;
                System.out.println("  ".repeat(this.depth) + "Assignment(" + this.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(variable) + ", Variable)");
                System.out.println("  ".repeat(this.depth + 1) + "= " + d);
                this.RRRICIIHIHORICROHHOOHHCCRORIRH.assignableMap.put((Object)access, d);
                this.RRRICIIHIHORICROHHOOHHCCRORIRH.parseRuntimeVariable(variable.flavor(), variable.name(), access);
            } else {
                if (!(accessible instanceof Expr.Struct)) {
                    throw new RuntimeException("Unexpected assignment to non variable/struct.");
                }
                Expr.Struct struct = (Expr.Struct)accessible;
                System.out.println("  ".repeat(this.depth) + "Assignment(" + this.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(struct) + ", Struct)");
                System.out.println("  ".repeat(this.depth + 1) + "= " + d);
                this.RRRICIIHIHORICROHHOOHHCCRORIRH.getStructMap().put((Object)struct, d);
            }
            return d;
        }
        System.out.println("  ".repeat(this.depth) + "Assignment(" + this.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(assignment) + ")");
        System.out.println("  ".repeat(this.depth + 1) + "= 0");
        return 0.0;
    }

    @Override
    public Void java_lang_Void_visitIf(Stmt.If if_, StmtContext stmtContext) {
        boolean bl = false;
        ++this.depth;
        Double d = this.evaluate(if_.condition());
        --this.depth;
        if (MolangUtils.doubleToBoolean(d)) {
            System.out.println("  ".repeat(this.depth) + "If(" + this.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(if_.condition()) + ")");
            ++this.depth;
            this.evaluate(if_.body().statements(), stmtContext);
            --this.depth;
            bl = true;
        }
        for (Stmt.If if_2 : if_.elifs()) {
            if (bl) continue;
            ++this.depth;
            Double d2 = this.evaluate(if_2.condition());
            --this.depth;
            if (!MolangUtils.doubleToBoolean(d2)) continue;
            System.out.println("  ".repeat(this.depth) + "Elif(" + this.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(if_2.condition()) + ")");
            ++this.depth;
            this.evaluate(if_2.body().statements(), stmtContext);
            --this.depth;
            bl = true;
        }
        if (!bl && if_.elseBlock() != null) {
            System.out.println("  ".repeat(this.depth) + "Else");
            ++this.depth;
            this.evaluate(if_.elseBlock().statements(), stmtContext);
            --this.depth;
        }
        return null;
    }

    @Override
    public Double java_lang_Double_visitAccess(Expr.Access access) {
        Record record;
        if (this.RRRICIIHIHORICROHHOOHHCCRORIRH.assignableMap.containsKey((Object)access)) {
            System.out.println("  ".repeat(this.depth) + "Access(" + this.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(access) + ", Assignable)");
            double d = this.RRRICIIHIHORICROHHOOHHCCRORIRH.assignableMap.getDouble((Object)access);
            System.out.println("  ".repeat(this.depth + 1) + "= " + d);
            return d;
        }
        if (this.RRRICIIHIHORICROHHOOHHCCRORIRH.functionScopedArguments.containsKey((Object)access)) {
            System.out.println("  ".repeat(this.depth) + "Access(" + this.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(access) + ", FunctionScopedArgument)");
            double d = this.RRRICIIHIHORICROHHOOHHCCRORIRH.functionScopedArguments.getDouble((Object)access);
            System.out.println("  ".repeat(this.depth + 1) + "= " + d);
            return d;
        }
        Accessible accessible = access.target();
        if (accessible instanceof Expr.Variable) {
            record = (Expr.Variable)accessible;
            RuntimeVariable runtimeVariable = this.RRRICIIHIHORICROHHOOHHCCRORIRH.getCachedVariable(record.flavor(), access.member());
            if (this.RRRICIIHIHORICROHHOOHHCCRORIRH.getVariableMap().containsKey((Object)runtimeVariable)) {
                System.out.println("  ".repeat(this.depth) + "Access(" + this.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC((Expr)((Object)record)) + ", " + this.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(access) + ", Variable)");
                double d = this.RRRICIIHIHORICROHHOOHHCCRORIRH.getVariableMap().getDouble((Object)runtimeVariable);
                System.out.println("  ".repeat(this.depth + 1) + "= " + d);
                return d;
            }
        }
        if (accessible instanceof Expr.Struct) {
            record = (Expr.Struct)accessible;
            if (this.RRRICIIHIHORICROHHOOHHCCRORIRH.getStructMap().containsKey((Object)record)) {
                System.out.println("  ".repeat(this.depth) + "Access(" + access.member() + ", Struct)");
                double d = this.RRRICIIHIHORICROHHOOHHCCRORIRH.getStructMap().getDouble((Object)record);
                System.out.println("  ".repeat(this.depth + 1) + "= " + d);
                return d;
            }
        }
        return null;
    }

    @Override
    public Double java_lang_Double_visitBinOp(Expr.BinOp binOp) {
        System.out.println("  ".repeat(this.depth) + "BinOp(" + this.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(binOp) + ")");
        Expr expr = binOp.left();
        if (expr instanceof Expr.Str) {
            Expr.Str str = (Expr.Str)expr;
            expr = binOp.right();
            if (expr instanceof Expr.Str) {
                Expr.Str str2 = (Expr.Str)expr;
                double d = binOp.operator().applyString(str.val(), str2.val());
                System.out.println("  ".repeat(this.depth + 1) + "= " + d);
                return d;
            }
        }
        ++this.depth;
        System.out.println("  ".repeat(this.depth) + "Left");
        ++this.depth;
        double d = this.evaluate(binOp.left());
        --this.depth;
        System.out.println("  ".repeat(this.depth) + "Right");
        ++this.depth;
        double d2 = this.evaluate(binOp.right());
        --this.depth;
        double d3 = binOp.operator().apply(() -> d, () -> d2);
        System.out.println("  ".repeat(this.depth) + "= " + d3);
        --this.depth;
        return d3;
    }

    @Override
    public Double java_lang_Double_visitCall(Expr.Call call) {
        FunctionDefinition functionDefinition = new FunctionDefinition(call.target(), call.member());
        System.out.println("  ".repeat(this.depth) + "Call(" + this.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(call) + ")");
        Function function = this.RRRICIIHIHORICROHHOOHHCCRORIRH.getFunction(functionDefinition);
        if (function == null) {
            System.out.println("  ".repeat(this.depth + 1) + "= 0  | Function not found");
            return 0.0;
        }
        try {
            ++this.depth;
            double d = function.evaluate((Expr[])call.arguments().toArray(Expr[]::new), this.RRRICIIHIHORICROHHOOHHCCRORIRH);
            System.out.println("  ".repeat(this.depth) + "= " + d);
            --this.depth;
            return d;
        }
        catch (Exception exception) {
            System.out.println("  ".repeat(this.depth + 1) + "= 0  | " + exception.getMessage());
            return 0.0;
        }
    }

    @Override
    public Double java_lang_Double_visitCoalesce(Expr.Coalesce coalesce) {
        System.out.println("  ".repeat(this.depth) + "Coalesce(" + this.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(coalesce) + ")");
        ++this.depth;
        Double d = this.evaluateNullable(coalesce.value());
        Double d2 = d == null ? this.evaluate(coalesce.fallback()) : d;
        System.out.println("  ".repeat(this.depth) + "= " + d2);
        --this.depth;
        return d2;
    }

    @Override
    public Double java_lang_Double_visitConstant(Expr.Constant constant) {
        System.out.println("  ".repeat(this.depth) + "Constant(" + this.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(constant) + ")");
        return constant.value();
    }

    @Override
    public Double java_lang_Double_visitNegate(Expr.Negate negate) {
        System.out.println("  ".repeat(this.depth) + "Negate(" + this.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(negate) + ")");
        ++this.depth;
        double d = -this.evaluate(negate.value()).doubleValue();
        System.out.println("  ".repeat(this.depth) + "= " + d);
        --this.depth;
        return d;
    }

    @Override
    public Double java_lang_Double_visitNot(Expr.Not not) {
        System.out.println("  ".repeat(this.depth) + "Not(" + this.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(not) + ")");
        ++this.depth;
        Double d = this.evaluate(not.value()) == 0.0 ? 1.0 : 0.0;
        System.out.println("  ".repeat(this.depth) + "= " + d);
        --this.depth;
        return d;
    }

    @Override
    public Double java_lang_Double_visitConditional(Expr.Conditional conditional) {
        System.out.println("  ".repeat(this.depth) + "Conditional(" + this.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(conditional) + ")");
        ++this.depth;
        double d = this.evaluate(conditional.condition());
        double d2 = d == 0.0 ? 0.0 : this.evaluate(conditional.ifTrue());
        System.out.println("  ".repeat(this.depth) + "= " + d2);
        --this.depth;
        return d2;
    }

    @Override
    public Double java_lang_Double_visitTernary(Expr.Ternary ternary) {
        System.out.println("  ".repeat(this.depth) + "Ternary(" + this.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(ternary) + ")");
        ++this.depth;
        Expr expr = this.evaluate(ternary.condition()) == 0.0 ? ternary.ifFalse() : ternary.ifTrue();
        Double d = this.evaluate(expr);
        System.out.println("  ".repeat(this.depth) + "= " + d);
        --this.depth;
        return d;
    }

    @Override
    public Double java_lang_Double_visitSwitchContext(Expr.SwitchContext switchContext) {
        System.out.println("  ".repeat(this.depth) + "Switch(" + this.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(switchContext) + ")");
        ++this.depth;
        this.RRRICIIHIHORICROHHOOHHCCRORIRH.contextStack.push(switchContext.left());
        Double d = this.evaluate(switchContext.right());
        this.RRRICIIHIHORICROHHOOHHCCRORIRH.contextStack.pop();
        System.out.println("  ".repeat(this.depth) + "= " + d);
        --this.depth;
        return d;
    }

    @Override
    public Double java_lang_Double_visitVariable(Expr.Variable variable) {
        System.out.println("  ".repeat(this.depth) + "Variable(" + this.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(variable) + ")");
        ++this.depth;
        RuntimeVariable runtimeVariable = this.RRRICIIHIHORICROHHOOHHCCRORIRH.getCachedVariable(variable.flavor(), variable.name());
        Double d = this.RRRICIIHIHORICROHHOOHHCCRORIRH.getVariableMap().getOrDefault((Object)runtimeVariable, 0.0);
        System.out.println("  ".repeat(this.depth) + "= " + d);
        --this.depth;
        return d;
    }

    @Override
    public String visitString(Expr.Str str) {
        System.out.println("  ".repeat(this.depth) + "String(" + this.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(str) + ")");
        return str.val();
    }

    @Override
    public String evaluateString(Expr expr) {
        System.out.println("  ".repeat(this.depth) + "String(" + this.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(expr) + ")");
        ++this.depth;
        String string = expr instanceof Expr.Str ? ((Expr.Str)expr).val() : expr.accept(this).toString();
        System.out.println("  ".repeat(this.depth) + "= " + string);
        --this.depth;
        return string;
    }

    private String CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(Expr expr) {
        if (expr instanceof Expr.Str) {
            Expr.Str str = (Expr.Str)expr;
            return "\"" + str.val() + "\"";
        }
        if (expr instanceof Expr.Access) {
            Expr.Access access = (Expr.Access)expr;
            return access.member();
        }
        if (expr instanceof Expr.Call) {
            Expr.Call call = (Expr.Call)expr;
            return this.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(call.target()) + "." + call.member() + "()";
        }
        if (expr instanceof Expr.Coalesce) {
            Expr.Coalesce coalesce = (Expr.Coalesce)expr;
            return this.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(coalesce.value()) + " ?? " + this.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(coalesce.fallback());
        }
        if (expr instanceof Expr.Struct) {
            Expr.Struct struct = (Expr.Struct)expr;
            if (struct.parent() == null) {
                return this.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(struct.target());
            }
            return this.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(struct.parent()) + "." + this.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(struct.target());
        }
        if (expr instanceof Expr.Assignment) {
            Expr.Assignment assignment = (Expr.Assignment)expr;
            return this.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(assignment.variable()) + "." + this.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(assignment.expression());
        }
        if (expr instanceof Expr.BinOp) {
            Expr.BinOp binOp = (Expr.BinOp)expr;
            return this.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(binOp.left()) + " " + String.valueOf((Object)binOp.operator()) + " " + this.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(binOp.right());
        }
        if (expr instanceof Expr.Block) {
            return "";
        }
        if (expr instanceof Expr.Ternary) {
            Expr.Ternary ternary = (Expr.Ternary)expr;
            return this.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(ternary.condition()) + " ? " + this.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(ternary.ifTrue()) + " : " + this.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(ternary.ifFalse());
        }
        if (expr instanceof Expr.Conditional) {
            Expr.Conditional conditional = (Expr.Conditional)expr;
            return this.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(conditional.condition()) + " ? " + this.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(conditional.ifTrue());
        }
        if (expr instanceof Expr.Constant) {
            Expr.Constant constant = (Expr.Constant)expr;
            return "" + constant.value();
        }
        if (expr instanceof Expr.Group) {
            Expr.Group group = (Expr.Group)expr;
            return "(" + this.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(group.value()) + ")";
        }
        if (expr instanceof Expr.Negate) {
            Expr.Negate negate = (Expr.Negate)expr;
            return "-" + this.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(negate.value());
        }
        if (expr instanceof Expr.Not) {
            Expr.Not not = (Expr.Not)expr;
            return "!" + this.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(not.value());
        }
        if (expr instanceof Expr.SwitchContext) {
            Expr.SwitchContext switchContext = (Expr.SwitchContext)expr;
            return this.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(switchContext.left()) + " <> " + this.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(switchContext.right());
        }
        if (expr instanceof Expr.Variable) {
            Expr.Variable variable = (Expr.Variable)expr;
            if (variable.name() == null) {
                return variable.flavor().name();
            }
            return variable.flavor().name() + "." + variable.name();
        }
        return expr.toString();
    }

    @Override
    public Object java_lang_Object_visitVariable(Expr.Variable variable) {
        return this.java_lang_Double_visitVariable(variable);
    }

    @Override
    public Object java_lang_Object_visitSwitchContext(Expr.SwitchContext switchContext) {
        return this.java_lang_Double_visitSwitchContext(switchContext);
    }

    @Override
    public Object java_lang_Object_visitTernary(Expr.Ternary ternary) {
        return this.java_lang_Double_visitTernary(ternary);
    }

    @Override
    public Object java_lang_Object_visitConditional(Expr.Conditional conditional) {
        return this.java_lang_Double_visitConditional(conditional);
    }

    @Override
    public Object java_lang_Object_visitNot(Expr.Not not) {
        return this.java_lang_Double_visitNot(not);
    }

    @Override
    public Object java_lang_Object_visitNegate(Expr.Negate negate) {
        return this.java_lang_Double_visitNegate(negate);
    }

    @Override
    public Object java_lang_Object_visitConstant(Expr.Constant constant) {
        return this.java_lang_Double_visitConstant(constant);
    }

    @Override
    public Object java_lang_Object_visitCoalesce(Expr.Coalesce coalesce) {
        return this.java_lang_Double_visitCoalesce(coalesce);
    }

    @Override
    public Object java_lang_Object_visitCall(Expr.Call call) {
        return this.java_lang_Double_visitCall(call);
    }

    @Override
    public Object java_lang_Object_visitBinOp(Expr.BinOp binOp) {
        return this.java_lang_Double_visitBinOp(binOp);
    }

    @Override
    public Object java_lang_Object_visitAssignment(Expr.Assignment assignment) {
        return this.java_lang_Double_visitAssignment(assignment);
    }

    @Override
    public Object java_lang_Object_visitAccess(Expr.Access access) {
        return this.java_lang_Double_visitAccess(access);
    }

    @Override
    public Object java_lang_Object_visitIf(Stmt.If if_, StmtContext stmtContext) {
        return this.java_lang_Void_visitIf(if_, stmtContext);
    }

    @Override
    public Object java_lang_Object_visitLoop(Stmt.Loop loop, StmtContext stmtContext) {
        return this.java_lang_Void_visitLoop(loop, stmtContext);
    }

    @Override
    public Object java_lang_Object_visitContinue(Stmt.Continue continue_, StmtContext stmtContext) {
        return this.java_lang_Void_visitContinue(continue_, stmtContext);
    }

    @Override
    public Object java_lang_Object_visitBreak(Stmt.Break break_, StmtContext stmtContext) {
        return this.java_lang_Void_visitBreak(break_, stmtContext);
    }

    @Override
    public Object java_lang_Object_visitReturn(Stmt.Return return_, StmtContext stmtContext) {
        return this.java_lang_Void_visitReturn(return_, stmtContext);
    }

    @Override
    public Object java_lang_Object_visitExpression(Stmt.Expression expression, StmtContext stmtContext) {
        return this.java_lang_Void_visitExpression(expression, stmtContext);
    }
}

