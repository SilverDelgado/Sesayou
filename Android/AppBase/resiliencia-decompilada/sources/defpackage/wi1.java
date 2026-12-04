package defpackage;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class wi1 implements yz {
    public final /* synthetic */ yz f;
    public boolean g;
    public boolean h;
    public final s31 i = new s31();

    public wi1(yz yzVar) {
        this.f = yzVar;
    }

    @Override // defpackage.yz
    public final float I(long j) {
        return this.f.I(j);
    }

    @Override // defpackage.yz
    public final int P(float f) {
        return this.f.P(f);
    }

    @Override // defpackage.yz
    public final long Y(long j) {
        return this.f.Y(j);
    }

    public final void a() {
        this.h = true;
        s31 s31Var = this.i;
        if (s31Var.e()) {
            s31Var.b(null);
        }
    }

    @Override // defpackage.yz
    public final float b() {
        return this.f.b();
    }

    public final void c() {
        this.g = true;
        s31 s31Var = this.i;
        if (s31Var.e()) {
            s31Var.b(null);
        }
    }

    @Override // defpackage.yz
    public final float c0(long j) {
        return this.f.c0(j);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object e(hv hvVar) {
        ui1 ui1Var;
        if (hvVar instanceof ui1) {
            ui1Var = (ui1) hvVar;
            int i = ui1Var.k;
            if ((i & Integer.MIN_VALUE) != 0) {
                ui1Var.k = i - Integer.MIN_VALUE;
            } else {
                ui1Var = new ui1(this, hvVar);
            }
        } else {
            ui1Var = new ui1(this, hvVar);
        }
        Object obj = ui1Var.i;
        int i2 = ui1Var.k;
        if (i2 == 0) {
            oa1.s(obj);
            ui1Var.k = 1;
            Object objD = this.i.d(ui1Var);
            sw swVar = sw.f;
            if (objD == swVar) {
                return swVar;
            }
        } else {
            if (i2 != 1) {
                dk.t("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            oa1.s(obj);
        }
        this.g = false;
        this.h = false;
        return nc2.a;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object f(hv hvVar) {
        vi1 vi1Var;
        if (hvVar instanceof vi1) {
            vi1Var = (vi1) hvVar;
            int i = vi1Var.k;
            if ((i & Integer.MIN_VALUE) != 0) {
                vi1Var.k = i - Integer.MIN_VALUE;
            } else {
                vi1Var = new vi1(this, hvVar);
            }
        } else {
            vi1Var = new vi1(this, hvVar);
        }
        Object obj = vi1Var.i;
        int i2 = vi1Var.k;
        s31 s31Var = this.i;
        if (i2 == 0) {
            oa1.s(obj);
            if (!this.g && !this.h) {
                vi1Var.k = 1;
                Object objD = s31Var.d(vi1Var);
                sw swVar = sw.f;
                if (objD == swVar) {
                    return swVar;
                }
            }
            return Boolean.valueOf(this.g);
        }
        if (i2 != 1) {
            dk.t("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        oa1.s(obj);
        s31Var.b(null);
        return Boolean.valueOf(this.g);
    }

    @Override // defpackage.yz
    public final long i0(float f) {
        return this.f.i0(f);
    }

    @Override // defpackage.yz
    public final float l() {
        return this.f.l();
    }

    @Override // defpackage.yz
    public final float m0(int i) {
        return this.f.m0(i);
    }

    @Override // defpackage.yz
    public final float p0(float f) {
        return this.f.p0(f);
    }

    @Override // defpackage.yz
    public final long w(float f) {
        return this.f.w(f);
    }

    @Override // defpackage.yz
    public final long x(long j) {
        return this.f.x(j);
    }

    @Override // defpackage.yz
    public final float y(float f) {
        return this.f.y(f);
    }
}
