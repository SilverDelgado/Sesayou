package defpackage;

import android.os.Build;
import android.view.View;
import android.view.contentcapture.ContentCaptureSession;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class q4 extends zd0 implements zc0 {
    public final /* synthetic */ byte m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ q4(int i, Object obj, Class cls, String str, String str2, int i2, byte b) {
        super(i, obj, cls, str, str2, i2);
        this.m = b;
    }

    /* JADX WARN: Code duplicated, block: B:104:0x0160 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:122:0x0160 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:32:0x009d A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:33:0x009f A[LOOP:0: B:23:0x006d->B:33:0x009f, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:82:0x015b A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:83:0x015d A[LOOP:4: B:73:0x012f->B:83:0x015d, LOOP_END] */
    @Override // defpackage.zc0
    public final Object a() throws Exception {
        ContentCaptureSession contentCaptureSessionA;
        nc2 nc2Var;
        o61 o61Var;
        byte b = this.m;
        nc2 nc2Var2 = nc2.a;
        Object obj = this.g;
        switch (b) {
            case 0:
                View view = (View) obj;
                int i = Build.VERSION.SDK_INT;
                if (i >= 30) {
                    j1.f(view);
                }
                if (i < 29 || (contentCaptureSessionA = le.a(view)) == null) {
                    return null;
                }
                return new sk0(contentCaptureSessionA, view, (byte) 11, false);
            case 1:
                return ((b42) obj).n0();
            case 2:
                h90 h90Var = (h90) obj;
                y21 y21Var = h90Var.c;
                y21 y21Var2 = h90Var.d;
                m90 m90Var = h90Var.a;
                t90 t90VarF = m90Var.f();
                s90 s90Var = s90.h;
                if (t90VarF == null) {
                    Object[] objArr = y21Var2.b;
                    long[] jArr = y21Var2.a;
                    int length = jArr.length - 2;
                    if (length >= 0) {
                        int i2 = 0;
                        while (true) {
                            long j = jArr[i2];
                            nc2Var = nc2Var2;
                            if ((((~j) << 7) & j & (-9187201950435737472L)) != -9187201950435737472L) {
                                int i3 = 8 - ((~(i2 - length)) >>> 31);
                                for (int i4 = 0; i4 < i3; i4++) {
                                    if ((j & 255) < 128) {
                                        ((d90) objArr[(i2 << 3) + i4]).U(s90Var);
                                    }
                                    j >>= 8;
                                }
                                if (i3 == 8) {
                                    if (i2 != length) {
                                        i2++;
                                        nc2Var2 = nc2Var;
                                    }
                                }
                            } else if (i2 != length) {
                                i2++;
                                nc2Var2 = nc2Var;
                            }
                        }
                    } else {
                        nc2Var = nc2Var2;
                    }
                } else {
                    nc2Var = nc2Var2;
                    if (t90VarF.s) {
                        if (y21Var.c(t90VarF)) {
                            t90VarF.K0();
                        }
                        s90 s90VarJ0 = t90VarF.J0();
                        if (!t90VarF.f.s) {
                            kk0.b("visitAncestors called on an unattached node");
                        }
                        o01 o01Var = t90VarF.f;
                        dr0 dr0VarQ = to1.Q(t90VarF);
                        int i5 = 0;
                        while (dr0VarQ != null) {
                            if ((((o01) dr0VarQ.J.g).i & 5120) != 0) {
                                while (o01Var != null) {
                                    int i6 = o01Var.h;
                                    if ((i6 & 5120) != 0) {
                                        if ((i6 & 1024) != 0) {
                                            i5++;
                                        }
                                        if ((o01Var instanceof d90) && y21Var2.c(o01Var)) {
                                            if (i5 <= 1) {
                                                ((d90) o01Var).U(s90VarJ0);
                                            } else {
                                                ((d90) o01Var).U(s90.g);
                                            }
                                            y21Var2.l(o01Var);
                                        }
                                    }
                                    o01Var = o01Var.j;
                                }
                            }
                            dr0VarQ = dr0VarQ.u();
                            o01Var = (dr0VarQ == null || (o61Var = dr0VarQ.J) == null) ? null : (d32) o61Var.f;
                        }
                        Object[] objArr2 = y21Var2.b;
                        long[] jArr2 = y21Var2.a;
                        int length2 = jArr2.length - 2;
                        if (length2 >= 0) {
                            int i7 = 0;
                            while (true) {
                                long j2 = jArr2[i7];
                                if ((((~j2) << 7) & j2 & (-9187201950435737472L)) != -9187201950435737472L) {
                                    int i8 = 8 - ((~(i7 - length2)) >>> 31);
                                    for (int i9 = 0; i9 < i8; i9++) {
                                        if ((j2 & 255) < 128) {
                                            ((d90) objArr2[(i7 << 3) + i9]).U(s90Var);
                                        }
                                        j2 >>= 8;
                                    }
                                    if (i8 == 8) {
                                        if (i7 != length2) {
                                            i7++;
                                        }
                                    }
                                } else if (i7 != length2) {
                                    i7++;
                                }
                            }
                        }
                    }
                }
                if (m90Var.f() == null || m90Var.c.J0() == s90Var) {
                    m90Var.c();
                }
                y21Var.b();
                y21Var2.b();
                h90Var.e = false;
                return nc2Var;
            case 3:
                return Boolean.valueOf(t90.M0(((x90) obj).A));
            default:
                so1 so1Var = (so1) obj;
                ev evVar = so1Var.a;
                if (evVar == null) {
                    sm.L("coroutineScope");
                    throw null;
                }
                p5.n(evVar, null);
                so1Var.d();
                zy0 zy0Var = so1Var.e;
                if (zy0Var == null) {
                    sm.L("connectionManager");
                    throw null;
                }
                ((gt) zy0Var.f).close();
                z12 z12Var = (z12) zy0Var.g;
                if (z12Var != null) {
                    z12Var.close();
                }
                return nc2Var2;
        }
    }
}
