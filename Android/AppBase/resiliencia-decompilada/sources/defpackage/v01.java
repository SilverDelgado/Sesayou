package defpackage;

import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.content.ContextWrapper;
import android.graphics.Point;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.Icon;
import android.inputmethodservice.InputMethodService;
import android.os.Build;
import android.view.Display;
import android.view.MenuItem;
import android.view.WindowManager;
import androidx.appcompat.widget.ActionMenuView;
import es.uma.seguridad.appbase.modelo.EstadoUi;
import javax.net.ssl.SSLSocket;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class v01 implements hw, m12, di2, zz0, kz0, z90, jz, ue, we {
    public final /* synthetic */ byte f;
    public static final /* synthetic */ v01 g = new v01((byte) 0);
    public static final v01 h = new v01((byte) 1);
    public static final v01 i = new v01((byte) 2);
    public static final v01 j = new v01((byte) 3);
    public static final v01 k = new v01((byte) 4);
    public static final v01 l = new v01((byte) 5);
    public static final /* synthetic */ v01 m = new v01((byte) 6);
    public static final v01 n = new v01((byte) 7);
    public static final v01 o = new v01((byte) 8);
    public static final v01 p = new v01((byte) 9);
    public static final v01 q = new v01((byte) 10);
    public static final v01 r = new v01((byte) 11);
    public static final h81 s = new h81((byte) 7);
    public static final h81 t = new h81((byte) 8);
    public static final h81 u = new h81((byte) 9);
    public static final h81 v = new h81((byte) 10);
    public static final v01 w = new v01((byte) 13);
    public static final v01 x = new v01((byte) 14);
    public static final v01 y = new v01((byte) 15);
    public static final h81 z = new h81((byte) 13);
    public static final h81 A = new h81((byte) 14);
    public static final v01 B = new v01((byte) 17);
    public static final h81 C = new h81((byte) 23);
    public static final v01 D = new v01((byte) 19);
    public static final ei2 E = new ei2();

    public v01() {
        this.f = (byte) 29;
        new vx0(16);
        long[] jArr = ir1.a;
        new x21();
    }

    public static w42 q(he0 he0Var) {
        ap apVar = (ap) he0Var.j(cp.a);
        w42 w42Var = apVar.a0;
        boolean z2 = false;
        if (w42Var == null) {
            he0Var.W(390452338);
            he0Var.p(false);
            w42Var = null;
        } else {
            e72 e72Var = w42Var.k;
            he0Var.W(390452339);
            e72 e72Var2 = (e72) he0Var.j(f72.a);
            if (!sm.d(e72Var, e72Var2)) {
                w42 w42Var2 = new w42(w42Var.a, w42Var.b, w42Var.c, w42Var.d, w42Var.e, w42Var.f, w42Var.g, w42Var.h, w42Var.i, w42Var.j, e72Var2 == null ? e72Var : e72Var2, w42Var.l, w42Var.m, w42Var.n, w42Var.o, w42Var.p, w42Var.q, w42Var.r, w42Var.s, w42Var.t, w42Var.u, w42Var.v, w42Var.w, w42Var.x, w42Var.y, w42Var.z, w42Var.A, w42Var.B, w42Var.C, w42Var.D, w42Var.E, w42Var.F, w42Var.G, w42Var.H, w42Var.I, w42Var.J, w42Var.K, w42Var.L, w42Var.M, w42Var.N, w42Var.O, w42Var.P, w42Var.Q);
                apVar.a0 = w42Var2;
                w42Var = w42Var2;
                z2 = false;
            }
            he0Var.p(z2);
        }
        if (w42Var != null) {
            he0Var.W(-1788515437);
            he0Var.p(false);
            return w42Var;
        }
        he0Var.W(-1788321191);
        long jC = cp.c(apVar, yi.v);
        long jC2 = cp.c(apVar, yi.B);
        bp bpVar = yi.i;
        long jB = vo.b(0.38f, cp.c(apVar, bpVar));
        long jC3 = cp.c(apVar, yi.p);
        long j2 = vo.f;
        long jC4 = cp.c(apVar, yi.g);
        long jC5 = cp.c(apVar, yi.o);
        e72 e72Var3 = (e72) he0Var.j(f72.a);
        long jC6 = cp.c(apVar, yi.y);
        long jC7 = cp.c(apVar, yi.H);
        long jB2 = vo.b(0.12f, cp.c(apVar, yi.l));
        long jC8 = cp.c(apVar, yi.s);
        long jC9 = cp.c(apVar, yi.x);
        long jC10 = cp.c(apVar, yi.G);
        long jB3 = vo.b(0.38f, cp.c(apVar, yi.k));
        long jC11 = cp.c(apVar, yi.r);
        long jC12 = cp.c(apVar, yi.A);
        long jC13 = cp.c(apVar, yi.J);
        long jB4 = vo.b(0.38f, cp.c(apVar, yi.n));
        long jC14 = cp.c(apVar, yi.u);
        long jC15 = cp.c(apVar, yi.w);
        long jC16 = cp.c(apVar, yi.F);
        long jB5 = vo.b(0.38f, cp.c(apVar, yi.j));
        long jC17 = cp.c(apVar, yi.q);
        bp bpVar2 = yi.C;
        long jC18 = cp.c(apVar, bpVar2);
        long jC19 = cp.c(apVar, bpVar2);
        long jB6 = vo.b(0.38f, cp.c(apVar, bpVar));
        long jC20 = cp.c(apVar, bpVar2);
        long jC21 = cp.c(apVar, yi.z);
        long jC22 = cp.c(apVar, yi.I);
        long jB7 = vo.b(0.38f, cp.c(apVar, yi.m));
        long jC23 = cp.c(apVar, yi.t);
        bp bpVar3 = yi.D;
        long jC24 = cp.c(apVar, bpVar3);
        long jC25 = cp.c(apVar, bpVar3);
        long jB8 = vo.b(0.38f, cp.c(apVar, bpVar3));
        long jC26 = cp.c(apVar, bpVar3);
        bp bpVar4 = yi.E;
        w42 w42Var3 = new w42(jC, jC2, jB, jC3, j2, j2, j2, j2, jC4, jC5, e72Var3, jC6, jC7, jB2, jC8, jC9, jC10, jB3, jC11, jC12, jC13, jB4, jC14, jC15, jC16, jB5, jC17, jC18, jC19, jB6, jC20, jC21, jC22, jB7, jC23, jC24, jC25, jB8, jC26, cp.c(apVar, bpVar4), cp.c(apVar, bpVar4), vo.b(0.38f, cp.c(apVar, bpVar4)), cp.c(apVar, bpVar4));
        apVar.a0 = w42Var3;
        he0Var.p(false);
        return w42Var3;
    }

    @Override // defpackage.ue, defpackage.we
    public float a() {
        return 0.0f;
    }

    @Override // defpackage.jz
    public boolean c(SSLSocket sSLSocket) {
        return sSLSocket.getClass().getName().startsWith("com.google.android.gms.org.conscrypt.");
    }

    @Override // defpackage.di2
    public zh2 d(ContextWrapper contextWrapper, zz zzVar) {
        ej ejVar;
        Context baseContext = contextWrapper;
        while (true) {
            if (!(baseContext instanceof ContextWrapper)) {
                baseContext = contextWrapper;
                break;
            }
            if ((baseContext instanceof Activity) || (baseContext instanceof InputMethodService)) {
                break;
            }
            ContextWrapper contextWrapper2 = (ContextWrapper) baseContext;
            if (contextWrapper2.getBaseContext() == null) {
                break;
            }
            baseContext = contextWrapper2.getBaseContext();
            baseContext.getClass();
        }
        if (baseContext instanceof Activity) {
            Activity activity = (Activity) baseContext;
            ej.b.getClass();
            int i2 = Build.VERSION.SDK_INT;
            if (i2 >= 30) {
                ejVar = fj.f;
            } else if (i2 >= 29) {
                ejVar = o3.w;
            } else {
                ejVar = i2 >= 28 ? o3.v : o3.u;
            }
            return new zh2(new cj(ejVar.c(activity)), zzVar.e(activity));
        }
        if (!(baseContext instanceof InputMethodService) && !(baseContext instanceof Application)) {
            dk.i("Must provide a UiContext or Application Context");
            return null;
        }
        Object systemService = contextWrapper.getSystemService("window");
        systemService.getClass();
        Display defaultDisplay = ((WindowManager) systemService).getDefaultDisplay();
        defaultDisplay.getClass();
        Point point = new Point();
        defaultDisplay.getRealSize(point);
        return new zh2(new Rect(0, 0, point.x, point.y), zzVar.e(contextWrapper));
    }

    @Override // defpackage.jz
    public sy1 e(SSLSocket sSLSocket) {
        Class<?> cls = sSLSocket.getClass();
        Class<?> superclass = cls;
        while (!superclass.getSimpleName().equals("OpenSSLSocketImpl")) {
            superclass = superclass.getSuperclass();
            if (superclass == null) {
                throw new AssertionError("No OpenSSLSocketImpl superclass of socket of type " + cls);
            }
        }
        return new h9(superclass);
    }

    @Override // defpackage.m12
    public void f(l12 l12Var) {
        l12Var.clear();
    }

    @Override // defpackage.kz0
    public boolean g(mz0 mz0Var, MenuItem menuItem) {
        return false;
    }

    @Override // defpackage.ue
    public void h(ez0 ez0Var, int i2, int[] iArr, mq0 mq0Var, int[] iArr2) {
        if (mq0Var == mq0.f) {
            wi2.A(i2, iArr, iArr2, false);
        } else {
            wi2.A(i2, iArr, iArr2, true);
        }
    }

    @Override // defpackage.we
    public void j(int i2, ez0 ez0Var, int[] iArr, int[] iArr2) {
        wi2.A(i2, iArr, iArr2, false);
    }

    @Override // defpackage.m12
    public boolean k(Object obj, Object obj2) {
        return false;
    }

    @Override // defpackage.zz0
    public boolean l(mz0 mz0Var) {
        return false;
    }

    /* JADX WARN: Code duplicated, block: B:100:0x0159  */
    /* JADX WARN: Code duplicated, block: B:101:0x015b  */
    /* JADX WARN: Code duplicated, block: B:103:0x0176  */
    /* JADX WARN: Code duplicated, block: B:106:0x01a9  */
    /* JADX WARN: Code duplicated, block: B:107:0x01ac A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:108:0x01ae  */
    /* JADX WARN: Code duplicated, block: B:109:0x01b1  */
    /* JADX WARN: Code duplicated, block: B:111:0x01f5  */
    /* JADX WARN: Code duplicated, block: B:114:0x0201  */
    /* JADX WARN: Code duplicated, block: B:116:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:27:0x0058  */
    /* JADX WARN: Code duplicated, block: B:28:0x005b  */
    /* JADX WARN: Code duplicated, block: B:31:0x0064  */
    /* JADX WARN: Code duplicated, block: B:32:0x0067  */
    /* JADX WARN: Code duplicated, block: B:35:0x006f  */
    /* JADX WARN: Code duplicated, block: B:37:0x0073  */
    /* JADX WARN: Code duplicated, block: B:39:0x007b  */
    /* JADX WARN: Code duplicated, block: B:40:0x007e  */
    /* JADX WARN: Code duplicated, block: B:43:0x0084  */
    /* JADX WARN: Code duplicated, block: B:46:0x008b  */
    /* JADX WARN: Code duplicated, block: B:48:0x008f  */
    /* JADX WARN: Code duplicated, block: B:50:0x0097  */
    /* JADX WARN: Code duplicated, block: B:51:0x009a  */
    /* JADX WARN: Code duplicated, block: B:54:0x00a0  */
    /* JADX WARN: Code duplicated, block: B:57:0x00ab  */
    /* JADX WARN: Code duplicated, block: B:58:0x00ad  */
    /* JADX WARN: Code duplicated, block: B:61:0x00b6  */
    /* JADX WARN: Code duplicated, block: B:74:0x00dc A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:75:0x00de  */
    /* JADX WARN: Code duplicated, block: B:76:0x00e1  */
    /* JADX WARN: Code duplicated, block: B:79:0x00e6  */
    /* JADX WARN: Code duplicated, block: B:80:0x00ea  */
    /* JADX WARN: Code duplicated, block: B:83:0x00ef  */
    /* JADX WARN: Code duplicated, block: B:84:0x00f8  */
    /* JADX WARN: Code duplicated, block: B:87:0x0114  */
    /* JADX WARN: Code duplicated, block: B:88:0x0117 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:89:0x0119  */
    /* JADX WARN: Code duplicated, block: B:90:0x011c  */
    /* JADX WARN: Code duplicated, block: B:93:0x0126  */
    /* JADX WARN: Code duplicated, block: B:95:0x0136  */
    /* JADX WARN: Code duplicated, block: B:98:0x0151  */
    public void m(final boolean z2, final f21 f21Var, p01 p01Var, final w42 w42Var, final jw1 jw1Var, float f, float f2, he0 he0Var, final int i2, final int i3) {
        p01 p01Var2;
        int i4;
        int i5;
        int i6;
        float f3;
        float f4;
        boolean z3;
        final p01 p01Var3;
        final float f5;
        final float f6;
        el1 el1VarR;
        p01 p01Var4;
        float f7;
        int i7;
        float f8;
        float f9;
        boolean zBooleanValue;
        long j2;
        d11 d11Var;
        lz1 lz1VarW;
        wz1 wz1VarQ;
        lz1 lz1VarW2;
        d11 d11Var2;
        wz1 wz1VarQ2;
        long j3;
        float f10;
        he0Var.X(1035477640);
        int i8 = (he0Var.g(z2) ? 4 : 2) | i2 | (he0Var.g(false) ? 32 : 16) | (he0Var.f(f21Var) ? 256 : 128);
        int i9 = i3 & 8;
        if (i9 == 0) {
            if ((i2 & 3072) == 0) {
                p01Var2 = p01Var;
                i8 |= he0Var.f(p01Var2) ? 2048 : 1024;
            }
            if (he0Var.f(w42Var)) {
                i4 = 16384;
            } else {
                i4 = 8192;
            }
            int i10 = i8 | i4;
            if (he0Var.f(jw1Var)) {
                i5 = 131072;
            } else {
                i5 = 65536;
            }
            i6 = i10 | i5;
            if ((1572864 & i2) == 0) {
                if ((i3 & 64) == 0) {
                    f3 = f;
                    int i11 = he0Var.c(f3) ? 1048576 : 524288;
                    i6 |= i11;
                } else {
                    f3 = f;
                }
                i6 |= i11;
            } else {
                f3 = f;
            }
            if ((12582912 & i2) == 0) {
                if ((i3 & 128) == 0) {
                    f4 = f2;
                    int i12 = he0Var.c(f4) ? 8388608 : 4194304;
                    i6 |= i12;
                } else {
                    f4 = f2;
                }
                i6 |= i12;
            } else {
                f4 = f2;
            }
            if ((38347923 & i6) != 38347922) {
                z3 = true;
            } else {
                z3 = false;
            }
            if (he0Var.O(i6 & 1, z3)) {
                he0Var.T();
                if ((i2 & 1) != 0 || he0Var.y()) {
                    if (i9 != 0) {
                        p01Var4 = m01.a;
                    } else {
                        p01Var4 = p01Var2;
                    }
                    if ((i3 & 64) != 0) {
                        i6 &= -3670017;
                        f7 = 2.0f;
                    } else {
                        f7 = f3;
                    }
                    if ((i3 & 128) != 0) {
                        p01 p01Var5 = p01Var4;
                        i7 = i6 & (-29360129);
                        p01Var3 = p01Var5;
                        f8 = f7;
                        f9 = 1.0f;
                    } else {
                        p01 p01Var6 = p01Var4;
                        i7 = i6;
                        p01Var3 = p01Var6;
                        f8 = f7;
                    }
                    he0Var.q();
                    zBooleanValue = ((Boolean) yi.j(f21Var, he0Var, (i7 >> 6) & 14).getValue()).booleanValue();
                    if (!z2) {
                        j2 = w42Var.n;
                    } else if (zBooleanValue) {
                        j2 = w42Var.l;
                    } else {
                        j2 = w42Var.m;
                    }
                    d11Var = d11.h;
                    lz1VarW = d91.W(d11Var, he0Var);
                    if (z2) {
                        he0Var.W(-1674507999);
                        wz1VarQ = fx1.a(j2, lz1VarW, he0Var);
                        he0Var.p(false);
                    } else {
                        he0Var.W(-1674427244);
                        wz1VarQ = u71.q(new vo(j2), he0Var);
                        he0Var.p(false);
                    }
                    wz1 wz1Var = wz1VarQ;
                    lz1VarW2 = d91.W(d11.f, he0Var);
                    if (z2) {
                        he0Var.W(-1674245832);
                        if (zBooleanValue) {
                            f10 = f8;
                        } else {
                            f10 = f9;
                        }
                        int i13 = na.a;
                        d11Var2 = d11Var;
                        wz1VarQ2 = na.a(new h20(f10), d91.u, lz1VarW2, "DpAnimation", he0Var, 0);
                        he0Var.p(false);
                    } else {
                        d11Var2 = d11Var;
                        he0Var.W(-1674063769);
                        wz1VarQ2 = u71.q(new h20(f9), he0Var);
                        he0Var.p(false);
                    }
                    d31 d31VarQ = u71.q(new xi(((h20) wz1VarQ2.getValue()).f, new xy1(((vo) wz1Var.getValue()).a)), he0Var);
                    if (!z2) {
                        j3 = w42Var.g;
                    } else if (zBooleanValue) {
                        j3 = w42Var.e;
                    } else {
                        j3 = w42Var.f;
                    }
                    wz1 wz1VarA = fx1.a(j3, d91.W(d11Var2, he0Var), he0Var);
                    xi xiVar = (xi) d31VarQ.getValue();
                    gj.a(yi.m(p01Var3.c(new wi(xiVar.a, xiVar.b, jw1Var)), new h((Object) jw1Var, (Object) new x42(new ct0(wz1VarA, wz1.class, "value", "getValue()Ljava/lang/Object;", 0, (byte) 2)), (byte) 24)), he0Var, 0);
                    f5 = f8;
                    f6 = f9;
                } else {
                    he0Var.R();
                    if ((i3 & 64) != 0) {
                        i6 &= -3670017;
                    }
                    if ((i3 & 128) != 0) {
                        i6 &= -29360129;
                    }
                    i7 = i6;
                    p01Var3 = p01Var2;
                    f8 = f3;
                }
                f9 = f4;
                he0Var.q();
                zBooleanValue = ((Boolean) yi.j(f21Var, he0Var, (i7 >> 6) & 14).getValue()).booleanValue();
                if (!z2) {
                    j2 = w42Var.n;
                } else if (zBooleanValue) {
                    j2 = w42Var.l;
                } else {
                    j2 = w42Var.m;
                }
                d11Var = d11.h;
                lz1VarW = d91.W(d11Var, he0Var);
                if (z2) {
                    he0Var.W(-1674507999);
                    wz1VarQ = fx1.a(j2, lz1VarW, he0Var);
                    he0Var.p(false);
                } else {
                    he0Var.W(-1674427244);
                    wz1VarQ = u71.q(new vo(j2), he0Var);
                    he0Var.p(false);
                }
                wz1 wz1Var2 = wz1VarQ;
                lz1VarW2 = d91.W(d11.f, he0Var);
                if (z2) {
                    he0Var.W(-1674245832);
                    if (zBooleanValue) {
                        f10 = f8;
                    } else {
                        f10 = f9;
                    }
                    int i14 = na.a;
                    d11Var2 = d11Var;
                    wz1VarQ2 = na.a(new h20(f10), d91.u, lz1VarW2, "DpAnimation", he0Var, 0);
                    he0Var.p(false);
                } else {
                    d11Var2 = d11Var;
                    he0Var.W(-1674063769);
                    wz1VarQ2 = u71.q(new h20(f9), he0Var);
                    he0Var.p(false);
                }
                d31 d31VarQ2 = u71.q(new xi(((h20) wz1VarQ2.getValue()).f, new xy1(((vo) wz1Var2.getValue()).a)), he0Var);
                if (!z2) {
                    j3 = w42Var.g;
                } else if (zBooleanValue) {
                    j3 = w42Var.e;
                } else {
                    j3 = w42Var.f;
                }
                wz1 wz1VarA2 = fx1.a(j3, d91.W(d11Var2, he0Var), he0Var);
                xi xiVar2 = (xi) d31VarQ2.getValue();
                gj.a(yi.m(p01Var3.c(new wi(xiVar2.a, xiVar2.b, jw1Var)), new h((Object) jw1Var, (Object) new x42(new ct0(wz1VarA2, wz1.class, "value", "getValue()Ljava/lang/Object;", 0, (byte) 2)), (byte) 24)), he0Var, 0);
                f5 = f8;
                f6 = f9;
            } else {
                he0Var.R();
                p01Var3 = p01Var2;
                f5 = f3;
                f6 = f4;
            }
            el1VarR = he0Var.r();
            if (el1VarR != null) {
                el1VarR.d = new od0() { // from class: bb1
                    @Override // defpackage.od0
                    public final Object g(Object obj, Object obj2) {
                        ((Integer) obj2).getClass();
                        this.f.m(z2, f21Var, p01Var3, w42Var, jw1Var, f5, f6, (he0) obj, ib1.v(i2 | 1), i3);
                        return nc2.a;
                    }
                };
            }
        }
        i8 |= 3072;
        p01Var2 = p01Var;
        if (he0Var.f(w42Var)) {
            i4 = 16384;
        } else {
            i4 = 8192;
        }
        int i15 = i8 | i4;
        if (he0Var.f(jw1Var)) {
            i5 = 131072;
        } else {
            i5 = 65536;
        }
        i6 = i15 | i5;
        if ((1572864 & i2) == 0) {
            if ((i3 & 64) == 0) {
                f3 = f;
                if (he0Var.c(f3)) {
                }
                i6 |= i11;
            } else {
                f3 = f;
            }
            i6 |= i11;
        } else {
            f3 = f;
        }
        if ((12582912 & i2) == 0) {
            if ((i3 & 128) == 0) {
                f4 = f2;
                if (he0Var.c(f4)) {
                }
                i6 |= i12;
            } else {
                f4 = f2;
            }
            i6 |= i12;
        } else {
            f4 = f2;
        }
        if ((38347923 & i6) != 38347922) {
            z3 = true;
        } else {
            z3 = false;
        }
        if (he0Var.O(i6 & 1, z3)) {
            he0Var.T();
            if ((i2 & 1) != 0) {
                if (i9 != 0) {
                    p01Var4 = m01.a;
                } else {
                    p01Var4 = p01Var2;
                }
                if ((i3 & 64) != 0) {
                    i6 &= -3670017;
                    f7 = 2.0f;
                } else {
                    f7 = f3;
                }
                if ((i3 & 128) != 0) {
                    p01 p01Var7 = p01Var4;
                    i7 = i6 & (-29360129);
                    p01Var3 = p01Var7;
                    f8 = f7;
                    f9 = 1.0f;
                } else {
                    p01 p01Var8 = p01Var4;
                    i7 = i6;
                    p01Var3 = p01Var8;
                    f8 = f7;
                    f9 = f4;
                }
            } else {
                if (i9 != 0) {
                    p01Var4 = m01.a;
                } else {
                    p01Var4 = p01Var2;
                }
                if ((i3 & 64) != 0) {
                    i6 &= -3670017;
                    f7 = 2.0f;
                } else {
                    f7 = f3;
                }
                if ((i3 & 128) != 0) {
                    p01 p01Var9 = p01Var4;
                    i7 = i6 & (-29360129);
                    p01Var3 = p01Var9;
                    f8 = f7;
                    f9 = 1.0f;
                } else {
                    p01 p01Var10 = p01Var4;
                    i7 = i6;
                    p01Var3 = p01Var10;
                    f8 = f7;
                    f9 = f4;
                }
            }
            he0Var.q();
            zBooleanValue = ((Boolean) yi.j(f21Var, he0Var, (i7 >> 6) & 14).getValue()).booleanValue();
            if (!z2) {
                j2 = w42Var.n;
            } else if (zBooleanValue) {
                j2 = w42Var.l;
            } else {
                j2 = w42Var.m;
            }
            d11Var = d11.h;
            lz1VarW = d91.W(d11Var, he0Var);
            if (z2) {
                he0Var.W(-1674507999);
                wz1VarQ = fx1.a(j2, lz1VarW, he0Var);
                he0Var.p(false);
            } else {
                he0Var.W(-1674427244);
                wz1VarQ = u71.q(new vo(j2), he0Var);
                he0Var.p(false);
            }
            wz1 wz1Var3 = wz1VarQ;
            lz1VarW2 = d91.W(d11.f, he0Var);
            if (z2) {
                he0Var.W(-1674245832);
                if (zBooleanValue) {
                    f10 = f8;
                } else {
                    f10 = f9;
                }
                int i16 = na.a;
                d11Var2 = d11Var;
                wz1VarQ2 = na.a(new h20(f10), d91.u, lz1VarW2, "DpAnimation", he0Var, 0);
                he0Var.p(false);
            } else {
                d11Var2 = d11Var;
                he0Var.W(-1674063769);
                wz1VarQ2 = u71.q(new h20(f9), he0Var);
                he0Var.p(false);
            }
            d31 d31VarQ3 = u71.q(new xi(((h20) wz1VarQ2.getValue()).f, new xy1(((vo) wz1Var3.getValue()).a)), he0Var);
            if (!z2) {
                j3 = w42Var.g;
            } else if (zBooleanValue) {
                j3 = w42Var.e;
            } else {
                j3 = w42Var.f;
            }
            wz1 wz1VarA3 = fx1.a(j3, d91.W(d11Var2, he0Var), he0Var);
            xi xiVar3 = (xi) d31VarQ3.getValue();
            gj.a(yi.m(p01Var3.c(new wi(xiVar3.a, xiVar3.b, jw1Var)), new h((Object) jw1Var, (Object) new x42(new ct0(wz1VarA3, wz1.class, "value", "getValue()Ljava/lang/Object;", 0, (byte) 2)), (byte) 24)), he0Var, 0);
            f5 = f8;
            f6 = f9;
        } else {
            he0Var.R();
            p01Var3 = p01Var2;
            f5 = f3;
            f6 = f4;
        }
        el1VarR = he0Var.r();
        if (el1VarR != null) {
            el1VarR.d = new od0() { // from class: bb1
                @Override // defpackage.od0
                public final Object g(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    this.f.m(z2, f21Var, p01Var3, w42Var, jw1Var, f5, f6, (he0) obj, ib1.v(i2 | 1), i3);
                    return nc2.a;
                }
            };
        }
    }

    public void n(final String str, final od0 od0Var, final boolean z2, final boolean z3, final cg2 cg2Var, final f21 f21Var, final od0 od0Var2, final w42 w42Var, ac1 ac1Var, final uq uqVar, he0 he0Var, final int i2) {
        int i3;
        od0 od0Var3;
        f21 f21Var2;
        final ac1 ac1Var2;
        ac1 cc1Var;
        int i4;
        uq uqVarR;
        he0Var.X(-1732281618);
        if ((i2 & 6) == 0) {
            i3 = (he0Var.f(str) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            od0Var3 = od0Var;
            i3 |= he0Var.h(od0Var3) ? 32 : 16;
        } else {
            od0Var3 = od0Var;
        }
        if ((i2 & 384) == 0) {
            i3 |= he0Var.g(z2) ? 256 : 128;
        }
        if ((i2 & 3072) == 0) {
            i3 |= he0Var.g(z3) ? 2048 : 1024;
        }
        if ((i2 & 24576) == 0) {
            i3 |= he0Var.f(cg2Var) ? 16384 : 8192;
        }
        if ((196608 & i2) == 0) {
            f21Var2 = f21Var;
            i3 |= he0Var.f(f21Var2) ? 131072 : 65536;
        } else {
            f21Var2 = f21Var;
        }
        if ((i2 & 1572864) == 0) {
            i3 |= he0Var.g(false) ? 1048576 : 524288;
        }
        if ((i2 & 12582912) == 0) {
            i3 |= he0Var.h(od0Var2) ? 8388608 : 4194304;
        }
        if ((i2 & 100663296) == 0) {
            i3 |= he0Var.h(null) ? 67108864 : 33554432;
        }
        if ((i2 & 805306368) == 0) {
            i3 |= he0Var.h(null) ? 536870912 : 268435456;
        }
        int i5 = 14155776 | (he0Var.h(null) ? 4 : 2) | (he0Var.h(null) ? 32 : 16) | (he0Var.h(null) ? 256 : 128) | (he0Var.h(null) ? 2048 : 1024) | (he0Var.f(w42Var) ? 16384 : 8192) | 65536;
        if (he0Var.O(i3 & 1, ((i3 & 306783379) == 306783378 && (4793491 & i5) == 4793490) ? false : true)) {
            he0Var.T();
            if ((i2 & 1) == 0 || he0Var.y()) {
                cc1Var = new cc1(16.0f, 16.0f, 16.0f, 16.0f);
                i4 = i5 & (-458753);
            } else {
                he0Var.R();
                i4 = i5 & (-458753);
                cc1Var = ac1Var;
            }
            he0Var.q();
            boolean z4 = ((i3 & 14) == 4) | ((i3 & 57344) == 16384);
            Object objL = he0Var.L();
            if (z4 || objL == fs.a) {
                objL = cg2Var.a(new xb(str));
                he0Var.g0(objL);
            }
            String str2 = ((h92) objL).a.g;
            j52 j52Var = new j52();
            if (od0Var2 == null) {
                he0Var.W(1927058812);
                he0Var.p(false);
                uqVarR = null;
            } else {
                he0Var.W(1927058813);
                uqVarR = tm0.R(-1459717586, new fz(od0Var2, (byte) 1), he0Var);
                he0Var.p(false);
            }
            int i6 = i3 >> 9;
            int i7 = i4 << 21;
            ac1 ac1Var3 = cc1Var;
            t61.a(str2, od0Var3, j52Var, uqVarR, z3, z2, f21Var2, ac1Var3, w42Var, uqVar, he0Var, ((i3 << 3) & 896) | 6 | (i6 & 458752) | (i6 & 3670016) | (i7 & 29360128) | (i7 & 234881024) | (i7 & 1879048192), (i6 & 7168) | (i3 & 896) | ((i4 >> 9) & 14) | ((i3 >> 6) & 112) | ((i3 >> 3) & 57344) | ((i4 << 6) & 3670016) | 12582912);
            ac1Var2 = ac1Var3;
        } else {
            he0Var.R();
            ac1Var2 = ac1Var;
        }
        el1 el1VarR = he0Var.r();
        if (el1VarR != null) {
            el1VarR.d = new od0() { // from class: cb1
                @Override // defpackage.od0
                public final Object g(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    this.f.n(str, od0Var, z2, z3, cg2Var, f21Var, od0Var2, w42Var, ac1Var2, uqVar, (he0) obj, ib1.v(i2 | 1));
                    return nc2.a;
                }
            };
        }
    }

    public void o(Drawable drawable, he0 he0Var, int i2) {
        he0Var.X(257732500);
        int i3 = (he0Var.h(drawable) ? 4 : 2) | i2;
        if (he0Var.O(i3 & 1, (i3 & 3) != 2)) {
            p01 p01VarE = jx1.e(m01.a, zu.e);
            boolean zH = he0Var.h(drawable);
            Object objL = he0Var.L();
            if (zH || objL == fs.a) {
                objL = new rv1((Object) drawable, (byte) 5);
                he0Var.g0(objL);
            }
            gj.a(yi.l(p01VarE, (kd0) objL), he0Var, 0);
        } else {
            he0Var.R();
        }
        el1 el1VarR = he0Var.r();
        if (el1VarR != null) {
            el1VarR.d = new jm((byte) 18, i2, this, drawable);
        }
    }

    public void p(final Icon icon, he0 he0Var, final int i2) {
        el1 el1VarR;
        od0 od0Var;
        he0Var.X(2116504409);
        int i3 = (he0Var.h(icon) ? 4 : 2) | i2;
        final byte b = 0;
        final byte b2 = 1;
        if (he0Var.O(i3 & 1, (i3 & 19) != 18)) {
            Context context = (Context) he0Var.j(r5.b);
            boolean zF = he0Var.f(icon) | he0Var.f(context);
            Object objL = he0Var.L();
            if (zF || objL == fs.a) {
                objL = icon.loadDrawable(context);
                he0Var.g0(objL);
            }
            Drawable drawable = (Drawable) objL;
            if (drawable == null) {
                el1VarR = he0Var.r();
                if (el1VarR == null) {
                    return;
                } else {
                    od0Var = new od0(this, icon, i2, b) { // from class: h42
                        public final /* synthetic */ byte f;
                        public final /* synthetic */ v01 g;
                        public final /* synthetic */ Icon h;

                        {
                            this.f = b;
                            this.g = this;
                        }

                        @Override // defpackage.od0
                        public final Object g(Object obj, Object obj2) {
                            byte b3 = this.f;
                            nc2 nc2Var = nc2.a;
                            Icon icon2 = this.h;
                            v01 v01Var = this.g;
                            he0 he0Var2 = (he0) obj;
                            ((Integer) obj2).getClass();
                            switch (b3) {
                                case 0:
                                    v01Var.p(icon2, he0Var2, ib1.v(49));
                                    break;
                                default:
                                    v01Var.p(icon2, he0Var2, ib1.v(49));
                                    break;
                            }
                            return nc2Var;
                        }
                    };
                }
            } else {
                o(drawable, he0Var, 48);
            }
            el1VarR.d = od0Var;
        }
        he0Var.R();
        el1VarR = he0Var.r();
        if (el1VarR != null) {
            od0Var = new od0(this, icon, i2, b2) { // from class: h42
                public final /* synthetic */ byte f;
                public final /* synthetic */ v01 g;
                public final /* synthetic */ Icon h;

                {
                    this.f = b2;
                    this.g = this;
                }

                @Override // defpackage.od0
                public final Object g(Object obj, Object obj2) {
                    byte b3 = this.f;
                    nc2 nc2Var = nc2.a;
                    Icon icon2 = this.h;
                    v01 v01Var = this.g;
                    he0 he0Var2 = (he0) obj;
                    ((Integer) obj2).getClass();
                    switch (b3) {
                        case 0:
                            v01Var.p(icon2, he0Var2, ib1.v(49));
                            break;
                        default:
                            v01Var.p(icon2, he0Var2, ib1.v(49));
                            break;
                    }
                    return nc2Var;
                }
            };
            el1VarR.d = od0Var;
        }
    }

    public boolean r(Object obj, Object obj2) {
        switch (this.f) {
            case 2:
                return false;
            case EstadoUi.Error.$stable /* 8 */:
                return obj == obj2;
            default:
                return sm.d(obj, obj2);
        }
    }

    public String toString() {
        switch (this.f) {
            case 2:
                return "NeverEqualPolicy";
            case EstadoUi.Error.$stable /* 8 */:
                return "ReferentialEqualityPolicy";
            case 13:
                return "StructuralEqualityPolicy";
            case 28:
                return "Arrangement#Center";
            default:
                return super.toString();
        }
    }

    public /* synthetic */ v01(byte b) {
        this.f = b;
    }

    public v01(ActionMenuView actionMenuView) {
        this.f = (byte) 23;
    }

    @Override // defpackage.kz0
    public void i(mz0 mz0Var) {
    }

    @Override // defpackage.zz0
    public void b(mz0 mz0Var, boolean z2) {
    }
}
