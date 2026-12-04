package defpackage;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.content.res.AssetManager;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.ColorSpace;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.Region;
import android.os.Build;
import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcelable;
import android.os.Trace;
import android.text.TextPaint;
import android.util.DisplayMetrics;
import android.util.Log;
import android.util.Size;
import android.util.SizeF;
import android.widget.EdgeEffect;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.Serializable;
import java.nio.channels.FileChannel;
import java.nio.channels.FileLock;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.Set;
import java.util.concurrent.Executor;
import java.util.function.DoubleUnaryOperator;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public abstract class p5 {
    public static final uq b;
    public static final s8 d;
    public static final float g = 24.0f;
    public static final float h = 24.0f;
    public static final char[] a = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'a', 'b', 'c', 'd', 'e', 'f'};
    public static final b00 c = new b00(1.0f, 1.0f);
    public static final sw0 e = new sw0(12);
    public static final rl1 f = new rl1(0.0f, 0.0f, 10.0f, 10.0f);

    static {
        byte b2 = 2;
        b = new uq(-1092249270, false, new cr(b2));
        d = new s8(b2);
    }

    public static final void A(kd0 kd0Var, d21 d21Var, gh1 gh1Var, gh1 gh1Var2, tu1 tu1Var, tu1 tu1Var2) {
        gh1 gh1Var3 = gh1Var;
        Region region = (Region) gh1Var3.g;
        gh1 gh1Var4 = gh1Var2;
        Region region2 = (Region) gh1Var4.g;
        dr0 dr0Var = tu1Var2.c;
        dr0 dr0Var2 = tu1Var2.c;
        if (!dr0Var.I() || !dr0Var2.H() || region2.isEmpty()) {
            if (tu1Var2.n()) {
                B(d21Var, tu1Var, tu1Var2);
                return;
            }
            return;
        }
        rl1 rl1VarM = tu1Var2.m();
        if (rl1VarM.f()) {
            Object objF = tu1Var2.f();
            if (objF == null) {
                qk0 qk0Var = (qk0) dr0Var2.J.d;
                rl1VarM = qk.A(qk0Var).M(qk0Var, false);
            } else {
                o01 o01Var = ((o01) objF).f;
                Object objG = tu1Var2.d.f.g(ou1.b);
                if (objG == null) {
                    objG = null;
                }
                rl1VarM = za1.r(o01Var, objG != null, false);
            }
        }
        bm0 bm0VarS = to1.S(rl1VarM);
        gh1Var3.r(bm0VarS);
        if (region.op(region2, Region.Op.INTERSECT)) {
            int i = tu1Var2.f;
            if (i == tu1Var.f) {
                i = -1;
            }
            Rect bounds = region.getBounds();
            d21Var.h(i, new vu1(tu1Var2, new bm0(bounds.left, bounds.top, bounds.right, bounds.bottom)));
            List listJ = tu1.j(4, tu1Var2);
            int size = listJ.size() - 1;
            while (-1 < size) {
                if (!((Boolean) kd0Var.k(listJ.get(size))).booleanValue()) {
                    A(kd0Var, d21Var, gh1Var3, gh1Var4, tu1Var, (tu1) listJ.get(size));
                }
                size--;
                gh1Var3 = gh1Var;
                gh1Var4 = gh1Var2;
            }
            if (I(tu1Var2)) {
                region2.op(bm0VarS.a, bm0VarS.b, bm0VarS.c, bm0VarS.d, Region.Op.DIFFERENCE);
            }
        }
    }

    public static final void B(d21 d21Var, tu1 tu1Var, tu1 tu1Var2) {
        dr0 dr0Var;
        tu1 tu1VarL = tu1Var2.l();
        rl1 rl1VarG = (tu1VarL == null || (dr0Var = tu1VarL.c) == null || !dr0Var.I()) ? f : tu1VarL.g();
        int i = tu1Var2.f;
        if (i == tu1Var.f) {
            i = -1;
        }
        d21Var.h(i, new vu1(tu1Var2, to1.S(rl1VarG)));
    }

    /* JADX WARN: Code duplicated, block: B:41:0x00b0  */
    /* JADX WARN: Code duplicated, block: B:50:0x00c4  */
    /* JADX WARN: Code duplicated, block: B:55:0x00e6  */
    /* JADX WARN: Code duplicated, block: B:77:0x015a  */
    /* JADX WARN: Code duplicated, block: B:80:0x0164  */
    /* JADX WARN: Code duplicated, block: B:82:0x0174  */
    /* JADX WARN: Code duplicated, block: B:83:0x0179  */
    public static final void C(kd0 kd0Var, d21 d21Var, gh1 gh1Var, gh1 gh1Var2, tu1 tu1Var, tu1 tu1Var2) {
        int size;
        boolean z;
        rl1 rl1VarR;
        kd0 kd0Var2 = kd0Var;
        d21 d21Var2 = d21Var;
        int i = tu1Var.f;
        Region region = (Region) gh1Var.g;
        gh1 gh1Var3 = gh1Var2;
        Region region2 = (Region) gh1Var3.g;
        dr0 dr0Var = tu1Var2.c;
        pu1 pu1Var = tu1Var2.d;
        dr0 dr0Var2 = tu1Var2.c;
        int i2 = tu1Var2.f;
        boolean z2 = (dr0Var.I() && dr0Var2.H()) ? false : true;
        if (!region2.isEmpty() || i2 == i) {
            if (!z2 || tu1Var2.n()) {
                bm0 bm0VarS = to1.S(tu1Var2.m());
                gh1Var.r(bm0VarS);
                if (i2 == i) {
                    i2 = -1;
                }
                if (!region.op(region2, Region.Op.INTERSECT)) {
                    if (tu1Var2.n()) {
                        B(d21Var2, tu1Var, tu1Var2);
                        return;
                    } else {
                        if (i2 == -1) {
                            Rect bounds = region.getBounds();
                            d21Var2.h(i2, new vu1(tu1Var2, new bm0(bounds.left, bounds.top, bounds.right, bounds.bottom)));
                            return;
                        }
                        return;
                    }
                }
                Rect bounds2 = region.getBounds();
                d21Var2.h(i2, new vu1(tu1Var2, new bm0(bounds2.left, bounds2.top, bounds2.right, bounds2.bottom)));
                List listJ = tu1.j(4, tu1Var2);
                if (pu1Var.h) {
                    tu1 tu1VarL = tu1Var2.l();
                    while (true) {
                        if (tu1VarL == null) {
                            tu1VarL = null;
                            break;
                        }
                        x21 x21Var = tu1VarL.d.f;
                        if (x21Var.c(xu1.w) || x21Var.c(xu1.v)) {
                            break;
                        } else {
                            tu1VarL = tu1VarL.l();
                        }
                    }
                    if (tu1VarL == null) {
                        z = false;
                    } else {
                        s61 s61VarD = tu1Var2.d();
                        if (s61VarD == null) {
                            s61VarD = null;
                        } else {
                            if (!s61VarD.R0().s) {
                                s61VarD = null;
                            }
                            if (s61VarD == null) {
                                s61VarD = null;
                            }
                        }
                        s61 s61VarD2 = tu1VarL.d();
                        if (s61VarD2 == null) {
                            s61VarD2 = null;
                        } else {
                            if (!s61VarD2.R0().s) {
                                s61VarD2 = null;
                            }
                            if (s61VarD2 == null) {
                                s61VarD2 = null;
                            }
                        }
                        if (s61VarD == null || s61VarD2 == null) {
                            z = false;
                        } else {
                            rl1 rl1VarM = s61VarD2.M(s61VarD, false);
                            z = !rl1VarM.equals(rl1VarM.e(u71.d(0L, wa2.G(s61VarD2.h))));
                        }
                    }
                    if (z) {
                        gh1 gh1Var4 = new gh1((byte) 5);
                        Object objF = tu1Var2.f();
                        if (objF == null) {
                            qk0 qk0Var = (qk0) dr0Var2.J.d;
                            rl1VarR = qk.A(qk0Var).M(qk0Var, false);
                        } else {
                            o01 o01Var = ((o01) objF).f;
                            Object objG = pu1Var.f.g(ou1.b);
                            rl1VarR = za1.r(o01Var, (objG == null ? null : objG) != null, false);
                        }
                        gh1Var4.r(to1.S(rl1VarR));
                        int size2 = listJ.size() - 1;
                        while (-1 < size2) {
                            if (!((Boolean) kd0Var2.k(listJ.get(size2))).booleanValue()) {
                                A(kd0Var2, d21Var2, new gh1((byte) 5), gh1Var4, tu1Var, (tu1) listJ.get(size2));
                            }
                            size2--;
                            d21Var2 = d21Var;
                        }
                    } else {
                        size = listJ.size() - 1;
                        while (-1 < size) {
                            if (((Boolean) kd0Var2.k(listJ.get(size))).booleanValue()) {
                                C(kd0Var2, d21Var, gh1Var, gh1Var3, tu1Var, (tu1) listJ.get(size));
                            }
                            size--;
                            kd0Var2 = kd0Var;
                            gh1Var3 = gh1Var2;
                        }
                    }
                } else {
                    size = listJ.size() - 1;
                    while (-1 < size) {
                        if (((Boolean) kd0Var2.k(listJ.get(size))).booleanValue()) {
                            C(kd0Var2, d21Var, gh1Var, gh1Var3, tu1Var, (tu1) listJ.get(size));
                        }
                        size--;
                        kd0Var2 = kd0Var;
                        gh1Var3 = gh1Var2;
                    }
                }
                if (I(tu1Var2)) {
                    region2.op(bm0VarS.a, bm0VarS.b, bm0VarS.c, bm0VarS.d, Region.Op.DIFFERENCE);
                }
            }
        }
    }

    public static float D(EdgeEffect edgeEffect) {
        if (Build.VERSION.SDK_INT >= 31) {
            return o40.b(edgeEffect);
        }
        return 0.0f;
    }

    public static gv E(gv gvVar) {
        gvVar.getClass();
        hv hvVar = gvVar instanceof hv ? (hv) gvVar : null;
        if (hvVar == null || (gvVar = hvVar.h) != null) {
            return gvVar;
        }
        kw kwVar = (kw) hvVar.f().u(o3.F);
        gv g10Var = kwVar != null ? new g10(kwVar, hvVar) : hvVar;
        hvVar.h = g10Var;
        return g10Var;
    }

    public static final float[] F(float[] fArr) {
        float f2 = fArr[0];
        float f3 = fArr[3];
        float f4 = fArr[6];
        float f5 = fArr[1];
        float f6 = fArr[4];
        float f7 = fArr[7];
        float f8 = fArr[2];
        float f9 = fArr[5];
        float f10 = fArr[8];
        float f11 = (f6 * f10) - (f7 * f9);
        float f12 = (f7 * f8) - (f5 * f10);
        float f13 = (f5 * f9) - (f6 * f8);
        float f14 = (f4 * f13) + (f3 * f12) + (f2 * f11);
        float[] fArr2 = new float[fArr.length];
        fArr2[0] = f11 / f14;
        fArr2[1] = f12 / f14;
        fArr2[2] = f13 / f14;
        fArr2[3] = ((f4 * f9) - (f3 * f10)) / f14;
        fArr2[4] = ((f10 * f2) - (f4 * f8)) / f14;
        fArr2[5] = ((f8 * f3) - (f9 * f2)) / f14;
        fArr2[6] = ((f3 * f7) - (f4 * f6)) / f14;
        fArr2[7] = ((f4 * f5) - (f7 * f2)) / f14;
        fArr2[8] = ((f2 * f6) - (f3 * f5)) / f14;
        return fArr2;
    }

    public static final boolean G(rw rwVar) {
        mn0 mn0Var = (mn0) rwVar.k().u(o3.V);
        if (mn0Var != null) {
            return mn0Var.b();
        }
        return true;
    }

    public static final boolean H(tu1 tu1Var) {
        s61 s61VarD = tu1Var.d();
        x21 x21Var = tu1Var.d.f;
        return (s61VarD != null ? s61VarD.Z0() : false) || x21Var.c(xu1.q) || x21Var.c(xu1.p);
    }

    /* JADX WARN: Code duplicated, block: B:20:0x0054 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:21:0x0056 A[LOOP:0: B:9:0x001b->B:21:0x0056, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:27:0x005b A[SYNTHETIC] */
    public static final boolean I(tu1 tu1Var) {
        if (!H(tu1Var)) {
            pu1 pu1Var = tu1Var.d;
            if (pu1Var.h) {
                return true;
            }
            x21 x21Var = pu1Var.f;
            Object[] objArr = x21Var.b;
            Object[] objArr2 = x21Var.c;
            long[] jArr = x21Var.a;
            int length = jArr.length - 2;
            if (length >= 0) {
                int i = 0;
                while (true) {
                    long j = jArr[i];
                    if ((((~j) << 7) & j & (-9187201950435737472L)) != -9187201950435737472L) {
                        int i2 = 8 - ((~(i - length)) >>> 31);
                        for (int i3 = 0; i3 < i2; i3++) {
                            if ((255 & j) < 128) {
                                int i4 = (i << 3) + i3;
                                Object obj = objArr[i4];
                                Object obj2 = objArr2[i4];
                                if (((av1) obj).c) {
                                    return true;
                                }
                            }
                            j >>= 8;
                        }
                        if (i2 == 8) {
                            if (i != length) {
                                i++;
                            }
                        }
                    } else if (i != length) {
                        i++;
                    }
                }
            }
        }
        return false;
    }

    public static final p01 J(p01 p01Var, pd0 pd0Var) {
        return p01Var.c(new nq0(pd0Var));
    }

    public static final float K(float f2, float f3, float f4) {
        return (f4 * f3) + ((1.0f - f4) * f2);
    }

    public static final int L(float f2, int i, int i2) {
        return i + ((int) Math.round(((double) (i2 - i)) * ((double) f2)));
    }

    public static final float[] M(float[] fArr, float[] fArr2) {
        float[] fArr3 = new float[9];
        if (fArr.length < 9 || fArr2.length < 9) {
            return fArr3;
        }
        float f2 = fArr[0] * fArr2[0];
        float f3 = fArr[3];
        float f4 = fArr2[1];
        float f5 = fArr[6];
        float f6 = fArr2[2];
        fArr3[0] = (f5 * f6) + (f3 * f4) + f2;
        float f7 = fArr[1];
        float f8 = fArr2[0];
        float f9 = fArr[4];
        float f10 = fArr[7];
        float f11 = f10 * f6;
        fArr3[1] = f11 + (f4 * f9) + (f7 * f8);
        float f12 = fArr[2] * f8;
        float f13 = fArr[5];
        float f14 = (fArr2[1] * f13) + f12;
        float f15 = fArr[8];
        fArr3[2] = (f6 * f15) + f14;
        float f16 = fArr[0];
        float f17 = fArr2[3] * f16;
        float f18 = fArr2[4];
        float f19 = (f3 * f18) + f17;
        float f20 = fArr2[5];
        fArr3[3] = (f5 * f20) + f19;
        float f21 = fArr[1];
        float f22 = fArr2[3];
        float f23 = f9 * f18;
        fArr3[4] = (f10 * f20) + f23 + (f21 * f22);
        float f24 = fArr[2];
        float f25 = f20 * f15;
        fArr3[5] = f25 + (f13 * fArr2[4]) + (f22 * f24);
        float f26 = f16 * fArr2[6];
        float f27 = fArr[3];
        float f28 = fArr2[7];
        float f29 = (f27 * f28) + f26;
        float f30 = fArr2[8];
        fArr3[6] = (f5 * f30) + f29;
        float f31 = fArr2[6];
        float f32 = f10 * f30;
        fArr3[7] = f32 + (fArr[4] * f28) + (f21 * f31);
        float f33 = f15 * f30;
        fArr3[8] = f33 + (fArr[5] * fArr2[7]) + (f24 * f31);
        return fArr3;
    }

    public static final float[] N(float[] fArr, float[] fArr2) {
        if (fArr.length < 9 || fArr2.length < 3) {
            return fArr2;
        }
        float f2 = fArr2[0];
        float f3 = fArr2[1];
        float f4 = fArr2[2];
        fArr2[0] = (fArr[6] * f4) + (fArr[3] * f3) + (fArr[0] * f2);
        fArr2[1] = (fArr[7] * f4) + (fArr[4] * f3) + (fArr[1] * f2);
        fArr2[2] = (fArr[8] * f4) + (fArr[5] * f3) + (fArr[2] * f2);
        return fArr2;
    }

    public static void O(PackageInfo packageInfo, File file) {
        try {
            DataOutputStream dataOutputStream = new DataOutputStream(new FileOutputStream(new File(file, "profileinstaller_profileWrittenFor_lastUpdateTime.dat")));
            try {
                dataOutputStream.writeLong(packageInfo.lastUpdateTime);
                dataOutputStream.close();
            } catch (Throwable th) {
                try {
                    dataOutputStream.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
                throw th;
            }
        } catch (IOException unused) {
        }
    }

    public static final p01 P(p01 p01Var, kd0 kd0Var) {
        return p01Var.c(new fu(kd0Var));
    }

    public static float Q(EdgeEffect edgeEffect, float f2, float f3) {
        if (Build.VERSION.SDK_INT >= 31) {
            return o40.c(edgeEffect, f2, f3);
        }
        edgeEffect.onPull(f2, f3);
        return f2;
    }

    public static final p01 R(p01 p01Var, kd0 kd0Var) {
        return p01Var.c(new y81(kd0Var));
    }

    public static final void S(float[] fArr, float[] fArr2) {
        float fV = v(fArr2, 0, fArr, 0);
        float fV2 = v(fArr2, 0, fArr, 1);
        float fV3 = v(fArr2, 0, fArr, 2);
        float fV4 = v(fArr2, 0, fArr, 3);
        float fV5 = v(fArr2, 1, fArr, 0);
        float fV6 = v(fArr2, 1, fArr, 1);
        float fV7 = v(fArr2, 1, fArr, 2);
        float fV8 = v(fArr2, 1, fArr, 3);
        float fV9 = v(fArr2, 2, fArr, 0);
        float fV10 = v(fArr2, 2, fArr, 1);
        float fV11 = v(fArr2, 2, fArr, 2);
        float fV12 = v(fArr2, 2, fArr, 3);
        float fV13 = v(fArr2, 3, fArr, 0);
        float fV14 = v(fArr2, 3, fArr, 1);
        float fV15 = v(fArr2, 3, fArr, 2);
        float fV16 = v(fArr2, 3, fArr, 3);
        fArr[0] = fV;
        fArr[1] = fV2;
        fArr[2] = fV3;
        fArr[3] = fV4;
        fArr[4] = fV5;
        fArr[5] = fV6;
        fArr[6] = fV7;
        fArr[7] = fV8;
        fArr[8] = fV9;
        fArr[9] = fV10;
        fArr[10] = fV11;
        fArr[11] = fV12;
        fArr[12] = fV13;
        fArr[13] = fV14;
        fArr[14] = fV15;
        fArr[15] = fV16;
    }

    public static final Object T(xe1 xe1Var, ak1 ak1Var) {
        ak1Var.getClass();
        Object objB = xe1Var.get(ak1Var);
        if (objB == null) {
            objB = ak1Var.b();
        }
        return ((kd2) objB).a(xe1Var);
    }

    public static final void U(sx1 sx1Var, int i, Object obj) {
        int iG = sx1Var.g(i);
        Object[] objArr = sx1Var.c;
        Object obj2 = objArr[iG];
        objArr[iG] = fs.a;
        if (obj == obj2) {
            return;
        }
        ks.a("Slot table is out of sync (expected " + obj + ", got " + obj2 + ')');
    }

    public static final void V(List list, int i, int i2) {
        int iY = y(i, list);
        if (iY < 0) {
            iY = -(iY + 1);
        }
        while (iY < list.size() && ((bn0) list.get(iY)).b < i2) {
        }
    }

    public static final void W(TextPaint textPaint, float f2) {
        if (Float.isNaN(f2)) {
            return;
        }
        if (f2 < 0.0f) {
            f2 = 0.0f;
        }
        if (f2 > 1.0f) {
            f2 = 1.0f;
        }
        textPaint.setAlpha(Math.round(f2 * 255.0f));
    }

    public static final p01 X(s52 s52Var) {
        return new d42(s52Var);
    }

    public static final qk1 Y(gh1 gh1Var, ev evVar, vz1 vz1Var, Float f2) {
        um.c.getClass();
        tm tmVar = tm.a;
        c81 c81Var = new c81(gh1Var, r50.f, (byte) 9);
        zz1 zz1VarA = vy0.a(f2);
        wi2.u(evVar, (iw) c81Var.h, vz1Var.equals(uw1.a) ? uw.f : uw.i, new k30(vz1Var, (r80) c81Var.g, zz1VarA, f2, (gv) null));
        return new qk1(zz1VarA);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public static final void Z(Throwable th, gv gvVar) {
        cq0 cq0Var;
        if (gvVar instanceof cq0) {
            cq0Var = (cq0) gvVar;
            int i = cq0Var.j;
            if ((i & Integer.MIN_VALUE) != 0) {
                cq0Var.j = i - Integer.MIN_VALUE;
            } else {
                cq0Var = new cq0(gvVar);
            }
        } else {
            cq0Var = new cq0(gvVar);
        }
        Object obj = cq0Var.i;
        int i2 = cq0Var.j;
        if (i2 != 0) {
            if (i2 != 1) {
                dk.t("call to 'resume' before 'invoke' with coroutine");
                return;
            } else {
                oa1.s(obj);
                dk.d();
                return;
            }
        }
        oa1.s(obj);
        cq0Var.j = 1;
        uy uyVar = l10.a;
        iw iwVar = cq0Var.g;
        iwVar.getClass();
        uyVar.V(iwVar, new i2(cq0Var, th, (byte) 8, false));
    }

    public static ik a(int i, int i2, gk gkVar) {
        if ((i2 & 1) != 0) {
            i = 0;
        }
        int i3 = i2 & 2;
        gk gkVar2 = gk.f;
        if (i3 != 0) {
            gkVar = gkVar2;
        }
        if (i == -2) {
            if (gkVar != gkVar2) {
                return new dt(1, gkVar);
            }
            um.c.getClass();
            return new ik(tm.b);
        }
        if (i == -1) {
            if (gkVar == gkVar2) {
                return new dt(1, gk.g);
            }
            dk.i("CONFLATED capacity cannot be used with non-default onBufferOverflow");
            return null;
        }
        if (i == 0) {
            return gkVar == gkVar2 ? new ik(0) : new dt(1, gkVar);
        }
        if (i != Integer.MAX_VALUE) {
            return gkVar == gkVar2 ? new ik(i) : new dt(i, gkVar);
        }
        return new ik(Integer.MAX_VALUE);
    }

    public static final xe1 a0(sc[] scVarArr, xe1 xe1Var, xe1 xe1Var2) {
        we1 we1Var = new we1(xe1.i);
        for (sc scVar : scVarArr) {
            ak1 ak1Var = (ak1) scVar.d;
            if (scVar.c || !xe1Var.containsKey(ak1Var)) {
                we1Var.put(ak1Var, ak1Var.c(scVar, (kd2) xe1Var2.get(ak1Var)));
            }
        }
        return we1Var.a();
    }

    public static final ev b(iw iwVar) {
        if (iwVar.u(o3.V) == null) {
            iwVar = iwVar.q(new on0(null));
        }
        return new ev(iwVar);
    }

    public static final p01 b0(og2 og2Var) {
        return new el0(og2Var);
    }

    public static final void c(y00 y00Var, he0 he0Var, int i) {
        y00 y00Var2;
        Object obj;
        he0Var.X(294589392);
        int i2 = (he0Var.h(y00Var) ? 4 : 2) | i;
        if (he0Var.O(i2 & 1, (i2 & 3) != 2)) {
            zp1 zp1VarX = dw1.x(he0Var);
            d31 d31VarD = t61.d(y00Var.b().e, he0Var);
            List list = (List) d31VarD.getValue();
            boolean zBooleanValue = ((Boolean) he0Var.j(jl0.a)).booleanValue();
            boolean zF = he0Var.f(list);
            Object objL = he0Var.L();
            Object obj2 = fs.a;
            if (zF || objL == obj2) {
                obj = objL;
                py1 py1Var = new py1();
                ArrayList arrayList = new ArrayList();
                for (Object obj3 : list) {
                    w31 w31Var = (w31) obj3;
                    if (zBooleanValue || w31Var.p.h.compareTo(iu0.i) >= 0) {
                        arrayList.add(obj3);
                    }
                }
                py1Var.addAll(arrayList);
                he0Var.g0(py1Var);
                obj = py1Var;
            }
            py1 py1Var2 = (py1) obj;
            g(py1Var2, (List) d31VarD.getValue(), he0Var, 0);
            d31 d31VarD2 = t61.d(y00Var.b().f, he0Var);
            Object objL2 = he0Var.L();
            if (objL2 == obj2) {
                objL2 = new py1();
                he0Var.g0(objL2);
            }
            py1 py1Var3 = (py1) objL2;
            he0Var.W(-367419233);
            ListIterator listIterator = py1Var2.listIterator();
            while (true) {
                mg0 mg0Var = (mg0) listIterator;
                if (!mg0Var.hasNext()) {
                    break;
                }
                w31 w31Var2 = (w31) mg0Var.next();
                k41 k41Var = w31Var2.g;
                k41Var.getClass();
                x00 x00Var = (x00) k41Var;
                boolean zH = he0Var.h(y00Var) | he0Var.h(w31Var2);
                Object objL3 = he0Var.L();
                if (zH || objL3 == obj2) {
                    objL3 = new k9((Object) y00Var, (Object) w31Var2, (byte) 7);
                    he0Var.g0(objL3);
                }
                y00 y00Var3 = y00Var;
                tx.F((zc0) objL3, x00Var.k, tm0.R(1129586364, new mm(w31Var2, y00Var3, zp1VarX, py1Var3, x00Var), he0Var), he0Var, 384);
                y00Var = y00Var3;
            }
            y00Var2 = y00Var;
            he0Var.p(false);
            Set set = (Set) d31VarD2.getValue();
            boolean zF2 = he0Var.f(d31VarD2) | he0Var.h(y00Var2);
            Object objL4 = he0Var.L();
            if (zF2 || objL4 == obj2) {
                objL4 = new t00(d31VarD2, y00Var2, py1Var3, null);
                he0Var.g0(objL4);
            }
            qk.f(set, py1Var3, (od0) objL4, he0Var);
        } else {
            y00Var2 = y00Var;
            he0Var.R();
        }
        el1 el1VarR = he0Var.r();
        if (el1VarR != null) {
            el1VarR.d = new u7(y00Var2, i, (byte) 5);
        }
    }

    public static Object c0(od0 od0Var, Object obj, gv gvVar) {
        od0Var.getClass();
        iw iwVarF = gvVar.f();
        Object wm0Var = iwVarF == r50.f ? new wm0(gvVar) : new xm0(gvVar, iwVarF);
        wa2.f(2, od0Var);
        return od0Var.g(obj, wm0Var);
    }

    /* JADX WARN: Code duplicated, block: B:62:0x012f A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:63:0x0131  */
    /* JADX WARN: Code duplicated, block: B:65:0x013d  */
    /* JADX WARN: Code duplicated, block: B:68:0x015e  */
    /* JADX WARN: Code duplicated, block: B:75:0x0181  */
    /* JADX WARN: Code duplicated, block: B:76:0x019c  */
    public static d7 d(int i, int i2, int i3) {
        ColorSpace rgb;
        String str;
        float[] fArrA;
        ColorSpace.Rgb.TransferParameters transferParameters;
        float[] fArr;
        final byte b2;
        ColorSpace.Rgb rgb2;
        ColorSpace colorSpace;
        ColorSpace colorSpace2;
        fo1 fo1Var = fp.e;
        sm.M(i3);
        Bitmap.Config configM = sm.M(i3);
        if (sm.d(fo1Var, fo1Var)) {
            rgb = ColorSpace.get(ColorSpace.Named.SRGB);
        } else if (sm.d(fo1Var, fp.q)) {
            rgb = ColorSpace.get(ColorSpace.Named.ACES);
        } else if (sm.d(fo1Var, fp.r)) {
            rgb = ColorSpace.get(ColorSpace.Named.ACESCG);
        } else if (sm.d(fo1Var, fp.o)) {
            rgb = ColorSpace.get(ColorSpace.Named.ADOBE_RGB);
        } else if (sm.d(fo1Var, fp.j)) {
            rgb = ColorSpace.get(ColorSpace.Named.BT2020);
        } else if (sm.d(fo1Var, fp.i)) {
            rgb = ColorSpace.get(ColorSpace.Named.BT709);
        } else if (sm.d(fo1Var, fp.t)) {
            rgb = ColorSpace.get(ColorSpace.Named.CIE_LAB);
        } else if (sm.d(fo1Var, fp.s)) {
            rgb = ColorSpace.get(ColorSpace.Named.CIE_XYZ);
        } else if (sm.d(fo1Var, fp.k)) {
            rgb = ColorSpace.get(ColorSpace.Named.DCI_P3);
        } else if (sm.d(fo1Var, fp.l)) {
            rgb = ColorSpace.get(ColorSpace.Named.DISPLAY_P3);
        } else if (sm.d(fo1Var, fp.g)) {
            rgb = ColorSpace.get(ColorSpace.Named.EXTENDED_SRGB);
        } else if (sm.d(fo1Var, fp.h)) {
            rgb = ColorSpace.get(ColorSpace.Named.LINEAR_EXTENDED_SRGB);
        } else if (sm.d(fo1Var, fp.f)) {
            rgb = ColorSpace.get(ColorSpace.Named.LINEAR_SRGB);
        } else if (sm.d(fo1Var, fp.m)) {
            rgb = ColorSpace.get(ColorSpace.Named.NTSC_1953);
        } else if (sm.d(fo1Var, fp.p)) {
            rgb = ColorSpace.get(ColorSpace.Named.PRO_PHOTO_RGB);
        } else {
            if (!sm.d(fo1Var, fp.n)) {
                if (Build.VERSION.SDK_INT >= 34) {
                    if (sm.d(fo1Var, fp.v)) {
                        colorSpace2 = ColorSpace.get(ColorSpace.Named.BT2020_HLG);
                    } else {
                        colorSpace2 = sm.d(fo1Var, fp.w) ? ColorSpace.get(ColorSpace.Named.BT2020_PQ) : null;
                    }
                    if (colorSpace2 != null) {
                        colorSpace = colorSpace2;
                    } else if (fo1Var != null) {
                        str = fo1Var.a;
                        fArrA = fo1Var.d.a();
                        f92 f92Var = fo1Var.g;
                        if (f92Var != null) {
                        }
                        fArr = fo1Var.i;
                        b2 = 0;
                        if (transferParameters != null) {
                            rgb2 = new ColorSpace.Rgb(str, fo1Var.h, fArrA, transferParameters);
                            if (!Float.isNaN(fArr[0])) {
                                rgb = new ColorSpace.Rgb(str, fArr, transferParameters);
                            }
                        } else {
                            float[] fArr2 = fo1Var.h;
                            final eo1 eo1Var = fo1Var.l;
                            DoubleUnaryOperator doubleUnaryOperator = new DoubleUnaryOperator() { // from class: ep
                                @Override // java.util.function.DoubleUnaryOperator
                                public final double applyAsDouble(double d2) {
                                    byte b3 = b2;
                                    kd0 kd0Var = eo1Var;
                                    switch (b3) {
                                        case 0:
                                            break;
                                    }
                                    return ((Number) kd0Var.k(Double.valueOf(d2))).doubleValue();
                                }
                            };
                            final eo1 eo1Var2 = fo1Var.o;
                            final byte b3 = 1;
                            rgb2 = new ColorSpace.Rgb(str, fArr2, fArrA, doubleUnaryOperator, new DoubleUnaryOperator() { // from class: ep
                                @Override // java.util.function.DoubleUnaryOperator
                                public final double applyAsDouble(double d2) {
                                    byte b4 = b3;
                                    kd0 kd0Var = eo1Var2;
                                    switch (b4) {
                                        case 0:
                                            break;
                                    }
                                    return ((Number) kd0Var.k(Double.valueOf(d2))).doubleValue();
                                }
                            }, fo1Var.e, fo1Var.f);
                        }
                        colorSpace = rgb2;
                    } else {
                        rgb = ColorSpace.get(ColorSpace.Named.SRGB);
                    }
                } else if (fo1Var != null) {
                    str = fo1Var.a;
                    fArrA = fo1Var.d.a();
                    f92 f92Var2 = fo1Var.g;
                    transferParameters = f92Var2 != null ? new ColorSpace.Rgb.TransferParameters(f92Var2.b, f92Var2.c, f92Var2.d, f92Var2.e, f92Var2.f, f92Var2.g, f92Var2.a) : null;
                    fArr = fo1Var.i;
                    b2 = 0;
                    if (transferParameters != null) {
                        rgb2 = new ColorSpace.Rgb(str, fo1Var.h, fArrA, transferParameters);
                        if (!Float.isNaN(fArr[0]) && !Arrays.equals(rgb2.getTransform(), fArr)) {
                            rgb = new ColorSpace.Rgb(str, fArr, transferParameters);
                        }
                    } else {
                        float[] fArr3 = fo1Var.h;
                        final kd0 eo1Var3 = fo1Var.l;
                        DoubleUnaryOperator doubleUnaryOperator2 = new DoubleUnaryOperator() { // from class: ep
                            @Override // java.util.function.DoubleUnaryOperator
                            public final double applyAsDouble(double d2) {
                                byte b4 = b2;
                                kd0 kd0Var = eo1Var3;
                                switch (b4) {
                                    case 0:
                                        break;
                                }
                                return ((Number) kd0Var.k(Double.valueOf(d2))).doubleValue();
                            }
                        };
                        final kd0 eo1Var4 = fo1Var.o;
                        final byte b4 = 1;
                        rgb2 = new ColorSpace.Rgb(str, fArr3, fArrA, doubleUnaryOperator2, new DoubleUnaryOperator() { // from class: ep
                            @Override // java.util.function.DoubleUnaryOperator
                            public final double applyAsDouble(double d2) {
                                byte b5 = b4;
                                kd0 kd0Var = eo1Var4;
                                switch (b5) {
                                    case 0:
                                        break;
                                }
                                return ((Number) kd0Var.k(Double.valueOf(d2))).doubleValue();
                            }
                        }, fo1Var.e, fo1Var.f);
                    }
                    colorSpace = rgb2;
                } else {
                    rgb = ColorSpace.get(ColorSpace.Named.SRGB);
                }
                return new d7(Bitmap.createBitmap((DisplayMetrics) null, i, i2, configM, true, colorSpace));
            }
            rgb = ColorSpace.get(ColorSpace.Named.SMPTE_C);
        }
        colorSpace = rgb;
        return new d7(Bitmap.createBitmap((DisplayMetrics) null, i, i2, configM, true, colorSpace));
    }

    /* JADX WARN: Code duplicated, block: B:101:0x0188 A[Catch: all -> 0x0185, TRY_ENTER, TryCatch #24 {all -> 0x0185, blocks: (B:88:0x0164, B:90:0x0170, B:101:0x0188, B:102:0x018d), top: B:273:0x0164, outer: #34 }] */
    /* JADX WARN: Code duplicated, block: B:108:0x0197 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:109:0x0199 A[Catch: IllegalStateException -> 0x017f, IOException -> 0x0181, FileNotFoundException -> 0x0183, TRY_LEAVE, TryCatch #34 {FileNotFoundException -> 0x0183, IOException -> 0x0181, IllegalStateException -> 0x017f, blocks: (B:86:0x015c, B:91:0x017a, B:109:0x0199, B:107:0x0196, B:106:0x0193, B:88:0x0164, B:90:0x0170, B:101:0x0188, B:102:0x018d, B:103:0x018e), top: B:293:0x015c, inners: #24, #31 }] */
    /* JADX WARN: Code duplicated, block: B:116:0x01af  */
    /* JADX WARN: Code duplicated, block: B:126:0x01d9 A[Catch: all -> 0x01e7, TRY_LEAVE, TryCatch #8 {all -> 0x01e7, blocks: (B:124:0x01cd, B:126:0x01d9, B:135:0x01ea), top: B:256:0x01cd, outer: #36 }] */
    /* JADX WARN: Code duplicated, block: B:135:0x01ea A[Catch: all -> 0x01e7, TRY_ENTER, TRY_LEAVE, TryCatch #8 {all -> 0x01e7, blocks: (B:124:0x01cd, B:126:0x01d9, B:135:0x01ea), top: B:256:0x01cd, outer: #36 }] */
    /* JADX WARN: Code duplicated, block: B:146:0x0207  */
    /* JADX WARN: Code duplicated, block: B:150:0x0211  */
    /* JADX WARN: Code duplicated, block: B:151:0x0215  */
    /* JADX WARN: Code duplicated, block: B:160:0x0237 A[Catch: all -> 0x0275, TryCatch #18 {all -> 0x0275, blocks: (B:158:0x0231, B:160:0x0237, B:161:0x023b, B:163:0x0241), top: B:268:0x0231 }] */
    /* JADX WARN: Code duplicated, block: B:163:0x0241 A[Catch: all -> 0x0275, TRY_LEAVE, TryCatch #18 {all -> 0x0275, blocks: (B:158:0x0231, B:160:0x0237, B:161:0x023b, B:163:0x0241), top: B:268:0x0231 }] */
    /* JADX WARN: Code duplicated, block: B:229:0x02c6  */
    /* JADX WARN: Code duplicated, block: B:233:0x02d0  */
    /* JADX WARN: Code duplicated, block: B:240:0x02de  */
    /* JADX WARN: Code duplicated, block: B:267:0x0107 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:268:0x0231 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:273:0x0164 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:290:0x0219 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:292:0x01c8 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:294:0x0246 A[EDGE_INSN: B:294:0x0246->B:165:0x0246 BREAK  A[LOOP:0: B:161:0x023b->B:295:?], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:37:0x00df  */
    /* JADX WARN: Code duplicated, block: B:55:0x0111 A[Catch: all -> 0x0126, IllegalStateException -> 0x0129, IOException -> 0x012b, TRY_LEAVE, TryCatch #16 {IOException -> 0x012b, blocks: (B:53:0x0107, B:55:0x0111, B:66:0x012d, B:67:0x0132), top: B:267:0x0107, outer: #5 }] */
    /* JADX WARN: Code duplicated, block: B:66:0x012d A[Catch: all -> 0x0126, IllegalStateException -> 0x0129, IOException -> 0x012b, TRY_ENTER, TryCatch #16 {IOException -> 0x012b, blocks: (B:53:0x0107, B:55:0x0111, B:66:0x012d, B:67:0x0132), top: B:267:0x0107, outer: #5 }] */
    /* JADX WARN: Code duplicated, block: B:90:0x0170 A[Catch: all -> 0x0185, TRY_LEAVE, TryCatch #24 {all -> 0x0185, blocks: (B:88:0x0164, B:90:0x0170, B:101:0x0188, B:102:0x018d), top: B:273:0x0164, outer: #34 }] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r7v10 */
    /* JADX WARN: Type inference failed for: r7v11 */
    /* JADX WARN: Type inference failed for: r7v12 */
    /* JADX WARN: Type inference failed for: r7v18 */
    /* JADX WARN: Type inference failed for: r7v20 */
    /* JADX WARN: Type inference failed for: r7v21 */
    /* JADX WARN: Type inference failed for: r7v22, types: [boolean] */
    /* JADX WARN: Type inference failed for: r7v23 */
    /* JADX WARN: Type inference failed for: r7v24 */
    /* JADX WARN: Type inference failed for: r7v25 */
    /* JADX WARN: Type inference failed for: r7v26, types: [java.io.ByteArrayOutputStream, java.io.OutputStream] */
    /* JADX WARN: Type inference failed for: r7v27, types: [int] */
    /* JADX WARN: Type inference failed for: r7v28 */
    /* JADX WARN: Type inference failed for: r7v29 */
    /* JADX WARN: Type inference failed for: r7v30 */
    /* JADX WARN: Type inference failed for: r7v31 */
    /* JADX WARN: Type inference failed for: r7v32 */
    /* JADX WARN: Type inference failed for: r7v33, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r7v37 */
    /* JADX WARN: Type inference failed for: r7v38 */
    /* JADX WARN: Type inference failed for: r7v4 */
    /* JADX WARN: Type inference failed for: r7v44 */
    /* JADX WARN: Type inference failed for: r7v45 */
    /* JADX WARN: Type inference failed for: r7v46 */
    /* JADX WARN: Type inference failed for: r7v47 */
    /* JADX WARN: Type inference failed for: r7v48 */
    /* JADX WARN: Type inference failed for: r7v49 */
    /* JADX WARN: Type inference failed for: r7v5, types: [java.io.FileInputStream, java.io.InputStream] */
    /* JADX WARN: Type inference failed for: r7v50 */
    /* JADX WARN: Type inference failed for: r7v51 */
    /* JADX WARN: Type inference failed for: r7v52 */
    /* JADX WARN: Type inference failed for: r7v53 */
    /* JADX WARN: Type inference failed for: r7v54 */
    /* JADX WARN: Type inference failed for: r7v55 */
    /* JADX WARN: Type inference failed for: r7v56 */
    /* JADX WARN: Type inference failed for: r7v57 */
    /* JADX WARN: Type inference failed for: r7v58 */
    /* JADX WARN: Type inference failed for: r7v59 */
    /* JADX WARN: Type inference failed for: r7v6 */
    /* JADX WARN: Type inference failed for: r7v60 */
    /* JADX WARN: Type inference failed for: r7v61 */
    /* JADX WARN: Type inference failed for: r7v62 */
    /* JADX WARN: Type inference failed for: r7v7 */
    /* JADX WARN: Type inference failed for: r7v8 */
    /* JADX WARN: Type inference failed for: r7v9 */
    /* JADX WARN: Type inference failed for: r9v14 */
    /* JADX WARN: Type inference failed for: r9v15, types: [boolean] */
    /* JADX WARN: Type inference failed for: r9v16 */
    public static void d0(Context context, Executor executor, pj1 pj1Var, boolean z) {
        boolean z2;
        ?? E;
        k00[] k00VarArrO;
        k00[] k00VarArr;
        pj1 pj1Var2;
        k00[] k00VarArr2;
        byte[] bArr;
        ?? r7;
        byte[] bArr2;
        ?? r8;
        boolean z3;
        ByteArrayInputStream byteArrayInputStream;
        Throwable th;
        FileOutputStream fileOutputStream;
        Throwable th2;
        FileChannel channel;
        FileLock fileLockTryLock;
        byte[] bArr3;
        int i;
        ?? r9;
        boolean z4;
        ?? byteArrayOutputStream;
        ?? r10;
        j00 j00Var;
        ?? r11;
        FileInputStream fileInputStreamE;
        ?? r12;
        ?? r13;
        boolean z5;
        Context applicationContext = context.getApplicationContext();
        String packageName = applicationContext.getPackageName();
        ApplicationInfo applicationInfo = applicationContext.getApplicationInfo();
        AssetManager assets = applicationContext.getAssets();
        String name = new File(applicationInfo.sourceDir).getName();
        try {
            PackageInfo packageInfo = context.getPackageManager().getPackageInfo(packageName, 0);
            File filesDir = context.getFilesDir();
            if (!z) {
                File file = new File(filesDir, "profileinstaller_profileWrittenFor_lastUpdateTime.dat");
                if (file.exists()) {
                    try {
                        DataInputStream dataInputStream = new DataInputStream(new FileInputStream(file));
                        try {
                            long j = dataInputStream.readLong();
                            dataInputStream.close();
                            z5 = j == packageInfo.lastUpdateTime;
                            if (z5) {
                                pj1Var.f(2, null);
                            }
                        } catch (Throwable th3) {
                            try {
                                dataInputStream.close();
                                throw th3;
                            } catch (Throwable th4) {
                                th3.addSuppressed(th4);
                                throw th3;
                            }
                        }
                    } catch (IOException unused) {
                        z5 = false;
                    }
                } else {
                    z5 = false;
                }
                if (z5) {
                    Log.d("ProfileInstaller", "Skipping profile installation for " + context.getPackageName());
                    tj1.c(context, false);
                    return;
                }
            }
            Log.d("ProfileInstaller", "Installing profile for " + context.getPackageName());
            byte[] bArr4 = yi.K;
            File file2 = new File(new File("/data/misc/profiles/cur/0", packageName), "primary.prof");
            j00 j00Var2 = new j00(assets, executor, pj1Var, name, file2);
            byte[] bArr5 = (byte[]) j00Var2.d;
            if (bArr5 != null) {
                if (!file2.exists()) {
                    try {
                        if (file2.createNewFile()) {
                            j00Var2.a = true;
                            E = j00Var2.e(assets, "dexopt/baseline.prof");
                            if (E != 0) {
                                if (Arrays.equals(bArr4, np0.G(E, 4))) {
                                    throw new IllegalStateException("Invalid magic");
                                }
                                k00VarArrO = yi.O(E, np0.G(E, 4), (String) j00Var2.g);
                                E.close();
                                j00Var2.h = k00VarArrO;
                            }
                            k00VarArr = (k00[]) j00Var2.h;
                            if (k00VarArr != null) {
                                E = "dexopt/baseline.profm";
                                fileInputStreamE = j00Var2.e(assets, "dexopt/baseline.profm");
                                r11 = E;
                                if (fileInputStreamE == null) {
                                    if (fileInputStreamE != null) {
                                        fileInputStreamE.close();
                                        r11 = E;
                                    }
                                    j00Var = null;
                                    E = r11;
                                } else {
                                    if (Arrays.equals(yi.L, np0.G(fileInputStreamE, 4))) {
                                        throw new IllegalStateException("Invalid magic");
                                    }
                                    byte[] bArrG = np0.G(fileInputStreamE, 4);
                                    j00Var2.h = yi.L(fileInputStreamE, bArrG, bArr5, k00VarArr);
                                    fileInputStreamE.close();
                                    j00Var = j00Var2;
                                    E = bArrG;
                                }
                                if (j00Var != null) {
                                    j00Var2 = j00Var;
                                }
                            }
                            pj1Var2 = (pj1) j00Var2.c;
                            k00VarArr2 = (k00[]) j00Var2.h;
                            bArr = (byte[]) j00Var2.d;
                            r7 = E;
                            r7 = E;
                            if (k00VarArr2 != null) {
                                byteArrayOutputStream = j00Var2.a;
                                if (byteArrayOutputStream != 0) {
                                    dk.t("This device doesn't support aot. Did you call deviceSupportsAotProfile()?");
                                    return;
                                }
                                byteArrayOutputStream = new ByteArrayOutputStream();
                                byteArrayOutputStream.write(bArr4);
                                byteArrayOutputStream.write(bArr);
                                if (yi.T(byteArrayOutputStream, bArr, k00VarArr2)) {
                                    j00Var2.e = byteArrayOutputStream.toByteArray();
                                    byteArrayOutputStream.close();
                                    r10 = byteArrayOutputStream;
                                    j00Var2.h = null;
                                    r7 = r10;
                                } else {
                                    pj1Var2.f(5, null);
                                    j00Var2.h = null;
                                    byteArrayOutputStream.close();
                                    r7 = byteArrayOutputStream;
                                }
                            }
                            bArr2 = (byte[]) j00Var2.e;
                            if (bArr2 != null) {
                                if (j00Var2.a) {
                                    dk.t("This device doesn't support aot. Did you call deviceSupportsAotProfile()?");
                                    return;
                                }
                                byteArrayInputStream = new ByteArrayInputStream(bArr2);
                                fileOutputStream = new FileOutputStream((File) j00Var2.f);
                                channel = fileOutputStream.getChannel();
                                fileLockTryLock = channel.tryLock();
                                if (fileLockTryLock != null) {
                                    if (fileLockTryLock.isValid()) {
                                        bArr3 = new byte[512];
                                        while (true) {
                                            i = byteArrayInputStream.read(bArr3);
                                            if (i > 0) {
                                                break;
                                                break;
                                            }
                                            fileOutputStream.write(bArr3, 0, i);
                                        }
                                        r9 = 1;
                                        j00Var2.f(1, null);
                                        fileLockTryLock.close();
                                        channel.close();
                                        fileOutputStream.close();
                                        byteArrayInputStream.close();
                                        j00Var2.e = null;
                                        j00Var2.h = null;
                                        z3 = true;
                                    }
                                }
                                throw new IOException("Unable to acquire a lock on the underlying file channel.");
                            }
                            z3 = false;
                            r9 = 1;
                            if (z3) {
                                O(packageInfo, filesDir);
                            }
                            z4 = z3;
                            r12 = r9;
                        } else {
                            j00Var2.f(4, null);
                        }
                    } catch (IOException unused2) {
                        z2 = true;
                        j00Var2.f(4, null);
                    }
                } else if (file2.canWrite()) {
                    j00Var2.a = true;
                    try {
                        E = j00Var2.e(assets, "dexopt/baseline.prof");
                    } catch (FileNotFoundException e2) {
                        pj1Var.f(6, e2);
                        E = 0;
                    } catch (IOException e3) {
                        pj1Var.f(7, e3);
                        E = 0;
                    }
                    try {
                        if (E != 0) {
                            try {
                                try {
                                    if (Arrays.equals(bArr4, np0.G(E, 4))) {
                                        throw new IllegalStateException("Invalid magic");
                                    }
                                    k00VarArrO = yi.O(E, np0.G(E, 4), (String) j00Var2.g);
                                    try {
                                        E.close();
                                    } catch (IOException e4) {
                                        pj1Var.f(7, e4);
                                    }
                                    j00Var2.h = k00VarArrO;
                                } catch (IOException e5) {
                                    pj1Var.f(7, e5);
                                    try {
                                        E.close();
                                    } catch (IOException e6) {
                                        pj1Var.f(7, e6);
                                    }
                                    k00VarArrO = null;
                                }
                            } catch (IllegalStateException e7) {
                                pj1Var.f(8, e7);
                                E.close();
                                k00VarArrO = null;
                            }
                        }
                        k00VarArr = (k00[]) j00Var2.h;
                        if (k00VarArr != null && (E = Build.VERSION.SDK_INT) >= 31) {
                            try {
                                E = "dexopt/baseline.profm";
                                fileInputStreamE = j00Var2.e(assets, "dexopt/baseline.profm");
                                r11 = E;
                                if (fileInputStreamE == null) {
                                    try {
                                        if (Arrays.equals(yi.L, np0.G(fileInputStreamE, 4))) {
                                            throw new IllegalStateException("Invalid magic");
                                        }
                                        byte[] bArrG2 = np0.G(fileInputStreamE, 4);
                                        j00Var2.h = yi.L(fileInputStreamE, bArrG2, bArr5, k00VarArr);
                                        fileInputStreamE.close();
                                        j00Var = j00Var2;
                                        E = bArrG2;
                                    } catch (Throwable th5) {
                                        try {
                                            fileInputStreamE.close();
                                            throw th5;
                                        } catch (Throwable th6) {
                                            th5.addSuppressed(th6);
                                            throw th5;
                                        }
                                    }
                                } else {
                                    if (fileInputStreamE != null) {
                                        fileInputStreamE.close();
                                        r11 = E;
                                    }
                                    j00Var = null;
                                    E = r11;
                                }
                            } catch (FileNotFoundException e8) {
                                pj1Var.f(9, e8);
                                r11 = E;
                                j00Var = null;
                                E = r11;
                            } catch (IOException e9) {
                                pj1Var.f(7, e9);
                                r11 = E;
                                j00Var = null;
                                E = r11;
                            } catch (IllegalStateException e10) {
                                j00Var2.h = null;
                                pj1Var.f(8, e10);
                                r11 = E;
                                j00Var = null;
                                E = r11;
                            }
                            if (j00Var != null) {
                                j00Var2 = j00Var;
                            }
                        }
                        pj1Var2 = (pj1) j00Var2.c;
                        k00VarArr2 = (k00[]) j00Var2.h;
                        bArr = (byte[]) j00Var2.d;
                        r7 = E;
                        r7 = E;
                        if (k00VarArr2 != null && bArr != null) {
                            byteArrayOutputStream = j00Var2.a;
                            if (byteArrayOutputStream != 0) {
                                dk.t("This device doesn't support aot. Did you call deviceSupportsAotProfile()?");
                                return;
                            }
                            try {
                                byteArrayOutputStream = new ByteArrayOutputStream();
                                try {
                                    byteArrayOutputStream.write(bArr4);
                                    byteArrayOutputStream.write(bArr);
                                    if (yi.T(byteArrayOutputStream, bArr, k00VarArr2)) {
                                        pj1Var2.f(5, null);
                                        j00Var2.h = null;
                                        byteArrayOutputStream.close();
                                        r7 = byteArrayOutputStream;
                                    } else {
                                        j00Var2.e = byteArrayOutputStream.toByteArray();
                                        byteArrayOutputStream.close();
                                        r10 = byteArrayOutputStream;
                                        j00Var2.h = null;
                                        r7 = r10;
                                    }
                                } catch (Throwable th7) {
                                    try {
                                        byteArrayOutputStream.close();
                                        throw th7;
                                    } catch (Throwable th8) {
                                        th7.addSuppressed(th8);
                                        throw th7;
                                    }
                                }
                            } catch (IOException e11) {
                                pj1Var2.f(7, e11);
                                r10 = byteArrayOutputStream;
                            } catch (IllegalStateException e12) {
                                pj1Var2.f(8, e12);
                                r10 = byteArrayOutputStream;
                            }
                        }
                        bArr2 = (byte[]) j00Var2.e;
                        if (bArr2 != null) {
                            z3 = false;
                            r9 = 1;
                        } else {
                            try {
                                if (j00Var2.a) {
                                    dk.t("This device doesn't support aot. Did you call deviceSupportsAotProfile()?");
                                    return;
                                }
                                try {
                                    try {
                                        byteArrayInputStream = new ByteArrayInputStream(bArr2);
                                        try {
                                            try {
                                                fileOutputStream = new FileOutputStream((File) j00Var2.f);
                                                try {
                                                    try {
                                                        channel = fileOutputStream.getChannel();
                                                        try {
                                                            fileLockTryLock = channel.tryLock();
                                                            try {
                                                                try {
                                                                    if (fileLockTryLock != null) {
                                                                        try {
                                                                            if (fileLockTryLock.isValid()) {
                                                                                bArr3 = new byte[512];
                                                                                while (true) {
                                                                                    i = byteArrayInputStream.read(bArr3);
                                                                                    if (i > 0) {
                                                                                        break;
                                                                                    } else {
                                                                                        fileOutputStream.write(bArr3, 0, i);
                                                                                    }
                                                                                }
                                                                                r9 = 1;
                                                                                j00Var2.f(1, null);
                                                                                fileLockTryLock.close();
                                                                                channel.close();
                                                                                fileOutputStream.close();
                                                                                byteArrayInputStream.close();
                                                                                j00Var2.e = null;
                                                                                j00Var2.h = null;
                                                                                z3 = true;
                                                                            }
                                                                        } catch (Throwable th9) {
                                                                            th = th9;
                                                                            Throwable th10 = th;
                                                                            if (fileLockTryLock == null) {
                                                                                throw th10;
                                                                            }
                                                                            try {
                                                                                fileLockTryLock.close();
                                                                                throw th10;
                                                                            } catch (Throwable th11) {
                                                                                th10.addSuppressed(th11);
                                                                                throw th10;
                                                                            }
                                                                        }
                                                                    }
                                                                    throw new IOException("Unable to acquire a lock on the underlying file channel.");
                                                                } catch (Throwable th12) {
                                                                    th = th12;
                                                                    Throwable th13 = th;
                                                                    if (channel == null) {
                                                                        throw th13;
                                                                    }
                                                                    try {
                                                                        channel.close();
                                                                        throw th13;
                                                                    } catch (Throwable th14) {
                                                                        th13.addSuppressed(th14);
                                                                        throw th13;
                                                                    }
                                                                }
                                                            } catch (Throwable th15) {
                                                                th = th15;
                                                            }
                                                        } catch (Throwable th16) {
                                                            th = th16;
                                                        }
                                                    } catch (Throwable th17) {
                                                        th = th17;
                                                        th2 = th;
                                                        try {
                                                            fileOutputStream.close();
                                                            throw th2;
                                                        } catch (Throwable th18) {
                                                            th2.addSuppressed(th18);
                                                            throw th2;
                                                        }
                                                    }
                                                } catch (Throwable th19) {
                                                    th = th19;
                                                    th2 = th;
                                                    fileOutputStream.close();
                                                    throw th2;
                                                }
                                            } catch (Throwable th20) {
                                                th = th20;
                                                th = th;
                                                try {
                                                    byteArrayInputStream.close();
                                                    throw th;
                                                } catch (Throwable th21) {
                                                    th.addSuppressed(th21);
                                                    throw th;
                                                }
                                            }
                                        } catch (Throwable th22) {
                                            th = th22;
                                            th = th;
                                            byteArrayInputStream.close();
                                            throw th;
                                        }
                                    } catch (FileNotFoundException e13) {
                                        e = e13;
                                        j00Var2.f(6, e);
                                        r8 = r7;
                                        j00Var2.e = null;
                                        j00Var2.h = null;
                                        z3 = false;
                                        r9 = r8;
                                    } catch (IOException e14) {
                                        e = e14;
                                        j00Var2.f(7, e);
                                        r8 = r7;
                                        j00Var2.e = null;
                                        j00Var2.h = null;
                                        z3 = false;
                                        r9 = r8;
                                    }
                                } catch (FileNotFoundException e15) {
                                    e = e15;
                                    r7 = 1;
                                    j00Var2.f(6, e);
                                    r8 = r7;
                                    j00Var2.e = null;
                                    j00Var2.h = null;
                                    z3 = false;
                                    r9 = r8;
                                } catch (IOException e16) {
                                    e = e16;
                                    r7 = 1;
                                    j00Var2.f(7, e);
                                    r8 = r7;
                                    j00Var2.e = null;
                                    j00Var2.h = null;
                                    z3 = false;
                                    r9 = r8;
                                }
                            } catch (Throwable th23) {
                                j00Var2.e = null;
                                j00Var2.h = null;
                                throw th23;
                            }
                        }
                        if (z3) {
                            O(packageInfo, filesDir);
                        }
                        z4 = z3;
                        r12 = r9;
                    } catch (Throwable th24) {
                        try {
                            E.close();
                            throw th24;
                        } catch (IOException e17) {
                            pj1Var.f(7, e17);
                            throw th24;
                        }
                    }
                } else {
                    j00Var2.f(4, null);
                }
                if (z4 || !z) {
                    r13 = 0;
                } else {
                    r13 = r12;
                }
                tj1.c(context, r13);
            }
            j00Var2.f(3, Integer.valueOf(Build.VERSION.SDK_INT));
            z2 = true;
            z4 = false;
            r12 = z2;
            if (z4) {
                r13 = 0;
            } else {
                r13 = 0;
            }
            tj1.c(context, r13);
        } catch (PackageManager.NameNotFoundException e18) {
            pj1Var.f(7, e18);
            tj1.c(context, false);
        }
    }

    public static final void e(zc0 zc0Var, p01 p01Var, qs0 qs0Var, ft0 ft0Var, he0 he0Var, int i) {
        ft0 ft0Var2;
        qs0 qs0Var2;
        p01 p01Var2;
        he0Var.X(1055276397);
        int i2 = (he0Var.h(zc0Var) ? 4 : 2) | i | (he0Var.f(p01Var) ? 32 : 16) | (he0Var.f(qs0Var) ? 256 : 128) | (he0Var.f(ft0Var) ? 2048 : 1024);
        if (he0Var.O(i2 & 1, (i2 & 1171) != 1170)) {
            ft0Var2 = ft0Var;
            is0 is0Var = new is0(qs0Var, p01Var, ft0Var2, u71.q(zc0Var, he0Var), (byte) 0);
            qs0Var2 = qs0Var;
            p01Var2 = p01Var;
            tx.H(tm0.R(-933153643, is0Var, he0Var), he0Var, 6);
        } else {
            ft0Var2 = ft0Var;
            qs0Var2 = qs0Var;
            p01Var2 = p01Var;
            he0Var.R();
        }
        el1 el1VarR = he0Var.r();
        if (el1VarR != null) {
            el1VarR.d = new eh(zc0Var, p01Var2, qs0Var2, ft0Var2, i);
        }
    }

    public static final void f(w31 w31Var, yp1 yp1Var, uq uqVar, he0 he0Var, int i) {
        he0Var.X(233973821);
        int i2 = (he0Var.h(w31Var) ? 4 : 2) | i | (he0Var.h(yp1Var) ? 32 : 16);
        if (he0Var.O(i2 & 1, (i2 & 147) != 146)) {
            wi2.d(new sc[]{mw0.a.a(w31Var), iw0.a.a(w31Var), lw0.a.a(w31Var)}, tm0.R(1808964477, new y31(yp1Var, w31Var, uqVar), he0Var), he0Var, 56);
        } else {
            he0Var.R();
        }
        el1 el1VarR = he0Var.r();
        if (el1VarR != null) {
            el1VarR.d = new y31(w31Var, yp1Var, uqVar, i);
        }
    }

    public static final void g(final List list, Collection collection, he0 he0Var, int i) {
        he0Var.X(1537894851);
        int i2 = (he0Var.h(list) ? 4 : 2) | i | (he0Var.h(collection) ? 32 : 16);
        if (he0Var.O(i2 & 1, (i2 & 19) != 18)) {
            final boolean zBooleanValue = ((Boolean) he0Var.j(jl0.a)).booleanValue();
            Iterator it = collection.iterator();
            while (it.hasNext()) {
                final w31 w31Var = (w31) it.next();
                su0 su0Var = w31Var.p;
                boolean zG = he0Var.g(zBooleanValue) | he0Var.h(list) | he0Var.h(w31Var);
                Object objL = he0Var.L();
                if (zG || objL == fs.a) {
                    objL = new kd0() { // from class: r00
                        @Override // defpackage.kd0
                        public final Object k(Object obj) {
                            final w31 w31Var2 = w31Var;
                            final List list2 = list;
                            final boolean z = zBooleanValue;
                            nu0 nu0Var = new nu0() { // from class: s00
                                @Override // defpackage.nu0
                                public final void p(pu0 pu0Var, hu0 hu0Var) {
                                    boolean z2 = z;
                                    List list3 = list2;
                                    w31 w31Var3 = w31Var2;
                                    if (z2 && !list3.contains(w31Var3)) {
                                        list3.add(w31Var3);
                                    }
                                    if (hu0Var == hu0.ON_START && !list3.contains(w31Var3)) {
                                        list3.add(w31Var3);
                                    }
                                    if (hu0Var == hu0.ON_STOP) {
                                        list3.remove(w31Var3);
                                    }
                                }
                            };
                            w31Var2.p.a(nu0Var);
                            return new u00(w31Var2, nu0Var, (byte) 0);
                        }
                    };
                    he0Var.g0(objL);
                }
                qk.c(su0Var, (kd0) objL, he0Var);
            }
        } else {
            he0Var.R();
        }
        el1 el1VarR = he0Var.r();
        if (el1VarR != null) {
            el1VarR.d = new jm((byte) 5, i, list, collection);
        }
    }

    public static final void h(yp1 yp1Var, uq uqVar, he0 he0Var, int i) {
        he0Var.X(832919318);
        int i2 = (he0Var.h(yp1Var) ? 4 : 2) | i;
        if (he0Var.O(i2 & 1, (i2 & 19) != 18)) {
            Object objL = he0Var.L();
            if (objL == fs.a) {
                objL = new au0((byte) 7);
                he0Var.g0(objL);
            }
            kd0 kd0Var = (kd0) objL;
            lf2 lf2Var = (lf2) he0Var.j(mw0.a);
            if (lf2Var == null) {
                dk.t("No ViewModelStoreOwner was provided via LocalViewModelStoreOwner");
                return;
            }
            tn tnVarA = bm1.a(og.class);
            fk0 fk0Var = new fk0((byte) 0);
            fk0Var.a(bm1.a(og.class), kd0Var);
            og ogVar = (og) rc1.s(tnVarA, lf2Var, fk0Var.b(), t61.i(lf2Var), he0Var);
            ogVar.d = new gg2(yp1Var);
            yp1Var.b(ogVar.c, uqVar, he0Var, ((i2 << 6) & 896) | 48);
        } else {
            he0Var.R();
        }
        el1 el1VarR = he0Var.r();
        if (el1VarR != null) {
            el1VarR.d = new jm((byte) 12, i, yp1Var, uqVar);
        }
    }

    public static dp i(dp dpVar) {
        ig2 ig2Var = tx.l;
        if (wa2.k(dpVar.b, 12884901888L)) {
            fo1 fo1Var = (fo1) dpVar;
            ig2 ig2Var2 = fo1Var.d;
            if (!q(ig2Var2, ig2Var)) {
                return new fo1(fo1Var.a, fo1Var.h, ig2Var, M(o(b3.c.b, ig2Var2.a(), ig2Var.a()), fo1Var.i), fo1Var.k, fo1Var.n, fo1Var.e, fo1Var.f, fo1Var.g, -1);
            }
        }
        return dpVar;
    }

    public static final Object j(ml mlVar, gv gvVar) {
        zl zlVar = new zl(1, E(gvVar));
        zlVar.v();
        byte b2 = 0;
        zlVar.x(new aq0(mlVar, b2));
        mlVar.b(new bq0(zlVar, b2));
        return zlVar.u();
    }

    public static final Object k(ml mlVar, gv gvVar) {
        byte b2 = 1;
        zl zlVar = new zl(1, E(gvVar));
        zlVar.v();
        zlVar.x(new aq0(mlVar, b2));
        mlVar.b(new bq0(zlVar, b2));
        return zlVar.u();
    }

    public static final p01 l(p01 p01Var, long j, jw1 jw1Var) {
        return p01Var.c(new sg(j, jw1Var));
    }

    public static final Bundle m(ic1... ic1VarArr) {
        Bundle bundle = new Bundle(ic1VarArr.length);
        for (ic1 ic1Var : ic1VarArr) {
            String str = (String) ic1Var.f;
            Object obj = ic1Var.g;
            if (obj == null) {
                bundle.putString(str, null);
            } else if (obj instanceof Boolean) {
                bundle.putBoolean(str, ((Boolean) obj).booleanValue());
            } else if (obj instanceof Byte) {
                bundle.putByte(str, ((Number) obj).byteValue());
            } else if (obj instanceof Character) {
                bundle.putChar(str, ((Character) obj).charValue());
            } else if (obj instanceof Double) {
                bundle.putDouble(str, ((Number) obj).doubleValue());
            } else if (obj instanceof Float) {
                bundle.putFloat(str, ((Number) obj).floatValue());
            } else if (obj instanceof Integer) {
                bundle.putInt(str, ((Number) obj).intValue());
            } else if (obj instanceof Long) {
                bundle.putLong(str, ((Number) obj).longValue());
            } else if (obj instanceof Short) {
                bundle.putShort(str, ((Number) obj).shortValue());
            } else if (obj instanceof Bundle) {
                bundle.putBundle(str, (Bundle) obj);
            } else if (obj instanceof CharSequence) {
                bundle.putCharSequence(str, (CharSequence) obj);
            } else if (obj instanceof Parcelable) {
                bundle.putParcelable(str, (Parcelable) obj);
            } else if (obj instanceof boolean[]) {
                bundle.putBooleanArray(str, (boolean[]) obj);
            } else if (obj instanceof byte[]) {
                bundle.putByteArray(str, (byte[]) obj);
            } else if (obj instanceof char[]) {
                bundle.putCharArray(str, (char[]) obj);
            } else if (obj instanceof double[]) {
                bundle.putDoubleArray(str, (double[]) obj);
            } else if (obj instanceof float[]) {
                bundle.putFloatArray(str, (float[]) obj);
            } else if (obj instanceof int[]) {
                bundle.putIntArray(str, (int[]) obj);
            } else if (obj instanceof long[]) {
                bundle.putLongArray(str, (long[]) obj);
            } else if (obj instanceof short[]) {
                bundle.putShortArray(str, (short[]) obj);
            } else if (obj instanceof Object[]) {
                Class<?> componentType = obj.getClass().getComponentType();
                componentType.getClass();
                if (Parcelable.class.isAssignableFrom(componentType)) {
                    bundle.putParcelableArray(str, (Parcelable[]) obj);
                } else if (String.class.isAssignableFrom(componentType)) {
                    bundle.putStringArray(str, (String[]) obj);
                } else if (CharSequence.class.isAssignableFrom(componentType)) {
                    bundle.putCharSequenceArray(str, (CharSequence[]) obj);
                } else {
                    if (!Serializable.class.isAssignableFrom(componentType)) {
                        dk.l("Illegal value array type ", componentType.getCanonicalName(), " for key \"", str, "\"");
                        return null;
                    }
                    bundle.putSerializable(str, (Serializable) obj);
                }
            } else if (obj instanceof Serializable) {
                bundle.putSerializable(str, (Serializable) obj);
            } else if (obj instanceof IBinder) {
                bundle.putBinder(str, (IBinder) obj);
            } else if (obj instanceof Size) {
                bundle.putSize(str, (Size) obj);
            } else {
                if (!(obj instanceof SizeF)) {
                    dk.l("Illegal value type ", obj.getClass().getCanonicalName(), " for key \"", str, "\"");
                    return null;
                }
                bundle.putSizeF(str, (SizeF) obj);
            }
        }
        return bundle;
    }

    public static final void n(rw rwVar, s01 s01Var) {
        mn0 mn0Var = (mn0) rwVar.k().u(o3.V);
        if (mn0Var != null) {
            mn0Var.d(s01Var);
        } else {
            dk.h(rwVar, "Scope cannot be cancelled because it does not have a job: ");
        }
    }

    public static final float[] o(float[] fArr, float[] fArr2, float[] fArr3) {
        N(fArr, fArr2);
        N(fArr, fArr3);
        float[] fArr4 = {fArr3[0] / fArr2[0], fArr3[1] / fArr2[1], fArr3[2] / fArr2[2]};
        float[] fArrF = F(fArr);
        float f2 = fArr4[0];
        float f3 = fArr[0] * f2;
        float f4 = fArr4[1];
        float f5 = fArr[1] * f4;
        float f6 = fArr4[2];
        return M(fArrF, new float[]{f3, f5, fArr[2] * f6, fArr[3] * f2, fArr[4] * f4, fArr[5] * f6, f2 * fArr[6], f4 * fArr[7], f6 * fArr[8]});
    }

    public static final void p(ox1 ox1Var, ArrayList arrayList, int i) {
        boolean zL = ox1Var.l(i);
        int[] iArr = ox1Var.b;
        if (zL) {
            arrayList.add(ox1Var.n(i));
            return;
        }
        int i2 = iArr[(i * 5) + 3] + i;
        for (int i3 = i + 1; i3 < i2; i3 += iArr[(i3 * 5) + 3]) {
            p(ox1Var, arrayList, i3);
        }
    }

    public static final boolean q(ig2 ig2Var, ig2 ig2Var2) {
        if (ig2Var == ig2Var2) {
            return true;
        }
        return Math.abs(ig2Var.a - ig2Var2.a) < 0.001f && Math.abs(ig2Var.b - ig2Var2.b) < 0.001f;
    }

    public static final Object r(od0 od0Var, gv gvVar) {
        lr1 lr1Var = new lr1(gvVar, gvVar.f());
        return t61.n(lr1Var, lr1Var, od0Var);
    }

    public static final vt s(dp dpVar, dp dpVar2) {
        if (dpVar == dpVar2) {
            return new tt(dpVar, dpVar, 1);
        }
        return (wa2.k(dpVar.b, 12884901888L) && wa2.k(dpVar2.b, 12884901888L)) ? new ut((fo1) dpVar, (fo1) dpVar2) : new vt(dpVar, dpVar2, 0);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static gv t(gv gvVar, gv gvVar2, od0 od0Var) {
        od0Var.getClass();
        if (od0Var instanceof vg) {
            return ((vg) od0Var).p(gvVar2, gvVar);
        }
        iw iwVarF = gvVar2.f();
        return iwVarF == r50.f ? new um0(gvVar2, gvVar, od0Var) : new vm0(gvVar2, iwVarF, od0Var, gvVar);
    }

    public static final int u(char c2) {
        if ('0' <= c2 && c2 < ':') {
            return c2 - '0';
        }
        if ('a' <= c2 && c2 < 'g') {
            return c2 - 'W';
        }
        if ('A' <= c2 && c2 < 'G') {
            return c2 - '7';
        }
        throw new IllegalArgumentException("Unexpected hex digit: " + c2);
    }

    public static final float v(float[] fArr, int i, float[] fArr2, int i2) {
        int i3 = i * 4;
        return (fArr[i3 + 3] * fArr2[12 + i2]) + (fArr[i3 + 2] * fArr2[8 + i2]) + (fArr[i3 + 1] * fArr2[4 + i2]) + (fArr[i3] * fArr2[i2]);
    }

    public static final void w(w30 w30Var, bf0 bf0Var) {
        boolean z;
        float f2;
        fm fmVarH = w30Var.C().h();
        bf0 bf0Var2 = (bf0) w30Var.C().h;
        df0 df0Var = bf0Var.a;
        if (bf0Var.s) {
            return;
        }
        bf0Var.a();
        if (!df0Var.H()) {
            try {
                bf0Var.a.w(bf0Var.b, bf0Var.c, bf0Var, bf0Var.e);
            } catch (Throwable unused) {
            }
        }
        boolean z2 = df0Var.G() > 0.0f;
        if (z2) {
            fmVarH.r();
        }
        Canvas canvasA = g4.a(fmVarH);
        boolean zIsHardwareAccelerated = canvasA.isHardwareAccelerated();
        if (!zIsHardwareAccelerated) {
            long j = bf0Var.t;
            float f3 = (int) (j >> 32);
            float f4 = (int) (j & 4294967295L);
            long j2 = bf0Var.u;
            float f5 = ((int) (j2 >> 32)) + f3;
            float f6 = ((int) (j2 & 4294967295L)) + f4;
            float fA = df0Var.a();
            ii iiVarX = df0Var.x();
            int iK = df0Var.K();
            if (fA < 1.0f || iK != 3 || iiVarX != null || df0Var.u() == 1) {
                s7 s7VarH = bf0Var.p;
                if (s7VarH == null) {
                    s7VarH = d91.h();
                    bf0Var.p = s7VarH;
                }
                s7VarH.e(fA);
                s7VarH.f(iK);
                s7VarH.h(iiVarX);
                canvasA = canvasA;
                f2 = f3;
                canvasA.saveLayer(f2, f4, f5, f6, (Paint) s7VarH.c);
            } else {
                canvasA.save();
                canvasA = canvasA;
                f2 = f3;
            }
            canvasA.translate(f2, f4);
            canvasA.concat(df0Var.C());
        }
        boolean z3 = !zIsHardwareAccelerated && bf0Var.w;
        if (z3) {
            fmVarH.l();
            za1 za1VarD = bf0Var.d();
            if (za1VarD instanceof xa1) {
                fm.k(fmVarH, ((xa1) za1VarD).a);
            } else if (za1VarD instanceof ya1) {
                a8 a8VarA = bf0Var.m;
                if (a8VarA != null) {
                    a8VarA.a.rewind();
                } else {
                    a8VarA = c8.a();
                    bf0Var.m = a8VarA;
                }
                a8.b(a8VarA, ((ya1) za1VarD).a);
                fmVarH.s(a8VarA);
            } else {
                if (!(za1VarD instanceof wa1)) {
                    dk.n();
                    return;
                }
                fmVarH.s(((wa1) za1VarD).a);
            }
        }
        if (bf0Var2 != null) {
            nn nnVar = bf0Var2.r;
            if (!nnVar.a) {
                jk0.a("Only add dependencies during a tracking");
            }
            y21 y21Var = (y21) nnVar.d;
            if (y21Var != null) {
                y21Var.a(bf0Var);
            } else if (((bf0) nnVar.b) != null) {
                y21 y21Var2 = jr1.a;
                y21 y21Var3 = new y21();
                bf0 bf0Var3 = (bf0) nnVar.b;
                bf0Var3.getClass();
                y21Var3.a(bf0Var3);
                y21Var3.a(bf0Var);
                nnVar.d = y21Var3;
                nnVar.b = null;
            } else {
                nnVar.b = bf0Var;
            }
            y21 y21Var4 = (y21) nnVar.e;
            if (y21Var4 != null) {
                z = !y21Var4.l(bf0Var);
            } else if (((bf0) nnVar.c) != bf0Var) {
                z = true;
            } else {
                nnVar.c = null;
                z = false;
            }
            if (z) {
                bf0Var.q++;
            }
        }
        if (((f4) fmVarH).a.isHardwareAccelerated()) {
            df0Var.s(fmVarH);
        } else {
            hm hmVar = bf0Var.o;
            if (hmVar == null) {
                hmVar = new hm();
                bf0Var.o = hmVar;
            }
            ke keVar = hmVar.g;
            yz yzVar = bf0Var.b;
            mq0 mq0Var = bf0Var.c;
            long jG = wa2.G(bf0Var.u);
            gm gmVar = ((hm) keVar.i).f;
            yz yzVar2 = gmVar.a;
            mq0 mq0Var2 = gmVar.b;
            fm fmVarH2 = keVar.h();
            long jQ = keVar.q();
            bf0 bf0Var4 = (bf0) keVar.h;
            keVar.B(yzVar);
            keVar.C(mq0Var);
            keVar.A(fmVarH);
            keVar.D(jG);
            keVar.h = bf0Var;
            fmVarH.l();
            try {
                bf0Var.c(hmVar);
                fmVarH.i();
                keVar.B(yzVar2);
                keVar.C(mq0Var2);
                keVar.A(fmVarH2);
                keVar.D(jQ);
                keVar.h = bf0Var4;
            } catch (Throwable th) {
                fmVarH.i();
                keVar.B(yzVar2);
                keVar.C(mq0Var2);
                keVar.A(fmVarH2);
                keVar.D(jQ);
                keVar.h = bf0Var4;
                throw th;
            }
        }
        if (z3) {
            fmVarH.i();
        }
        if (z2) {
            fmVarH.n();
        }
        if (zIsHardwareAccelerated) {
            return;
        }
        canvasA.restore();
    }

    public static final float x(float f2) {
        float fIntBitsToFloat = Float.intBitsToFloat(((int) ((((long) Float.floatToRawIntBits(f2)) & 8589934591L) / 3)) + 709952852);
        float f3 = fIntBitsToFloat - ((fIntBitsToFloat - (f2 / (fIntBitsToFloat * fIntBitsToFloat))) * 0.33333334f);
        return f3 - ((f3 - (f2 / (f3 * f3))) * 0.33333334f);
    }

    public static final int y(int i, List list) {
        int size = list.size() - 1;
        int i2 = 0;
        while (i2 <= size) {
            int i3 = (i2 + size) >>> 1;
            int iJ = sm.j(((bn0) list.get(i3)).b, i);
            if (iJ < 0) {
                i2 = i3 + 1;
            } else {
                if (iJ <= 0) {
                    return i3;
                }
                size = i3 - 1;
            }
        }
        return -(i2 + 1);
    }

    public static final d21 z(wu1 wu1Var, kd0 kd0Var) {
        Trace.beginSection("getAllUncoveredSemanticsNodesToIntObjectMap");
        try {
            tu1 tu1VarA = wu1Var.a();
            dr0 dr0Var = tu1VarA.c;
            if (dr0Var.I() && dr0Var.H()) {
                rl1 rl1VarG = tu1VarA.g();
                d21 d21Var = new d21(48);
                gh1 gh1Var = new gh1((byte) 5);
                gh1Var.r(to1.S(rl1VarG));
                C(kd0Var, d21Var, new gh1((byte) 5), gh1Var, tu1VarA, tu1VarA);
                return d21Var;
            }
            d21 d21Var2 = wl0.a;
            d21Var2.getClass();
            return d21Var2;
        } finally {
            Trace.endSection();
        }
    }
}
