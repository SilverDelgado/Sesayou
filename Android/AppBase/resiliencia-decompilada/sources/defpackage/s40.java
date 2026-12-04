package defpackage;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class s40 {
    public final ae a;
    public int b;
    public int c;
    public int d;
    public int e;

    public s40(xb xbVar, long j) {
        String str = xbVar.g;
        ae aeVar = new ae();
        aeVar.d = str;
        aeVar.b = -1;
        aeVar.c = -1;
        this.a = aeVar;
        this.b = d72.f(j);
        this.c = d72.e(j);
        this.d = -1;
        this.e = -1;
        int iF = d72.f(j);
        int iE = d72.e(j);
        if (iF < 0 || iF > str.length()) {
            dk.m(hz1.q(iF, "start (", ") offset is outside of text region "), str.length());
            throw null;
        }
        if (iE < 0 || iE > str.length()) {
            dk.m(hz1.q(iE, "end (", ") offset is outside of text region "), str.length());
            throw null;
        }
        if (iF <= iE) {
            return;
        }
        dk.i(hz1.i(iF, iE, "Do not set reversed range: ", " > "));
        throw null;
    }

    public final void a(int i, int i2) {
        long jC = qa1.c(i, i2);
        this.a.m(i, i2, "");
        long jV = qk.V(qa1.c(this.b, this.c), jC);
        h(d72.f(jV));
        g(d72.e(jV));
        int i3 = this.d;
        if (i3 != -1) {
            long jV2 = qk.V(qa1.c(i3, this.e), jC);
            if (d72.c(jV2)) {
                this.d = -1;
                this.e = -1;
            } else {
                this.d = d72.f(jV2);
                this.e = d72.e(jV2);
            }
        }
    }

    public final char b(int i) {
        ae aeVar = this.a;
        ce0 ce0Var = (ce0) aeVar.e;
        if (ce0Var == null) {
            return ((String) aeVar.d).charAt(i);
        }
        if (i < aeVar.b) {
            return ((String) aeVar.d).charAt(i);
        }
        int iB = ce0Var.b - ce0Var.b();
        int i2 = aeVar.b;
        if (i >= iB + i2) {
            return ((String) aeVar.d).charAt(i - ((iB - aeVar.c) + i2));
        }
        int i3 = i - i2;
        int i4 = ce0Var.c;
        char[] cArr = (char[]) ce0Var.e;
        return i3 < i4 ? cArr[i3] : cArr[(i3 - i4) + ce0Var.d];
    }

    public final d72 c() {
        int i = this.d;
        if (i != -1) {
            return new d72(qa1.c(i, this.e));
        }
        return null;
    }

    public final void d(int i, int i2, String str) {
        ae aeVar = this.a;
        if (i < 0 || i > aeVar.c()) {
            dk.m(hz1.q(i, "start (", ") offset is outside of text region "), aeVar.c());
            return;
        }
        if (i2 < 0 || i2 > aeVar.c()) {
            dk.m(hz1.q(i2, "end (", ") offset is outside of text region "), aeVar.c());
            return;
        }
        if (i > i2) {
            dk.i(hz1.i(i, i2, "Do not set reversed range: ", " > "));
            return;
        }
        aeVar.m(i, i2, str);
        h(str.length() + i);
        g(str.length() + i);
        this.d = -1;
        this.e = -1;
    }

    public final void e(int i, int i2) {
        ae aeVar = this.a;
        if (i < 0 || i > aeVar.c()) {
            dk.m(hz1.q(i, "start (", ") offset is outside of text region "), aeVar.c());
            return;
        }
        if (i2 < 0 || i2 > aeVar.c()) {
            dk.m(hz1.q(i2, "end (", ") offset is outside of text region "), aeVar.c());
        } else if (i >= i2) {
            dk.i(hz1.i(i, i2, "Do not set reversed or empty range: ", " > "));
        } else {
            this.d = i;
            this.e = i2;
        }
    }

    public final void f(int i, int i2) {
        ae aeVar = this.a;
        if (i < 0 || i > aeVar.c()) {
            dk.m(hz1.q(i, "start (", ") offset is outside of text region "), aeVar.c());
            return;
        }
        if (i2 < 0 || i2 > aeVar.c()) {
            dk.m(hz1.q(i2, "end (", ") offset is outside of text region "), aeVar.c());
        } else if (i > i2) {
            dk.i(hz1.i(i, i2, "Do not set reversed range: ", " > "));
        } else {
            h(i);
            g(i2);
        }
    }

    public final void g(int i) {
        if (!(i >= 0)) {
            lk0.a("Cannot set selectionEnd to a negative value: " + i);
        }
        this.c = i;
    }

    public final void h(int i) {
        if (!(i >= 0)) {
            lk0.a("Cannot set selectionStart to a negative value: " + i);
        }
        this.b = i;
    }

    public final String toString() {
        return this.a.toString();
    }
}
