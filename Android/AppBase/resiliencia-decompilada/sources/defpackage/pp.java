package defpackage;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class pp implements r40 {
    public final xb a;
    public final int b;

    public pp(String str, int i) {
        this(new xb(str), i);
    }

    @Override // defpackage.r40
    public final void a(s40 s40Var) {
        int i = s40Var.d;
        xb xbVar = this.a;
        if (i != -1) {
            s40Var.d(i, s40Var.e, xbVar.g);
        } else {
            s40Var.d(s40Var.b, s40Var.c, xbVar.g);
        }
        int i2 = s40Var.b;
        int i3 = s40Var.c;
        int i4 = i2 == i3 ? i3 : -1;
        int i5 = this.b;
        int iM = za1.m(i5 > 0 ? (i4 + i5) - 1 : (i4 + i5) - xbVar.g.length(), 0, s40Var.a.c());
        s40Var.f(iM, iM);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof pp)) {
            return false;
        }
        pp ppVar = (pp) obj;
        return sm.d(this.a.g, ppVar.a.g) && this.b == ppVar.b;
    }

    public final int hashCode() {
        return (this.a.g.hashCode() * 31) + this.b;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("CommitTextCommand(text='");
        sb.append(this.a.g);
        sb.append("', newCursorPosition=");
        return hz1.o(sb, this.b, ')');
    }

    public pp(xb xbVar, int i) {
        this.a = xbVar;
        this.b = i;
    }
}
