package defpackage;

import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class mr0 implements dz0 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ dz0 b;
    public final /* synthetic */ rr0 c;
    public final /* synthetic */ int d;
    public final /* synthetic */ dz0 e;

    public /* synthetic */ mr0(dz0 dz0Var, rr0 rr0Var, int i, dz0 dz0Var2, byte b) {
        this.a = b;
        this.c = rr0Var;
        this.d = i;
        this.e = dz0Var2;
        this.b = dz0Var;
    }

    @Override // defpackage.dz0
    public final Map a() {
        switch (this.a) {
            case 0:
                break;
        }
        return this.b.a();
    }

    /* JADX WARN: Code duplicated, block: B:28:0x0089  */
    /* JADX WARN: Code duplicated, block: B:32:0x0095 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:33:0x0097 A[LOOP:0: B:11:0x002f->B:33:0x0097, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:36:0x009a A[SYNTHETIC] */
    @Override // defpackage.dz0
    public final void b() {
        byte b = this.a;
        dz0 dz0Var = this.e;
        int i = this.d;
        rr0 rr0Var = this.c;
        switch (b) {
            case 0:
                rr0Var.j = i;
                dz0Var.b();
                f31 f31Var = rr0Var.r;
                x21 x21Var = rr0Var.q;
                long[] jArr = x21Var.a;
                int length = jArr.length - 2;
                if (length >= 0) {
                    int i2 = 0;
                    while (true) {
                        long j = jArr[i2];
                        if ((((~j) << 7) & j & (-9187201950435737472L)) != -9187201950435737472L) {
                            int i3 = 8;
                            int i4 = 8 - ((~(i2 - length)) >>> 31);
                            int i5 = 0;
                            while (i5 < i4) {
                                if ((255 & j) < 128) {
                                    int i6 = (i2 << 3) + i5;
                                    Object obj = x21Var.b[i6];
                                    h12 h12Var = (h12) x21Var.c[i6];
                                    int i7 = f31Var.i(obj);
                                    if (i7 < 0 || i7 >= rr0Var.j) {
                                        if (i7 >= 0) {
                                            Object obj2 = to1.m;
                                            Object[] objArr = f31Var.f;
                                            Object obj3 = objArr[i7];
                                            objArr[i7] = obj2;
                                        }
                                        if (rr0Var.o.b(obj)) {
                                            h12Var.a();
                                        }
                                        x21Var.m(i6);
                                    } else {
                                        i3 = i3;
                                    }
                                } else {
                                    i3 = i3;
                                }
                                j >>= i3;
                                i5++;
                                i3 = i3;
                            }
                            if (i4 == i3) {
                                if (i2 != length) {
                                    i2++;
                                }
                            }
                        } else if (i2 != length) {
                            i2++;
                        }
                    }
                }
                rr0Var.f(rr0Var.i);
                break;
            default:
                rr0Var.i = i;
                dz0Var.b();
                if (rr0Var.f.m == null) {
                    rr0Var.f(rr0Var.i);
                }
                break;
        }
    }

    @Override // defpackage.dz0
    public final int c() {
        switch (this.a) {
            case 0:
                break;
        }
        return this.b.c();
    }

    @Override // defpackage.dz0
    public final kd0 d() {
        switch (this.a) {
            case 0:
                break;
        }
        return this.b.d();
    }

    @Override // defpackage.dz0
    public final int e() {
        switch (this.a) {
            case 0:
                break;
        }
        return this.b.e();
    }
}
