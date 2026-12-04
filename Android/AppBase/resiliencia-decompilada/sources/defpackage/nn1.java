package defpackage;

import java.io.Closeable;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class nn1 implements Closeable {
    public final ed f;
    public final zj1 g;
    public final String h;
    public final int i;
    public final xf0 j;
    public final gg0 k;
    public final on1 l;
    public final nn1 m;
    public final nn1 n;
    public final nn1 o;
    public final long p;
    public final long q;
    public final nn r;

    public nn1(ed edVar, zj1 zj1Var, String str, int i, xf0 xf0Var, gg0 gg0Var, on1 on1Var, nn1 nn1Var, nn1 nn1Var2, nn1 nn1Var3, long j, long j2, nn nnVar) {
        edVar.getClass();
        zj1Var.getClass();
        str.getClass();
        this.f = edVar;
        this.g = zj1Var;
        this.h = str;
        this.i = i;
        this.j = xf0Var;
        this.k = gg0Var;
        this.l = on1Var;
        this.m = nn1Var;
        this.n = nn1Var2;
        this.o = nn1Var3;
        this.p = j;
        this.q = j2;
        this.r = nnVar;
    }

    public static String b(nn1 nn1Var, String str) {
        nn1Var.getClass();
        String strA = nn1Var.k.a(str);
        if (strA == null) {
            return null;
        }
        return strA;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        on1 on1Var = this.l;
        if (on1Var != null) {
            on1Var.close();
        } else {
            dk.t("response is not eligible for a body and must not be closed");
        }
    }

    public final boolean d() {
        int i = this.i;
        return 200 <= i && i < 300;
    }

    public final ln1 k() {
        ln1 ln1Var = new ln1();
        ln1Var.a = this.f;
        ln1Var.b = this.g;
        ln1Var.c = this.i;
        ln1Var.d = this.h;
        ln1Var.e = this.j;
        ln1Var.f = this.k.c();
        ln1Var.g = this.l;
        ln1Var.h = this.m;
        ln1Var.i = this.n;
        ln1Var.j = this.o;
        ln1Var.k = this.p;
        ln1Var.l = this.q;
        ln1Var.m = this.r;
        return ln1Var;
    }

    public final String toString() {
        return "Response{protocol=" + this.g + ", code=" + this.i + ", message=" + this.h + ", url=" + ((ii0) this.f.b) + '}';
    }
}
