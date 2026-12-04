package defpackage;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class bw1 implements r40 {
    public final xb a;
    public final int b;

    public bw1(String str, int i) {
        this.a = new xb(str);
        this.b = i;
    }

    @Override // defpackage.r40
    public final void a(s40 s40Var) {
        String str = this.a.g;
        int i = s40Var.d;
        if (i != -1) {
            s40Var.d(i, s40Var.e, str);
            if (str.length() > 0) {
                s40Var.e(i, str.length() + i);
            }
        } else {
            int i2 = s40Var.b;
            s40Var.d(i2, s40Var.c, str);
            if (str.length() > 0) {
                s40Var.e(i2, str.length() + i2);
            }
        }
        int i3 = s40Var.b;
        int i4 = s40Var.c;
        int i5 = i3 == i4 ? i4 : -1;
        int i6 = this.b;
        int iM = za1.m(i6 > 0 ? (i5 + i6) - 1 : (i5 + i6) - str.length(), 0, s40Var.a.c());
        s40Var.f(iM, iM);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof bw1)) {
            return false;
        }
        bw1 bw1Var = (bw1) obj;
        return sm.d(this.a.g, bw1Var.a.g) && this.b == bw1Var.b;
    }

    public final int hashCode() {
        return (this.a.g.hashCode() * 31) + this.b;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("SetComposingTextCommand(text='");
        sb.append(this.a.g);
        sb.append("', newCursorPosition=");
        return hz1.o(sb, this.b, ')');
    }
}
