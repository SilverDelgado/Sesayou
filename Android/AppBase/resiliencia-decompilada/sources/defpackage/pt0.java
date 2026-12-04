package defpackage;

import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class pt0 implements aq1, yp1 {
    public final bq1 f;
    public final yp1 g;
    public final y21 h;

    public pt0(aq1 aq1Var, Map map, yp1 yp1Var) {
        q qVar = new q(aq1Var, (byte) 15);
        k40 k40Var = cq1.a;
        this.f = new bq1(map, qVar);
        this.g = yp1Var;
        y21 y21Var = jr1.a;
        this.h = new y21();
    }

    @Override // defpackage.aq1
    public final ke a(String str, zc0 zc0Var) {
        return this.f.a(str, zc0Var);
    }

    @Override // defpackage.yp1
    public final void b(Object obj, uq uqVar, he0 he0Var, int i) {
        int i2;
        he0Var.X(-858296452);
        if ((i & 6) == 0) {
            i2 = (he0Var.h(obj) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= he0Var.h(uqVar) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= he0Var.h(this) ? 256 : 128;
        }
        if (he0Var.O(i2 & 1, (i2 & 147) != 146)) {
            this.g.b(obj, uqVar, he0Var, i2 & 126);
            boolean zH = he0Var.h(this) | he0Var.h(obj);
            Object objL = he0Var.L();
            if (zH || objL == fs.a) {
                objL = new h((Object) this, obj, (byte) 10);
                he0Var.g0(objL);
            }
            qk.c(obj, (kd0) objL, he0Var);
        } else {
            he0Var.R();
        }
        el1 el1VarR = he0Var.r();
        if (el1VarR != null) {
            el1VarR.d = new x8((Object) this, obj, (wd0) uqVar, i, (byte) 6);
        }
    }

    @Override // defpackage.aq1
    public final boolean c(Object obj) {
        return this.f.c(obj);
    }

    /* JADX WARN: Code duplicated, block: B:14:0x0042 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:15:0x0044 A[LOOP:0: B:5:0x000d->B:15:0x0044, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:19:0x0047 A[EDGE_INSN: B:19:0x0047->B:16:0x0047 BREAK  A[LOOP:0: B:5:0x000d->B:15:0x0044], SYNTHETIC] */
    @Override // defpackage.aq1
    public final Map d() {
        y21 y21Var = this.h;
        Object[] objArr = y21Var.b;
        long[] jArr = y21Var.a;
        int length = jArr.length - 2;
        if (length >= 0) {
            int i = 0;
            while (true) {
                long j = jArr[i];
                if ((((~j) << 7) & j & (-9187201950435737472L)) == -9187201950435737472L) {
                    if (i != length) {
                        break;
                        break;
                    }
                    i++;
                } else {
                    int i2 = 8 - ((~(i - length)) >>> 31);
                    for (int i3 = 0; i3 < i2; i3++) {
                        if ((255 & j) < 128) {
                            this.g.f(objArr[(i << 3) + i3]);
                        }
                        j >>= 8;
                    }
                    if (i2 != 8) {
                        break;
                    }
                    if (i != length) {
                        break;
                    }
                    i++;
                }
            }
        }
        return this.f.d();
    }

    @Override // defpackage.aq1
    public final Object e(String str) {
        return this.f.e(str);
    }

    @Override // defpackage.yp1
    public final void f(Object obj) {
        this.g.f(obj);
    }
}
