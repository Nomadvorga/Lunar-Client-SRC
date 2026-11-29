/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  lombok.Generated
 */
package com.moonsworth.lunar.client.CRHICOOOCRHRIIHHOHHCRHICHIHROC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.HRIIORRRCCIIHRRIOHOHHIHROCIOHI;

import com.eliotlash.molang.ast.Evaluator;
import com.eliotlash.molang.ast.Expr;
import com.eliotlash.molang.ast.Stmt;
import com.moonsworth.lunar.client.CRHICOOOCRHRIIHHOHHCRHICHIHROC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.OOOIOHCCCRHHIIRHHIORRIOIRORICO.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO;
import java.util.List;
import lombok.Generated;

public class CRRRHIIOROHIIOHRHHHRHOHIHCROHC
extends Evaluator {
    private OOCOIOIHCHOOHHROIHHRIRHIOCCOHO RHHCRIHIIHRCHOOOIOIOIRIHIROICI;

    public CRRRHIIOROHIIOHRHHHRHOHIHCROHC() {
        super();
    }

    @Override
    public double evaluate(List<Stmt> list) {
        try {
            return this.RHHCRIHIIHRCHOOOIOIOIRIHIROICI.evaluate(list);
        }
        catch (Exception exception) {
            com.moonsworth.lunar.client.ORROHCOIIRHIHRRRICICIHOOCIOIRO.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(exception, "Molang JIT");
            return 0.0;
        }
    }

    @Override
    public Double evaluate(Expr expr) {
        try {
            if (expr instanceof Expr.Constant) {
                Expr.Constant constant = (Expr.Constant)expr;
                return constant.value();
            }
            return this.RHHCRIHIIHRCHOOOIOIOIRIHIROICI.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(expr);
        }
        catch (Exception exception) {
            com.moonsworth.lunar.client.ORROHCOIIRHIHRRRICICIHOOCIOIRO.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(exception, "Molang JIT");
            return 0.0;
        }
    }

    @Generated
    public void CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(OOCOIOIHCHOOHHROIHHRIRHIOCCOHO oOCOIOIHCHOOHHROIHHRIRHIOCCOHO) {
        this.RHHCRIHIIHRCHOOOIOIOIRIHIROICI = oOCOIOIHCHOOHHROIHHRIRHIOCCOHO;
    }
}

