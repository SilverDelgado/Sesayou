package defpackage;

import android.graphics.Typeface;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class ba0 implements aa0 {
    public final z6 a;
    public final c81 b;
    public final p1 c;

    public ba0(v01 v01Var, z6 z6Var) {
        c81 c81Var = ca0.a;
        ea0 ea0Var = fa0.a;
        vf0 vf0Var = k10.a;
        ea0Var.getClass();
        p5.b(d91.M(ea0Var, vf0Var).q(r50.f).q(new s12(null)));
        p1 p1Var = new p1((byte) 29);
        this.a = z6Var;
        this.b = c81Var;
        this.c = p1Var;
        new q(this, (byte) 11);
    }

    /* JADX WARN: Code duplicated, block: B:41:0x0075  */
    /* JADX WARN: Code duplicated, block: B:55:0x0096 A[Catch: Exception -> 0x009e, TRY_ENTER, TryCatch #1 {Exception -> 0x009e, blocks: (B:27:0x0042, B:29:0x0050, B:32:0x0055, B:34:0x0059, B:39:0x006e, B:55:0x0096, B:56:0x009d, B:35:0x0060, B:36:0x0062, B:37:0x0065, B:38:0x006a), top: B:64:0x0042 }] */
    /* JADX WARN: Code duplicated, block: B:62:0x007a A[EXC_TOP_SPLITTER, SYNTHETIC] */
    public final hb2 a(gb2 gb2Var) {
        Typeface typefaceL;
        Object objRemove;
        c81 c81Var = this.b;
        synchronized (((v22) c81Var.g)) {
            try {
                hb2 hb2Var = (hb2) ((vx0) c81Var.h).c(gb2Var);
                hb2 hb2Var2 = null;
                if (hb2Var != null) {
                    if (hb2Var.g) {
                        return hb2Var;
                    }
                    vx0 vx0Var = (vx0) c81Var.h;
                    synchronized (vx0Var.c) {
                        objRemove = vx0Var.b.a.remove(gb2Var);
                        if (objRemove != null) {
                            vx0Var.d--;
                        }
                    }
                    if (objRemove != null) {
                        vx0Var.b(gb2Var, objRemove, null);
                    }
                }
                try {
                    w22 w22Var = gb2Var.a;
                    sw0 sw0Var = (sw0) this.c.g;
                    int i = gb2Var.c;
                    ya0 ya0Var = gb2Var.b;
                    if (w22Var != null && !(w22Var instanceof ky)) {
                        if (w22Var instanceof pe0) {
                            typefaceL = sw0Var.o((pe0) w22Var, ya0Var, i);
                        }
                        if (hb2Var2 != null) {
                            throw new IllegalStateException("Could not load font");
                        }
                        synchronized (((v22) c81Var.g)) {
                            if (((vx0) c81Var.h).c(gb2Var) == null && hb2Var2.g) {
                                ((vx0) c81Var.h).d(gb2Var, hb2Var2);
                            }
                        }
                        return hb2Var2;
                    }
                    switch (sw0Var.f) {
                        case 9:
                            typefaceL = sw0.l(null, ya0Var, i);
                            break;
                        default:
                            typefaceL = sw0.m(null, ya0Var, i);
                            break;
                    }
                    hb2Var2 = new hb2(typefaceL);
                    if (hb2Var2 != null) {
                        throw new IllegalStateException("Could not load font");
                    }
                    synchronized (((v22) c81Var.g)) {
                        if (((vx0) c81Var.h).c(gb2Var) == null) {
                            ((vx0) c81Var.h).d(gb2Var, hb2Var2);
                        }
                        return hb2Var2;
                    }
                } catch (Exception e) {
                    throw new IllegalStateException("Could not load font", e);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final hb2 b(w22 w22Var, ya0 ya0Var, int i, int i2) {
        int i3 = this.a.f;
        return a(new gb2(w22Var, (i3 == 0 || i3 == Integer.MAX_VALUE) ? ya0Var : new ya0(za1.m(ya0Var.f + i3, 1, 1000)), i, i2, null));
    }
}
