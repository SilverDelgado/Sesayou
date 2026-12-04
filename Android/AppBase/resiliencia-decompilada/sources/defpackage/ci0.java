package defpackage;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class ci0 extends RuntimeException {
    public final int f;

    public ci0(mn1 mn1Var) {
        StringBuilder sb = new StringBuilder("HTTP ");
        nn1 nn1Var = mn1Var.a;
        int i = nn1Var.i;
        sb.append(i);
        sb.append(" ");
        sb.append(nn1Var.h);
        super(sb.toString());
        this.f = i;
    }
}
