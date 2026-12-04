package defpackage;

import java.nio.ByteBuffer;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class m50 {
    public byte a = 1;
    public final g01 b;
    public g01 c;
    public g01 d;
    public int e;
    public int f;

    public m50(g01 g01Var) {
        this.b = g01Var;
        this.c = g01Var;
    }

    public final void a() {
        this.a = (byte) 1;
        this.c = this.b;
        this.f = 0;
    }

    public final boolean b() {
        e01 e01VarB = this.c.b.b();
        int iA = e01VarB.a(6);
        return !(iA == 0 || ((ByteBuffer) e01VarB.i).get(iA + e01VarB.f) == 0) || this.e == 65039;
    }
}
