package defpackage;

import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class g51 extends m22 implements od0 {
    public final /* synthetic */ r92 j;
    public final /* synthetic */ t41 k;
    public final /* synthetic */ w31 l;
    public final /* synthetic */ l21 m;
    public final /* synthetic */ wz1 n;
    public final /* synthetic */ lr o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g51(r92 r92Var, t41 t41Var, w31 w31Var, l21 l21Var, wz1 wz1Var, lr lrVar, gv gvVar) {
        super(2, gvVar);
        this.j = r92Var;
        this.k = t41Var;
        this.l = w31Var;
        this.m = l21Var;
        this.n = wz1Var;
        this.o = lrVar;
    }

    @Override // defpackage.od0
    public final Object g(Object obj, Object obj2) {
        g51 g51Var = (g51) p((gv) obj2, (rw) obj);
        nc2 nc2Var = nc2.a;
        g51Var.s(nc2Var);
        return nc2Var;
    }

    @Override // defpackage.vg
    public final gv p(gv gvVar, Object obj) {
        return new g51(this.j, this.k, this.l, this.m, this.n, this.o, gvVar);
    }

    /* JADX WARN: Code duplicated, block: B:26:0x00d5 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:27:0x00d7 A[LOOP:1: B:15:0x005f->B:27:0x00d7, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:32:0x00da A[EDGE_INSN: B:32:0x00da->B:28:0x00da BREAK  A[LOOP:1: B:15:0x005f->B:27:0x00d7], SYNTHETIC] */
    @Override // defpackage.vg
    public final Object s(Object obj) {
        oa1.s(obj);
        r92 r92Var = this.j;
        Object objF = r92Var.a.f();
        jd1 jd1Var = r92Var.d;
        if (sm.d(objF, jd1Var.getValue()) && (((w31) this.k.b.f.g()) == null || sm.d(jd1Var.getValue(), this.l))) {
            Iterator it = ((List) this.n.getValue()).iterator();
            while (it.hasNext()) {
                this.o.b().c((w31) it.next());
            }
            l21 l21Var = this.m;
            long[] jArr = l21Var.a;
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
                            if ((j & 255) < 128) {
                                int i4 = (i << 3) + i3;
                                Object obj2 = l21Var.b[i4];
                                float f = l21Var.c[i4];
                                if (!sm.d((String) obj2, ((w31) jd1Var.getValue()).k)) {
                                    l21Var.e--;
                                    long[] jArr2 = l21Var.a;
                                    int i5 = l21Var.d;
                                    int i6 = i4 >> 3;
                                    int i7 = (i4 & 7) << 3;
                                    long j2 = (jArr2[i6] & (~(255 << i7))) | (254 << i7);
                                    jArr2[i6] = j2;
                                    jArr2[(((i4 - 7) & i5) + (i5 & 7)) >> 3] = j2;
                                    l21Var.b[i4] = null;
                                }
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
        }
        return nc2.a;
    }
}
