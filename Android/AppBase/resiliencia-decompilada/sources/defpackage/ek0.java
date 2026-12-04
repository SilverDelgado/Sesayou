package defpackage;

import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class ek0 implements if2 {
    public final gf2[] a;

    public ek0(gf2... gf2VarArr) {
        this.a = gf2VarArr;
    }

    @Override // defpackage.if2
    public final ef2 b(Class cls, a21 a21Var) {
        gf2 gf2Var;
        kd0 kd0Var;
        tn tnVarA = bm1.a(cls);
        gf2[] gf2VarArr = this.a;
        gf2[] gf2VarArr2 = (gf2[]) Arrays.copyOf(gf2VarArr, gf2VarArr.length);
        int length = gf2VarArr2.length;
        int i = 0;
        while (true) {
            if (i >= length) {
                gf2Var = null;
                break;
            }
            gf2Var = gf2VarArr2[i];
            if (gf2Var.a.equals(tnVarA)) {
                break;
            }
            i++;
        }
        ef2 ef2Var = (gf2Var == null || (kd0Var = gf2Var.b) == null) ? null : (ef2) kd0Var.k(a21Var);
        if (ef2Var != null) {
            return ef2Var;
        }
        h81.p(tnVarA.b(), "No initializer set for given class ");
        return null;
    }
}
