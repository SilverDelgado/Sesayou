package defpackage;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class s22 implements yz, gv {
    public final /* synthetic */ t22 f;
    public final zl g;
    public zl h;
    public yg1 i = yg1.g;
    public final /* synthetic */ t22 j;

    public s22(t22 t22Var, zl zlVar) {
        this.j = t22Var;
        this.f = t22Var;
        this.g = zlVar;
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

    public final Object a(yg1 yg1Var, vg vgVar) {
        zl zlVar = new zl(1, p5.E(vgVar));
        zlVar.v();
        this.i = yg1Var;
        this.h = zlVar;
        return zlVar.u();
    }

    @Override // defpackage.yz
    public final float b() {
        return this.f.b();
    }

    public final long c() {
        t22 t22Var = this.j;
        long jY = t22Var.Y(to1.Q(t22Var).E.g());
        long j = t22Var.C;
        return (((long) Float.floatToRawIntBits(Math.max(0.0f, Float.intBitsToFloat((int) (jY >> 32)) - ((int) (j >> 32))) / 2.0f)) << 32) | (((long) Float.floatToRawIntBits(Math.max(0.0f, Float.intBitsToFloat((int) (jY & 4294967295L)) - ((int) (j & 4294967295L))) / 2.0f)) & 4294967295L);
    }

    @Override // defpackage.yz
    public final float c0(long j) {
        return this.f.c0(j);
    }

    public final ye2 e() {
        return to1.Q(this.j).E;
    }

    @Override // defpackage.gv
    public final iw f() {
        return r50.f;
    }

    @Override // defpackage.gv
    public final void h(Object obj) {
        t22 t22Var = this.j;
        synchronized (t22Var.z) {
            t22Var.y.j(this);
        }
        this.g.h(obj);
    }

    @Override // defpackage.yz
    public final long i0(float f) {
        return this.f.i0(f);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object k(long j, od0 od0Var, hv hvVar) throws Throwable {
        p22 p22Var;
        Throwable th;
        pz1 pz1Var;
        zl zlVar;
        if (hvVar instanceof p22) {
            p22Var = (p22) hvVar;
            int i = p22Var.l;
            if ((i & Integer.MIN_VALUE) != 0) {
                p22Var.l = i - Integer.MIN_VALUE;
            } else {
                p22Var = new p22(this, hvVar);
            }
        } else {
            p22Var = new p22(this, hvVar);
        }
        Object objG = p22Var.j;
        int i2 = p22Var.l;
        if (i2 != 0) {
            if (i2 != 1) {
                dk.t("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            pz1Var = p22Var.i;
            try {
                oa1.s(objG);
                pz1Var.d(wl.g);
                return objG;
            } catch (Throwable th2) {
                th = th2;
                pz1Var.d(wl.g);
                throw th;
            }
        }
        oa1.s(objG);
        if (j <= 0 && (zlVar = this.h) != null) {
            zlVar.h(new rn1(new zg1(j)));
        }
        pz1 pz1VarV = wi2.v(this.j.s0(), null, new q22(j, this, null), 3);
        try {
            p22Var.i = pz1VarV;
            p22Var.l = 1;
            objG = od0Var.g(this, p22Var);
            Object obj = sw.f;
            if (objG == obj) {
                return obj;
            }
            pz1Var = pz1VarV;
            pz1Var.d(wl.g);
            return objG;
        } catch (Throwable th3) {
            th = th3;
            pz1Var = pz1VarV;
            pz1Var.d(wl.g);
            throw th;
        }
    }

    @Override // defpackage.yz
    public final float l() {
        return this.f.l();
    }

    @Override // defpackage.yz
    public final float m0(int i) {
        return this.f.m0(i);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object n(long j, od0 od0Var, vg vgVar) {
        r22 r22Var;
        if (vgVar instanceof r22) {
            r22Var = (r22) vgVar;
            int i = r22Var.k;
            if ((i & Integer.MIN_VALUE) != 0) {
                r22Var.k = i - Integer.MIN_VALUE;
            } else {
                r22Var = new r22(this, vgVar);
            }
        } else {
            r22Var = new r22(this, vgVar);
        }
        Object obj = r22Var.i;
        int i2 = r22Var.k;
        try {
            if (i2 != 0) {
                if (i2 == 1) {
                    oa1.s(obj);
                    return obj;
                }
                dk.t("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            oa1.s(obj);
            r22Var.k = 1;
            Object objK = k(j, od0Var, r22Var);
            Object obj2 = sw.f;
            return objK == obj2 ? obj2 : objK;
        } catch (zg1 unused) {
            return null;
        }
    }

    @Override // defpackage.yz
    public final float p0(float f) {
        return f / this.f.b();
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
        return this.f.b() * f;
    }
}
