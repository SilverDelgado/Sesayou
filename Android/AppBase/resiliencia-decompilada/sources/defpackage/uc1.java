package defpackage;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public abstract class uc1 {
    public static final long a;
    public static final /* synthetic */ int b = 0;

    static {
        o72[] o72VarArr = n72.b;
        a = n72.c;
    }

    public static final tc1 a(tc1 tc1Var, int i, int i2, long j, m62 m62Var, fg1 fg1Var, fv0 fv0Var, int i3, int i4, b72 b72Var) {
        long j2;
        int i5 = i;
        int i6 = i2;
        long j3 = j;
        m62 m62Var2 = m62Var;
        fg1 fg1Var2 = fg1Var;
        fv0 fv0Var2 = fv0Var;
        int i7 = i3;
        int i8 = i4;
        b72 b72Var2 = b72Var;
        if (i5 == 0 || i5 == tc1Var.a) {
            o72[] o72VarArr = n72.b;
            if ((j3 & 1095216660480L) == 0) {
                j2 = 0;
            } else {
                j2 = 0;
                if (n72.a(j3, tc1Var.c)) {
                }
            }
            if ((m62Var2 == null || m62Var2.equals(tc1Var.d)) && ((i6 == 0 || i6 == tc1Var.b) && ((fg1Var2 == null || fg1Var2.equals(tc1Var.e)) && ((fv0Var2 == null || fv0Var2.equals(tc1Var.f)) && ((i7 == 0 || i7 == tc1Var.g) && ((i8 == 0 || i8 == tc1Var.h) && (b72Var2 == null || b72Var2.equals(tc1Var.i)))))))) {
                return tc1Var;
            }
        } else {
            j2 = 0;
        }
        o72[] o72VarArr2 = n72.b;
        if ((j3 & 1095216660480L) == j2) {
            j3 = tc1Var.c;
        }
        if (m62Var2 == null) {
            m62Var2 = tc1Var.d;
        }
        if (i5 == 0) {
            i5 = tc1Var.a;
        }
        if (i6 == 0) {
            i6 = tc1Var.b;
        }
        fg1 fg1Var3 = tc1Var.e;
        if (fg1Var3 != null && fg1Var2 == null) {
            fg1Var2 = fg1Var3;
        }
        if (fv0Var2 == null) {
            fv0Var2 = tc1Var.f;
        }
        if (i7 == 0) {
            i7 = tc1Var.g;
        }
        if (i8 == 0) {
            i8 = tc1Var.h;
        }
        if (b72Var2 == null) {
            b72Var2 = tc1Var.i;
        }
        return new tc1(i5, i6, j3, m62Var2, fg1Var2, fv0Var2, i7, i8, b72Var2);
    }
}
