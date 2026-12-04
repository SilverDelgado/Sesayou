package defpackage;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class dx1 {
    public final /* synthetic */ byte a;
    public boolean b;
    public Object c;
    public final Object d;

    public dx1(boolean z, zt1 zt1Var, ce0 ce0Var) {
        this.a = (byte) 0;
        this.b = z;
        this.c = zt1Var;
        this.d = ce0Var;
    }

    public zw a() {
        ce0 ce0Var = (ce0) this.d;
        int i = ce0Var.b;
        int i2 = ce0Var.c;
        if (i < i2) {
            return zw.g;
        }
        return i > i2 ? zw.f : zw.h;
    }

    public void b() {
        if (this.b) {
            ((a62) this.d).n((d72) this.c);
        }
    }

    public long c(i62 i62Var, long j, boolean z, h81 h81Var) {
        a62 a62Var = (a62) this.d;
        long jV = a62Var.v(i62Var, j, z, false, h81Var, false);
        if (!d72.a(jV, (d72) this.c)) {
            this.b = false;
        }
        a62Var.r(d72.c(jV) ? tf0.h : tf0.g);
        return jV;
    }

    public String toString() {
        switch (this.a) {
            case 0:
                return "SingleSelectionLayout(isStartHandle=" + this.b + ", crossed=" + a() + ", info=\n\t" + ((ce0) this.d) + ')';
            default:
                return super.toString();
        }
    }

    public dx1(a62 a62Var) {
        this.a = (byte) 1;
        this.d = a62Var;
        this.b = true;
    }
}
