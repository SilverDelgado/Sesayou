package defpackage;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public abstract class jd2 {
    public static final ji0 a = new ji0(y71.a, 0, 0);

    public static final h92 a(cg2 cg2Var, xb xbVar) {
        h92 h92VarA = cg2Var.a(xbVar);
        int length = xbVar.g.length();
        xb xbVar2 = h92VarA.a;
        z71 z71Var = h92VarA.b;
        int length2 = xbVar2.g.length();
        int iMin = Math.min(length, 100);
        for (int i = 0; i < iMin; i++) {
            b(z71Var.r(i), length2, i);
        }
        b(z71Var.r(length), length2, length);
        int iMin2 = Math.min(length2, 100);
        for (int i2 = 0; i2 < iMin2; i2++) {
            c(z71Var.n(i2), length, i2);
        }
        c(z71Var.n(length2), length, length2);
        return new h92(xbVar2, new ji0(z71Var, xbVar.g.length(), xbVar2.g.length()));
    }

    public static final void b(int i, int i2, int i3) {
        boolean z = false;
        if (i >= 0 && i <= i2) {
            z = true;
        }
        if (z) {
            return;
        }
        nk0.c("OffsetMapping.originalToTransformed returned invalid mapping: " + i3 + " -> " + i + " is not in range of transformed text [0, " + i2 + ']');
    }

    public static final void c(int i, int i2, int i3) {
        boolean z = false;
        if (i >= 0 && i <= i2) {
            z = true;
        }
        if (z) {
            return;
        }
        nk0.c("OffsetMapping.transformedToOriginal returned invalid mapping: " + i3 + " -> " + i + " is not in range of original text [0, " + i2 + ']');
    }
}
