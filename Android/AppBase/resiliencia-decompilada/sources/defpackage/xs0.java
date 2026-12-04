package defpackage;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class xs0 extends o01 implements ru1 {
    public zc0 t;
    public ss0 u;
    public ua1 v;
    public boolean w;
    public mr1 x;
    public final us0 y = new us0(this, 0);
    public us0 z;

    public xs0(zc0 zc0Var, ss0 ss0Var, ua1 ua1Var, boolean z) {
        this.t = zc0Var;
        this.u = ss0Var;
        this.v = ua1Var;
        this.w = z;
        E0();
    }

    public final void E0() {
        this.x = new mr1(new vs0(this, (byte) 0), new vs0(this, (byte) 1));
        this.z = this.w ? new us0(this, (byte) 1) : null;
    }

    @Override // defpackage.ru1
    public final void e0(bv1 bv1Var) {
        hp0[] hp0VarArr;
        zu1.d(bv1Var);
        bv1Var.a(xu1.N, this.y);
        ua1 ua1Var = this.v;
        mr1 mr1Var = this.x;
        if (ua1Var == ua1.f) {
            if (mr1Var == null) {
                sm.L("scrollAxisRange");
                throw null;
            }
            av1 av1Var = xu1.w;
            hp0VarArr = zu1.a;
            hp0 hp0Var = hp0VarArr[13];
            bv1Var.a(av1Var, mr1Var);
        } else {
            if (mr1Var == null) {
                sm.L("scrollAxisRange");
                throw null;
            }
            av1 av1Var2 = xu1.v;
            hp0VarArr = zu1.a;
            hp0 hp0Var2 = hp0VarArr[12];
            bv1Var.a(av1Var2, mr1Var);
        }
        us0 us0Var = this.z;
        if (us0Var != null) {
            bv1Var.a(ou1.f, new t0(null, us0Var));
        }
        bv1Var.a(ou1.C, new t0(null, new u3(new vs0(this, (byte) 2), (byte) 18)));
        ss0 ss0Var = this.u;
        ss0Var.getClass();
        mo moVar = new mo(((Number) ss0Var.a.getValue()).intValue(), 1);
        av1 av1Var3 = xu1.f;
        hp0 hp0Var3 = hp0VarArr[24];
        bv1Var.a(av1Var3, moVar);
    }

    @Override // defpackage.o01
    public final boolean t0() {
        return false;
    }
}
