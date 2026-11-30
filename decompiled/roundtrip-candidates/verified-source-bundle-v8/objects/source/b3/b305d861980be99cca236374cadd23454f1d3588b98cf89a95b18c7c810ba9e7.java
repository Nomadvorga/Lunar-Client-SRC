/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  it.unimi.dsi.fastutil.objects.Object2DoubleMap
 *  it.unimi.dsi.fastutil.objects.Object2DoubleOpenHashMap
 */
package com.moonsworth.lunar.client.CRHICOOOCRHRIIHHOHHCRHICHIHROC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.OOOIOHCCCRHHIIRHHIORRIOIRORICO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC;

import com.eliotlash.molang.ast.Assignable;
import com.eliotlash.molang.ast.Evaluatable;
import com.eliotlash.molang.ast.Expr;
import com.eliotlash.molang.functions.Function;
import com.eliotlash.molang.variables.ExecutionContext;
import it.unimi.dsi.fastutil.objects.Object2DoubleMap;
import it.unimi.dsi.fastutil.objects.Object2DoubleOpenHashMap;
import java.util.List;

public class HRIIORRRCCIIHRRIOHOHHIHROCIOHI
extends Function {
    private final Evaluatable RICCOOIOCCORHIIIOORICIHIRHCHCC;
    private final List<Expr.Access> args;

    public HRIIORRRCCIIHRRIOHOHHIHROCIOHI(String string, Evaluatable evaluatable, List<Expr.Access> list) {
        super(string);
        this.RICCOOIOCCORHIIIOORICIHIRHCHCC = evaluatable;
        this.args = list;
    }

    @Override
    public int getRequiredArguments() {
        return this.args.size();
    }

    @Override
    public double _evaluate(Expr[] exprArray, ExecutionContext executionContext) {
        Object2DoubleMap<Assignable> object2DoubleMap = executionContext.functionScopedArguments;
        Object2DoubleOpenHashMap object2DoubleOpenHashMap = new Object2DoubleOpenHashMap();
        for (int i = 0; i < this.args.size(); ++i) {
            Expr.Access access = this.args.get(i);
            double d = this.evaluateArgument(exprArray, executionContext, i);
            object2DoubleOpenHashMap.put((Object)access, d);
        }
        executionContext.functionScopedArguments = object2DoubleOpenHashMap;
        double d = this.RICCOOIOCCORHIIIOORICIHIRHCHCC.evaluate(executionContext.getEvaluator());
        executionContext.functionScopedArguments = object2DoubleMap;
        return d;
    }

    @Override
    public boolean isConstant() {
        return false;
    }
}

