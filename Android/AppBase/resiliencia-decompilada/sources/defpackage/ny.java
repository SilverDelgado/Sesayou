package defpackage;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class ny implements xy0 {
    public final /* synthetic */ byte f;
    public final xy0 g;
    public final Enum h;
    public final Enum i;

    public /* synthetic */ ny(xy0 xy0Var, Enum r2, Enum r3, byte b) {
        this.f = b;
        this.g = xy0Var;
        this.h = r2;
        this.i = r3;
    }

    @Override // defpackage.xy0
    public final int U(int i) {
        switch (this.f) {
            case 0:
                break;
            case 1:
                break;
        }
        return this.g.U(i);
    }

    @Override // defpackage.xy0
    public final int a0(int i) {
        switch (this.f) {
            case 0:
                break;
            case 1:
                break;
        }
        return this.g.a0(i);
    }

    @Override // defpackage.xy0
    public final pf1 e(long j) {
        byte b = this.f;
        Enum r1 = this.h;
        Enum r2 = this.i;
        xy0 xy0Var = this.g;
        switch (b) {
            case 0:
                rm0 rm0Var = (rm0) r2;
                om0 om0Var = (om0) r1;
                om0 om0Var2 = om0.g;
                if (rm0Var == rm0.f) {
                    return new b80(om0Var == om0Var2 ? xy0Var.a0(du.g(j)) : xy0Var.U(du.g(j)), du.c(j) ? du.g(j) : 32767, (byte) 0);
                }
                return new b80(du.d(j) ? du.h(j) : 32767, om0Var == om0Var2 ? xy0Var.f(du.h(j)) : xy0Var.e0(du.h(j)), (byte) 0);
            case 1:
                hz0 hz0Var = (hz0) r2;
                gz0 gz0Var = (gz0) r1;
                gz0 gz0Var2 = gz0.g;
                if (hz0Var == hz0.f) {
                    return new b80(gz0Var == gz0Var2 ? xy0Var.a0(du.g(j)) : xy0Var.U(du.g(j)), du.c(j) ? du.g(j) : 32767, (byte) 1);
                }
                return new b80(du.d(j) ? du.h(j) : 32767, gz0Var == gz0Var2 ? xy0Var.f(du.h(j)) : xy0Var.e0(du.h(j)), (byte) 1);
            default:
                x61 x61Var = (x61) r2;
                w61 w61Var = (w61) r1;
                w61 w61Var2 = w61.g;
                if (x61Var == x61.f) {
                    return new b80(w61Var == w61Var2 ? xy0Var.a0(du.g(j)) : xy0Var.U(du.g(j)), du.c(j) ? du.g(j) : 32767, (byte) 2);
                }
                return new b80(du.d(j) ? du.h(j) : 32767, w61Var == w61Var2 ? xy0Var.f(du.h(j)) : xy0Var.e0(du.h(j)), (byte) 2);
        }
    }

    @Override // defpackage.xy0
    public final int e0(int i) {
        switch (this.f) {
            case 0:
                break;
            case 1:
                break;
        }
        return this.g.e0(i);
    }

    @Override // defpackage.xy0
    public final int f(int i) {
        switch (this.f) {
            case 0:
                break;
            case 1:
                break;
        }
        return this.g.f(i);
    }

    @Override // defpackage.xy0
    public final Object j() {
        switch (this.f) {
            case 0:
                break;
            case 1:
                break;
        }
        return this.g.j();
    }
}
