package defpackage;

import java.util.LinkedHashMap;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public abstract class xf2 {
    public static final Map a;

    static {
        Float fValueOf = Float.valueOf(1.0f);
        ic1 ic1Var = new ic1(d91.t, fValueOf);
        ic1 ic1Var2 = new ic1(d91.z, fValueOf);
        ic1 ic1Var3 = new ic1(d91.y, fValueOf);
        ic1 ic1Var4 = new ic1(d91.s, Float.valueOf(0.01f));
        ic1 ic1Var5 = new ic1(d91.A, fValueOf);
        ic1 ic1Var6 = new ic1(d91.w, fValueOf);
        ic1 ic1Var7 = new ic1(d91.x, fValueOf);
        va2 va2Var = d91.u;
        Float fValueOf2 = Float.valueOf(0.4f);
        ic1[] ic1VarArr = {ic1Var, ic1Var2, ic1Var3, ic1Var4, ic1Var5, ic1Var6, ic1Var7, new ic1(va2Var, fValueOf2), new ic1(d91.v, fValueOf2)};
        LinkedHashMap linkedHashMap = new LinkedHashMap(qy0.J(9));
        for (int i = 0; i < 9; i++) {
            ic1 ic1Var8 = ic1VarArr[i];
            linkedHashMap.put(ic1Var8.f, ic1Var8.g);
        }
        a = linkedHashMap;
    }
}
