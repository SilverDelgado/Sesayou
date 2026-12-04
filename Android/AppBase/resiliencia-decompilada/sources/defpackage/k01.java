package defpackage;

import java.util.LinkedHashMap;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class k01 extends o01 implements ts, uq0 {
    public LinkedHashMap t;

    @Override // defpackage.uq0
    public final dz0 e(ez0 ez0Var, xy0 xy0Var, long j) {
        float f = ((h20) wa2.i(this, lm0.c)).f;
        if (f < 0.0f) {
            f = 0.0f;
        }
        pf1 pf1VarE = xy0Var.e(j);
        boolean z = this.s && !Float.isNaN(f) && h20.a(f, 0.0f) > 0;
        int iP = !Float.isNaN(f) ? ez0Var.P(f) : 0;
        int iMax = pf1VarE.f;
        if (z) {
            iMax = Math.max(iMax, iP);
        }
        int iMax2 = pf1VarE.g;
        if (z) {
            iMax2 = Math.max(iMax2, iP);
        }
        if (z) {
            LinkedHashMap linkedHashMap = this.t;
            if (linkedHashMap == null) {
                linkedHashMap = new LinkedHashMap(2);
                this.t = linkedHashMap;
            }
            le2 le2Var = lm0.b;
            int iRound = Math.round((iP - pf1VarE.f) / 2.0f);
            if (iRound < 0) {
                iRound = 0;
            }
            linkedHashMap.put(le2Var, Integer.valueOf(iRound));
            pg0 pg0Var = lm0.a;
            int iRound2 = Math.round((iP - pf1VarE.g) / 2.0f);
            linkedHashMap.put(pg0Var, Integer.valueOf(iRound2 >= 0 ? iRound2 : 0));
        }
        Map map = this.t;
        if (map == null) {
            map = u50.f;
        }
        return ez0Var.d0(iMax, iMax2, map, new fl0(iMax, pf1VarE, iMax2));
    }
}
