package defpackage;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class js extends gs {
    public final boolean c;

    public js(m3 m3Var, boolean z) {
        super(m3Var);
        this.c = z;
    }

    @Override // defpackage.gs
    public final void c(byte b) {
        if (this.c) {
            h(String.valueOf(b & 255));
            return;
        }
        String strValueOf = String.valueOf(b & 255);
        strValueOf.getClass();
        ((m3) this.b).n(strValueOf);
    }

    @Override // defpackage.gs
    public final void e(int i) {
        boolean z = this.c;
        String unsignedString = Integer.toUnsignedString(i);
        if (z) {
            h(unsignedString);
        } else {
            unsignedString.getClass();
            ((m3) this.b).n(unsignedString);
        }
    }

    @Override // defpackage.gs
    public final void f(long j) {
        boolean z = this.c;
        String unsignedString = Long.toUnsignedString(j);
        if (z) {
            h(unsignedString);
        } else {
            unsignedString.getClass();
            ((m3) this.b).n(unsignedString);
        }
    }

    @Override // defpackage.gs
    public final void g(short s) {
        if (this.c) {
            h(String.valueOf(s & 65535));
            return;
        }
        String strValueOf = String.valueOf(s & 65535);
        strValueOf.getClass();
        ((m3) this.b).n(strValueOf);
    }
}
