package defpackage;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public abstract class wg0 extends o01 implements aa2, ih1, ts {
    public l20 t;
    public j8 u;
    public boolean v;

    public wg0(j8 j8Var, l20 l20Var) {
        this.t = l20Var;
        this.u = j8Var;
    }

    public final void E0() {
        j8 j8Var;
        yl1 yl1Var = new yl1();
        qa1.m(this, new rb1((Object) yl1Var, (byte) 14));
        wg0 wg0Var = (wg0) yl1Var.f;
        if (wg0Var == null || (j8Var = wg0Var.u) == null) {
            j8Var = this.u;
        }
        F0(j8Var);
    }

    public void F0(ch1 ch1Var) {
        dh1 dh1Var = (dh1) wa2.i(this, xs.v);
        if (dh1Var != null) {
            ((w4) dh1Var).a = ch1Var;
        }
    }

    public final void G0() {
        ul1 ul1Var = new ul1();
        ul1Var.f = true;
        qa1.o(this, new n20(ul1Var));
        if (ul1Var.f) {
            E0();
        }
    }

    @Override // defpackage.ih1
    public final void H(xg1 xg1Var, yg1 yg1Var, long j) {
        if (yg1Var == yg1.g) {
            List list = xg1Var.a;
            int size = list.size();
            for (int i = 0; i < size; i++) {
                if (H0(((eh1) list.get(i)).i)) {
                    int i2 = xg1Var.f;
                    if (i2 == 4) {
                        this.v = true;
                        G0();
                        return;
                    } else {
                        if (i2 == 5) {
                            I0();
                            return;
                        }
                        return;
                    }
                }
            }
        }
    }

    public boolean H0(int i) {
        return (i == 3 || i == 4) ? false : true;
    }

    public final void I0() {
        if (this.v) {
            this.v = false;
            if (this.s) {
                yl1 yl1Var = new yl1();
                qa1.m(this, new t4(yl1Var, (byte) 1));
                wg0 wg0Var = (wg0) yl1Var.f;
                if (wg0Var != null) {
                    wg0Var.E0();
                } else {
                    F0(null);
                }
            }
        }
    }

    @Override // defpackage.ih1
    public final void f0() {
        I0();
    }

    @Override // defpackage.ih1
    public final long r() {
        if (this.t == null) {
            return y82.a;
        }
        yz yzVar = to1.Q(this).C;
        int i = y82.b;
        return dw1.s(yzVar.P(10.0f), yzVar.P(40.0f), yzVar.P(10.0f), yzVar.P(40.0f));
    }

    @Override // defpackage.o01
    public final void x0() {
        I0();
    }
}
