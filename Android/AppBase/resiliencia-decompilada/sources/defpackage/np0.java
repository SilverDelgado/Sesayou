package defpackage;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ActivityInfo;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.content.pm.ProviderInfo;
import android.content.pm.ResolveInfo;
import android.content.pm.Signature;
import android.graphics.Matrix;
import android.os.Build;
import android.os.Bundle;
import android.util.Log;
import android.view.DragEvent;
import android.view.KeyEvent;
import androidx.compose.ui.input.pointer.PointerInputEventHandler;
import java.io.ByteArrayOutputStream;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.lang.reflect.InvocationTargetException;
import java.nio.channels.ReadableByteChannel;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicReference;
import java.util.zip.DataFormatException;
import java.util.zip.Deflater;
import java.util.zip.DeflaterOutputStream;
import java.util.zip.Inflater;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public abstract class np0 {
    public static final l50 j;
    public static final l50 k;
    public static final l50 l;
    public static final l50 m;
    public static final l50 n;
    public static final an a = new an();
    public static final sw b = sw.f;
    public static final bp c = bp.k;
    public static final bp d = bp.h;
    public static final float e = 0.1f;
    public static final bp f = bp.i;
    public static final float g = 0.38f;
    public static final float h = 1.0f;
    public static final bp i = bp.g;
    public static final o50 o = new o50(false);
    public static final o50 p = new o50(true);
    public static final wg q = new wg(29);
    public static final StackTraceElement[] r = new StackTraceElement[0];
    public static final ho1 s = new ho1();
    public static final Object t = new Object();
    public static final Object u = new Object();

    static {
        byte b2 = 1;
        j = new l50("COMPLETING_ALREADY", b2);
        k = new l50("COMPLETING_WAITING_CHILDREN", b2);
        l = new l50("COMPLETING_RETRY", b2);
        m = new l50("TOO_LATE_TO_CANCEL", b2);
        n = new l50("SEALED", b2);
    }

    public static float A(float f2, float[] fArr, float[] fArr2) {
        float f3;
        float f4;
        float f5;
        float f6;
        float fAbs = Math.abs(f2);
        float fSignum = Math.signum(f2);
        int iBinarySearch = Arrays.binarySearch(fArr, fAbs);
        if (iBinarySearch >= 0) {
            return fSignum * fArr2[iBinarySearch];
        }
        int i2 = -(iBinarySearch + 1);
        int i3 = i2 - 1;
        if (i3 >= fArr.length - 1) {
            float f7 = fArr[fArr.length - 1];
            float f8 = fArr2[fArr.length - 1];
            if (f7 == 0.0f) {
                return 0.0f;
            }
            return (f8 / f7) * f2;
        }
        if (i3 == -1) {
            float f9 = fArr[0];
            f5 = fArr2[0];
            f6 = f9;
            f4 = 0.0f;
            f3 = 0.0f;
        } else {
            float f10 = fArr[i3];
            float f11 = fArr[i2];
            f3 = fArr2[i3];
            f4 = f10;
            f5 = fArr2[i2];
            f6 = f11;
        }
        return (((f5 - f3) * Math.max(0.0f, Math.min(1.0f, f4 == f6 ? 0.0f : (fAbs - f4) / (f6 - f4)))) + f3) * fSignum;
    }

    public static final void B(bu0 bu0Var, i62 i62Var, z71 z71Var) {
        ux1 ux1VarJ = ib1.j();
        kd0 kd0VarE = ux1VarJ != null ? ux1VarJ.e() : null;
        ux1 ux1VarL = ib1.l(ux1VarJ);
        try {
            x62 x62VarD = bu0Var.d();
            if (x62VarD == null) {
                return;
            }
            r62 r62Var = bu0Var.e;
            if (r62Var == null) {
                return;
            }
            lq0 lq0VarC = bu0Var.c();
            if (lq0VarC == null) {
                return;
            }
            ec1.p(i62Var, bu0Var.a, x62VarD.a, lq0VarC, r62Var, bu0Var.b(), z71Var);
        } finally {
            ib1.s(ux1VarJ, ux1VarL, kd0VarE);
        }
    }

    public static gg0 C(String... strArr) {
        if (strArr.length % 2 != 0) {
            dk.i("Expected alternating header names and values");
            return null;
        }
        String[] strArr2 = (String[]) strArr.clone();
        int length = strArr2.length;
        int i2 = 0;
        for (int i3 = 0; i3 < length; i3++) {
            String str = strArr2[i3];
            if (str == null) {
                dk.i("Headers cannot be null");
                return null;
            }
            strArr2[i3] = p02.W(str).toString();
        }
        int iH = oa1.h(0, strArr2.length - 1, 2);
        if (iH >= 0) {
            while (true) {
                String str2 = strArr2[i2];
                String str3 = strArr2[i2 + 1];
                j(str2);
                k(str3, str2);
                if (i2 == iH) {
                    break;
                }
                i2 += 2;
            }
        }
        return new gg0(strArr2);
    }

    public static final Object F(Object obj, Object obj2) {
        if (obj == null) {
            return obj2;
        }
        if (obj instanceof ArrayList) {
            ((ArrayList) obj).add(obj2);
            return obj;
        }
        ArrayList arrayList = new ArrayList(4);
        arrayList.add(obj);
        arrayList.add(obj2);
        return arrayList;
    }

    public static byte[] G(InputStream inputStream, int i2) throws IOException {
        byte[] bArr = new byte[i2];
        int i3 = 0;
        while (i3 < i2) {
            int i4 = inputStream.read(bArr, i3, i2 - i3);
            if (i4 < 0) {
                dk.t(hz1.k("Not enough bytes to read: ", i2));
                return null;
            }
            i3 += i4;
        }
        return bArr;
    }

    public static byte[] H(FileInputStream fileInputStream, int i2, int i3) {
        Inflater inflater = new Inflater();
        try {
            byte[] bArr = new byte[i3];
            byte[] bArr2 = new byte[2048];
            int i4 = 0;
            int iInflate = 0;
            while (!inflater.finished() && !inflater.needsDictionary() && i4 < i2) {
                int i5 = fileInputStream.read(bArr2);
                if (i5 < 0) {
                    throw new IllegalStateException("Invalid zip data. Stream ended after $totalBytesRead bytes. Expected " + i2 + " bytes");
                }
                inflater.setInput(bArr2, 0, i5);
                try {
                    iInflate += inflater.inflate(bArr, iInflate, i3 - iInflate);
                    i4 += i5;
                } catch (DataFormatException e2) {
                    throw new IllegalStateException(e2.getMessage());
                }
            }
            if (i4 == i2) {
                if (!inflater.finished()) {
                    throw new IllegalStateException("Inflater did not finish");
                }
                inflater.end();
                return bArr;
            }
            throw new IllegalStateException("Didn't read enough bytes during decompression. expected=" + i2 + " actual=" + i4);
        } catch (Throwable th) {
            inflater.end();
            throw th;
        }
    }

    public static long I(InputStream inputStream, int i2) throws IOException {
        byte[] bArrG = G(inputStream, i2);
        long j2 = 0;
        for (int i3 = 0; i3 < i2; i3++) {
            j2 += ((long) (bArrG[i3] & 255)) << (i3 * 8);
        }
        return j2;
    }

    public static final void J(Matrix matrix, float[] fArr) {
        float f2 = fArr[0];
        float f3 = fArr[1];
        float f4 = fArr[2];
        float f5 = fArr[3];
        float f6 = fArr[4];
        float f7 = fArr[5];
        float f8 = fArr[6];
        float f9 = fArr[7];
        float f10 = fArr[8];
        float f11 = fArr[12];
        float f12 = fArr[13];
        float f13 = fArr[15];
        fArr[0] = f2;
        fArr[1] = f6;
        fArr[2] = f11;
        fArr[3] = f3;
        fArr[4] = f7;
        fArr[5] = f12;
        fArr[6] = f5;
        fArr[7] = f9;
        fArr[8] = f13;
        matrix.setValues(fArr);
        fArr[0] = f2;
        fArr[1] = f3;
        fArr[2] = f4;
        fArr[3] = f5;
        fArr[4] = f6;
        fArr[5] = f7;
        fArr[6] = f8;
        fArr[7] = f9;
        fArr[8] = f10;
    }

    public static final void K(Matrix matrix, float[] fArr) {
        matrix.getValues(fArr);
        float f2 = fArr[0];
        float f3 = fArr[1];
        float f4 = fArr[2];
        float f5 = fArr[3];
        float f6 = fArr[4];
        float f7 = fArr[5];
        float f8 = fArr[6];
        float f9 = fArr[7];
        float f10 = fArr[8];
        fArr[0] = f2;
        fArr[1] = f5;
        fArr[2] = 0.0f;
        fArr[3] = f8;
        fArr[4] = f3;
        fArr[5] = f6;
        fArr[6] = 0.0f;
        fArr[7] = f9;
        fArr[8] = 0.0f;
        fArr[9] = 0.0f;
        fArr[10] = 1.0f;
        fArr[11] = 0.0f;
        fArr[12] = f4;
        fArr[13] = f7;
        fArr[14] = 0.0f;
        fArr[15] = f10;
    }

    public static final void L(n62 n62Var, bu0 bu0Var, i62 i62Var, wi0 wi0Var, z71 z71Var) {
        sk0 sk0Var = bu0Var.d;
        rv rvVar = bu0Var.v;
        rv rvVar2 = bu0Var.w;
        yl1 yl1Var = new yl1();
        ia iaVar = new ia((Object) sk0Var, (Object) rvVar, (Object) yl1Var, (byte) 11);
        sg1 sg1Var = n62Var.a;
        sg1Var.b(i62Var, wi0Var, iaVar, rvVar2);
        r62 r62Var = new r62(n62Var, sg1Var);
        n62Var.b.set(r62Var);
        yl1Var.f = r62Var;
        bu0Var.e = r62Var;
        B(bu0Var, i62Var, z71Var);
    }

    public static final int M(int i2, int i3) {
        if (i2 == Integer.MAX_VALUE) {
            return i2;
        }
        int i4 = i2 - i3;
        if (i4 < 0) {
            return 0;
        }
        return i4;
    }

    public static final y50 N(r92 r92Var, kd0 kd0Var, Object obj, he0 he0Var) {
        he0Var.S(-422486745, 0, r92Var, null);
        boolean zG = r92Var.g();
        wr wrVar = r92Var.a;
        y50 y50Var = y50.f;
        y50 y50Var2 = y50.h;
        y50 y50Var3 = y50.g;
        if (zG) {
            he0Var.W(-212166497);
            he0Var.p(false);
            if (((Boolean) kd0Var.k(obj)).booleanValue()) {
                y50Var = y50Var3;
            } else if (((Boolean) kd0Var.k(wrVar.f())).booleanValue()) {
                y50Var = y50Var2;
            }
        } else {
            he0Var.W(-211892364);
            Object objL = he0Var.L();
            if (objL == fs.a) {
                objL = u71.m(Boolean.FALSE);
                he0Var.g0(objL);
            }
            d31 d31Var = (d31) objL;
            if (((Boolean) kd0Var.k(wrVar.f())).booleanValue()) {
                d31Var.setValue(Boolean.TRUE);
            }
            if (((Boolean) kd0Var.k(obj)).booleanValue()) {
                y50Var = y50Var3;
            } else if (((Boolean) d31Var.getValue()).booleanValue()) {
                y50Var = y50Var2;
            }
            he0Var.p(false);
        }
        he0Var.p(false);
        return y50Var;
    }

    public static final void O(tn tnVar, String str) {
        String strL;
        String str2 = "in the polymorphic scope of '" + tnVar.c() + '\'';
        if (str == null) {
            strL = hz1.l("Class discriminator was missing and no default serializers were registered ", str2, '.');
        } else {
            strL = "Serializer for subclass '" + str + "' is not found " + str2 + ".\nCheck if class with serial name '" + str + "' exists and serializer is registered in a corresponding SerializersModule.\nTo be registered automatically, class '" + str + "' has to be '@Serializable', and the base class '" + tnVar.c() + "' has to be sealed and '@Serializable'.";
        }
        throw new wv1(strL);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v0, types: [ok1, wr] */
    /* JADX WARN: Type inference failed for: r9v0, types: [java.lang.Integer] */
    /* JADX WARN: Type inference failed for: r9v1, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r9v3 */
    /* JADX WARN: Type inference failed for: r9v4 */
    /* JADX WARN: Type inference failed for: r9v5 */
    public static final ArrayList P(ox1 ox1Var, int i2, Integer num) {
        ?? ok1Var = new ok1(ox1Var);
        i2 = ox1Var.q(i2);
        be0 be0VarA = ox1Var.a(i2);
        while (i2 >= 0) {
            ok1Var.g(ox1Var.i(i2), ox1Var.k(i2) ? ox1Var.p(ox1Var.b, i2) : fs.a, ox1Var.a.f(i2), num);
            if (i2 >= 0) {
                be0 be0Var = be0VarA;
                be0VarA = ox1Var.a(i2);
                i2 = ox1Var.q(i2);
                num = be0Var;
            } else {
                num = be0VarA;
            }
        }
        return (ArrayList) ok1Var.a;
    }

    public static final Object Q(Object obj) {
        bj0 bj0Var = obj instanceof bj0 ? (bj0) obj : null;
        return bj0Var != null ? bj0Var.a : obj;
    }

    public static void R(OutputStream outputStream, long j2, int i2) throws IOException {
        byte[] bArr = new byte[i2];
        for (int i3 = 0; i3 < i2; i3++) {
            bArr[i3] = (byte) ((j2 >> (i3 * 8)) & 255);
        }
        outputStream.write(bArr);
    }

    public static void S(ByteArrayOutputStream byteArrayOutputStream, int i2) throws IOException {
        R(byteArrayOutputStream, i2, 2);
    }

    /* JADX WARN: Code duplicated, block: B:140:0x02c1  */
    /* JADX WARN: Code duplicated, block: B:149:0x02ea  */
    /* JADX WARN: Code duplicated, block: B:151:0x02f0  */
    /* JADX WARN: Code duplicated, block: B:153:0x0302  */
    /* JADX WARN: Code duplicated, block: B:156:0x0308  */
    /* JADX WARN: Code duplicated, block: B:159:0x030e  */
    /* JADX WARN: Code duplicated, block: B:163:0x0315  */
    /* JADX WARN: Code duplicated, block: B:171:0x036f  */
    /* JADX WARN: Code duplicated, block: B:178:0x037b  */
    /* JADX WARN: Code duplicated, block: B:180:0x037e  */
    /* JADX WARN: Code duplicated, block: B:182:0x038a  */
    /* JADX WARN: Code duplicated, block: B:184:0x03a0  */
    /* JADX WARN: Code duplicated, block: B:186:0x03ae  */
    /* JADX WARN: Code duplicated, block: B:188:0x03ba  */
    /* JADX WARN: Code duplicated, block: B:190:0x03ce  */
    /* JADX WARN: Code duplicated, block: B:192:0x03db  */
    /* JADX WARN: Code duplicated, block: B:193:0x03f0  */
    /* JADX WARN: Code duplicated, block: B:199:0x0425  */
    /* JADX WARN: Code duplicated, block: B:203:0x0455  */
    /* JADX WARN: Code duplicated, block: B:206:0x0490  */
    /* JADX WARN: Code duplicated, block: B:209:0x04b6  */
    /* JADX WARN: Code duplicated, block: B:210:0x04ba  */
    public static final void a(r92 r92Var, kd0 kd0Var, p01 p01Var, h60 h60Var, d70 d70Var, od0 od0Var, uq uqVar, he0 he0Var, int i2) {
        uq uqVar2;
        h60 h60Var2;
        boolean zF;
        Object objL;
        d31 d31Var;
        s92 s92Var;
        s92 s92Var2;
        h70 h70Var;
        gr1 gr1Var;
        boolean z;
        d70 d70Var2;
        s92 s92Var3;
        va2 va2Var;
        boolean z2;
        boolean z3;
        m92 m92Var;
        boolean z4;
        m92 m92Var2;
        m92 m92VarB;
        boolean zH;
        Object objL2;
        h60 h60Var3;
        d70 d70Var3;
        boolean zG;
        Object objL3;
        Object objL4;
        zc0 zc0Var;
        boolean z5;
        Object objL5;
        Object objL6;
        he0Var.X(1912839215);
        int i3 = i2 | (he0Var.f(r92Var) ? 4 : 2) | (he0Var.h(kd0Var) ? 32 : 16) | (he0Var.f(p01Var) ? 256 : 128) | (he0Var.f(h60Var) ? 2048 : 1024) | (he0Var.f(d70Var) ? 16384 : 8192) | (he0Var.h(od0Var) ? 131072 : 65536) | 1572864;
        if (he0Var.O(i3 & 1, (4793491 & i3) != 4793490)) {
            jd1 jd1Var = r92Var.d;
            wr wrVar = r92Var.a;
            if (((Boolean) kd0Var.k(jd1Var.getValue())).booleanValue() || ((Boolean) kd0Var.k(wrVar.f())).booleanValue() || r92Var.g() || r92Var.d()) {
                he0Var.W(-232413539);
                int i4 = i3 & 14;
                int i5 = i4 | 48;
                int i6 = i5 & 14;
                boolean z6 = ((i6 ^ 6) > 4 && he0Var.f(r92Var)) || (i5 & 6) == 4;
                Object objL7 = he0Var.L();
                wg wgVar = fs.a;
                if (z6 || objL7 == wgVar) {
                    objL7 = wrVar.f();
                    he0Var.g0(objL7);
                }
                if (r92Var.g()) {
                    objL7 = wrVar.f();
                }
                he0Var.W(1844425648);
                y50 y50VarN = N(r92Var, kd0Var, objL7, he0Var);
                he0Var.p(false);
                Object value = r92Var.d.getValue();
                he0Var.W(1844425648);
                y50 y50VarN2 = N(r92Var, kd0Var, value, he0Var);
                he0Var.p(false);
                int i7 = i6 | 3072;
                xq1 xq1Var = w92.a;
                int i8 = (i7 & 14) ^ 6;
                boolean z7 = (i8 > 4 && he0Var.f(r92Var)) || (i7 & 6) == 4;
                Object objL8 = he0Var.L();
                if (z7 || objL8 == wgVar) {
                    objL8 = new r92(new e31(y50VarN), r92Var, r92Var.c.concat(" > EnterExitTransition"));
                    he0Var.g0(objL8);
                }
                r92 r92Var2 = (r92) objL8;
                boolean zF2 = ((i8 > 4 && he0Var.f(r92Var)) || (i7 & 6) == 4) | he0Var.f(r92Var2);
                Object objL9 = he0Var.L();
                if (zF2 || objL9 == wgVar) {
                    objL9 = new u92(r92Var, r92Var2, (byte) 0);
                    he0Var.g0(objL9);
                }
                qk.c(r92Var2, (kd0) objL9, he0Var);
                if (r92Var.g()) {
                    r92Var2.k(y50VarN, y50VarN2);
                } else {
                    r92Var2.p(y50VarN2);
                    r92Var2.k.setValue(Boolean.FALSE);
                }
                Object objQ = u71.q(od0Var, he0Var);
                wr wrVar2 = r92Var2.a;
                wr wrVar3 = r92Var2.a;
                jd1 jd1Var2 = r92Var2.d;
                Object objG = od0Var.g(wrVar2.f(), jd1Var2.getValue());
                boolean zF3 = he0Var.f(r92Var2) | he0Var.f(objQ);
                Object objL10 = he0Var.L();
                gv gvVar = null;
                if (zF3 || objL10 == wgVar) {
                    objL10 = new k(r92Var2, objQ, gvVar, (byte) 1);
                    he0Var.g0(objL10);
                }
                od0 od0Var2 = (od0) objL10;
                Object objL11 = he0Var.L();
                if (objL11 == wgVar) {
                    objL11 = u71.m(objG);
                    he0Var.g0(objL11);
                }
                d31 d31Var2 = (d31) objL11;
                boolean zH2 = he0Var.h(od0Var2);
                Object objL12 = he0Var.L();
                if (zH2 || objL12 == wgVar) {
                    objL12 = new ky1(od0Var2, d31Var2, gvVar, (byte) 0);
                    he0Var.g0(objL12);
                }
                qk.e((od0) objL12, he0Var, nc2.a);
                Object objF = wrVar3.f();
                y50 y50Var = y50.h;
                if (objF == y50Var && jd1Var2.getValue() == y50Var && ((Boolean) d31Var2.getValue()).booleanValue()) {
                    he0Var.W(-272333293);
                    z5 = false;
                    he0Var.p(false);
                    uqVar2 = uqVar;
                } else {
                    he0Var.W(-231383533);
                    boolean z8 = i4 == 4;
                    Object objL13 = he0Var.L();
                    if (z8 || objL13 == wgVar) {
                        objL13 = new ib();
                        he0Var.g0(objL13);
                    }
                    ib ibVar = (ib) objL13;
                    va2 va2Var2 = d60.a;
                    Object objL14 = he0Var.L();
                    if (objL14 == wgVar) {
                        objL14 = ws.l;
                        he0Var.g0(objL14);
                    }
                    zc0 zc0Var2 = (zc0) objL14;
                    boolean zF4 = he0Var.f(r92Var2);
                    Object objL15 = he0Var.L();
                    if (zF4 || objL15 == wgVar) {
                        objL15 = u71.m(h60Var);
                        he0Var.g0(objL15);
                    }
                    d31 d31Var3 = (d31) objL15;
                    Object objF2 = wrVar3.f();
                    Object value2 = jd1Var2.getValue();
                    y50 y50Var2 = y50.g;
                    if (objF2 != value2 || wrVar3.f() != y50Var2) {
                        if (jd1Var2.getValue() == y50Var2) {
                            s92 s92Var4 = ((h60) d31Var3.getValue()).a;
                            s92 s92Var5 = h60Var.a;
                            h70 h70Var2 = s92Var5.a;
                            if (h70Var2 == null) {
                                h70Var2 = s92Var4.a;
                            }
                            gr1 gr1Var2 = s92Var5.b;
                            if (gr1Var2 == null) {
                                gr1Var2 = s92Var4.b;
                            }
                            Map map = s92Var4.d;
                            Map map2 = s92Var5.d;
                            map.getClass();
                            map2.getClass();
                            LinkedHashMap linkedHashMap = new LinkedHashMap(map);
                            linkedHashMap.putAll(map2);
                            d31Var3.setValue(new h60(new s92(h70Var2, gr1Var2, linkedHashMap, 32)));
                        }
                        h60Var2 = (h60) d31Var3.getValue();
                        zF = he0Var.f(r92Var2);
                        objL = he0Var.L();
                        if (zF || objL == wgVar) {
                            objL = u71.m(d70Var);
                            he0Var.g0(objL);
                        }
                        d31Var = (d31) objL;
                        if (wrVar3.f() == jd1Var2.getValue() || wrVar3.f() != y50Var2) {
                            if (jd1Var2.getValue() != y50Var2) {
                                s92Var = ((d70) d31Var.getValue()).a;
                                s92Var2 = d70Var.a;
                                h70Var = s92Var2.a;
                                if (h70Var == null) {
                                    h70Var = s92Var.a;
                                }
                                gr1Var = s92Var2.b;
                                if (gr1Var == null) {
                                    gr1Var = s92Var.b;
                                }
                                if (!s92Var2.c || s92Var.c) {
                                    z = true;
                                } else {
                                    z = false;
                                }
                                Map map3 = s92Var.d;
                                Map map4 = s92Var2.d;
                                map3.getClass();
                                map4.getClass();
                                LinkedHashMap linkedHashMap2 = new LinkedHashMap(map3);
                                linkedHashMap2.putAll(map4);
                                d31Var.setValue(new d70(new s92(h70Var, gr1Var, z, linkedHashMap2)));
                            }
                        } else if (r92Var2.g()) {
                            d31Var.setValue(d70Var);
                        } else {
                            d31Var.setValue(d70.b);
                        }
                        d70Var2 = (d70) d31Var.getValue();
                        s92Var3 = h60Var2.a;
                        s92 s92Var6 = d70Var2.a;
                        he0Var.W(133898448);
                        he0Var.p(false);
                        he0Var.W(134101063);
                        he0Var.p(false);
                        he0Var.W(134345095);
                        he0Var.p(false);
                        float[] fArr = fp.a;
                        he0Var.W(135150476);
                        he0Var.p(false);
                        va2Var = d91.s;
                        if (s92Var3.a == null || s92Var6.a != null) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        if (s92Var3.b == null || s92Var6.b != null) {
                            z3 = true;
                        } else {
                            z3 = false;
                        }
                        if (z2) {
                            he0Var.W(-703879421);
                            objL6 = he0Var.L();
                            if (objL6 == wgVar) {
                                objL6 = "Built-in alpha";
                                he0Var.g0("Built-in alpha");
                            }
                            m92 m92VarB2 = w92.b(r92Var2, va2Var, (String) objL6, he0Var, 384, 0);
                            he0Var.p(false);
                            m92Var = m92VarB2;
                        } else {
                            he0Var.W(-703709976);
                            he0Var.p(false);
                            m92Var = null;
                        }
                        if (z3) {
                            he0Var.W(-703642333);
                            objL5 = he0Var.L();
                            if (objL5 == wgVar) {
                                objL5 = "Built-in scale";
                                he0Var.g0("Built-in scale");
                            }
                            m92 m92VarB3 = w92.b(r92Var2, va2Var, (String) objL5, he0Var, 384, 0);
                            z4 = false;
                            he0Var.p(false);
                            m92Var2 = m92VarB3;
                        } else {
                            z4 = false;
                            he0Var.W(-703472888);
                            he0Var.p(false);
                            m92Var2 = null;
                        }
                        if (z3) {
                            he0Var.W(-703395232);
                            m92VarB = w92.b(r92Var2, d60.a, "TransformOriginInterruptionHandling", he0Var, 384, 0);
                            he0Var.p(z4);
                        } else {
                            he0Var.W(-703222904);
                            he0Var.p(z4);
                            m92VarB = null;
                        }
                        zH = he0Var.h(m92Var) | he0Var.f(h60Var2) | he0Var.f(d70Var2) | he0Var.h(m92Var2) | he0Var.f(r92Var2) | he0Var.h(m92VarB);
                        objL2 = he0Var.L();
                        if (!zH || objL2 == wgVar) {
                            objL2 = new a60(m92Var, m92Var2, r92Var2, h60Var2, d70Var2, m92VarB);
                            h60Var3 = h60Var2;
                            d70Var3 = d70Var2;
                            he0Var.g0(objL2);
                        } else {
                            h60Var3 = h60Var2;
                            d70Var3 = d70Var2;
                        }
                        a60 a60Var = (a60) objL2;
                        zG = he0Var.g(true) | he0Var.f(zc0Var2);
                        objL3 = he0Var.L();
                        if (zG || objL3 == wgVar) {
                            objL3 = new c60(zc0Var2, true);
                            he0Var.g0(objL3);
                        }
                        m01 m01Var = m01.a;
                        p01 p01VarC = yi.B(m01Var, (kd0) objL3).c(new z50(r92Var2, h60Var3, d70Var3, zc0Var2, a60Var)).c(m01Var);
                        he0Var.W(-7432681);
                        he0Var.p(false);
                        p01 p01VarC2 = p01Var.c(p01VarC.c(m01Var));
                        objL4 = he0Var.L();
                        if (objL4 == wgVar) {
                            objL4 = new eb(ibVar);
                            he0Var.g0(objL4);
                        }
                        eb ebVar = (eb) objL4;
                        int iHashCode = Long.hashCode(he0Var.T);
                        xe1 xe1VarL = he0Var.l();
                        p01 p01VarI = to1.I(he0Var, p01VarC2);
                        zr.d.getClass();
                        zc0Var = yr.b;
                        he0Var.Z();
                        if (he0Var.S) {
                            he0Var.k(zc0Var);
                        } else {
                            he0Var.j0();
                        }
                        dw1.z(yr.e, he0Var, ebVar);
                        dw1.z(yr.d, he0Var, xe1VarL);
                        dw1.p(he0Var, Integer.valueOf(iHashCode), yr.f);
                        dw1.w(he0Var, yr.g);
                        dw1.z(yr.c, he0Var, p01VarI);
                        uqVar2 = uqVar;
                        uqVar2.d(ibVar, he0Var, 48);
                        he0Var.p(true);
                        z5 = false;
                        he0Var.p(false);
                    } else if (r92Var2.g()) {
                        d31Var3.setValue(h60Var);
                    } else {
                        d31Var3.setValue(h60.b);
                    }
                    h60Var2 = (h60) d31Var3.getValue();
                    zF = he0Var.f(r92Var2);
                    objL = he0Var.L();
                    if (zF) {
                        objL = u71.m(d70Var);
                        he0Var.g0(objL);
                    } else {
                        objL = u71.m(d70Var);
                        he0Var.g0(objL);
                    }
                    d31Var = (d31) objL;
                    if (wrVar3.f() == jd1Var2.getValue()) {
                        if (jd1Var2.getValue() != y50Var2) {
                            s92Var = ((d70) d31Var.getValue()).a;
                            s92Var2 = d70Var.a;
                            h70Var = s92Var2.a;
                            if (h70Var == null) {
                                h70Var = s92Var.a;
                            }
                            gr1Var = s92Var2.b;
                            if (gr1Var == null) {
                                gr1Var = s92Var.b;
                            }
                            if (s92Var2.c) {
                                z = true;
                            } else {
                                z = true;
                            }
                            Map map5 = s92Var.d;
                            Map map6 = s92Var2.d;
                            map5.getClass();
                            map6.getClass();
                            LinkedHashMap linkedHashMap3 = new LinkedHashMap(map5);
                            linkedHashMap3.putAll(map6);
                            d31Var.setValue(new d70(new s92(h70Var, gr1Var, z, linkedHashMap3)));
                        }
                    } else if (jd1Var2.getValue() != y50Var2) {
                        s92Var = ((d70) d31Var.getValue()).a;
                        s92Var2 = d70Var.a;
                        h70Var = s92Var2.a;
                        if (h70Var == null) {
                            h70Var = s92Var.a;
                        }
                        gr1Var = s92Var2.b;
                        if (gr1Var == null) {
                            gr1Var = s92Var.b;
                        }
                        if (s92Var2.c) {
                            z = true;
                        } else {
                            z = true;
                        }
                        Map map7 = s92Var.d;
                        Map map8 = s92Var2.d;
                        map7.getClass();
                        map8.getClass();
                        LinkedHashMap linkedHashMap4 = new LinkedHashMap(map7);
                        linkedHashMap4.putAll(map8);
                        d31Var.setValue(new d70(new s92(h70Var, gr1Var, z, linkedHashMap4)));
                    }
                    d70Var2 = (d70) d31Var.getValue();
                    s92Var3 = h60Var2.a;
                    s92 s92Var7 = d70Var2.a;
                    he0Var.W(133898448);
                    he0Var.p(false);
                    he0Var.W(134101063);
                    he0Var.p(false);
                    he0Var.W(134345095);
                    he0Var.p(false);
                    float[] fArr2 = fp.a;
                    he0Var.W(135150476);
                    he0Var.p(false);
                    va2Var = d91.s;
                    if (s92Var3.a == null) {
                        z2 = true;
                    } else {
                        z2 = true;
                    }
                    if (s92Var3.b == null) {
                        z3 = true;
                    } else {
                        z3 = true;
                    }
                    if (z2) {
                        he0Var.W(-703879421);
                        objL6 = he0Var.L();
                        if (objL6 == wgVar) {
                            objL6 = "Built-in alpha";
                            he0Var.g0("Built-in alpha");
                        }
                        m92 m92VarB4 = w92.b(r92Var2, va2Var, (String) objL6, he0Var, 384, 0);
                        he0Var.p(false);
                        m92Var = m92VarB4;
                    } else {
                        he0Var.W(-703709976);
                        he0Var.p(false);
                        m92Var = null;
                    }
                    if (z3) {
                        he0Var.W(-703642333);
                        objL5 = he0Var.L();
                        if (objL5 == wgVar) {
                            objL5 = "Built-in scale";
                            he0Var.g0("Built-in scale");
                        }
                        m92 m92VarB5 = w92.b(r92Var2, va2Var, (String) objL5, he0Var, 384, 0);
                        z4 = false;
                        he0Var.p(false);
                        m92Var2 = m92VarB5;
                    } else {
                        z4 = false;
                        he0Var.W(-703472888);
                        he0Var.p(false);
                        m92Var2 = null;
                    }
                    if (z3) {
                        he0Var.W(-703395232);
                        m92VarB = w92.b(r92Var2, d60.a, "TransformOriginInterruptionHandling", he0Var, 384, 0);
                        he0Var.p(z4);
                    } else {
                        he0Var.W(-703222904);
                        he0Var.p(z4);
                        m92VarB = null;
                    }
                    zH = he0Var.h(m92Var) | he0Var.f(h60Var2) | he0Var.f(d70Var2) | he0Var.h(m92Var2) | he0Var.f(r92Var2) | he0Var.h(m92VarB);
                    objL2 = he0Var.L();
                    if (zH) {
                        objL2 = new a60(m92Var, m92Var2, r92Var2, h60Var2, d70Var2, m92VarB);
                        h60Var3 = h60Var2;
                        d70Var3 = d70Var2;
                        he0Var.g0(objL2);
                    } else {
                        objL2 = new a60(m92Var, m92Var2, r92Var2, h60Var2, d70Var2, m92VarB);
                        h60Var3 = h60Var2;
                        d70Var3 = d70Var2;
                        he0Var.g0(objL2);
                    }
                    a60 a60Var2 = (a60) objL2;
                    zG = he0Var.g(true) | he0Var.f(zc0Var2);
                    objL3 = he0Var.L();
                    if (zG) {
                        objL3 = new c60(zc0Var2, true);
                        he0Var.g0(objL3);
                    } else {
                        objL3 = new c60(zc0Var2, true);
                        he0Var.g0(objL3);
                    }
                    m01 m01Var2 = m01.a;
                    p01 p01VarC3 = yi.B(m01Var2, (kd0) objL3).c(new z50(r92Var2, h60Var3, d70Var3, zc0Var2, a60Var2)).c(m01Var2);
                    he0Var.W(-7432681);
                    he0Var.p(false);
                    p01 p01VarC4 = p01Var.c(p01VarC3.c(m01Var2));
                    objL4 = he0Var.L();
                    if (objL4 == wgVar) {
                        objL4 = new eb(ibVar);
                        he0Var.g0(objL4);
                    }
                    eb ebVar2 = (eb) objL4;
                    int iHashCode2 = Long.hashCode(he0Var.T);
                    xe1 xe1VarL2 = he0Var.l();
                    p01 p01VarI2 = to1.I(he0Var, p01VarC4);
                    zr.d.getClass();
                    zc0Var = yr.b;
                    he0Var.Z();
                    if (he0Var.S) {
                        he0Var.k(zc0Var);
                    } else {
                        he0Var.j0();
                    }
                    dw1.z(yr.e, he0Var, ebVar2);
                    dw1.z(yr.d, he0Var, xe1VarL2);
                    dw1.p(he0Var, Integer.valueOf(iHashCode2), yr.f);
                    dw1.w(he0Var, yr.g);
                    dw1.z(yr.c, he0Var, p01VarI2);
                    uqVar2 = uqVar;
                    uqVar2.d(ibVar, he0Var, 48);
                    he0Var.p(true);
                    z5 = false;
                    he0Var.p(false);
                }
                he0Var.p(z5);
            } else {
                he0Var.W(-272333293);
                he0Var.p(false);
                uqVar2 = uqVar;
            }
        } else {
            uqVar2 = uqVar;
            he0Var.R();
        }
        el1 el1VarR = he0Var.r();
        if (el1VarR != null) {
            el1VarR.d = new fb(r92Var, kd0Var, p01Var, h60Var, d70Var, od0Var, uqVar2, i2);
        }
    }

    public static final void b(p01 p01Var, kd0 kd0Var, he0 he0Var, int i2) {
        he0Var.X(-932836462);
        int i3 = (he0Var.f(p01Var) ? 4 : 2) | i2 | (he0Var.h(kd0Var) ? 32 : 16);
        byte b2 = 0;
        if (he0Var.O(i3 & 1, (i3 & 19) != 18)) {
            qa1.b(he0Var, yi.l(p01Var, kd0Var));
        } else {
            he0Var.R();
        }
        el1 el1VarR = he0Var.r();
        if (el1VarR != null) {
            el1VarR.d = new jm(b2, i2, p01Var, kd0Var);
        }
    }

    /* JADX WARN: Code duplicated, block: B:217:0x042b  */
    /* JADX WARN: Code duplicated, block: B:219:0x0436  */
    /* JADX WARN: Code duplicated, block: B:221:0x043e  */
    /* JADX WARN: Code duplicated, block: B:224:0x0454 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:228:0x045d  */
    /* JADX WARN: Code duplicated, block: B:231:0x0475  */
    /* JADX WARN: Code duplicated, block: B:234:0x0480  */
    /* JADX WARN: Code duplicated, block: B:237:0x0492  */
    /* JADX WARN: Code duplicated, block: B:239:0x0496  */
    /* JADX WARN: Code duplicated, block: B:242:0x04a2  */
    /* JADX WARN: Code duplicated, block: B:245:0x04b1  */
    /* JADX WARN: Code duplicated, block: B:248:0x04c0  */
    /* JADX WARN: Code duplicated, block: B:251:0x04d1  */
    /* JADX WARN: Code duplicated, block: B:254:0x0546  */
    /* JADX WARN: Code duplicated, block: B:255:0x054d  */
    /* JADX WARN: Code duplicated, block: B:257:0x0573 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:258:0x0575  */
    /* JADX WARN: Code duplicated, block: B:262:0x059f  */
    /* JADX WARN: Code duplicated, block: B:263:0x05a1  */
    /* JADX WARN: Code duplicated, block: B:266:0x05a9  */
    /* JADX WARN: Code duplicated, block: B:267:0x05ab  */
    /* JADX WARN: Code duplicated, block: B:270:0x05bc  */
    /* JADX WARN: Code duplicated, block: B:271:0x05bf  */
    /* JADX WARN: Code duplicated, block: B:274:0x05cb  */
    /* JADX WARN: Code duplicated, block: B:277:0x05d4  */
    /* JADX WARN: Code duplicated, block: B:278:0x05d9  */
    /* JADX WARN: Code duplicated, block: B:281:0x05e5 A[PHI: r15 r20 r27
  0x05e5: PHI (r15v15 wi0) = (r15v4 wi0), (r15v16 wi0) binds: [B:280:0x05e3, B:277:0x05d4] A[DONT_GENERATE, DONT_INLINE]
  0x05e5: PHI (r20v14 bu0) = (r20v8 bu0), (r20v16 bu0) binds: [B:280:0x05e3, B:277:0x05d4] A[DONT_GENERATE, DONT_INLINE]
  0x05e5: PHI (r27v8 boolean) = (r27v4 boolean), (r27v9 boolean) binds: [B:280:0x05e3, B:277:0x05d4] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:282:0x05e7  */
    /* JADX WARN: Code duplicated, block: B:285:0x0604 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:288:0x061a  */
    /* JADX WARN: Code duplicated, block: B:291:0x0672  */
    /* JADX WARN: Code duplicated, block: B:295:0x067c  */
    /* JADX WARN: Code duplicated, block: B:297:0x0682 A[PHI: r35
  0x0682: PHI (r35v7 bu0) = (r35v5 bu0), (r35v9 bu0) binds: [B:296:0x0680, B:294:0x0679] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:298:0x0684  */
    /* JADX WARN: Code duplicated, block: B:301:0x068d A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:304:0x069f  */
    /* JADX WARN: Code duplicated, block: B:307:0x06cc A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:308:0x06ce  */
    /* JADX WARN: Code duplicated, block: B:311:0x06f4  */
    /* JADX WARN: Code duplicated, block: B:312:0x06f6  */
    /* JADX WARN: Code duplicated, block: B:315:0x06fc  */
    /* JADX WARN: Code duplicated, block: B:316:0x06fe  */
    /* JADX WARN: Code duplicated, block: B:319:0x0710 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:320:0x0712  */
    /* JADX WARN: Code duplicated, block: B:325:0x072d  */
    /* JADX WARN: Code duplicated, block: B:326:0x0738  */
    /* JADX WARN: Code duplicated, block: B:329:0x0747 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:330:0x0749  */
    /* JADX WARN: Code duplicated, block: B:333:0x0772  */
    /* JADX WARN: Code duplicated, block: B:334:0x0774  */
    /* JADX WARN: Code duplicated, block: B:337:0x0781 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:338:0x0783  */
    /* JADX WARN: Code duplicated, block: B:341:0x079a  */
    /* JADX WARN: Code duplicated, block: B:342:0x079c  */
    /* JADX WARN: Code duplicated, block: B:345:0x07ad  */
    /* JADX WARN: Code duplicated, block: B:346:0x07af  */
    /* JADX WARN: Code duplicated, block: B:349:0x07bc A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:352:0x07c5  */
    /* JADX WARN: Code duplicated, block: B:355:0x07fa  */
    /* JADX WARN: Code duplicated, block: B:363:0x082f  */
    /* JADX WARN: Code duplicated, block: B:365:0x0832  */
    /* JADX WARN: Code duplicated, block: B:366:0x0846  */
    /* JADX WARN: Code duplicated, block: B:369:0x0852 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:370:0x0854  */
    /* JADX WARN: Code duplicated, block: B:373:0x086e  */
    /* JADX WARN: Code duplicated, block: B:374:0x0870  */
    /* JADX WARN: Code duplicated, block: B:377:0x0878  */
    /* JADX WARN: Code duplicated, block: B:379:0x087e  */
    /* JADX WARN: Code duplicated, block: B:385:0x088c A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:388:0x0891  */
    /* JADX WARN: Code duplicated, block: B:391:0x08ac  */
    /* JADX WARN: Code duplicated, block: B:393:0x08af  */
    /* JADX WARN: Code duplicated, block: B:397:0x08cb  */
    /* JADX WARN: Code duplicated, block: B:399:0x08cf  */
    /* JADX WARN: Code duplicated, block: B:403:0x08ed A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:404:0x08ef  */
    /* JADX WARN: Code duplicated, block: B:407:0x0921  */
    /* JADX WARN: Code duplicated, block: B:410:0x0935  */
    /* JADX WARN: Code duplicated, block: B:412:0x0939  */
    /* JADX WARN: Code duplicated, block: B:415:0x09b1  */
    /* JADX WARN: Code duplicated, block: B:423:0x09da  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r12v12, types: [p01] */
    /* JADX WARN: Type inference failed for: r15v10 */
    /* JADX WARN: Type inference failed for: r15v11, types: [boolean] */
    /* JADX WARN: Type inference failed for: r15v12 */
    public static final void c(final i62 i62Var, final kd0 kd0Var, final p01 p01Var, final k72 k72Var, final cg2 cg2Var, final kd0 kd0Var2, final f21 f21Var, final xy1 xy1Var, final boolean z, final int i2, final int i3, final wi0 wi0Var, final up0 up0Var, final boolean z2, final uq uqVar, he0 he0Var, final int i4, final int i5) {
        int i6;
        int i7;
        he0 he0Var2;
        d72 d72Var;
        wg wgVar;
        k72 k72Var2;
        boolean z3;
        aa0 aa0Var;
        xb xbVar;
        Object bu0Var;
        yz yzVar;
        long j2;
        boolean z4;
        boolean z5;
        long j3;
        i62 i62Var2;
        i62 i62VarA;
        i62 i62Var3;
        Object objL;
        wg wgVar2;
        final lc2 lc2Var;
        long jCurrentTimeMillis;
        Object objL2;
        final rw rwVar;
        Object objL3;
        final oj ojVar;
        Object objL4;
        final a62 a62Var;
        ow0 ow0Var;
        Context context;
        iw iwVar;
        boolean zF;
        Object objL5;
        ig1 ig1Var;
        boolean z6;
        int i8;
        boolean z7;
        int i9;
        boolean z8;
        int i10;
        boolean z9;
        boolean z10;
        int i11;
        wi0 wi0Var2;
        bu0 bu0Var2;
        boolean z11;
        boolean z12;
        boolean zH;
        Object objL6;
        final wi0 wi0Var3;
        final n62 n62Var;
        he0 he0Var3;
        final bu0 bu0Var3;
        i62 i62Var4;
        oj ojVar2;
        boolean z13;
        d31 d31VarQ;
        bu0 bu0Var4;
        boolean z14;
        boolean z15;
        Object l7Var;
        final a62 a62Var2;
        z71 z71Var;
        rw rwVar2;
        bu0 bu0Var5;
        boolean zH2;
        Object objL7;
        m01 m01VarT;
        p01 p01VarA;
        boolean z16;
        boolean z17;
        boolean zH3;
        Object objL8;
        p01 p01Var2;
        z71 z71Var2;
        kd0 kd0Var3;
        p01 p01VarT;
        boolean zH4;
        Object objL9;
        boolean z18;
        boolean zH5;
        Object objL10;
        boolean z19;
        boolean z20;
        boolean zH6;
        Object objL11;
        final z71 z71Var3;
        final bu0 bu0Var6;
        final a62 a62Var3;
        byte b2;
        n62 n62Var2;
        final bu0 bu0Var7;
        boolean z21;
        p01 p01VarT2;
        boolean zH7;
        Object objL12;
        boolean z22;
        boolean z23;
        Object objL13;
        wi0 wi0Var4;
        final boolean z24;
        int i12;
        boolean z25;
        boolean zG;
        Object objL14;
        Object xy1Var2;
        long j4;
        long jB;
        boolean zH8;
        Object objL15;
        byte b3;
        Long l2;
        he0 he0Var4 = he0Var;
        long j5 = i62Var.b;
        d72 d72Var2 = i62Var.c;
        xb xbVar2 = i62Var.a;
        he0Var4.X(31062401);
        if ((i4 & 6) == 0) {
            i6 = i4 | (he0Var4.f(i62Var) ? 4 : 2);
        } else {
            i6 = i4;
        }
        if ((i4 & 48) == 0) {
            i6 |= he0Var4.h(kd0Var) ? 32 : 16;
        }
        if ((i4 & 384) == 0) {
            i6 |= he0Var4.f(p01Var) ? 256 : 128;
        }
        if ((i4 & 3072) == 0) {
            i6 |= he0Var4.f(k72Var) ? 2048 : 1024;
        }
        if ((i4 & 24576) == 0) {
            i6 |= he0Var4.f(cg2Var) ? 16384 : 8192;
        }
        if ((i4 & 196608) == 0) {
            i6 |= he0Var4.h(kd0Var2) ? 131072 : 65536;
        }
        if ((i4 & 1572864) == 0) {
            i6 |= he0Var4.f(f21Var) ? 1048576 : 524288;
        }
        if ((i4 & 12582912) == 0) {
            i6 |= he0Var4.f(xy1Var) ? 8388608 : 4194304;
        }
        if ((i4 & 100663296) == 0) {
            i6 |= he0Var4.g(z) ? 67108864 : 33554432;
        }
        if ((i4 & 805306368) == 0) {
            i6 |= he0Var4.d(i2) ? 536870912 : 268435456;
        }
        if ((i5 & 6) == 0) {
            i7 = i5 | (he0Var4.d(i3) ? 4 : 2);
        } else {
            i7 = i5;
        }
        if ((i5 & 48) == 0) {
            i7 |= he0Var4.f(wi0Var) ? 32 : 16;
        }
        if ((i5 & 384) == 0) {
            i7 |= he0Var4.f(up0Var) ? 256 : 128;
        }
        if ((i5 & 3072) == 0) {
            i7 |= he0Var4.g(z2) ? 2048 : 1024;
        }
        if ((i5 & 24576) == 0) {
            i7 |= he0Var4.g(false) ? 16384 : 8192;
        }
        if ((i5 & 196608) == 0) {
            i7 |= he0Var4.h(uqVar) ? 131072 : 65536;
        }
        int i13 = i7 | 1572864;
        if (he0Var4.O(i6 & 1, ((i6 & 306783379) == 306783378 && (599187 & i13) == 599186) ? false : true)) {
            he0Var4.T();
            if ((i4 & 1) != 0 && !he0Var4.y()) {
                he0Var4.R();
            }
            he0Var4.q();
            Object objL16 = he0Var4.L();
            wg wgVar3 = fs.a;
            if (objL16 == wgVar3) {
                objL16 = new o90();
                he0Var4.g0(objL16);
            }
            o90 o90Var = (o90) objL16;
            Object objL17 = he0Var4.L();
            if (objL17 == wgVar3) {
                xt0 xt0Var = yt0.a;
                objL17 = new n7();
                he0Var4.g0(objL17);
            }
            n7 n7Var = (n7) objL17;
            Object objL18 = he0Var4.L();
            if (objL18 == wgVar3) {
                objL18 = new n62(n7Var);
                he0Var4.g0(objL18);
            }
            n62 n62Var3 = (n62) objL18;
            yz yzVar2 = (yz) he0Var4.j(xs.h);
            aa0 aa0Var2 = (aa0) he0Var4.j(xs.k);
            long j6 = ((e72) he0Var4.j(f72.a)).b;
            j90 j90Var = (j90) he0Var4.j(xs.i);
            final mg2 mg2Var = (mg2) he0Var4.j(xs.u);
            uy1 uy1Var = (uy1) he0Var4.j(xs.q);
            ua1 ua1Var = ua1.f;
            ua1 ua1Var2 = (i2 == 1 && !z && wi0Var.a) ? ua1.g : ua1Var;
            he0Var4.W(-213744626);
            Object[] objArr = {ua1Var2};
            c81 c81Var = r52.g;
            boolean zD = he0Var4.d(ua1Var2.ordinal());
            Object objL19 = he0Var4.L();
            byte b4 = 8;
            if (zD || objL19 == wgVar3) {
                objL19 = new v8(ua1Var2, b4);
                he0Var4.g0(objL19);
            }
            r52 r52Var = (r52) na1.q(objArr, c81Var, (zc0) objL19, he0Var4, 0);
            he0Var4.p(false);
            if (((ua1) r52Var.f.getValue()) != ua1Var2) {
                throw new IllegalArgumentException("Mismatching scroller orientation; ".concat(ua1Var2 == ua1Var ? "only single-line, non-wrap text fields can scroll horizontally" : "single-line, non-wrap text fields can only scroll horizontally"));
            }
            int i14 = i6 & 14;
            boolean z26 = (i14 == 4) | ((i6 & 57344) == 16384);
            Object objL20 = he0Var4.L();
            if (z26 || objL20 == wgVar3) {
                h92 h92VarA = jd2.a(cg2Var, xbVar2);
                if (d72Var2 != null) {
                    long j7 = d72Var2.a;
                    z71 z71Var4 = h92VarA.b;
                    int i15 = d72.c;
                    int iR = z71Var4.r((int) (j7 >> 32));
                    int iR2 = z71Var4.r((int) (j7 & 4294967295L));
                    int iMin = Math.min(iR, iR2);
                    int iMax = Math.max(iR, iR2);
                    vb vbVar = new vb(h92VarA.a);
                    d72Var = d72Var2;
                    vbVar.g.add(new ub(iMin, iMax, new cz1(0L, 0L, (ya0) null, (wa0) null, (xa0) null, (w22) null, (String) null, 0L, (yg) null, (l62) null, (ow0) null, 0L, r42.c, (gw1) null, 61439), ""));
                    objL20 = new h92(vbVar.b(), z71Var4);
                } else {
                    d72Var = d72Var2;
                    objL20 = h92VarA;
                }
                he0Var4 = he0Var;
                he0Var4.g0(objL20);
            } else {
                r52Var = r52Var;
                i14 = i14;
                d72Var = d72Var2;
            }
            h92 h92Var = (h92) objL20;
            xb xbVar3 = h92Var.a;
            final z71 z71Var5 = h92Var.b;
            el1 el1VarX = he0Var4.x();
            if (el1VarX == null) {
                dk.t("no recompose scope found");
                return;
            }
            el1VarX.b |= 1;
            boolean zF2 = he0Var4.f(uy1Var);
            Object objL21 = he0Var4.L();
            if (zF2 || objL21 == wgVar3) {
                wgVar = wgVar3;
                k72Var2 = k72Var;
                z3 = z;
                aa0Var = aa0Var2;
                xbVar = xbVar3;
                yzVar = yzVar2;
                bu0Var = new bu0(new t42(xbVar, k72Var2, z3, yzVar, aa0Var), el1VarX, uy1Var);
                he0Var4.g0(bu0Var);
            } else {
                k72Var2 = k72Var;
                z3 = z;
                xbVar = xbVar3;
                wgVar = wgVar3;
                bu0Var = objL21;
                yzVar = yzVar2;
                aa0Var = aa0Var2;
            }
            bu0 bu0Var8 = (bu0) bu0Var;
            bu0Var8.u = kd0Var;
            bu0Var8.z = j6;
            ke keVar = bu0Var8.r;
            keVar.h = up0Var;
            keVar.i = r31;
            bu0Var8.j = xbVar2;
            t42 t42Var = bu0Var8.a;
            if (!sm.d(t42Var.a, xbVar) || !sm.d(t42Var.b, k72Var2) || t42Var.e != z3 || !t42Var.f || t42Var.c != Integer.MAX_VALUE || !t42Var.d || !sm.d(t42Var.g, yzVar) || !sm.d(t42Var.i, t50.f) || t42Var.h != aa0Var) {
                t42Var = new t42(xbVar, k72Var2, z3, yzVar, aa0Var);
            }
            k72 k72Var3 = k72Var2;
            final yz yzVar3 = yzVar;
            if (bu0Var8.a != t42Var) {
                bu0Var8.p = true;
            }
            bu0Var8.a = t42Var;
            sk0 sk0Var = bu0Var8.d;
            r62 r62Var = bu0Var8.e;
            d72 d72Var3 = d72Var;
            boolean zD2 = sm.d(d72Var3, ((s40) sk0Var.h).c());
            if (sm.d(((i62) sk0Var.g).a.g, xbVar2.g)) {
                j2 = r16;
                if (d72.b(((i62) sk0Var.g).b, j2)) {
                    z4 = false;
                } else {
                    ((s40) sk0Var.h).f(d72.f(j2), d72.e(j2));
                    z4 = false;
                    z5 = true;
                }
                if (d72Var3 == null) {
                    s40 s40Var = (s40) sk0Var.h;
                    s40Var.d = -1;
                    s40Var.e = -1;
                } else {
                    j3 = d72Var3.a;
                    if (!d72.c(j3)) {
                        ((s40) sk0Var.h).e(d72.f(j3), d72.e(j3));
                    }
                    if (z4 && (z5 || zD2)) {
                        i62Var2 = i62Var;
                        i62VarA = i62Var2;
                    } else {
                        s40 s40Var2 = (s40) sk0Var.h;
                        s40Var2.d = -1;
                        s40Var2.e = -1;
                        i62Var2 = i62Var;
                        i62VarA = i62.a(i62Var2, null, 0L, 3);
                    }
                    i62Var3 = (i62) sk0Var.g;
                    sk0Var.g = i62VarA;
                    if (r62Var != null) {
                        r62Var.a(i62Var3, i62VarA);
                    }
                    objL = he0Var4.L();
                    wgVar2 = wgVar;
                    if (objL == wgVar2) {
                        objL = new lc2();
                        he0Var4.g0(objL);
                    }
                    lc2Var = (lc2) objL;
                    jCurrentTimeMillis = System.currentTimeMillis();
                    if (lc2Var.e) {
                        lc2Var.d = Long.valueOf(jCurrentTimeMillis);
                        lc2Var.a(i62Var2);
                    } else {
                        l2 = lc2Var.d;
                        if (jCurrentTimeMillis > (l2 != null ? l2.longValue() : 0L) + 5000) {
                            lc2Var.d = Long.valueOf(jCurrentTimeMillis);
                            lc2Var.a(i62Var2);
                        }
                    }
                    objL2 = he0Var4.L();
                    if (objL2 == wgVar2) {
                        objL2 = qk.y(he0Var4);
                        he0Var4.g0(objL2);
                    }
                    rwVar = (rw) objL2;
                    objL3 = he0Var4.L();
                    if (objL3 == wgVar2) {
                        objL3 = new oj();
                        he0Var4.g0(objL3);
                    }
                    ojVar = (oj) objL3;
                    objL4 = he0Var4.L();
                    if (objL4 == wgVar2) {
                        objL4 = new a62(lc2Var);
                        he0Var4.g0(objL4);
                    }
                    a62Var = (a62) objL4;
                    a62Var.b = z71Var5;
                    a62Var.f = cg2Var;
                    a62Var.c = bu0Var8.v;
                    a62Var.d = bu0Var8;
                    a62Var.e.setValue(i62Var2);
                    a62Var.w = new d72(j2);
                    a62Var.h = (eo) he0Var4.j(xs.f);
                    a62Var.i = rwVar;
                    a62Var.k = (ag0) he0Var4.j(xs.l);
                    a62Var.l = o90Var;
                    final boolean z27 = true;
                    a62Var.m.setValue(true);
                    a62Var.n.setValue(Boolean.valueOf(z2));
                    he0Var4.W(1966756105);
                    ow0Var = k72Var3.a.k;
                    k40 k40Var = ng1.a;
                    he0Var4.W(430530635);
                    if (Build.VERSION.SDK_INT < 28) {
                        he0Var4.p(false);
                        z6 = false;
                        ig1Var = null;
                    } else {
                        context = (Context) he0Var4.j(r5.b);
                        iwVar = (iw) he0Var4.j(ng1.a);
                        zF = he0Var4.f(iwVar) | he0Var4.f(context) | he0Var4.f(ow0Var);
                        objL5 = he0Var4.L();
                        if (zF || objL5 == wgVar2) {
                            ng1.b.getClass();
                            objL5 = new mg1(iwVar, context, xt1.f, ow0Var);
                            he0Var4.g0(objL5);
                        }
                        ig1Var = (ig1) objL5;
                        z6 = false;
                        he0Var4.p(false);
                    }
                    a62Var.j = ig1Var;
                    he0Var4.p(z6);
                    bu0Var8.b();
                    boolean zH9 = he0Var4.h(bu0Var8);
                    i8 = i13 & 7168;
                    if (i8 == 2048) {
                        z7 = true;
                    } else {
                        z7 = false;
                    }
                    boolean z28 = zH9 | z7;
                    i9 = i13 & 57344;
                    if (i9 == 16384) {
                        z8 = true;
                    } else {
                        z8 = false;
                    }
                    boolean zH10 = z28 | z8 | he0Var4.h(n62Var3);
                    i10 = i14;
                    if (i10 == 4) {
                        z9 = true;
                    } else {
                        z9 = false;
                    }
                    z10 = zH10 | z9;
                    i11 = (i13 & 112) ^ 48;
                    if (i11 > 32) {
                        wi0Var2 = wi0Var;
                        if (!he0Var4.f(wi0Var2)) {
                            bu0Var2 = bu0Var8;
                            z11 = z10;
                        }
                        z12 = true;
                        zH = z11 | z12 | he0Var4.h(z71Var5) | he0Var4.h(rwVar) | he0Var4.h(ojVar) | he0Var4.h(a62Var);
                        objL6 = he0Var4.L();
                        if (!zH || objL6 == wgVar2) {
                            wi0Var3 = wi0Var2;
                            n62Var = n62Var3;
                            he0Var3 = he0Var4;
                            bu0Var3 = bu0Var2;
                            kd0 kd0Var4 = new kd0() { // from class: uv
                                @Override // defpackage.kd0
                                public final Object k(Object obj) {
                                    x62 x62VarD;
                                    s90 s90Var = (s90) obj;
                                    bu0 bu0Var9 = bu0Var3;
                                    boolean zB = bu0Var9.b();
                                    boolean zA = s90Var.a();
                                    nc2 nc2Var = nc2.a;
                                    if (zB != zA) {
                                        bu0Var9.f.setValue(Boolean.valueOf(s90Var.a()));
                                        boolean zB2 = bu0Var9.b();
                                        i62 i62Var5 = i62Var;
                                        z71 z71Var6 = z71Var5;
                                        if (zB2 && z2) {
                                            np0.L(n62Var, bu0Var9, i62Var5, wi0Var3, z71Var6);
                                        } else {
                                            np0.p(bu0Var9);
                                        }
                                        if (s90Var.a() && (x62VarD = bu0Var9.d()) != null) {
                                            wi2.v(rwVar, null, new l7(ojVar, i62Var5, bu0Var9, x62VarD, z71Var6, null, (byte) 2), 3);
                                        }
                                        if (!s90Var.a()) {
                                            a62Var.d(null);
                                        }
                                    }
                                    return nc2Var;
                                }
                            };
                            i62Var4 = i62Var;
                            rwVar = rwVar;
                            ojVar2 = ojVar;
                            z13 = z2;
                            he0Var3.g0(kd0Var4);
                            objL6 = kd0Var4;
                        } else {
                            he0Var3 = he0Var4;
                            bu0Var3 = bu0Var2;
                            ojVar2 = ojVar;
                            wi0Var3 = wi0Var2;
                            n62Var = n62Var3;
                            z13 = z2;
                            i62Var4 = i62Var;
                        }
                        p01 p01VarP = wi2.p(to1.J(wa2.p(o90Var), (kd0) objL6), z13, f21Var);
                        d31VarQ = u71.q(Boolean.valueOf(z13), he0Var3);
                        boolean zF3 = he0Var3.f(d31VarQ) | he0Var3.h(bu0Var3) | he0Var3.h(n62Var) | he0Var3.h(a62Var);
                        if (i11 > 32 || !he0Var3.f(wi0Var3)) {
                            bu0Var4 = bu0Var3;
                            if ((i13 & 48) != 32) {
                                z14 = false;
                            }
                            z15 = zF3 | z14;
                            Object objL22 = he0Var3.L();
                            if (!z15 || objL22 == wgVar2) {
                                rw rwVar3 = rwVar;
                                a62Var2 = a62Var;
                                z71Var = z71Var5;
                                rwVar2 = rwVar3;
                                bu0Var5 = bu0Var4;
                                l7Var = new l7(bu0Var5, d31VarQ, n62Var, a62Var2, wi0Var3, null, (byte) 1);
                                he0Var3.g0(l7Var);
                            } else {
                                l7Var = objL22;
                                rwVar2 = rwVar;
                                z71Var = z71Var5;
                                a62Var2 = a62Var;
                                bu0Var5 = bu0Var4;
                            }
                            qk.e((od0) l7Var, he0Var3, nc2.a);
                            zH2 = he0Var3.h(bu0Var5);
                            objL7 = he0Var3.L();
                            if (zH2 || objL7 == wgVar2) {
                                objL7 = new rv(bu0Var5, (byte) 1);
                                he0Var3.g0(objL7);
                            }
                            s6 s6Var = new s6((kd0) objL7, (byte) 2);
                            m01VarT = m01.a;
                            p01VarA = o22.a(m01VarT, 8675309, s6Var);
                            boolean zH11 = he0Var3.h(bu0Var5);
                            if (i9 == 16384) {
                                z16 = true;
                            } else {
                                z16 = false;
                            }
                            boolean z29 = zH11 | z16;
                            if (i8 == 2048) {
                                z17 = true;
                            } else {
                                z17 = false;
                            }
                            zH3 = z29 | z17 | he0Var3.h(z71Var) | he0Var3.h(a62Var2);
                            objL8 = he0Var3.L();
                            if (!zH3 || objL8 == wgVar2) {
                                z71 z71Var6 = z71Var;
                                p01Var2 = p01VarA;
                                mv mvVar = new mv(bu0Var5, o90Var, z2, a62Var2, z71Var6);
                                z71Var2 = z71Var6;
                                he0Var3.g0(mvVar);
                                objL8 = mvVar;
                            } else {
                                z71Var2 = z71Var;
                                p01Var2 = p01VarA;
                            }
                            kd0Var3 = (kd0) objL8;
                            if (z2) {
                                p01VarT = to1.t(p01Var2, new av(kd0Var3, f21Var, (byte) 4));
                            } else {
                                p01VarT = p01Var2;
                            }
                            dx1 dx1Var = a62Var2.A;
                            y52 y52Var = a62Var2.z;
                            zH4 = he0Var3.h(a62Var2);
                            objL9 = he0Var3.L();
                            if (zH4 || objL9 == wgVar2) {
                                objL9 = new s6(a62Var2, (byte) 1);
                                he0Var3.g0(objL9);
                            }
                            p01 p01VarC = p01VarT.c(new n22(dx1Var, y52Var, (PointerInputEventHandler) objL9, 4));
                            ch1.a.getClass();
                            p01 p01VarC2 = p01VarC.c(new ah1());
                            boolean zH12 = he0Var3.h(bu0Var5);
                            if (i10 == 4) {
                                z18 = true;
                            } else {
                                z18 = false;
                            }
                            zH5 = zH12 | z18 | he0Var3.h(z71Var2);
                            objL10 = he0Var3.L();
                            if (zH5 || objL10 == wgVar2) {
                                objL10 = new ia((Object) bu0Var5, (Object) i62Var4, (Object) z71Var2, (byte) 3);
                                he0Var3.g0(objL10);
                            }
                            final p01 p01VarL = yi.l(m01VarT, (kd0) objL10);
                            boolean zH13 = he0Var3.h(bu0Var5);
                            if (i8 == 2048) {
                                z19 = true;
                            } else {
                                z19 = false;
                            }
                            boolean zF4 = zH13 | z19 | he0Var3.f(mg2Var) | he0Var3.h(a62Var2);
                            if (i10 == 4) {
                                z20 = true;
                            } else {
                                z20 = false;
                            }
                            zH6 = zF4 | z20 | he0Var3.h(z71Var2);
                            objL11 = he0Var3.L();
                            if (!zH6 || objL11 == wgVar2) {
                                final i62 i62Var5 = i62Var4;
                                z71Var3 = z71Var2;
                                bu0Var6 = bu0Var5;
                                kd0 kd0Var5 = new kd0() { // from class: nv
                                    @Override // defpackage.kd0
                                    public final Object k(Object obj) {
                                        r62 r62Var2;
                                        lq0 lq0Var;
                                        lq0 lq0Var2;
                                        bu0 bu0Var9 = bu0Var6;
                                        jd1 jd1Var = bu0Var9.o;
                                        lq0 lq0Var3 = (lq0) obj;
                                        bu0Var9.h = lq0Var3;
                                        x62 x62VarD = bu0Var9.d();
                                        if (x62VarD != null) {
                                            x62VarD.b = lq0Var3;
                                        }
                                        if (z2) {
                                            tf0 tf0VarA = bu0Var9.a();
                                            tf0 tf0Var = tf0.g;
                                            a62 a62Var4 = a62Var2;
                                            i62 i62Var6 = i62Var5;
                                            if (tf0VarA == tf0Var) {
                                                if (((Boolean) bu0Var9.l.getValue()).booleanValue() && ((Boolean) ((tt0) mg2Var).a.getValue()).booleanValue()) {
                                                    a62Var4.s();
                                                } else {
                                                    a62Var4.m();
                                                }
                                                bu0Var9.m.setValue(Boolean.valueOf(dw1.q(a62Var4, true)));
                                                bu0Var9.n.setValue(Boolean.valueOf(dw1.q(a62Var4, false)));
                                                jd1Var.setValue(Boolean.valueOf(d72.c(i62Var6.b)));
                                            } else if (bu0Var9.a() == tf0.h) {
                                                jd1Var.setValue(Boolean.valueOf(dw1.q(a62Var4, true)));
                                            }
                                            z71 z71Var7 = z71Var3;
                                            np0.B(bu0Var9, i62Var6, z71Var7);
                                            x62 x62VarD2 = bu0Var9.d();
                                            if (x62VarD2 != null && (r62Var2 = bu0Var9.e) != null && bu0Var9.b() && (lq0Var = x62VarD2.b) != null && lq0Var.B() && (lq0Var2 = x62VarD2.c) != null) {
                                                w62 w62Var = x62VarD2.a;
                                                zj zjVar = new zj(lq0Var, (byte) 2);
                                                rl1 rl1VarP = qa1.p(lq0Var);
                                                rl1 rl1VarM = lq0Var.M(lq0Var2, false);
                                                if (sm.d((r62) r62Var2.a.b.get(), r62Var2)) {
                                                    r62Var2.b.a(i62Var6, z71Var7, w62Var, zjVar, rl1VarP, rl1VarM);
                                                }
                                            }
                                        }
                                        return nc2.a;
                                    }
                                };
                                he0Var3.g0(kd0Var5);
                                objL11 = kd0Var5;
                            } else {
                                z71Var3 = z71Var2;
                                bu0Var6 = bu0Var5;
                            }
                            final p01 p01VarY = wi2.y(m01VarT, (kd0) objL11);
                            bu0 bu0Var9 = bu0Var6;
                            a62Var3 = a62Var2;
                            b2 = 2;
                            n62Var2 = n62Var;
                            bw bwVar = new bw(h92Var, i62Var, bu0Var9, z2, cg2Var instanceof ud1, z71Var3, a62Var3, wi0Var, o90Var);
                            bu0Var7 = bu0Var9;
                            if (!z2 && ((Boolean) ((tt0) mg2Var).a.getValue()).booleanValue() && d72.c(((d72) bu0Var7.A.getValue()).a) && d72.c(((d72) bu0Var7.B.getValue()).a)) {
                                z21 = true;
                            } else {
                                z21 = false;
                            }
                            if (z21) {
                                is0 is0Var = new is0(xy1Var, bu0Var7, i62Var, z71Var3, (byte) 2);
                                bu0Var7 = bu0Var7;
                                p01VarT2 = to1.t(m01VarT, is0Var);
                            } else {
                                p01VarT2 = m01VarT;
                            }
                            zH7 = he0Var3.h(a62Var3);
                            objL12 = he0Var3.L();
                            if (zH7 || objL12 == wgVar2) {
                                objL12 = new lv(a62Var3, (byte) 0);
                                he0Var3.g0(objL12);
                            }
                            qk.c(a62Var3, (kd0) objL12, he0Var3);
                            boolean zH14 = he0Var3.h(bu0Var7) | he0Var3.h(n62Var2);
                            if (i10 == 4) {
                                z22 = true;
                            } else {
                                z22 = false;
                            }
                            z23 = zH14 | z22 | ((i11 <= 32 && he0Var3.f(wi0Var)) || (i13 & 48) == 32);
                            objL13 = he0Var3.L();
                            if (!z23 || objL13 == wgVar2) {
                                qv qvVar = new qv(bu0Var7, n62Var2, i62Var, wi0Var, (byte) 0);
                                wi0Var4 = wi0Var;
                                he0Var3.g0(qvVar);
                                objL13 = qvVar;
                            } else {
                                wi0Var4 = wi0Var;
                            }
                            qk.c(wi0Var4, (kd0) objL13, he0Var3);
                            final rv rvVar = bu0Var7.v;
                            if (i2 == 1) {
                                z24 = true;
                            } else {
                                z24 = false;
                            }
                            final int i16 = wi0Var4.e;
                            p01 p01VarT3 = to1.t(m01VarT, new pd0() { // from class: i52
                                @Override // defpackage.pd0
                                public final Object d(Object obj, Object obj2, Object obj3) {
                                    he0 he0Var5 = (he0) obj2;
                                    ((Integer) obj3).getClass();
                                    he0Var5.W(851809892);
                                    Object objL23 = he0Var5.L();
                                    wg wgVar4 = fs.a;
                                    if (objL23 == wgVar4) {
                                        objL23 = new c72();
                                        he0Var5.g0(objL23);
                                    }
                                    c72 c72Var = (c72) objL23;
                                    Object objL24 = he0Var5.L();
                                    if (objL24 == wgVar4) {
                                        objL24 = new rx();
                                        he0Var5.g0(objL24);
                                    }
                                    h52 h52Var = new h52(bu0Var7, a62Var3, i62Var, z27, z24, c72Var, z71Var3, lc2Var, (rx) objL24, rvVar, i16);
                                    boolean zH15 = he0Var5.h(h52Var);
                                    Object objL25 = he0Var5.L();
                                    if (zH15 || objL25 == wgVar4) {
                                        j jVar = new j(1, h52Var, h52.class, "process", "process-ZmokQxo(Landroid/view/KeyEvent;)Z", 0, (byte) 5);
                                        he0Var5.g0(jVar);
                                        objL25 = jVar;
                                    }
                                    p01 p01VarJ = d91.J((kd0) ((zd0) objL25));
                                    he0Var5.p(false);
                                    return p01VarJ;
                                }
                            });
                            i12 = wi0Var4.d;
                            if (i12 == 7 && i12 != 8) {
                                z25 = true;
                            } else {
                                z25 = false;
                            }
                            boolean zBooleanValue = ((Boolean) d31VarQ.getValue()).booleanValue();
                            zG = he0Var3.g(z25) | he0Var3.h(n7Var);
                            objL14 = he0Var3.L();
                            if (zG || objL14 == wgVar2) {
                                objL14 = new jt(z25, n7Var, b2);
                                he0Var3.g0(objL14);
                            }
                            p01 p01VarR = d91.R(zBooleanValue, z25, (zc0) objL14);
                            xy1Var2 = (ak) he0Var3.j(eg.a);
                            j4 = ((vo) he0Var3.j(eg.b)).a;
                            jB = to1.b(1308617531);
                            int i17 = vo.h;
                            if (!yb2.a(j4, jB)) {
                                xy1Var2 = new xy1(j4);
                            }
                            zH8 = he0Var3.h(bu0Var7) | he0Var3.f(xy1Var2);
                            objL15 = he0Var3.L();
                            if (zH8 || objL15 == wgVar2) {
                                objL15 = new h((Object) bu0Var7, xy1Var2, (byte) 5);
                                he0Var3.g0(objL15);
                            }
                            p01 p01VarK = d91.K(tm0.E(p01Var.c(yi.n(m01VarT, (kd0) objL15)), n7Var, bu0Var7, a62Var3).c(p01VarR).c(p01VarP), new aw(j90Var, bu0Var7));
                            b3 = 0;
                            final r52 r52Var2 = r52Var;
                            p01 p01VarC3 = wi2.y(d91.K(p01VarK, new aw(bu0Var7, a62Var3, b3)).c(p01VarT3).c(new es(new pd0() { // from class: o52
                                @Override // defpackage.pd0
                                public final Object d(Object obj, Object obj2, Object obj3) {
                                    r52 r52Var3 = r52Var2;
                                    jd1 jd1Var = r52Var3.f;
                                    he0 he0Var5 = (he0) obj2;
                                    ((Integer) obj3).getClass();
                                    he0Var5.W(-2137546592);
                                    boolean z30 = ((ua1) jd1Var.getValue()) == ua1.f || !(he0Var5.j(xs.n) == mq0.g);
                                    boolean zF5 = he0Var5.f(r52Var3);
                                    Object objL23 = he0Var5.L();
                                    wg wgVar4 = fs.a;
                                    if (zF5 || objL23 == wgVar4) {
                                        objL23 = new rv1(r52Var3, (byte) 8);
                                        he0Var5.g0(objL23);
                                    }
                                    d31 d31VarQ2 = u71.q((kd0) objL23, he0Var5);
                                    Object objL24 = he0Var5.L();
                                    if (objL24 == wgVar4) {
                                        wy wyVar = new wy(new u9(d31VarQ2, (byte) 7));
                                        he0Var5.g0(wyVar);
                                        objL24 = wyVar;
                                    }
                                    ns1 ns1Var = (ns1) objL24;
                                    boolean zF6 = he0Var5.f(ns1Var) | he0Var5.f(r52Var3);
                                    Object objL25 = he0Var5.L();
                                    if (zF6 || objL25 == wgVar4) {
                                        objL25 = new q52(ns1Var, r52Var3);
                                        he0Var5.g0(objL25);
                                    }
                                    p01 p01VarA2 = gs1.a((q52) objL25, (ua1) jd1Var.getValue(), z2 && r52Var3.b.g() != 0.0f, z30, f21Var);
                                    he0Var5.p(false);
                                    return p01VarA2;
                                }
                            })).c(p01VarC2).c(bwVar), new rv(bu0Var7, b3)).c(new e3(new jm(a62Var3, rwVar2, (byte) 19)));
                            if (z2 && bu0Var7.b() && ((Boolean) bu0Var7.q.getValue()).booleanValue() && ((Boolean) r3.a.getValue()).booleanValue()) {
                                b3 = 1;
                            }
                            if (b3 != 0 && ay0.a()) {
                                m01VarT = to1.t(m01VarT, new yl((Object) a62Var3, (byte) 7));
                            }
                            final ?? r12 = m01VarT;
                            final ?? r15 = b3;
                            final z71 z71Var7 = z71Var3;
                            final oj ojVar3 = ojVar2;
                            final p01 p01Var3 = p01VarT2;
                            final bu0 bu0Var10 = bu0Var7;
                            od0 od0Var = new od0() { // from class: sv
                                @Override // defpackage.od0
                                public final Object g(Object obj, Object obj2) {
                                    he0 he0Var5 = (he0) obj;
                                    int iIntValue = ((Integer) obj2).intValue();
                                    if (he0Var5.O(iIntValue & 1, (iIntValue & 3) != 2)) {
                                        final bu0 bu0Var11 = bu0Var10;
                                        final k72 k72Var4 = k72Var;
                                        boolean z30 = i3;
                                        final int i18 = i2;
                                        final r52 r52Var3 = r52Var2;
                                        final i62 i62Var6 = i62Var;
                                        final cg2 cg2Var2 = cg2Var;
                                        final p01 p01Var4 = p01Var3;
                                        final p01 p01Var5 = p01VarL;
                                        final p01 p01Var6 = p01VarY;
                                        final p01 p01Var7 = r12;
                                        final oj ojVar4 = ojVar3;
                                        final a62 a62Var4 = a62Var3;
                                        final boolean z31 = r15;
                                        final kd0 kd0Var6 = kd0Var2;
                                        final z71 z71Var8 = z71Var7;
                                        final yz yzVar4 = yzVar3;
                                        final int i19 = z30 ? 1 : 0;
                                        uqVar.d(tm0.R(-44346382, new od0() { // from class: ov
                                            @Override // defpackage.od0
                                            public final Object g(Object obj3, Object obj4) {
                                                Object obj5;
                                                p01 ne2Var;
                                                final i62 i62Var7 = i62Var6;
                                                long j8 = i62Var7.b;
                                                he0 he0Var6 = (he0) obj3;
                                                int iIntValue2 = ((Integer) obj4).intValue();
                                                if (he0Var6.O(iIntValue2 & 1, (iIntValue2 & 3) != 2)) {
                                                    final bu0 bu0Var12 = bu0Var11;
                                                    p01 p01VarC4 = jx1.c(m01.a, ((h20) bu0Var12.g.getValue()).f, Float.NaN);
                                                    boolean z32 = i19;
                                                    final int i20 = i18;
                                                    final k72 k72Var5 = k72Var4;
                                                    final int i21 = z32 ? 1 : 0;
                                                    p01 p01VarC5 = p01VarC4.c(new es(new pd0() { // from class: ig0
                                                        @Override // defpackage.pd0
                                                        public final Object d(Object obj6, Object obj7, Object obj8) {
                                                            he0 he0Var7 = (he0) obj7;
                                                            ((Integer) obj8).getClass();
                                                            he0Var7.W(408240218);
                                                            boolean z33 = i21;
                                                            int i22 = i20;
                                                            vy0.Y(z33 ? 1 : 0, i22);
                                                            m01 m01Var = m01.a;
                                                            if (z33 && i22 == Integer.MAX_VALUE) {
                                                                he0Var7.p(false);
                                                                return m01Var;
                                                            }
                                                            yz yzVar5 = (yz) he0Var7.j(xs.h);
                                                            aa0 aa0Var3 = (aa0) he0Var7.j(xs.k);
                                                            mq0 mq0Var = (mq0) he0Var7.j(xs.n);
                                                            k72 k72Var6 = k72Var5;
                                                            boolean zF5 = he0Var7.f(k72Var6) | he0Var7.d(mq0Var.ordinal());
                                                            Object objL23 = he0Var7.L();
                                                            wg wgVar4 = fs.a;
                                                            Object obj9 = objL23;
                                                            if (zF5 || objL23 == wgVar4) {
                                                                k72 k72VarP = ra1.p(k72Var6, mq0Var);
                                                                he0Var7.g0(k72VarP);
                                                                obj9 = k72VarP;
                                                            }
                                                            k72 k72Var7 = (k72) obj9;
                                                            boolean zF6 = he0Var7.f(aa0Var3) | he0Var7.f(k72Var7);
                                                            Object objL24 = he0Var7.L();
                                                            Object obj10 = objL24;
                                                            if (zF6 || objL24 == wgVar4) {
                                                                cz1 cz1Var = k72Var7.a;
                                                                w22 w22Var = cz1Var.f;
                                                                ya0 ya0Var = cz1Var.c;
                                                                if (ya0Var == null) {
                                                                    ya0Var = ya0.h;
                                                                }
                                                                wa0 wa0Var = cz1Var.d;
                                                                int i23 = wa0Var != null ? wa0Var.a : 0;
                                                                xa0 xa0Var = cz1Var.e;
                                                                hb2 hb2VarB = ((ba0) aa0Var3).b(w22Var, ya0Var, i23, xa0Var != null ? xa0Var.a : 65535);
                                                                he0Var7.g0(hb2VarB);
                                                                obj10 = hb2VarB;
                                                            }
                                                            wz1 wz1Var = (wz1) obj10;
                                                            boolean zF7 = he0Var7.f(wz1Var.getValue()) | he0Var7.f(yzVar5) | he0Var7.f(aa0Var3) | he0Var7.f(k72Var6) | he0Var7.d(mq0Var.ordinal());
                                                            Object objL25 = he0Var7.L();
                                                            Object obj11 = objL25;
                                                            if (zF7 || objL25 == wgVar4) {
                                                                Integer numValueOf = Integer.valueOf((int) (y42.a(k72Var7, yzVar5, aa0Var3, y42.a, 1) & 4294967295L));
                                                                he0Var7.g0(numValueOf);
                                                                obj11 = numValueOf;
                                                            }
                                                            int iIntValue3 = ((Number) obj11).intValue();
                                                            boolean zF8 = he0Var7.f(k72Var6) | he0Var7.f(yzVar5) | he0Var7.f(aa0Var3) | he0Var7.d(mq0Var.ordinal()) | he0Var7.f(wz1Var.getValue());
                                                            Object objL26 = he0Var7.L();
                                                            Object obj12 = objL26;
                                                            if (zF8 || objL26 == wgVar4) {
                                                                StringBuilder sb = new StringBuilder();
                                                                String str = y42.a;
                                                                sb.append(str);
                                                                sb.append('\n');
                                                                sb.append(str);
                                                                Integer numValueOf2 = Integer.valueOf((int) (y42.a(k72Var7, yzVar5, aa0Var3, sb.toString(), 2) & 4294967295L));
                                                                he0Var7.g0(numValueOf2);
                                                                obj12 = numValueOf2;
                                                            }
                                                            int iIntValue4 = ((Number) obj12).intValue() - iIntValue3;
                                                            Integer numValueOf3 = z33 ? null : Integer.valueOf((((z33 ? 1 : 0) - 1) * iIntValue4) + iIntValue3);
                                                            Integer numValueOf4 = i22 != Integer.MAX_VALUE ? Integer.valueOf(((i22 - 1) * iIntValue4) + iIntValue3) : null;
                                                            p01 p01VarC6 = jx1.c(m01Var, numValueOf3 != null ? yzVar5.m0(numValueOf3.intValue()) : Float.NaN, numValueOf4 != null ? yzVar5.m0(numValueOf4.intValue()) : Float.NaN);
                                                            he0Var7.p(false);
                                                            return p01VarC6;
                                                        }
                                                    }));
                                                    boolean zH15 = he0Var6.h(bu0Var12);
                                                    Object objL23 = he0Var6.L();
                                                    if (zH15 || objL23 == fs.a) {
                                                        obj5 = objL23;
                                                        v8 v8Var = new v8(bu0Var12, (byte) 7);
                                                        he0Var6.g0(v8Var);
                                                        obj5 = v8Var;
                                                    }
                                                    obj5 = objL23;
                                                    zc0 zc0Var = (zc0) obj5;
                                                    r52 r52Var4 = r52Var3;
                                                    ua1 ua1Var3 = (ua1) r52Var4.f.getValue();
                                                    int i22 = d72.c;
                                                    int iF = (int) (j8 >> 32);
                                                    long j9 = r52Var4.e;
                                                    if (iF == ((int) (j9 >> 32)) && (iF = (int) (j8 & 4294967295L)) == ((int) (4294967295L & j9))) {
                                                        iF = d72.f(j8);
                                                    }
                                                    r52Var4.e = j8;
                                                    h92 h92VarA2 = jd2.a(cg2Var2, i62Var7.a);
                                                    int iOrdinal = ua1Var3.ordinal();
                                                    if (iOrdinal == 0) {
                                                        ne2Var = new ne2(r52Var4, iF, h92VarA2, zc0Var);
                                                    } else {
                                                        if (iOrdinal != 1) {
                                                            dk.n();
                                                            return null;
                                                        }
                                                        ne2Var = new tg0(r52Var4, iF, h92VarA2, zc0Var);
                                                    }
                                                    p01 p01VarH = yi.h(to1.t(tm0.m(p01VarC5).c(ne2Var).c(p01Var4).c(p01Var5), new yl((Object) k72Var5, (byte) 8)).c(p01Var6).c(p01Var7), ojVar4);
                                                    final a62 a62Var5 = a62Var4;
                                                    final boolean z33 = z31;
                                                    final kd0 kd0Var7 = kd0Var6;
                                                    final z71 z71Var9 = z71Var8;
                                                    final yz yzVar5 = yzVar4;
                                                    qa1.a(p01VarH, tm0.R(1412697320, new od0() { // from class: pv
                                                        /* JADX WARN: Code duplicated, block: B:20:0x008f  */
                                                        @Override // defpackage.od0
                                                        public final Object g(Object obj6, Object obj7) {
                                                            boolean z34;
                                                            he0 he0Var7 = (he0) obj6;
                                                            int iIntValue3 = ((Integer) obj7).intValue();
                                                            if (he0Var7.O(iIntValue3 & 1, (iIntValue3 & 3) != 2)) {
                                                                bu0 bu0Var13 = bu0Var12;
                                                                vv vvVar = new vv(bu0Var13, kd0Var7, i62Var7, z71Var9, yzVar5, i20);
                                                                int iHashCode = Long.hashCode(he0Var7.T);
                                                                xe1 xe1VarL = he0Var7.l();
                                                                p01 p01VarI = to1.I(he0Var7, m01.a);
                                                                zr.d.getClass();
                                                                ws wsVar = yr.b;
                                                                he0Var7.Z();
                                                                if (he0Var7.S) {
                                                                    he0Var7.k(wsVar);
                                                                } else {
                                                                    he0Var7.j0();
                                                                }
                                                                dw1.z(yr.e, he0Var7, vvVar);
                                                                dw1.z(yr.d, he0Var7, xe1VarL);
                                                                dw1.p(he0Var7, Integer.valueOf(iHashCode), yr.f);
                                                                dw1.w(he0Var7, yr.g);
                                                                dw1.z(yr.c, he0Var7, p01VarI);
                                                                he0Var7.p(true);
                                                                tf0 tf0VarA = bu0Var13.a();
                                                                tf0 tf0Var = tf0.f;
                                                                boolean z35 = z33;
                                                                if (tf0VarA != tf0Var && bu0Var13.c() != null) {
                                                                    lq0 lq0VarC = bu0Var13.c();
                                                                    lq0VarC.getClass();
                                                                    z34 = lq0VarC.B() && z35;
                                                                }
                                                                a62 a62Var6 = a62Var5;
                                                                np0.g(a62Var6, z34, he0Var7, 0);
                                                                if (bu0Var13.a() == tf0.h && z35) {
                                                                    he0Var7.W(-714666198);
                                                                    np0.h(a62Var6, he0Var7, 0);
                                                                } else {
                                                                    he0Var7.W(-747377894);
                                                                }
                                                                he0Var7.p(false);
                                                            } else {
                                                                he0Var7.R();
                                                            }
                                                            return nc2.a;
                                                        }
                                                    }, he0Var6), he0Var6, 48);
                                                } else {
                                                    he0Var6.R();
                                                }
                                                return nc2.a;
                                            }
                                        }, he0Var5), he0Var5, 6);
                                    } else {
                                        he0Var5.R();
                                    }
                                    return nc2.a;
                                }
                            };
                            he0Var2 = he0Var;
                            d(p01VarC3, a62Var3, tm0.R(-814563849, od0Var, he0Var2), he0Var2, 384);
                        } else {
                            bu0Var4 = bu0Var3;
                        }
                        z14 = true;
                        z15 = zF3 | z14;
                        Object objL23 = he0Var3.L();
                        if (z15) {
                            rw rwVar4 = rwVar;
                            a62Var2 = a62Var;
                            z71Var = z71Var5;
                            rwVar2 = rwVar4;
                            bu0Var5 = bu0Var4;
                            l7Var = new l7(bu0Var5, d31VarQ, n62Var, a62Var2, wi0Var3, null, (byte) 1);
                            he0Var3.g0(l7Var);
                        } else {
                            rw rwVar5 = rwVar;
                            a62Var2 = a62Var;
                            z71Var = z71Var5;
                            rwVar2 = rwVar5;
                            bu0Var5 = bu0Var4;
                            l7Var = new l7(bu0Var5, d31VarQ, n62Var, a62Var2, wi0Var3, null, (byte) 1);
                            he0Var3.g0(l7Var);
                        }
                        qk.e((od0) l7Var, he0Var3, nc2.a);
                        zH2 = he0Var3.h(bu0Var5);
                        objL7 = he0Var3.L();
                        if (zH2) {
                            objL7 = new rv(bu0Var5, (byte) 1);
                            he0Var3.g0(objL7);
                        } else {
                            objL7 = new rv(bu0Var5, (byte) 1);
                            he0Var3.g0(objL7);
                        }
                        s6 s6Var2 = new s6((kd0) objL7, (byte) 2);
                        m01VarT = m01.a;
                        p01VarA = o22.a(m01VarT, 8675309, s6Var2);
                        boolean zH15 = he0Var3.h(bu0Var5);
                        if (i9 == 16384) {
                            z16 = true;
                        } else {
                            z16 = false;
                        }
                        boolean z210 = zH15 | z16;
                        if (i8 == 2048) {
                            z17 = true;
                        } else {
                            z17 = false;
                        }
                        zH3 = z210 | z17 | he0Var3.h(z71Var) | he0Var3.h(a62Var2);
                        objL8 = he0Var3.L();
                        if (zH3) {
                            z71 z71Var8 = z71Var;
                            p01Var2 = p01VarA;
                            mv mvVar2 = new mv(bu0Var5, o90Var, z2, a62Var2, z71Var8);
                            z71Var2 = z71Var8;
                            he0Var3.g0(mvVar2);
                            objL8 = mvVar2;
                        } else {
                            z71 z71Var9 = z71Var;
                            p01Var2 = p01VarA;
                            mv mvVar3 = new mv(bu0Var5, o90Var, z2, a62Var2, z71Var9);
                            z71Var2 = z71Var9;
                            he0Var3.g0(mvVar3);
                            objL8 = mvVar3;
                        }
                        kd0Var3 = (kd0) objL8;
                        if (z2) {
                            p01VarT = to1.t(p01Var2, new av(kd0Var3, f21Var, (byte) 4));
                        } else {
                            p01VarT = p01Var2;
                        }
                        dx1 dx1Var2 = a62Var2.A;
                        y52 y52Var2 = a62Var2.z;
                        zH4 = he0Var3.h(a62Var2);
                        objL9 = he0Var3.L();
                        if (zH4) {
                            objL9 = new s6(a62Var2, (byte) 1);
                            he0Var3.g0(objL9);
                        } else {
                            objL9 = new s6(a62Var2, (byte) 1);
                            he0Var3.g0(objL9);
                        }
                        p01 p01VarC4 = p01VarT.c(new n22(dx1Var2, y52Var2, (PointerInputEventHandler) objL9, 4));
                        ch1.a.getClass();
                        p01 p01VarC5 = p01VarC4.c(new ah1());
                        boolean zH16 = he0Var3.h(bu0Var5);
                        if (i10 == 4) {
                            z18 = true;
                        } else {
                            z18 = false;
                        }
                        zH5 = zH16 | z18 | he0Var3.h(z71Var2);
                        objL10 = he0Var3.L();
                        if (zH5) {
                            objL10 = new ia((Object) bu0Var5, (Object) i62Var4, (Object) z71Var2, (byte) 3);
                            he0Var3.g0(objL10);
                        } else {
                            objL10 = new ia((Object) bu0Var5, (Object) i62Var4, (Object) z71Var2, (byte) 3);
                            he0Var3.g0(objL10);
                        }
                        final p01 p01VarL2 = yi.l(m01VarT, (kd0) objL10);
                        boolean zH17 = he0Var3.h(bu0Var5);
                        if (i8 == 2048) {
                            z19 = true;
                        } else {
                            z19 = false;
                        }
                        boolean zF5 = zH17 | z19 | he0Var3.f(mg2Var) | he0Var3.h(a62Var2);
                        if (i10 == 4) {
                            z20 = true;
                        } else {
                            z20 = false;
                        }
                        zH6 = zF5 | z20 | he0Var3.h(z71Var2);
                        objL11 = he0Var3.L();
                        if (zH6) {
                            final i62 i62Var6 = i62Var4;
                            z71Var3 = z71Var2;
                            bu0Var6 = bu0Var5;
                            kd0 kd0Var6 = new kd0() { // from class: nv
                                @Override // defpackage.kd0
                                public final Object k(Object obj) {
                                    r62 r62Var2;
                                    lq0 lq0Var;
                                    lq0 lq0Var2;
                                    bu0 bu0Var11 = bu0Var6;
                                    jd1 jd1Var = bu0Var11.o;
                                    lq0 lq0Var3 = (lq0) obj;
                                    bu0Var11.h = lq0Var3;
                                    x62 x62VarD = bu0Var11.d();
                                    if (x62VarD != null) {
                                        x62VarD.b = lq0Var3;
                                    }
                                    if (z2) {
                                        tf0 tf0VarA = bu0Var11.a();
                                        tf0 tf0Var = tf0.g;
                                        a62 a62Var4 = a62Var2;
                                        i62 i62Var7 = i62Var6;
                                        if (tf0VarA == tf0Var) {
                                            if (((Boolean) bu0Var11.l.getValue()).booleanValue() && ((Boolean) ((tt0) mg2Var).a.getValue()).booleanValue()) {
                                                a62Var4.s();
                                            } else {
                                                a62Var4.m();
                                            }
                                            bu0Var11.m.setValue(Boolean.valueOf(dw1.q(a62Var4, true)));
                                            bu0Var11.n.setValue(Boolean.valueOf(dw1.q(a62Var4, false)));
                                            jd1Var.setValue(Boolean.valueOf(d72.c(i62Var7.b)));
                                        } else if (bu0Var11.a() == tf0.h) {
                                            jd1Var.setValue(Boolean.valueOf(dw1.q(a62Var4, true)));
                                        }
                                        z71 z71Var10 = z71Var3;
                                        np0.B(bu0Var11, i62Var7, z71Var10);
                                        x62 x62VarD2 = bu0Var11.d();
                                        if (x62VarD2 != null && (r62Var2 = bu0Var11.e) != null && bu0Var11.b() && (lq0Var = x62VarD2.b) != null && lq0Var.B() && (lq0Var2 = x62VarD2.c) != null) {
                                            w62 w62Var = x62VarD2.a;
                                            zj zjVar = new zj(lq0Var, (byte) 2);
                                            rl1 rl1VarP = qa1.p(lq0Var);
                                            rl1 rl1VarM = lq0Var.M(lq0Var2, false);
                                            if (sm.d((r62) r62Var2.a.b.get(), r62Var2)) {
                                                r62Var2.b.a(i62Var7, z71Var10, w62Var, zjVar, rl1VarP, rl1VarM);
                                            }
                                        }
                                    }
                                    return nc2.a;
                                }
                            };
                            he0Var3.g0(kd0Var6);
                            objL11 = kd0Var6;
                        } else {
                            final i62 i62Var7 = i62Var4;
                            z71Var3 = z71Var2;
                            bu0Var6 = bu0Var5;
                            kd0 kd0Var7 = new kd0() { // from class: nv
                                @Override // defpackage.kd0
                                public final Object k(Object obj) {
                                    r62 r62Var2;
                                    lq0 lq0Var;
                                    lq0 lq0Var2;
                                    bu0 bu0Var11 = bu0Var6;
                                    jd1 jd1Var = bu0Var11.o;
                                    lq0 lq0Var3 = (lq0) obj;
                                    bu0Var11.h = lq0Var3;
                                    x62 x62VarD = bu0Var11.d();
                                    if (x62VarD != null) {
                                        x62VarD.b = lq0Var3;
                                    }
                                    if (z2) {
                                        tf0 tf0VarA = bu0Var11.a();
                                        tf0 tf0Var = tf0.g;
                                        a62 a62Var4 = a62Var2;
                                        i62 i62Var8 = i62Var7;
                                        if (tf0VarA == tf0Var) {
                                            if (((Boolean) bu0Var11.l.getValue()).booleanValue() && ((Boolean) ((tt0) mg2Var).a.getValue()).booleanValue()) {
                                                a62Var4.s();
                                            } else {
                                                a62Var4.m();
                                            }
                                            bu0Var11.m.setValue(Boolean.valueOf(dw1.q(a62Var4, true)));
                                            bu0Var11.n.setValue(Boolean.valueOf(dw1.q(a62Var4, false)));
                                            jd1Var.setValue(Boolean.valueOf(d72.c(i62Var8.b)));
                                        } else if (bu0Var11.a() == tf0.h) {
                                            jd1Var.setValue(Boolean.valueOf(dw1.q(a62Var4, true)));
                                        }
                                        z71 z71Var10 = z71Var3;
                                        np0.B(bu0Var11, i62Var8, z71Var10);
                                        x62 x62VarD2 = bu0Var11.d();
                                        if (x62VarD2 != null && (r62Var2 = bu0Var11.e) != null && bu0Var11.b() && (lq0Var = x62VarD2.b) != null && lq0Var.B() && (lq0Var2 = x62VarD2.c) != null) {
                                            w62 w62Var = x62VarD2.a;
                                            zj zjVar = new zj(lq0Var, (byte) 2);
                                            rl1 rl1VarP = qa1.p(lq0Var);
                                            rl1 rl1VarM = lq0Var.M(lq0Var2, false);
                                            if (sm.d((r62) r62Var2.a.b.get(), r62Var2)) {
                                                r62Var2.b.a(i62Var8, z71Var10, w62Var, zjVar, rl1VarP, rl1VarM);
                                            }
                                        }
                                    }
                                    return nc2.a;
                                }
                            };
                            he0Var3.g0(kd0Var7);
                            objL11 = kd0Var7;
                        }
                        final p01 p01VarY2 = wi2.y(m01VarT, (kd0) objL11);
                        bu0 bu0Var11 = bu0Var6;
                        a62Var3 = a62Var2;
                        b2 = 2;
                        n62Var2 = n62Var;
                        bw bwVar2 = new bw(h92Var, i62Var, bu0Var11, z2, cg2Var instanceof ud1, z71Var3, a62Var3, wi0Var, o90Var);
                        bu0Var7 = bu0Var11;
                        if (!z2) {
                            z21 = false;
                        } else {
                            z21 = false;
                        }
                        if (z21) {
                            is0 is0Var2 = new is0(xy1Var, bu0Var7, i62Var, z71Var3, (byte) 2);
                            bu0Var7 = bu0Var7;
                            p01VarT2 = to1.t(m01VarT, is0Var2);
                        } else {
                            p01VarT2 = m01VarT;
                        }
                        zH7 = he0Var3.h(a62Var3);
                        objL12 = he0Var3.L();
                        if (zH7) {
                            objL12 = new lv(a62Var3, (byte) 0);
                            he0Var3.g0(objL12);
                        } else {
                            objL12 = new lv(a62Var3, (byte) 0);
                            he0Var3.g0(objL12);
                        }
                        qk.c(a62Var3, (kd0) objL12, he0Var3);
                        boolean zH18 = he0Var3.h(bu0Var7) | he0Var3.h(n62Var2);
                        if (i10 == 4) {
                            z22 = true;
                        } else {
                            z22 = false;
                        }
                        z23 = zH18 | z22 | ((i11 <= 32 && he0Var3.f(wi0Var)) || (i13 & 48) == 32);
                        objL13 = he0Var3.L();
                        if (z23) {
                            qv qvVar2 = new qv(bu0Var7, n62Var2, i62Var, wi0Var, (byte) 0);
                            wi0Var4 = wi0Var;
                            he0Var3.g0(qvVar2);
                            objL13 = qvVar2;
                        } else {
                            qv qvVar3 = new qv(bu0Var7, n62Var2, i62Var, wi0Var, (byte) 0);
                            wi0Var4 = wi0Var;
                            he0Var3.g0(qvVar3);
                            objL13 = qvVar3;
                        }
                        qk.c(wi0Var4, (kd0) objL13, he0Var3);
                        final kd0 rvVar2 = bu0Var7.v;
                        if (i2 == 1) {
                            z24 = true;
                        } else {
                            z24 = false;
                        }
                        final int i18 = wi0Var4.e;
                        p01 p01VarT4 = to1.t(m01VarT, new pd0() { // from class: i52
                            @Override // defpackage.pd0
                            public final Object d(Object obj, Object obj2, Object obj3) {
                                he0 he0Var5 = (he0) obj2;
                                ((Integer) obj3).getClass();
                                he0Var5.W(851809892);
                                Object objL24 = he0Var5.L();
                                wg wgVar4 = fs.a;
                                if (objL24 == wgVar4) {
                                    objL24 = new c72();
                                    he0Var5.g0(objL24);
                                }
                                c72 c72Var = (c72) objL24;
                                Object objL25 = he0Var5.L();
                                if (objL25 == wgVar4) {
                                    objL25 = new rx();
                                    he0Var5.g0(objL25);
                                }
                                h52 h52Var = new h52(bu0Var7, a62Var3, i62Var, z27, z24, c72Var, z71Var3, lc2Var, (rx) objL25, rvVar2, i18);
                                boolean zH19 = he0Var5.h(h52Var);
                                Object objL26 = he0Var5.L();
                                if (zH19 || objL26 == wgVar4) {
                                    j jVar = new j(1, h52Var, h52.class, "process", "process-ZmokQxo(Landroid/view/KeyEvent;)Z", 0, (byte) 5);
                                    he0Var5.g0(jVar);
                                    objL26 = jVar;
                                }
                                p01 p01VarJ = d91.J((kd0) ((zd0) objL26));
                                he0Var5.p(false);
                                return p01VarJ;
                            }
                        });
                        i12 = wi0Var4.d;
                        if (i12 == 7) {
                            z25 = false;
                        } else {
                            z25 = true;
                        }
                        boolean zBooleanValue2 = ((Boolean) d31VarQ.getValue()).booleanValue();
                        zG = he0Var3.g(z25) | he0Var3.h(n7Var);
                        objL14 = he0Var3.L();
                        if (zG) {
                            objL14 = new jt(z25, n7Var, b2);
                            he0Var3.g0(objL14);
                        } else {
                            objL14 = new jt(z25, n7Var, b2);
                            he0Var3.g0(objL14);
                        }
                        p01 p01VarR2 = d91.R(zBooleanValue2, z25, (zc0) objL14);
                        xy1Var2 = (ak) he0Var3.j(eg.a);
                        j4 = ((vo) he0Var3.j(eg.b)).a;
                        jB = to1.b(1308617531);
                        int i19 = vo.h;
                        if (!yb2.a(j4, jB)) {
                            xy1Var2 = new xy1(j4);
                        }
                        zH8 = he0Var3.h(bu0Var7) | he0Var3.f(xy1Var2);
                        objL15 = he0Var3.L();
                        if (zH8) {
                            objL15 = new h((Object) bu0Var7, xy1Var2, (byte) 5);
                            he0Var3.g0(objL15);
                        } else {
                            objL15 = new h((Object) bu0Var7, xy1Var2, (byte) 5);
                            he0Var3.g0(objL15);
                        }
                        p01 p01VarK2 = d91.K(tm0.E(p01Var.c(yi.n(m01VarT, (kd0) objL15)), n7Var, bu0Var7, a62Var3).c(p01VarR2).c(p01VarP), new aw(j90Var, bu0Var7));
                        b3 = 0;
                        final r52 r52Var3 = r52Var;
                        p01 p01VarC6 = wi2.y(d91.K(p01VarK2, new aw(bu0Var7, a62Var3, b3)).c(p01VarT4).c(new es(new pd0() { // from class: o52
                            @Override // defpackage.pd0
                            public final Object d(Object obj, Object obj2, Object obj3) {
                                r52 r52Var4 = r52Var3;
                                jd1 jd1Var = r52Var4.f;
                                he0 he0Var5 = (he0) obj2;
                                ((Integer) obj3).getClass();
                                he0Var5.W(-2137546592);
                                boolean z30 = ((ua1) jd1Var.getValue()) == ua1.f || !(he0Var5.j(xs.n) == mq0.g);
                                boolean zF6 = he0Var5.f(r52Var4);
                                Object objL24 = he0Var5.L();
                                wg wgVar4 = fs.a;
                                if (zF6 || objL24 == wgVar4) {
                                    objL24 = new rv1(r52Var4, (byte) 8);
                                    he0Var5.g0(objL24);
                                }
                                d31 d31VarQ2 = u71.q((kd0) objL24, he0Var5);
                                Object objL25 = he0Var5.L();
                                if (objL25 == wgVar4) {
                                    wy wyVar = new wy(new u9(d31VarQ2, (byte) 7));
                                    he0Var5.g0(wyVar);
                                    objL25 = wyVar;
                                }
                                ns1 ns1Var = (ns1) objL25;
                                boolean zF7 = he0Var5.f(ns1Var) | he0Var5.f(r52Var4);
                                Object objL26 = he0Var5.L();
                                if (zF7 || objL26 == wgVar4) {
                                    objL26 = new q52(ns1Var, r52Var4);
                                    he0Var5.g0(objL26);
                                }
                                p01 p01VarA2 = gs1.a((q52) objL26, (ua1) jd1Var.getValue(), z2 && r52Var4.b.g() != 0.0f, z30, f21Var);
                                he0Var5.p(false);
                                return p01VarA2;
                            }
                        })).c(p01VarC5).c(bwVar2), new rv(bu0Var7, b3)).c(new e3(new jm(a62Var3, rwVar2, (byte) 19)));
                        if (z2) {
                            b3 = 1;
                        }
                        if (b3 != 0) {
                            m01VarT = to1.t(m01VarT, new yl((Object) a62Var3, (byte) 7));
                        }
                        final p01 r13 = m01VarT;
                        final boolean r16 = b3;
                        final z71 z71Var10 = z71Var3;
                        final oj ojVar4 = ojVar2;
                        final p01 p01Var4 = p01VarT2;
                        final bu0 bu0Var12 = bu0Var7;
                        od0 od0Var2 = new od0() { // from class: sv
                            @Override // defpackage.od0
                            public final Object g(Object obj, Object obj2) {
                                he0 he0Var5 = (he0) obj;
                                int iIntValue = ((Integer) obj2).intValue();
                                if (he0Var5.O(iIntValue & 1, (iIntValue & 3) != 2)) {
                                    final bu0 bu0Var13 = bu0Var12;
                                    final k72 k72Var4 = k72Var;
                                    boolean z30 = i3;
                                    final int i110 = i2;
                                    final r52 r52Var4 = r52Var3;
                                    final i62 i62Var8 = i62Var;
                                    final cg2 cg2Var2 = cg2Var;
                                    final p01 p01Var5 = p01Var4;
                                    final p01 p01Var6 = p01VarL2;
                                    final p01 p01Var7 = p01VarY2;
                                    final p01 p01Var8 = r13;
                                    final oj ojVar5 = ojVar4;
                                    final a62 a62Var4 = a62Var3;
                                    final boolean z31 = r16;
                                    final kd0 kd0Var8 = kd0Var2;
                                    final z71 z71Var11 = z71Var10;
                                    final yz yzVar4 = yzVar3;
                                    final int i111 = z30 ? 1 : 0;
                                    uqVar.d(tm0.R(-44346382, new od0() { // from class: ov
                                        @Override // defpackage.od0
                                        public final Object g(Object obj3, Object obj4) {
                                            Object obj5;
                                            p01 ne2Var;
                                            final i62 i62Var9 = i62Var8;
                                            long j8 = i62Var9.b;
                                            he0 he0Var6 = (he0) obj3;
                                            int iIntValue2 = ((Integer) obj4).intValue();
                                            if (he0Var6.O(iIntValue2 & 1, (iIntValue2 & 3) != 2)) {
                                                final bu0 bu0Var14 = bu0Var13;
                                                p01 p01VarC7 = jx1.c(m01.a, ((h20) bu0Var14.g.getValue()).f, Float.NaN);
                                                boolean z32 = i111;
                                                final int i20 = i110;
                                                final k72 k72Var5 = k72Var4;
                                                final int i21 = z32 ? 1 : 0;
                                                p01 p01VarC8 = p01VarC7.c(new es(new pd0() { // from class: ig0
                                                    @Override // defpackage.pd0
                                                    public final Object d(Object obj6, Object obj7, Object obj8) {
                                                        he0 he0Var7 = (he0) obj7;
                                                        ((Integer) obj8).getClass();
                                                        he0Var7.W(408240218);
                                                        boolean z33 = i21;
                                                        int i22 = i20;
                                                        vy0.Y(z33 ? 1 : 0, i22);
                                                        m01 m01Var = m01.a;
                                                        if (z33 && i22 == Integer.MAX_VALUE) {
                                                            he0Var7.p(false);
                                                            return m01Var;
                                                        }
                                                        yz yzVar5 = (yz) he0Var7.j(xs.h);
                                                        aa0 aa0Var3 = (aa0) he0Var7.j(xs.k);
                                                        mq0 mq0Var = (mq0) he0Var7.j(xs.n);
                                                        k72 k72Var6 = k72Var5;
                                                        boolean zF6 = he0Var7.f(k72Var6) | he0Var7.d(mq0Var.ordinal());
                                                        Object objL24 = he0Var7.L();
                                                        wg wgVar4 = fs.a;
                                                        Object obj9 = objL24;
                                                        if (zF6 || objL24 == wgVar4) {
                                                            k72 k72VarP = ra1.p(k72Var6, mq0Var);
                                                            he0Var7.g0(k72VarP);
                                                            obj9 = k72VarP;
                                                        }
                                                        k72 k72Var7 = (k72) obj9;
                                                        boolean zF7 = he0Var7.f(aa0Var3) | he0Var7.f(k72Var7);
                                                        Object objL25 = he0Var7.L();
                                                        Object obj10 = objL25;
                                                        if (zF7 || objL25 == wgVar4) {
                                                            cz1 cz1Var = k72Var7.a;
                                                            w22 w22Var = cz1Var.f;
                                                            ya0 ya0Var = cz1Var.c;
                                                            if (ya0Var == null) {
                                                                ya0Var = ya0.h;
                                                            }
                                                            wa0 wa0Var = cz1Var.d;
                                                            int i23 = wa0Var != null ? wa0Var.a : 0;
                                                            xa0 xa0Var = cz1Var.e;
                                                            hb2 hb2VarB = ((ba0) aa0Var3).b(w22Var, ya0Var, i23, xa0Var != null ? xa0Var.a : 65535);
                                                            he0Var7.g0(hb2VarB);
                                                            obj10 = hb2VarB;
                                                        }
                                                        wz1 wz1Var = (wz1) obj10;
                                                        boolean zF8 = he0Var7.f(wz1Var.getValue()) | he0Var7.f(yzVar5) | he0Var7.f(aa0Var3) | he0Var7.f(k72Var6) | he0Var7.d(mq0Var.ordinal());
                                                        Object objL26 = he0Var7.L();
                                                        Object obj11 = objL26;
                                                        if (zF8 || objL26 == wgVar4) {
                                                            Integer numValueOf = Integer.valueOf((int) (y42.a(k72Var7, yzVar5, aa0Var3, y42.a, 1) & 4294967295L));
                                                            he0Var7.g0(numValueOf);
                                                            obj11 = numValueOf;
                                                        }
                                                        int iIntValue3 = ((Number) obj11).intValue();
                                                        boolean zF9 = he0Var7.f(k72Var6) | he0Var7.f(yzVar5) | he0Var7.f(aa0Var3) | he0Var7.d(mq0Var.ordinal()) | he0Var7.f(wz1Var.getValue());
                                                        Object objL27 = he0Var7.L();
                                                        Object obj12 = objL27;
                                                        if (zF9 || objL27 == wgVar4) {
                                                            StringBuilder sb = new StringBuilder();
                                                            String str = y42.a;
                                                            sb.append(str);
                                                            sb.append('\n');
                                                            sb.append(str);
                                                            Integer numValueOf2 = Integer.valueOf((int) (y42.a(k72Var7, yzVar5, aa0Var3, sb.toString(), 2) & 4294967295L));
                                                            he0Var7.g0(numValueOf2);
                                                            obj12 = numValueOf2;
                                                        }
                                                        int iIntValue4 = ((Number) obj12).intValue() - iIntValue3;
                                                        Integer numValueOf3 = z33 ? null : Integer.valueOf((((z33 ? 1 : 0) - 1) * iIntValue4) + iIntValue3);
                                                        Integer numValueOf4 = i22 != Integer.MAX_VALUE ? Integer.valueOf(((i22 - 1) * iIntValue4) + iIntValue3) : null;
                                                        p01 p01VarC9 = jx1.c(m01Var, numValueOf3 != null ? yzVar5.m0(numValueOf3.intValue()) : Float.NaN, numValueOf4 != null ? yzVar5.m0(numValueOf4.intValue()) : Float.NaN);
                                                        he0Var7.p(false);
                                                        return p01VarC9;
                                                    }
                                                }));
                                                boolean zH19 = he0Var6.h(bu0Var14);
                                                Object objL24 = he0Var6.L();
                                                if (zH19 || objL24 == fs.a) {
                                                    obj5 = objL24;
                                                    v8 v8Var = new v8(bu0Var14, (byte) 7);
                                                    he0Var6.g0(v8Var);
                                                    obj5 = v8Var;
                                                }
                                                obj5 = objL24;
                                                zc0 zc0Var = (zc0) obj5;
                                                r52 r52Var5 = r52Var4;
                                                ua1 ua1Var3 = (ua1) r52Var5.f.getValue();
                                                int i22 = d72.c;
                                                int iF = (int) (j8 >> 32);
                                                long j9 = r52Var5.e;
                                                if (iF == ((int) (j9 >> 32)) && (iF = (int) (j8 & 4294967295L)) == ((int) (4294967295L & j9))) {
                                                    iF = d72.f(j8);
                                                }
                                                r52Var5.e = j8;
                                                h92 h92VarA2 = jd2.a(cg2Var2, i62Var9.a);
                                                int iOrdinal = ua1Var3.ordinal();
                                                if (iOrdinal == 0) {
                                                    ne2Var = new ne2(r52Var5, iF, h92VarA2, zc0Var);
                                                } else {
                                                    if (iOrdinal != 1) {
                                                        dk.n();
                                                        return null;
                                                    }
                                                    ne2Var = new tg0(r52Var5, iF, h92VarA2, zc0Var);
                                                }
                                                p01 p01VarH = yi.h(to1.t(tm0.m(p01VarC8).c(ne2Var).c(p01Var5).c(p01Var6), new yl((Object) k72Var5, (byte) 8)).c(p01Var7).c(p01Var8), ojVar5);
                                                final a62 a62Var5 = a62Var4;
                                                final boolean z33 = z31;
                                                final kd0 kd0Var9 = kd0Var8;
                                                final z71 z71Var12 = z71Var11;
                                                final yz yzVar5 = yzVar4;
                                                qa1.a(p01VarH, tm0.R(1412697320, new od0() { // from class: pv
                                                    /* JADX WARN: Code duplicated, block: B:20:0x008f  */
                                                    @Override // defpackage.od0
                                                    public final Object g(Object obj6, Object obj7) {
                                                        boolean z34;
                                                        he0 he0Var7 = (he0) obj6;
                                                        int iIntValue3 = ((Integer) obj7).intValue();
                                                        if (he0Var7.O(iIntValue3 & 1, (iIntValue3 & 3) != 2)) {
                                                            bu0 bu0Var15 = bu0Var14;
                                                            vv vvVar = new vv(bu0Var15, kd0Var9, i62Var9, z71Var12, yzVar5, i20);
                                                            int iHashCode = Long.hashCode(he0Var7.T);
                                                            xe1 xe1VarL = he0Var7.l();
                                                            p01 p01VarI = to1.I(he0Var7, m01.a);
                                                            zr.d.getClass();
                                                            ws wsVar = yr.b;
                                                            he0Var7.Z();
                                                            if (he0Var7.S) {
                                                                he0Var7.k(wsVar);
                                                            } else {
                                                                he0Var7.j0();
                                                            }
                                                            dw1.z(yr.e, he0Var7, vvVar);
                                                            dw1.z(yr.d, he0Var7, xe1VarL);
                                                            dw1.p(he0Var7, Integer.valueOf(iHashCode), yr.f);
                                                            dw1.w(he0Var7, yr.g);
                                                            dw1.z(yr.c, he0Var7, p01VarI);
                                                            he0Var7.p(true);
                                                            tf0 tf0VarA = bu0Var15.a();
                                                            tf0 tf0Var = tf0.f;
                                                            boolean z35 = z33;
                                                            if (tf0VarA != tf0Var && bu0Var15.c() != null) {
                                                                lq0 lq0VarC = bu0Var15.c();
                                                                lq0VarC.getClass();
                                                                z34 = lq0VarC.B() && z35;
                                                            }
                                                            a62 a62Var6 = a62Var5;
                                                            np0.g(a62Var6, z34, he0Var7, 0);
                                                            if (bu0Var15.a() == tf0.h && z35) {
                                                                he0Var7.W(-714666198);
                                                                np0.h(a62Var6, he0Var7, 0);
                                                            } else {
                                                                he0Var7.W(-747377894);
                                                            }
                                                            he0Var7.p(false);
                                                        } else {
                                                            he0Var7.R();
                                                        }
                                                        return nc2.a;
                                                    }
                                                }, he0Var6), he0Var6, 48);
                                            } else {
                                                he0Var6.R();
                                            }
                                            return nc2.a;
                                        }
                                    }, he0Var5), he0Var5, 6);
                                } else {
                                    he0Var5.R();
                                }
                                return nc2.a;
                            }
                        };
                        he0Var2 = he0Var;
                        d(p01VarC6, a62Var3, tm0.R(-814563849, od0Var2, he0Var2), he0Var2, 384);
                    } else {
                        wi0Var2 = wi0Var;
                    }
                    bu0Var2 = bu0Var8;
                    z11 = z10;
                    if ((i13 & 48) == 32) {
                        z12 = true;
                    } else {
                        z12 = false;
                    }
                    zH = z11 | z12 | he0Var4.h(z71Var5) | he0Var4.h(rwVar) | he0Var4.h(ojVar) | he0Var4.h(a62Var);
                    objL6 = he0Var4.L();
                    if (zH) {
                        wi0Var3 = wi0Var2;
                        n62Var = n62Var3;
                        he0Var3 = he0Var4;
                        bu0Var3 = bu0Var2;
                        kd0 kd0Var8 = new kd0() { // from class: uv
                            @Override // defpackage.kd0
                            public final Object k(Object obj) {
                                x62 x62VarD;
                                s90 s90Var = (s90) obj;
                                bu0 bu0Var13 = bu0Var3;
                                boolean zB = bu0Var13.b();
                                boolean zA = s90Var.a();
                                nc2 nc2Var = nc2.a;
                                if (zB != zA) {
                                    bu0Var13.f.setValue(Boolean.valueOf(s90Var.a()));
                                    boolean zB2 = bu0Var13.b();
                                    i62 i62Var8 = i62Var;
                                    z71 z71Var11 = z71Var5;
                                    if (zB2 && z2) {
                                        np0.L(n62Var, bu0Var13, i62Var8, wi0Var3, z71Var11);
                                    } else {
                                        np0.p(bu0Var13);
                                    }
                                    if (s90Var.a() && (x62VarD = bu0Var13.d()) != null) {
                                        wi2.v(rwVar, null, new l7(ojVar, i62Var8, bu0Var13, x62VarD, z71Var11, null, (byte) 2), 3);
                                    }
                                    if (!s90Var.a()) {
                                        a62Var.d(null);
                                    }
                                }
                                return nc2Var;
                            }
                        };
                        i62Var4 = i62Var;
                        rwVar = rwVar;
                        ojVar2 = ojVar;
                        z13 = z2;
                        he0Var3.g0(kd0Var8);
                        objL6 = kd0Var8;
                    } else {
                        wi0Var3 = wi0Var2;
                        n62Var = n62Var3;
                        he0Var3 = he0Var4;
                        bu0Var3 = bu0Var2;
                        kd0 kd0Var9 = new kd0() { // from class: uv
                            @Override // defpackage.kd0
                            public final Object k(Object obj) {
                                x62 x62VarD;
                                s90 s90Var = (s90) obj;
                                bu0 bu0Var13 = bu0Var3;
                                boolean zB = bu0Var13.b();
                                boolean zA = s90Var.a();
                                nc2 nc2Var = nc2.a;
                                if (zB != zA) {
                                    bu0Var13.f.setValue(Boolean.valueOf(s90Var.a()));
                                    boolean zB2 = bu0Var13.b();
                                    i62 i62Var8 = i62Var;
                                    z71 z71Var11 = z71Var5;
                                    if (zB2 && z2) {
                                        np0.L(n62Var, bu0Var13, i62Var8, wi0Var3, z71Var11);
                                    } else {
                                        np0.p(bu0Var13);
                                    }
                                    if (s90Var.a() && (x62VarD = bu0Var13.d()) != null) {
                                        wi2.v(rwVar, null, new l7(ojVar, i62Var8, bu0Var13, x62VarD, z71Var11, null, (byte) 2), 3);
                                    }
                                    if (!s90Var.a()) {
                                        a62Var.d(null);
                                    }
                                }
                                return nc2Var;
                            }
                        };
                        i62Var4 = i62Var;
                        rwVar = rwVar;
                        ojVar2 = ojVar;
                        z13 = z2;
                        he0Var3.g0(kd0Var9);
                        objL6 = kd0Var9;
                    }
                    p01 p01VarP2 = wi2.p(to1.J(wa2.p(o90Var), (kd0) objL6), z13, f21Var);
                    d31VarQ = u71.q(Boolean.valueOf(z13), he0Var3);
                    boolean zF6 = he0Var3.f(d31VarQ) | he0Var3.h(bu0Var3) | he0Var3.h(n62Var) | he0Var3.h(a62Var);
                    if (i11 > 32) {
                        bu0Var4 = bu0Var3;
                        if ((i13 & 48) != 32) {
                            z14 = true;
                        } else {
                            z14 = false;
                        }
                    } else {
                        bu0Var4 = bu0Var3;
                        if ((i13 & 48) != 32) {
                            z14 = true;
                        } else {
                            z14 = false;
                        }
                    }
                    z15 = zF6 | z14;
                    Object objL24 = he0Var3.L();
                    if (z15) {
                        rw rwVar6 = rwVar;
                        a62Var2 = a62Var;
                        z71Var = z71Var5;
                        rwVar2 = rwVar6;
                        bu0Var5 = bu0Var4;
                        l7Var = new l7(bu0Var5, d31VarQ, n62Var, a62Var2, wi0Var3, null, (byte) 1);
                        he0Var3.g0(l7Var);
                    } else {
                        rw rwVar7 = rwVar;
                        a62Var2 = a62Var;
                        z71Var = z71Var5;
                        rwVar2 = rwVar7;
                        bu0Var5 = bu0Var4;
                        l7Var = new l7(bu0Var5, d31VarQ, n62Var, a62Var2, wi0Var3, null, (byte) 1);
                        he0Var3.g0(l7Var);
                    }
                    qk.e((od0) l7Var, he0Var3, nc2.a);
                    zH2 = he0Var3.h(bu0Var5);
                    objL7 = he0Var3.L();
                    if (zH2) {
                        objL7 = new rv(bu0Var5, (byte) 1);
                        he0Var3.g0(objL7);
                    } else {
                        objL7 = new rv(bu0Var5, (byte) 1);
                        he0Var3.g0(objL7);
                    }
                    s6 s6Var3 = new s6((kd0) objL7, (byte) 2);
                    m01VarT = m01.a;
                    p01VarA = o22.a(m01VarT, 8675309, s6Var3);
                    boolean zH19 = he0Var3.h(bu0Var5);
                    if (i9 == 16384) {
                        z16 = true;
                    } else {
                        z16 = false;
                    }
                    boolean z211 = zH19 | z16;
                    if (i8 == 2048) {
                        z17 = true;
                    } else {
                        z17 = false;
                    }
                    zH3 = z211 | z17 | he0Var3.h(z71Var) | he0Var3.h(a62Var2);
                    objL8 = he0Var3.L();
                    if (zH3) {
                        z71 z71Var11 = z71Var;
                        p01Var2 = p01VarA;
                        mv mvVar4 = new mv(bu0Var5, o90Var, z2, a62Var2, z71Var11);
                        z71Var2 = z71Var11;
                        he0Var3.g0(mvVar4);
                        objL8 = mvVar4;
                    } else {
                        z71 z71Var12 = z71Var;
                        p01Var2 = p01VarA;
                        mv mvVar5 = new mv(bu0Var5, o90Var, z2, a62Var2, z71Var12);
                        z71Var2 = z71Var12;
                        he0Var3.g0(mvVar5);
                        objL8 = mvVar5;
                    }
                    kd0Var3 = (kd0) objL8;
                    if (z2) {
                        p01VarT = to1.t(p01Var2, new av(kd0Var3, f21Var, (byte) 4));
                    } else {
                        p01VarT = p01Var2;
                    }
                    dx1 dx1Var3 = a62Var2.A;
                    y52 y52Var3 = a62Var2.z;
                    zH4 = he0Var3.h(a62Var2);
                    objL9 = he0Var3.L();
                    if (zH4) {
                        objL9 = new s6(a62Var2, (byte) 1);
                        he0Var3.g0(objL9);
                    } else {
                        objL9 = new s6(a62Var2, (byte) 1);
                        he0Var3.g0(objL9);
                    }
                    p01 p01VarC7 = p01VarT.c(new n22(dx1Var3, y52Var3, (PointerInputEventHandler) objL9, 4));
                    ch1.a.getClass();
                    p01 p01VarC8 = p01VarC7.c(new ah1());
                    boolean zH110 = he0Var3.h(bu0Var5);
                    if (i10 == 4) {
                        z18 = true;
                    } else {
                        z18 = false;
                    }
                    zH5 = zH110 | z18 | he0Var3.h(z71Var2);
                    objL10 = he0Var3.L();
                    if (zH5) {
                        objL10 = new ia((Object) bu0Var5, (Object) i62Var4, (Object) z71Var2, (byte) 3);
                        he0Var3.g0(objL10);
                    } else {
                        objL10 = new ia((Object) bu0Var5, (Object) i62Var4, (Object) z71Var2, (byte) 3);
                        he0Var3.g0(objL10);
                    }
                    final p01 p01VarL3 = yi.l(m01VarT, (kd0) objL10);
                    boolean zH111 = he0Var3.h(bu0Var5);
                    if (i8 == 2048) {
                        z19 = true;
                    } else {
                        z19 = false;
                    }
                    boolean zF7 = zH111 | z19 | he0Var3.f(mg2Var) | he0Var3.h(a62Var2);
                    if (i10 == 4) {
                        z20 = true;
                    } else {
                        z20 = false;
                    }
                    zH6 = zF7 | z20 | he0Var3.h(z71Var2);
                    objL11 = he0Var3.L();
                    if (zH6) {
                        final i62 i62Var8 = i62Var4;
                        z71Var3 = z71Var2;
                        bu0Var6 = bu0Var5;
                        kd0 kd0Var10 = new kd0() { // from class: nv
                            @Override // defpackage.kd0
                            public final Object k(Object obj) {
                                r62 r62Var2;
                                lq0 lq0Var;
                                lq0 lq0Var2;
                                bu0 bu0Var13 = bu0Var6;
                                jd1 jd1Var = bu0Var13.o;
                                lq0 lq0Var3 = (lq0) obj;
                                bu0Var13.h = lq0Var3;
                                x62 x62VarD = bu0Var13.d();
                                if (x62VarD != null) {
                                    x62VarD.b = lq0Var3;
                                }
                                if (z2) {
                                    tf0 tf0VarA = bu0Var13.a();
                                    tf0 tf0Var = tf0.g;
                                    a62 a62Var4 = a62Var2;
                                    i62 i62Var9 = i62Var8;
                                    if (tf0VarA == tf0Var) {
                                        if (((Boolean) bu0Var13.l.getValue()).booleanValue() && ((Boolean) ((tt0) mg2Var).a.getValue()).booleanValue()) {
                                            a62Var4.s();
                                        } else {
                                            a62Var4.m();
                                        }
                                        bu0Var13.m.setValue(Boolean.valueOf(dw1.q(a62Var4, true)));
                                        bu0Var13.n.setValue(Boolean.valueOf(dw1.q(a62Var4, false)));
                                        jd1Var.setValue(Boolean.valueOf(d72.c(i62Var9.b)));
                                    } else if (bu0Var13.a() == tf0.h) {
                                        jd1Var.setValue(Boolean.valueOf(dw1.q(a62Var4, true)));
                                    }
                                    z71 z71Var13 = z71Var3;
                                    np0.B(bu0Var13, i62Var9, z71Var13);
                                    x62 x62VarD2 = bu0Var13.d();
                                    if (x62VarD2 != null && (r62Var2 = bu0Var13.e) != null && bu0Var13.b() && (lq0Var = x62VarD2.b) != null && lq0Var.B() && (lq0Var2 = x62VarD2.c) != null) {
                                        w62 w62Var = x62VarD2.a;
                                        zj zjVar = new zj(lq0Var, (byte) 2);
                                        rl1 rl1VarP = qa1.p(lq0Var);
                                        rl1 rl1VarM = lq0Var.M(lq0Var2, false);
                                        if (sm.d((r62) r62Var2.a.b.get(), r62Var2)) {
                                            r62Var2.b.a(i62Var9, z71Var13, w62Var, zjVar, rl1VarP, rl1VarM);
                                        }
                                    }
                                }
                                return nc2.a;
                            }
                        };
                        he0Var3.g0(kd0Var10);
                        objL11 = kd0Var10;
                    } else {
                        final i62 i62Var9 = i62Var4;
                        z71Var3 = z71Var2;
                        bu0Var6 = bu0Var5;
                        kd0 kd0Var11 = new kd0() { // from class: nv
                            @Override // defpackage.kd0
                            public final Object k(Object obj) {
                                r62 r62Var2;
                                lq0 lq0Var;
                                lq0 lq0Var2;
                                bu0 bu0Var13 = bu0Var6;
                                jd1 jd1Var = bu0Var13.o;
                                lq0 lq0Var3 = (lq0) obj;
                                bu0Var13.h = lq0Var3;
                                x62 x62VarD = bu0Var13.d();
                                if (x62VarD != null) {
                                    x62VarD.b = lq0Var3;
                                }
                                if (z2) {
                                    tf0 tf0VarA = bu0Var13.a();
                                    tf0 tf0Var = tf0.g;
                                    a62 a62Var4 = a62Var2;
                                    i62 i62Var10 = i62Var9;
                                    if (tf0VarA == tf0Var) {
                                        if (((Boolean) bu0Var13.l.getValue()).booleanValue() && ((Boolean) ((tt0) mg2Var).a.getValue()).booleanValue()) {
                                            a62Var4.s();
                                        } else {
                                            a62Var4.m();
                                        }
                                        bu0Var13.m.setValue(Boolean.valueOf(dw1.q(a62Var4, true)));
                                        bu0Var13.n.setValue(Boolean.valueOf(dw1.q(a62Var4, false)));
                                        jd1Var.setValue(Boolean.valueOf(d72.c(i62Var10.b)));
                                    } else if (bu0Var13.a() == tf0.h) {
                                        jd1Var.setValue(Boolean.valueOf(dw1.q(a62Var4, true)));
                                    }
                                    z71 z71Var13 = z71Var3;
                                    np0.B(bu0Var13, i62Var10, z71Var13);
                                    x62 x62VarD2 = bu0Var13.d();
                                    if (x62VarD2 != null && (r62Var2 = bu0Var13.e) != null && bu0Var13.b() && (lq0Var = x62VarD2.b) != null && lq0Var.B() && (lq0Var2 = x62VarD2.c) != null) {
                                        w62 w62Var = x62VarD2.a;
                                        zj zjVar = new zj(lq0Var, (byte) 2);
                                        rl1 rl1VarP = qa1.p(lq0Var);
                                        rl1 rl1VarM = lq0Var.M(lq0Var2, false);
                                        if (sm.d((r62) r62Var2.a.b.get(), r62Var2)) {
                                            r62Var2.b.a(i62Var10, z71Var13, w62Var, zjVar, rl1VarP, rl1VarM);
                                        }
                                    }
                                }
                                return nc2.a;
                            }
                        };
                        he0Var3.g0(kd0Var11);
                        objL11 = kd0Var11;
                    }
                    final p01 p01VarY3 = wi2.y(m01VarT, (kd0) objL11);
                    bu0 bu0Var13 = bu0Var6;
                    a62Var3 = a62Var2;
                    b2 = 2;
                    n62Var2 = n62Var;
                    bw bwVar3 = new bw(h92Var, i62Var, bu0Var13, z2, cg2Var instanceof ud1, z71Var3, a62Var3, wi0Var, o90Var);
                    bu0Var7 = bu0Var13;
                    if (!z2) {
                        z21 = false;
                    } else {
                        z21 = false;
                    }
                    if (z21) {
                        is0 is0Var3 = new is0(xy1Var, bu0Var7, i62Var, z71Var3, (byte) 2);
                        bu0Var7 = bu0Var7;
                        p01VarT2 = to1.t(m01VarT, is0Var3);
                    } else {
                        p01VarT2 = m01VarT;
                    }
                    zH7 = he0Var3.h(a62Var3);
                    objL12 = he0Var3.L();
                    if (zH7) {
                        objL12 = new lv(a62Var3, (byte) 0);
                        he0Var3.g0(objL12);
                    } else {
                        objL12 = new lv(a62Var3, (byte) 0);
                        he0Var3.g0(objL12);
                    }
                    qk.c(a62Var3, (kd0) objL12, he0Var3);
                    boolean zH112 = he0Var3.h(bu0Var7) | he0Var3.h(n62Var2);
                    if (i10 == 4) {
                        z22 = true;
                    } else {
                        z22 = false;
                    }
                    z23 = zH112 | z22 | ((i11 <= 32 && he0Var3.f(wi0Var)) || (i13 & 48) == 32);
                    objL13 = he0Var3.L();
                    if (z23) {
                        qv qvVar4 = new qv(bu0Var7, n62Var2, i62Var, wi0Var, (byte) 0);
                        wi0Var4 = wi0Var;
                        he0Var3.g0(qvVar4);
                        objL13 = qvVar4;
                    } else {
                        qv qvVar5 = new qv(bu0Var7, n62Var2, i62Var, wi0Var, (byte) 0);
                        wi0Var4 = wi0Var;
                        he0Var3.g0(qvVar5);
                        objL13 = qvVar5;
                    }
                    qk.c(wi0Var4, (kd0) objL13, he0Var3);
                    final kd0 rvVar3 = bu0Var7.v;
                    if (i2 == 1) {
                        z24 = true;
                    } else {
                        z24 = false;
                    }
                    final int i110 = wi0Var4.e;
                    p01 p01VarT5 = to1.t(m01VarT, new pd0() { // from class: i52
                        @Override // defpackage.pd0
                        public final Object d(Object obj, Object obj2, Object obj3) {
                            he0 he0Var5 = (he0) obj2;
                            ((Integer) obj3).getClass();
                            he0Var5.W(851809892);
                            Object objL25 = he0Var5.L();
                            wg wgVar4 = fs.a;
                            if (objL25 == wgVar4) {
                                objL25 = new c72();
                                he0Var5.g0(objL25);
                            }
                            c72 c72Var = (c72) objL25;
                            Object objL26 = he0Var5.L();
                            if (objL26 == wgVar4) {
                                objL26 = new rx();
                                he0Var5.g0(objL26);
                            }
                            h52 h52Var = new h52(bu0Var7, a62Var3, i62Var, z27, z24, c72Var, z71Var3, lc2Var, (rx) objL26, rvVar3, i110);
                            boolean zH113 = he0Var5.h(h52Var);
                            Object objL27 = he0Var5.L();
                            if (zH113 || objL27 == wgVar4) {
                                j jVar = new j(1, h52Var, h52.class, "process", "process-ZmokQxo(Landroid/view/KeyEvent;)Z", 0, (byte) 5);
                                he0Var5.g0(jVar);
                                objL27 = jVar;
                            }
                            p01 p01VarJ = d91.J((kd0) ((zd0) objL27));
                            he0Var5.p(false);
                            return p01VarJ;
                        }
                    });
                    i12 = wi0Var4.d;
                    if (i12 == 7) {
                        z25 = false;
                    } else {
                        z25 = true;
                    }
                    boolean zBooleanValue3 = ((Boolean) d31VarQ.getValue()).booleanValue();
                    zG = he0Var3.g(z25) | he0Var3.h(n7Var);
                    objL14 = he0Var3.L();
                    if (zG) {
                        objL14 = new jt(z25, n7Var, b2);
                        he0Var3.g0(objL14);
                    } else {
                        objL14 = new jt(z25, n7Var, b2);
                        he0Var3.g0(objL14);
                    }
                    p01 p01VarR3 = d91.R(zBooleanValue3, z25, (zc0) objL14);
                    xy1Var2 = (ak) he0Var3.j(eg.a);
                    j4 = ((vo) he0Var3.j(eg.b)).a;
                    jB = to1.b(1308617531);
                    int i111 = vo.h;
                    if (!yb2.a(j4, jB)) {
                        xy1Var2 = new xy1(j4);
                    }
                    zH8 = he0Var3.h(bu0Var7) | he0Var3.f(xy1Var2);
                    objL15 = he0Var3.L();
                    if (zH8) {
                        objL15 = new h((Object) bu0Var7, xy1Var2, (byte) 5);
                        he0Var3.g0(objL15);
                    } else {
                        objL15 = new h((Object) bu0Var7, xy1Var2, (byte) 5);
                        he0Var3.g0(objL15);
                    }
                    p01 p01VarK3 = d91.K(tm0.E(p01Var.c(yi.n(m01VarT, (kd0) objL15)), n7Var, bu0Var7, a62Var3).c(p01VarR3).c(p01VarP2), new aw(j90Var, bu0Var7));
                    b3 = 0;
                    final r52 r52Var4 = r52Var;
                    p01 p01VarC9 = wi2.y(d91.K(p01VarK3, new aw(bu0Var7, a62Var3, b3)).c(p01VarT5).c(new es(new pd0() { // from class: o52
                        @Override // defpackage.pd0
                        public final Object d(Object obj, Object obj2, Object obj3) {
                            r52 r52Var5 = r52Var4;
                            jd1 jd1Var = r52Var5.f;
                            he0 he0Var5 = (he0) obj2;
                            ((Integer) obj3).getClass();
                            he0Var5.W(-2137546592);
                            boolean z30 = ((ua1) jd1Var.getValue()) == ua1.f || !(he0Var5.j(xs.n) == mq0.g);
                            boolean zF8 = he0Var5.f(r52Var5);
                            Object objL25 = he0Var5.L();
                            wg wgVar4 = fs.a;
                            if (zF8 || objL25 == wgVar4) {
                                objL25 = new rv1(r52Var5, (byte) 8);
                                he0Var5.g0(objL25);
                            }
                            d31 d31VarQ2 = u71.q((kd0) objL25, he0Var5);
                            Object objL26 = he0Var5.L();
                            if (objL26 == wgVar4) {
                                wy wyVar = new wy(new u9(d31VarQ2, (byte) 7));
                                he0Var5.g0(wyVar);
                                objL26 = wyVar;
                            }
                            ns1 ns1Var = (ns1) objL26;
                            boolean zF9 = he0Var5.f(ns1Var) | he0Var5.f(r52Var5);
                            Object objL27 = he0Var5.L();
                            if (zF9 || objL27 == wgVar4) {
                                objL27 = new q52(ns1Var, r52Var5);
                                he0Var5.g0(objL27);
                            }
                            p01 p01VarA2 = gs1.a((q52) objL27, (ua1) jd1Var.getValue(), z2 && r52Var5.b.g() != 0.0f, z30, f21Var);
                            he0Var5.p(false);
                            return p01VarA2;
                        }
                    })).c(p01VarC8).c(bwVar3), new rv(bu0Var7, b3)).c(new e3(new jm(a62Var3, rwVar2, (byte) 19)));
                    if (z2) {
                        b3 = 1;
                    }
                    if (b3 != 0) {
                        m01VarT = to1.t(m01VarT, new yl((Object) a62Var3, (byte) 7));
                    }
                    final p01 r14 = m01VarT;
                    final boolean r17 = b3;
                    final z71 z71Var13 = z71Var3;
                    final oj ojVar5 = ojVar2;
                    final p01 p01Var5 = p01VarT2;
                    final bu0 bu0Var14 = bu0Var7;
                    od0 od0Var3 = new od0() { // from class: sv
                        @Override // defpackage.od0
                        public final Object g(Object obj, Object obj2) {
                            he0 he0Var5 = (he0) obj;
                            int iIntValue = ((Integer) obj2).intValue();
                            if (he0Var5.O(iIntValue & 1, (iIntValue & 3) != 2)) {
                                final bu0 bu0Var15 = bu0Var14;
                                final k72 k72Var4 = k72Var;
                                boolean z30 = i3;
                                final int i112 = i2;
                                final r52 r52Var5 = r52Var4;
                                final i62 i62Var10 = i62Var;
                                final cg2 cg2Var2 = cg2Var;
                                final p01 p01Var6 = p01Var5;
                                final p01 p01Var7 = p01VarL3;
                                final p01 p01Var8 = p01VarY3;
                                final p01 p01Var9 = r14;
                                final oj ojVar6 = ojVar5;
                                final a62 a62Var4 = a62Var3;
                                final boolean z31 = r17;
                                final kd0 kd0Var12 = kd0Var2;
                                final z71 z71Var14 = z71Var13;
                                final yz yzVar4 = yzVar3;
                                final int i113 = z30 ? 1 : 0;
                                uqVar.d(tm0.R(-44346382, new od0() { // from class: ov
                                    @Override // defpackage.od0
                                    public final Object g(Object obj3, Object obj4) {
                                        Object obj5;
                                        p01 ne2Var;
                                        final i62 i62Var11 = i62Var10;
                                        long j8 = i62Var11.b;
                                        he0 he0Var6 = (he0) obj3;
                                        int iIntValue2 = ((Integer) obj4).intValue();
                                        if (he0Var6.O(iIntValue2 & 1, (iIntValue2 & 3) != 2)) {
                                            final bu0 bu0Var16 = bu0Var15;
                                            p01 p01VarC10 = jx1.c(m01.a, ((h20) bu0Var16.g.getValue()).f, Float.NaN);
                                            boolean z32 = i113;
                                            final int i20 = i112;
                                            final k72 k72Var5 = k72Var4;
                                            final int i21 = z32 ? 1 : 0;
                                            p01 p01VarC11 = p01VarC10.c(new es(new pd0() { // from class: ig0
                                                @Override // defpackage.pd0
                                                public final Object d(Object obj6, Object obj7, Object obj8) {
                                                    he0 he0Var7 = (he0) obj7;
                                                    ((Integer) obj8).getClass();
                                                    he0Var7.W(408240218);
                                                    boolean z33 = i21;
                                                    int i22 = i20;
                                                    vy0.Y(z33 ? 1 : 0, i22);
                                                    m01 m01Var = m01.a;
                                                    if (z33 && i22 == Integer.MAX_VALUE) {
                                                        he0Var7.p(false);
                                                        return m01Var;
                                                    }
                                                    yz yzVar5 = (yz) he0Var7.j(xs.h);
                                                    aa0 aa0Var3 = (aa0) he0Var7.j(xs.k);
                                                    mq0 mq0Var = (mq0) he0Var7.j(xs.n);
                                                    k72 k72Var6 = k72Var5;
                                                    boolean zF8 = he0Var7.f(k72Var6) | he0Var7.d(mq0Var.ordinal());
                                                    Object objL25 = he0Var7.L();
                                                    wg wgVar4 = fs.a;
                                                    Object obj9 = objL25;
                                                    if (zF8 || objL25 == wgVar4) {
                                                        k72 k72VarP = ra1.p(k72Var6, mq0Var);
                                                        he0Var7.g0(k72VarP);
                                                        obj9 = k72VarP;
                                                    }
                                                    k72 k72Var7 = (k72) obj9;
                                                    boolean zF9 = he0Var7.f(aa0Var3) | he0Var7.f(k72Var7);
                                                    Object objL26 = he0Var7.L();
                                                    Object obj10 = objL26;
                                                    if (zF9 || objL26 == wgVar4) {
                                                        cz1 cz1Var = k72Var7.a;
                                                        w22 w22Var = cz1Var.f;
                                                        ya0 ya0Var = cz1Var.c;
                                                        if (ya0Var == null) {
                                                            ya0Var = ya0.h;
                                                        }
                                                        wa0 wa0Var = cz1Var.d;
                                                        int i23 = wa0Var != null ? wa0Var.a : 0;
                                                        xa0 xa0Var = cz1Var.e;
                                                        hb2 hb2VarB = ((ba0) aa0Var3).b(w22Var, ya0Var, i23, xa0Var != null ? xa0Var.a : 65535);
                                                        he0Var7.g0(hb2VarB);
                                                        obj10 = hb2VarB;
                                                    }
                                                    wz1 wz1Var = (wz1) obj10;
                                                    boolean zF10 = he0Var7.f(wz1Var.getValue()) | he0Var7.f(yzVar5) | he0Var7.f(aa0Var3) | he0Var7.f(k72Var6) | he0Var7.d(mq0Var.ordinal());
                                                    Object objL27 = he0Var7.L();
                                                    Object obj11 = objL27;
                                                    if (zF10 || objL27 == wgVar4) {
                                                        Integer numValueOf = Integer.valueOf((int) (y42.a(k72Var7, yzVar5, aa0Var3, y42.a, 1) & 4294967295L));
                                                        he0Var7.g0(numValueOf);
                                                        obj11 = numValueOf;
                                                    }
                                                    int iIntValue3 = ((Number) obj11).intValue();
                                                    boolean zF11 = he0Var7.f(k72Var6) | he0Var7.f(yzVar5) | he0Var7.f(aa0Var3) | he0Var7.d(mq0Var.ordinal()) | he0Var7.f(wz1Var.getValue());
                                                    Object objL28 = he0Var7.L();
                                                    Object obj12 = objL28;
                                                    if (zF11 || objL28 == wgVar4) {
                                                        StringBuilder sb = new StringBuilder();
                                                        String str = y42.a;
                                                        sb.append(str);
                                                        sb.append('\n');
                                                        sb.append(str);
                                                        Integer numValueOf2 = Integer.valueOf((int) (y42.a(k72Var7, yzVar5, aa0Var3, sb.toString(), 2) & 4294967295L));
                                                        he0Var7.g0(numValueOf2);
                                                        obj12 = numValueOf2;
                                                    }
                                                    int iIntValue4 = ((Number) obj12).intValue() - iIntValue3;
                                                    Integer numValueOf3 = z33 ? null : Integer.valueOf((((z33 ? 1 : 0) - 1) * iIntValue4) + iIntValue3);
                                                    Integer numValueOf4 = i22 != Integer.MAX_VALUE ? Integer.valueOf(((i22 - 1) * iIntValue4) + iIntValue3) : null;
                                                    p01 p01VarC12 = jx1.c(m01Var, numValueOf3 != null ? yzVar5.m0(numValueOf3.intValue()) : Float.NaN, numValueOf4 != null ? yzVar5.m0(numValueOf4.intValue()) : Float.NaN);
                                                    he0Var7.p(false);
                                                    return p01VarC12;
                                                }
                                            }));
                                            boolean zH113 = he0Var6.h(bu0Var16);
                                            Object objL25 = he0Var6.L();
                                            if (zH113 || objL25 == fs.a) {
                                                obj5 = objL25;
                                                v8 v8Var = new v8(bu0Var16, (byte) 7);
                                                he0Var6.g0(v8Var);
                                                obj5 = v8Var;
                                            }
                                            obj5 = objL25;
                                            zc0 zc0Var = (zc0) obj5;
                                            r52 r52Var6 = r52Var5;
                                            ua1 ua1Var3 = (ua1) r52Var6.f.getValue();
                                            int i22 = d72.c;
                                            int iF = (int) (j8 >> 32);
                                            long j9 = r52Var6.e;
                                            if (iF == ((int) (j9 >> 32)) && (iF = (int) (j8 & 4294967295L)) == ((int) (4294967295L & j9))) {
                                                iF = d72.f(j8);
                                            }
                                            r52Var6.e = j8;
                                            h92 h92VarA2 = jd2.a(cg2Var2, i62Var11.a);
                                            int iOrdinal = ua1Var3.ordinal();
                                            if (iOrdinal == 0) {
                                                ne2Var = new ne2(r52Var6, iF, h92VarA2, zc0Var);
                                            } else {
                                                if (iOrdinal != 1) {
                                                    dk.n();
                                                    return null;
                                                }
                                                ne2Var = new tg0(r52Var6, iF, h92VarA2, zc0Var);
                                            }
                                            p01 p01VarH = yi.h(to1.t(tm0.m(p01VarC11).c(ne2Var).c(p01Var6).c(p01Var7), new yl((Object) k72Var5, (byte) 8)).c(p01Var8).c(p01Var9), ojVar6);
                                            final a62 a62Var5 = a62Var4;
                                            final boolean z33 = z31;
                                            final kd0 kd0Var13 = kd0Var12;
                                            final z71 z71Var15 = z71Var14;
                                            final yz yzVar5 = yzVar4;
                                            qa1.a(p01VarH, tm0.R(1412697320, new od0() { // from class: pv
                                                /* JADX WARN: Code duplicated, block: B:20:0x008f  */
                                                @Override // defpackage.od0
                                                public final Object g(Object obj6, Object obj7) {
                                                    boolean z34;
                                                    he0 he0Var7 = (he0) obj6;
                                                    int iIntValue3 = ((Integer) obj7).intValue();
                                                    if (he0Var7.O(iIntValue3 & 1, (iIntValue3 & 3) != 2)) {
                                                        bu0 bu0Var17 = bu0Var16;
                                                        vv vvVar = new vv(bu0Var17, kd0Var13, i62Var11, z71Var15, yzVar5, i20);
                                                        int iHashCode = Long.hashCode(he0Var7.T);
                                                        xe1 xe1VarL = he0Var7.l();
                                                        p01 p01VarI = to1.I(he0Var7, m01.a);
                                                        zr.d.getClass();
                                                        ws wsVar = yr.b;
                                                        he0Var7.Z();
                                                        if (he0Var7.S) {
                                                            he0Var7.k(wsVar);
                                                        } else {
                                                            he0Var7.j0();
                                                        }
                                                        dw1.z(yr.e, he0Var7, vvVar);
                                                        dw1.z(yr.d, he0Var7, xe1VarL);
                                                        dw1.p(he0Var7, Integer.valueOf(iHashCode), yr.f);
                                                        dw1.w(he0Var7, yr.g);
                                                        dw1.z(yr.c, he0Var7, p01VarI);
                                                        he0Var7.p(true);
                                                        tf0 tf0VarA = bu0Var17.a();
                                                        tf0 tf0Var = tf0.f;
                                                        boolean z35 = z33;
                                                        if (tf0VarA != tf0Var && bu0Var17.c() != null) {
                                                            lq0 lq0VarC = bu0Var17.c();
                                                            lq0VarC.getClass();
                                                            z34 = lq0VarC.B() && z35;
                                                        }
                                                        a62 a62Var6 = a62Var5;
                                                        np0.g(a62Var6, z34, he0Var7, 0);
                                                        if (bu0Var17.a() == tf0.h && z35) {
                                                            he0Var7.W(-714666198);
                                                            np0.h(a62Var6, he0Var7, 0);
                                                        } else {
                                                            he0Var7.W(-747377894);
                                                        }
                                                        he0Var7.p(false);
                                                    } else {
                                                        he0Var7.R();
                                                    }
                                                    return nc2.a;
                                                }
                                            }, he0Var6), he0Var6, 48);
                                        } else {
                                            he0Var6.R();
                                        }
                                        return nc2.a;
                                    }
                                }, he0Var5), he0Var5, 6);
                            } else {
                                he0Var5.R();
                            }
                            return nc2.a;
                        }
                    };
                    he0Var2 = he0Var;
                    d(p01VarC9, a62Var3, tm0.R(-814563849, od0Var3, he0Var2), he0Var2, 384);
                }
                if (z4) {
                    s40 s40Var3 = (s40) sk0Var.h;
                    s40Var3.d = -1;
                    s40Var3.e = -1;
                    i62Var2 = i62Var;
                    i62VarA = i62.a(i62Var2, null, 0L, 3);
                } else {
                    s40 s40Var4 = (s40) sk0Var.h;
                    s40Var4.d = -1;
                    s40Var4.e = -1;
                    i62Var2 = i62Var;
                    i62VarA = i62.a(i62Var2, null, 0L, 3);
                }
                i62Var3 = (i62) sk0Var.g;
                sk0Var.g = i62VarA;
                if (r62Var != null) {
                    r62Var.a(i62Var3, i62VarA);
                }
                objL = he0Var4.L();
                wgVar2 = wgVar;
                if (objL == wgVar2) {
                    objL = new lc2();
                    he0Var4.g0(objL);
                }
                lc2Var = (lc2) objL;
                jCurrentTimeMillis = System.currentTimeMillis();
                if (lc2Var.e) {
                    lc2Var.d = Long.valueOf(jCurrentTimeMillis);
                    lc2Var.a(i62Var2);
                } else {
                    l2 = lc2Var.d;
                    if (jCurrentTimeMillis > (l2 != null ? l2.longValue() : 0L) + 5000) {
                        lc2Var.d = Long.valueOf(jCurrentTimeMillis);
                        lc2Var.a(i62Var2);
                    }
                }
                objL2 = he0Var4.L();
                if (objL2 == wgVar2) {
                    objL2 = qk.y(he0Var4);
                    he0Var4.g0(objL2);
                }
                rwVar = (rw) objL2;
                objL3 = he0Var4.L();
                if (objL3 == wgVar2) {
                    objL3 = new oj();
                    he0Var4.g0(objL3);
                }
                ojVar = (oj) objL3;
                objL4 = he0Var4.L();
                if (objL4 == wgVar2) {
                    objL4 = new a62(lc2Var);
                    he0Var4.g0(objL4);
                }
                a62Var = (a62) objL4;
                a62Var.b = z71Var5;
                a62Var.f = cg2Var;
                a62Var.c = bu0Var8.v;
                a62Var.d = bu0Var8;
                a62Var.e.setValue(i62Var2);
                a62Var.w = new d72(j2);
                a62Var.h = (eo) he0Var4.j(xs.f);
                a62Var.i = rwVar;
                a62Var.k = (ag0) he0Var4.j(xs.l);
                a62Var.l = o90Var;
                final boolean z212 = true;
                a62Var.m.setValue(true);
                a62Var.n.setValue(Boolean.valueOf(z2));
                he0Var4.W(1966756105);
                ow0Var = k72Var3.a.k;
                k40 k40Var2 = ng1.a;
                he0Var4.W(430530635);
                if (Build.VERSION.SDK_INT < 28) {
                    he0Var4.p(false);
                    z6 = false;
                    ig1Var = null;
                } else {
                    context = (Context) he0Var4.j(r5.b);
                    iwVar = (iw) he0Var4.j(ng1.a);
                    zF = he0Var4.f(iwVar) | he0Var4.f(context) | he0Var4.f(ow0Var);
                    objL5 = he0Var4.L();
                    if (zF) {
                        ng1.b.getClass();
                        objL5 = new mg1(iwVar, context, xt1.f, ow0Var);
                        he0Var4.g0(objL5);
                    } else {
                        ng1.b.getClass();
                        objL5 = new mg1(iwVar, context, xt1.f, ow0Var);
                        he0Var4.g0(objL5);
                    }
                    ig1Var = (ig1) objL5;
                    z6 = false;
                    he0Var4.p(false);
                }
                a62Var.j = ig1Var;
                he0Var4.p(z6);
                bu0Var8.b();
                boolean zH20 = he0Var4.h(bu0Var8);
                i8 = i13 & 7168;
                if (i8 == 2048) {
                    z7 = true;
                } else {
                    z7 = false;
                }
                boolean z213 = zH20 | z7;
                i9 = i13 & 57344;
                if (i9 == 16384) {
                    z8 = true;
                } else {
                    z8 = false;
                }
                boolean zH113 = z213 | z8 | he0Var4.h(n62Var3);
                i10 = i14;
                if (i10 == 4) {
                    z9 = true;
                } else {
                    z9 = false;
                }
                z10 = zH113 | z9;
                i11 = (i13 & 112) ^ 48;
                if (i11 > 32) {
                    wi0Var2 = wi0Var;
                    if (!he0Var4.f(wi0Var2)) {
                        bu0Var2 = bu0Var8;
                        z11 = z10;
                    }
                    z12 = true;
                    zH = z11 | z12 | he0Var4.h(z71Var5) | he0Var4.h(rwVar) | he0Var4.h(ojVar) | he0Var4.h(a62Var);
                    objL6 = he0Var4.L();
                    if (zH) {
                        wi0Var3 = wi0Var2;
                        n62Var = n62Var3;
                        he0Var3 = he0Var4;
                        bu0Var3 = bu0Var2;
                        kd0 kd0Var12 = new kd0() { // from class: uv
                            @Override // defpackage.kd0
                            public final Object k(Object obj) {
                                x62 x62VarD;
                                s90 s90Var = (s90) obj;
                                bu0 bu0Var15 = bu0Var3;
                                boolean zB = bu0Var15.b();
                                boolean zA = s90Var.a();
                                nc2 nc2Var = nc2.a;
                                if (zB != zA) {
                                    bu0Var15.f.setValue(Boolean.valueOf(s90Var.a()));
                                    boolean zB2 = bu0Var15.b();
                                    i62 i62Var10 = i62Var;
                                    z71 z71Var14 = z71Var5;
                                    if (zB2 && z2) {
                                        np0.L(n62Var, bu0Var15, i62Var10, wi0Var3, z71Var14);
                                    } else {
                                        np0.p(bu0Var15);
                                    }
                                    if (s90Var.a() && (x62VarD = bu0Var15.d()) != null) {
                                        wi2.v(rwVar, null, new l7(ojVar, i62Var10, bu0Var15, x62VarD, z71Var14, null, (byte) 2), 3);
                                    }
                                    if (!s90Var.a()) {
                                        a62Var.d(null);
                                    }
                                }
                                return nc2Var;
                            }
                        };
                        i62Var4 = i62Var;
                        rwVar = rwVar;
                        ojVar2 = ojVar;
                        z13 = z2;
                        he0Var3.g0(kd0Var12);
                        objL6 = kd0Var12;
                    } else {
                        wi0Var3 = wi0Var2;
                        n62Var = n62Var3;
                        he0Var3 = he0Var4;
                        bu0Var3 = bu0Var2;
                        kd0 kd0Var13 = new kd0() { // from class: uv
                            @Override // defpackage.kd0
                            public final Object k(Object obj) {
                                x62 x62VarD;
                                s90 s90Var = (s90) obj;
                                bu0 bu0Var15 = bu0Var3;
                                boolean zB = bu0Var15.b();
                                boolean zA = s90Var.a();
                                nc2 nc2Var = nc2.a;
                                if (zB != zA) {
                                    bu0Var15.f.setValue(Boolean.valueOf(s90Var.a()));
                                    boolean zB2 = bu0Var15.b();
                                    i62 i62Var10 = i62Var;
                                    z71 z71Var14 = z71Var5;
                                    if (zB2 && z2) {
                                        np0.L(n62Var, bu0Var15, i62Var10, wi0Var3, z71Var14);
                                    } else {
                                        np0.p(bu0Var15);
                                    }
                                    if (s90Var.a() && (x62VarD = bu0Var15.d()) != null) {
                                        wi2.v(rwVar, null, new l7(ojVar, i62Var10, bu0Var15, x62VarD, z71Var14, null, (byte) 2), 3);
                                    }
                                    if (!s90Var.a()) {
                                        a62Var.d(null);
                                    }
                                }
                                return nc2Var;
                            }
                        };
                        i62Var4 = i62Var;
                        rwVar = rwVar;
                        ojVar2 = ojVar;
                        z13 = z2;
                        he0Var3.g0(kd0Var13);
                        objL6 = kd0Var13;
                    }
                    p01 p01VarP3 = wi2.p(to1.J(wa2.p(o90Var), (kd0) objL6), z13, f21Var);
                    d31VarQ = u71.q(Boolean.valueOf(z13), he0Var3);
                    boolean zF8 = he0Var3.f(d31VarQ) | he0Var3.h(bu0Var3) | he0Var3.h(n62Var) | he0Var3.h(a62Var);
                    if (i11 > 32) {
                        bu0Var4 = bu0Var3;
                        if ((i13 & 48) != 32) {
                            z14 = true;
                        } else {
                            z14 = false;
                        }
                    } else {
                        bu0Var4 = bu0Var3;
                        if ((i13 & 48) != 32) {
                            z14 = true;
                        } else {
                            z14 = false;
                        }
                    }
                    z15 = zF8 | z14;
                    Object objL25 = he0Var3.L();
                    if (z15) {
                        rw rwVar8 = rwVar;
                        a62Var2 = a62Var;
                        z71Var = z71Var5;
                        rwVar2 = rwVar8;
                        bu0Var5 = bu0Var4;
                        l7Var = new l7(bu0Var5, d31VarQ, n62Var, a62Var2, wi0Var3, null, (byte) 1);
                        he0Var3.g0(l7Var);
                    } else {
                        rw rwVar9 = rwVar;
                        a62Var2 = a62Var;
                        z71Var = z71Var5;
                        rwVar2 = rwVar9;
                        bu0Var5 = bu0Var4;
                        l7Var = new l7(bu0Var5, d31VarQ, n62Var, a62Var2, wi0Var3, null, (byte) 1);
                        he0Var3.g0(l7Var);
                    }
                    qk.e((od0) l7Var, he0Var3, nc2.a);
                    zH2 = he0Var3.h(bu0Var5);
                    objL7 = he0Var3.L();
                    if (zH2) {
                        objL7 = new rv(bu0Var5, (byte) 1);
                        he0Var3.g0(objL7);
                    } else {
                        objL7 = new rv(bu0Var5, (byte) 1);
                        he0Var3.g0(objL7);
                    }
                    s6 s6Var4 = new s6((kd0) objL7, (byte) 2);
                    m01VarT = m01.a;
                    p01VarA = o22.a(m01VarT, 8675309, s6Var4);
                    boolean zH114 = he0Var3.h(bu0Var5);
                    if (i9 == 16384) {
                        z16 = true;
                    } else {
                        z16 = false;
                    }
                    boolean z214 = zH114 | z16;
                    if (i8 == 2048) {
                        z17 = true;
                    } else {
                        z17 = false;
                    }
                    zH3 = z214 | z17 | he0Var3.h(z71Var) | he0Var3.h(a62Var2);
                    objL8 = he0Var3.L();
                    if (zH3) {
                        z71 z71Var14 = z71Var;
                        p01Var2 = p01VarA;
                        mv mvVar6 = new mv(bu0Var5, o90Var, z2, a62Var2, z71Var14);
                        z71Var2 = z71Var14;
                        he0Var3.g0(mvVar6);
                        objL8 = mvVar6;
                    } else {
                        z71 z71Var15 = z71Var;
                        p01Var2 = p01VarA;
                        mv mvVar7 = new mv(bu0Var5, o90Var, z2, a62Var2, z71Var15);
                        z71Var2 = z71Var15;
                        he0Var3.g0(mvVar7);
                        objL8 = mvVar7;
                    }
                    kd0Var3 = (kd0) objL8;
                    if (z2) {
                        p01VarT = to1.t(p01Var2, new av(kd0Var3, f21Var, (byte) 4));
                    } else {
                        p01VarT = p01Var2;
                    }
                    dx1 dx1Var4 = a62Var2.A;
                    y52 y52Var4 = a62Var2.z;
                    zH4 = he0Var3.h(a62Var2);
                    objL9 = he0Var3.L();
                    if (zH4) {
                        objL9 = new s6(a62Var2, (byte) 1);
                        he0Var3.g0(objL9);
                    } else {
                        objL9 = new s6(a62Var2, (byte) 1);
                        he0Var3.g0(objL9);
                    }
                    p01 p01VarC10 = p01VarT.c(new n22(dx1Var4, y52Var4, (PointerInputEventHandler) objL9, 4));
                    ch1.a.getClass();
                    p01 p01VarC11 = p01VarC10.c(new ah1());
                    boolean zH115 = he0Var3.h(bu0Var5);
                    if (i10 == 4) {
                        z18 = true;
                    } else {
                        z18 = false;
                    }
                    zH5 = zH115 | z18 | he0Var3.h(z71Var2);
                    objL10 = he0Var3.L();
                    if (zH5) {
                        objL10 = new ia((Object) bu0Var5, (Object) i62Var4, (Object) z71Var2, (byte) 3);
                        he0Var3.g0(objL10);
                    } else {
                        objL10 = new ia((Object) bu0Var5, (Object) i62Var4, (Object) z71Var2, (byte) 3);
                        he0Var3.g0(objL10);
                    }
                    final p01 p01VarL4 = yi.l(m01VarT, (kd0) objL10);
                    boolean zH116 = he0Var3.h(bu0Var5);
                    if (i8 == 2048) {
                        z19 = true;
                    } else {
                        z19 = false;
                    }
                    boolean zF9 = zH116 | z19 | he0Var3.f(mg2Var) | he0Var3.h(a62Var2);
                    if (i10 == 4) {
                        z20 = true;
                    } else {
                        z20 = false;
                    }
                    zH6 = zF9 | z20 | he0Var3.h(z71Var2);
                    objL11 = he0Var3.L();
                    if (zH6) {
                        final i62 i62Var10 = i62Var4;
                        z71Var3 = z71Var2;
                        bu0Var6 = bu0Var5;
                        kd0 kd0Var14 = new kd0() { // from class: nv
                            @Override // defpackage.kd0
                            public final Object k(Object obj) {
                                r62 r62Var2;
                                lq0 lq0Var;
                                lq0 lq0Var2;
                                bu0 bu0Var15 = bu0Var6;
                                jd1 jd1Var = bu0Var15.o;
                                lq0 lq0Var3 = (lq0) obj;
                                bu0Var15.h = lq0Var3;
                                x62 x62VarD = bu0Var15.d();
                                if (x62VarD != null) {
                                    x62VarD.b = lq0Var3;
                                }
                                if (z2) {
                                    tf0 tf0VarA = bu0Var15.a();
                                    tf0 tf0Var = tf0.g;
                                    a62 a62Var4 = a62Var2;
                                    i62 i62Var11 = i62Var10;
                                    if (tf0VarA == tf0Var) {
                                        if (((Boolean) bu0Var15.l.getValue()).booleanValue() && ((Boolean) ((tt0) mg2Var).a.getValue()).booleanValue()) {
                                            a62Var4.s();
                                        } else {
                                            a62Var4.m();
                                        }
                                        bu0Var15.m.setValue(Boolean.valueOf(dw1.q(a62Var4, true)));
                                        bu0Var15.n.setValue(Boolean.valueOf(dw1.q(a62Var4, false)));
                                        jd1Var.setValue(Boolean.valueOf(d72.c(i62Var11.b)));
                                    } else if (bu0Var15.a() == tf0.h) {
                                        jd1Var.setValue(Boolean.valueOf(dw1.q(a62Var4, true)));
                                    }
                                    z71 z71Var16 = z71Var3;
                                    np0.B(bu0Var15, i62Var11, z71Var16);
                                    x62 x62VarD2 = bu0Var15.d();
                                    if (x62VarD2 != null && (r62Var2 = bu0Var15.e) != null && bu0Var15.b() && (lq0Var = x62VarD2.b) != null && lq0Var.B() && (lq0Var2 = x62VarD2.c) != null) {
                                        w62 w62Var = x62VarD2.a;
                                        zj zjVar = new zj(lq0Var, (byte) 2);
                                        rl1 rl1VarP = qa1.p(lq0Var);
                                        rl1 rl1VarM = lq0Var.M(lq0Var2, false);
                                        if (sm.d((r62) r62Var2.a.b.get(), r62Var2)) {
                                            r62Var2.b.a(i62Var11, z71Var16, w62Var, zjVar, rl1VarP, rl1VarM);
                                        }
                                    }
                                }
                                return nc2.a;
                            }
                        };
                        he0Var3.g0(kd0Var14);
                        objL11 = kd0Var14;
                    } else {
                        final i62 i62Var11 = i62Var4;
                        z71Var3 = z71Var2;
                        bu0Var6 = bu0Var5;
                        kd0 kd0Var15 = new kd0() { // from class: nv
                            @Override // defpackage.kd0
                            public final Object k(Object obj) {
                                r62 r62Var2;
                                lq0 lq0Var;
                                lq0 lq0Var2;
                                bu0 bu0Var15 = bu0Var6;
                                jd1 jd1Var = bu0Var15.o;
                                lq0 lq0Var3 = (lq0) obj;
                                bu0Var15.h = lq0Var3;
                                x62 x62VarD = bu0Var15.d();
                                if (x62VarD != null) {
                                    x62VarD.b = lq0Var3;
                                }
                                if (z2) {
                                    tf0 tf0VarA = bu0Var15.a();
                                    tf0 tf0Var = tf0.g;
                                    a62 a62Var4 = a62Var2;
                                    i62 i62Var12 = i62Var11;
                                    if (tf0VarA == tf0Var) {
                                        if (((Boolean) bu0Var15.l.getValue()).booleanValue() && ((Boolean) ((tt0) mg2Var).a.getValue()).booleanValue()) {
                                            a62Var4.s();
                                        } else {
                                            a62Var4.m();
                                        }
                                        bu0Var15.m.setValue(Boolean.valueOf(dw1.q(a62Var4, true)));
                                        bu0Var15.n.setValue(Boolean.valueOf(dw1.q(a62Var4, false)));
                                        jd1Var.setValue(Boolean.valueOf(d72.c(i62Var12.b)));
                                    } else if (bu0Var15.a() == tf0.h) {
                                        jd1Var.setValue(Boolean.valueOf(dw1.q(a62Var4, true)));
                                    }
                                    z71 z71Var16 = z71Var3;
                                    np0.B(bu0Var15, i62Var12, z71Var16);
                                    x62 x62VarD2 = bu0Var15.d();
                                    if (x62VarD2 != null && (r62Var2 = bu0Var15.e) != null && bu0Var15.b() && (lq0Var = x62VarD2.b) != null && lq0Var.B() && (lq0Var2 = x62VarD2.c) != null) {
                                        w62 w62Var = x62VarD2.a;
                                        zj zjVar = new zj(lq0Var, (byte) 2);
                                        rl1 rl1VarP = qa1.p(lq0Var);
                                        rl1 rl1VarM = lq0Var.M(lq0Var2, false);
                                        if (sm.d((r62) r62Var2.a.b.get(), r62Var2)) {
                                            r62Var2.b.a(i62Var12, z71Var16, w62Var, zjVar, rl1VarP, rl1VarM);
                                        }
                                    }
                                }
                                return nc2.a;
                            }
                        };
                        he0Var3.g0(kd0Var15);
                        objL11 = kd0Var15;
                    }
                    final p01 p01VarY4 = wi2.y(m01VarT, (kd0) objL11);
                    bu0 bu0Var15 = bu0Var6;
                    a62Var3 = a62Var2;
                    b2 = 2;
                    n62Var2 = n62Var;
                    bw bwVar4 = new bw(h92Var, i62Var, bu0Var15, z2, cg2Var instanceof ud1, z71Var3, a62Var3, wi0Var, o90Var);
                    bu0Var7 = bu0Var15;
                    if (!z2) {
                        z21 = false;
                    } else {
                        z21 = false;
                    }
                    if (z21) {
                        is0 is0Var4 = new is0(xy1Var, bu0Var7, i62Var, z71Var3, (byte) 2);
                        bu0Var7 = bu0Var7;
                        p01VarT2 = to1.t(m01VarT, is0Var4);
                    } else {
                        p01VarT2 = m01VarT;
                    }
                    zH7 = he0Var3.h(a62Var3);
                    objL12 = he0Var3.L();
                    if (zH7) {
                        objL12 = new lv(a62Var3, (byte) 0);
                        he0Var3.g0(objL12);
                    } else {
                        objL12 = new lv(a62Var3, (byte) 0);
                        he0Var3.g0(objL12);
                    }
                    qk.c(a62Var3, (kd0) objL12, he0Var3);
                    boolean zH117 = he0Var3.h(bu0Var7) | he0Var3.h(n62Var2);
                    if (i10 == 4) {
                        z22 = true;
                    } else {
                        z22 = false;
                    }
                    z23 = zH117 | z22 | ((i11 <= 32 && he0Var3.f(wi0Var)) || (i13 & 48) == 32);
                    objL13 = he0Var3.L();
                    if (z23) {
                        qv qvVar6 = new qv(bu0Var7, n62Var2, i62Var, wi0Var, (byte) 0);
                        wi0Var4 = wi0Var;
                        he0Var3.g0(qvVar6);
                        objL13 = qvVar6;
                    } else {
                        qv qvVar7 = new qv(bu0Var7, n62Var2, i62Var, wi0Var, (byte) 0);
                        wi0Var4 = wi0Var;
                        he0Var3.g0(qvVar7);
                        objL13 = qvVar7;
                    }
                    qk.c(wi0Var4, (kd0) objL13, he0Var3);
                    final kd0 rvVar4 = bu0Var7.v;
                    if (i2 == 1) {
                        z24 = true;
                    } else {
                        z24 = false;
                    }
                    final int i112 = wi0Var4.e;
                    p01 p01VarT6 = to1.t(m01VarT, new pd0() { // from class: i52
                        @Override // defpackage.pd0
                        public final Object d(Object obj, Object obj2, Object obj3) {
                            he0 he0Var5 = (he0) obj2;
                            ((Integer) obj3).getClass();
                            he0Var5.W(851809892);
                            Object objL26 = he0Var5.L();
                            wg wgVar4 = fs.a;
                            if (objL26 == wgVar4) {
                                objL26 = new c72();
                                he0Var5.g0(objL26);
                            }
                            c72 c72Var = (c72) objL26;
                            Object objL27 = he0Var5.L();
                            if (objL27 == wgVar4) {
                                objL27 = new rx();
                                he0Var5.g0(objL27);
                            }
                            h52 h52Var = new h52(bu0Var7, a62Var3, i62Var, z212, z24, c72Var, z71Var3, lc2Var, (rx) objL27, rvVar4, i112);
                            boolean zH118 = he0Var5.h(h52Var);
                            Object objL28 = he0Var5.L();
                            if (zH118 || objL28 == wgVar4) {
                                j jVar = new j(1, h52Var, h52.class, "process", "process-ZmokQxo(Landroid/view/KeyEvent;)Z", 0, (byte) 5);
                                he0Var5.g0(jVar);
                                objL28 = jVar;
                            }
                            p01 p01VarJ = d91.J((kd0) ((zd0) objL28));
                            he0Var5.p(false);
                            return p01VarJ;
                        }
                    });
                    i12 = wi0Var4.d;
                    if (i12 == 7) {
                        z25 = false;
                    } else {
                        z25 = true;
                    }
                    boolean zBooleanValue4 = ((Boolean) d31VarQ.getValue()).booleanValue();
                    zG = he0Var3.g(z25) | he0Var3.h(n7Var);
                    objL14 = he0Var3.L();
                    if (zG) {
                        objL14 = new jt(z25, n7Var, b2);
                        he0Var3.g0(objL14);
                    } else {
                        objL14 = new jt(z25, n7Var, b2);
                        he0Var3.g0(objL14);
                    }
                    p01 p01VarR4 = d91.R(zBooleanValue4, z25, (zc0) objL14);
                    xy1Var2 = (ak) he0Var3.j(eg.a);
                    j4 = ((vo) he0Var3.j(eg.b)).a;
                    jB = to1.b(1308617531);
                    int i113 = vo.h;
                    if (!yb2.a(j4, jB)) {
                        xy1Var2 = new xy1(j4);
                    }
                    zH8 = he0Var3.h(bu0Var7) | he0Var3.f(xy1Var2);
                    objL15 = he0Var3.L();
                    if (zH8) {
                        objL15 = new h((Object) bu0Var7, xy1Var2, (byte) 5);
                        he0Var3.g0(objL15);
                    } else {
                        objL15 = new h((Object) bu0Var7, xy1Var2, (byte) 5);
                        he0Var3.g0(objL15);
                    }
                    p01 p01VarK4 = d91.K(tm0.E(p01Var.c(yi.n(m01VarT, (kd0) objL15)), n7Var, bu0Var7, a62Var3).c(p01VarR4).c(p01VarP3), new aw(j90Var, bu0Var7));
                    b3 = 0;
                    final r52 r52Var5 = r52Var;
                    p01 p01VarC12 = wi2.y(d91.K(p01VarK4, new aw(bu0Var7, a62Var3, b3)).c(p01VarT6).c(new es(new pd0() { // from class: o52
                        @Override // defpackage.pd0
                        public final Object d(Object obj, Object obj2, Object obj3) {
                            r52 r52Var6 = r52Var5;
                            jd1 jd1Var = r52Var6.f;
                            he0 he0Var5 = (he0) obj2;
                            ((Integer) obj3).getClass();
                            he0Var5.W(-2137546592);
                            boolean z30 = ((ua1) jd1Var.getValue()) == ua1.f || !(he0Var5.j(xs.n) == mq0.g);
                            boolean zF10 = he0Var5.f(r52Var6);
                            Object objL26 = he0Var5.L();
                            wg wgVar4 = fs.a;
                            if (zF10 || objL26 == wgVar4) {
                                objL26 = new rv1(r52Var6, (byte) 8);
                                he0Var5.g0(objL26);
                            }
                            d31 d31VarQ2 = u71.q((kd0) objL26, he0Var5);
                            Object objL27 = he0Var5.L();
                            if (objL27 == wgVar4) {
                                wy wyVar = new wy(new u9(d31VarQ2, (byte) 7));
                                he0Var5.g0(wyVar);
                                objL27 = wyVar;
                            }
                            ns1 ns1Var = (ns1) objL27;
                            boolean zF11 = he0Var5.f(ns1Var) | he0Var5.f(r52Var6);
                            Object objL28 = he0Var5.L();
                            if (zF11 || objL28 == wgVar4) {
                                objL28 = new q52(ns1Var, r52Var6);
                                he0Var5.g0(objL28);
                            }
                            p01 p01VarA2 = gs1.a((q52) objL28, (ua1) jd1Var.getValue(), z2 && r52Var6.b.g() != 0.0f, z30, f21Var);
                            he0Var5.p(false);
                            return p01VarA2;
                        }
                    })).c(p01VarC11).c(bwVar4), new rv(bu0Var7, b3)).c(new e3(new jm(a62Var3, rwVar2, (byte) 19)));
                    if (z2) {
                        b3 = 1;
                    }
                    if (b3 != 0) {
                        m01VarT = to1.t(m01VarT, new yl((Object) a62Var3, (byte) 7));
                    }
                    final p01 r18 = m01VarT;
                    final boolean r19 = b3;
                    final z71 z71Var16 = z71Var3;
                    final oj ojVar6 = ojVar2;
                    final p01 p01Var6 = p01VarT2;
                    final bu0 bu0Var16 = bu0Var7;
                    od0 od0Var4 = new od0() { // from class: sv
                        @Override // defpackage.od0
                        public final Object g(Object obj, Object obj2) {
                            he0 he0Var5 = (he0) obj;
                            int iIntValue = ((Integer) obj2).intValue();
                            if (he0Var5.O(iIntValue & 1, (iIntValue & 3) != 2)) {
                                final bu0 bu0Var17 = bu0Var16;
                                final k72 k72Var4 = k72Var;
                                boolean z30 = i3;
                                final int i114 = i2;
                                final r52 r52Var6 = r52Var5;
                                final i62 i62Var12 = i62Var;
                                final cg2 cg2Var2 = cg2Var;
                                final p01 p01Var7 = p01Var6;
                                final p01 p01Var8 = p01VarL4;
                                final p01 p01Var9 = p01VarY4;
                                final p01 p01Var10 = r18;
                                final oj ojVar7 = ojVar6;
                                final a62 a62Var4 = a62Var3;
                                final boolean z31 = r19;
                                final kd0 kd0Var16 = kd0Var2;
                                final z71 z71Var17 = z71Var16;
                                final yz yzVar4 = yzVar3;
                                final int i115 = z30 ? 1 : 0;
                                uqVar.d(tm0.R(-44346382, new od0() { // from class: ov
                                    @Override // defpackage.od0
                                    public final Object g(Object obj3, Object obj4) {
                                        Object obj5;
                                        p01 ne2Var;
                                        final i62 i62Var13 = i62Var12;
                                        long j8 = i62Var13.b;
                                        he0 he0Var6 = (he0) obj3;
                                        int iIntValue2 = ((Integer) obj4).intValue();
                                        if (he0Var6.O(iIntValue2 & 1, (iIntValue2 & 3) != 2)) {
                                            final bu0 bu0Var18 = bu0Var17;
                                            p01 p01VarC13 = jx1.c(m01.a, ((h20) bu0Var18.g.getValue()).f, Float.NaN);
                                            boolean z32 = i115;
                                            final int i20 = i114;
                                            final k72 k72Var5 = k72Var4;
                                            final int i21 = z32 ? 1 : 0;
                                            p01 p01VarC14 = p01VarC13.c(new es(new pd0() { // from class: ig0
                                                @Override // defpackage.pd0
                                                public final Object d(Object obj6, Object obj7, Object obj8) {
                                                    he0 he0Var7 = (he0) obj7;
                                                    ((Integer) obj8).getClass();
                                                    he0Var7.W(408240218);
                                                    boolean z33 = i21;
                                                    int i22 = i20;
                                                    vy0.Y(z33 ? 1 : 0, i22);
                                                    m01 m01Var = m01.a;
                                                    if (z33 && i22 == Integer.MAX_VALUE) {
                                                        he0Var7.p(false);
                                                        return m01Var;
                                                    }
                                                    yz yzVar5 = (yz) he0Var7.j(xs.h);
                                                    aa0 aa0Var3 = (aa0) he0Var7.j(xs.k);
                                                    mq0 mq0Var = (mq0) he0Var7.j(xs.n);
                                                    k72 k72Var6 = k72Var5;
                                                    boolean zF10 = he0Var7.f(k72Var6) | he0Var7.d(mq0Var.ordinal());
                                                    Object objL26 = he0Var7.L();
                                                    wg wgVar4 = fs.a;
                                                    Object obj9 = objL26;
                                                    if (zF10 || objL26 == wgVar4) {
                                                        k72 k72VarP = ra1.p(k72Var6, mq0Var);
                                                        he0Var7.g0(k72VarP);
                                                        obj9 = k72VarP;
                                                    }
                                                    k72 k72Var7 = (k72) obj9;
                                                    boolean zF11 = he0Var7.f(aa0Var3) | he0Var7.f(k72Var7);
                                                    Object objL27 = he0Var7.L();
                                                    Object obj10 = objL27;
                                                    if (zF11 || objL27 == wgVar4) {
                                                        cz1 cz1Var = k72Var7.a;
                                                        w22 w22Var = cz1Var.f;
                                                        ya0 ya0Var = cz1Var.c;
                                                        if (ya0Var == null) {
                                                            ya0Var = ya0.h;
                                                        }
                                                        wa0 wa0Var = cz1Var.d;
                                                        int i23 = wa0Var != null ? wa0Var.a : 0;
                                                        xa0 xa0Var = cz1Var.e;
                                                        hb2 hb2VarB = ((ba0) aa0Var3).b(w22Var, ya0Var, i23, xa0Var != null ? xa0Var.a : 65535);
                                                        he0Var7.g0(hb2VarB);
                                                        obj10 = hb2VarB;
                                                    }
                                                    wz1 wz1Var = (wz1) obj10;
                                                    boolean zF12 = he0Var7.f(wz1Var.getValue()) | he0Var7.f(yzVar5) | he0Var7.f(aa0Var3) | he0Var7.f(k72Var6) | he0Var7.d(mq0Var.ordinal());
                                                    Object objL28 = he0Var7.L();
                                                    Object obj11 = objL28;
                                                    if (zF12 || objL28 == wgVar4) {
                                                        Integer numValueOf = Integer.valueOf((int) (y42.a(k72Var7, yzVar5, aa0Var3, y42.a, 1) & 4294967295L));
                                                        he0Var7.g0(numValueOf);
                                                        obj11 = numValueOf;
                                                    }
                                                    int iIntValue3 = ((Number) obj11).intValue();
                                                    boolean zF13 = he0Var7.f(k72Var6) | he0Var7.f(yzVar5) | he0Var7.f(aa0Var3) | he0Var7.d(mq0Var.ordinal()) | he0Var7.f(wz1Var.getValue());
                                                    Object objL29 = he0Var7.L();
                                                    Object obj12 = objL29;
                                                    if (zF13 || objL29 == wgVar4) {
                                                        StringBuilder sb = new StringBuilder();
                                                        String str = y42.a;
                                                        sb.append(str);
                                                        sb.append('\n');
                                                        sb.append(str);
                                                        Integer numValueOf2 = Integer.valueOf((int) (y42.a(k72Var7, yzVar5, aa0Var3, sb.toString(), 2) & 4294967295L));
                                                        he0Var7.g0(numValueOf2);
                                                        obj12 = numValueOf2;
                                                    }
                                                    int iIntValue4 = ((Number) obj12).intValue() - iIntValue3;
                                                    Integer numValueOf3 = z33 ? null : Integer.valueOf((((z33 ? 1 : 0) - 1) * iIntValue4) + iIntValue3);
                                                    Integer numValueOf4 = i22 != Integer.MAX_VALUE ? Integer.valueOf(((i22 - 1) * iIntValue4) + iIntValue3) : null;
                                                    p01 p01VarC15 = jx1.c(m01Var, numValueOf3 != null ? yzVar5.m0(numValueOf3.intValue()) : Float.NaN, numValueOf4 != null ? yzVar5.m0(numValueOf4.intValue()) : Float.NaN);
                                                    he0Var7.p(false);
                                                    return p01VarC15;
                                                }
                                            }));
                                            boolean zH118 = he0Var6.h(bu0Var18);
                                            Object objL26 = he0Var6.L();
                                            if (zH118 || objL26 == fs.a) {
                                                obj5 = objL26;
                                                v8 v8Var = new v8(bu0Var18, (byte) 7);
                                                he0Var6.g0(v8Var);
                                                obj5 = v8Var;
                                            }
                                            obj5 = objL26;
                                            zc0 zc0Var = (zc0) obj5;
                                            r52 r52Var7 = r52Var6;
                                            ua1 ua1Var3 = (ua1) r52Var7.f.getValue();
                                            int i22 = d72.c;
                                            int iF = (int) (j8 >> 32);
                                            long j9 = r52Var7.e;
                                            if (iF == ((int) (j9 >> 32)) && (iF = (int) (j8 & 4294967295L)) == ((int) (4294967295L & j9))) {
                                                iF = d72.f(j8);
                                            }
                                            r52Var7.e = j8;
                                            h92 h92VarA2 = jd2.a(cg2Var2, i62Var13.a);
                                            int iOrdinal = ua1Var3.ordinal();
                                            if (iOrdinal == 0) {
                                                ne2Var = new ne2(r52Var7, iF, h92VarA2, zc0Var);
                                            } else {
                                                if (iOrdinal != 1) {
                                                    dk.n();
                                                    return null;
                                                }
                                                ne2Var = new tg0(r52Var7, iF, h92VarA2, zc0Var);
                                            }
                                            p01 p01VarH = yi.h(to1.t(tm0.m(p01VarC14).c(ne2Var).c(p01Var7).c(p01Var8), new yl((Object) k72Var5, (byte) 8)).c(p01Var9).c(p01Var10), ojVar7);
                                            final a62 a62Var5 = a62Var4;
                                            final boolean z33 = z31;
                                            final kd0 kd0Var17 = kd0Var16;
                                            final z71 z71Var18 = z71Var17;
                                            final yz yzVar5 = yzVar4;
                                            qa1.a(p01VarH, tm0.R(1412697320, new od0() { // from class: pv
                                                /* JADX WARN: Code duplicated, block: B:20:0x008f  */
                                                @Override // defpackage.od0
                                                public final Object g(Object obj6, Object obj7) {
                                                    boolean z34;
                                                    he0 he0Var7 = (he0) obj6;
                                                    int iIntValue3 = ((Integer) obj7).intValue();
                                                    if (he0Var7.O(iIntValue3 & 1, (iIntValue3 & 3) != 2)) {
                                                        bu0 bu0Var19 = bu0Var18;
                                                        vv vvVar = new vv(bu0Var19, kd0Var17, i62Var13, z71Var18, yzVar5, i20);
                                                        int iHashCode = Long.hashCode(he0Var7.T);
                                                        xe1 xe1VarL = he0Var7.l();
                                                        p01 p01VarI = to1.I(he0Var7, m01.a);
                                                        zr.d.getClass();
                                                        ws wsVar = yr.b;
                                                        he0Var7.Z();
                                                        if (he0Var7.S) {
                                                            he0Var7.k(wsVar);
                                                        } else {
                                                            he0Var7.j0();
                                                        }
                                                        dw1.z(yr.e, he0Var7, vvVar);
                                                        dw1.z(yr.d, he0Var7, xe1VarL);
                                                        dw1.p(he0Var7, Integer.valueOf(iHashCode), yr.f);
                                                        dw1.w(he0Var7, yr.g);
                                                        dw1.z(yr.c, he0Var7, p01VarI);
                                                        he0Var7.p(true);
                                                        tf0 tf0VarA = bu0Var19.a();
                                                        tf0 tf0Var = tf0.f;
                                                        boolean z35 = z33;
                                                        if (tf0VarA != tf0Var && bu0Var19.c() != null) {
                                                            lq0 lq0VarC = bu0Var19.c();
                                                            lq0VarC.getClass();
                                                            z34 = lq0VarC.B() && z35;
                                                        }
                                                        a62 a62Var6 = a62Var5;
                                                        np0.g(a62Var6, z34, he0Var7, 0);
                                                        if (bu0Var19.a() == tf0.h && z35) {
                                                            he0Var7.W(-714666198);
                                                            np0.h(a62Var6, he0Var7, 0);
                                                        } else {
                                                            he0Var7.W(-747377894);
                                                        }
                                                        he0Var7.p(false);
                                                    } else {
                                                        he0Var7.R();
                                                    }
                                                    return nc2.a;
                                                }
                                            }, he0Var6), he0Var6, 48);
                                        } else {
                                            he0Var6.R();
                                        }
                                        return nc2.a;
                                    }
                                }, he0Var5), he0Var5, 6);
                            } else {
                                he0Var5.R();
                            }
                            return nc2.a;
                        }
                    };
                    he0Var2 = he0Var;
                    d(p01VarC12, a62Var3, tm0.R(-814563849, od0Var4, he0Var2), he0Var2, 384);
                } else {
                    wi0Var2 = wi0Var;
                }
                bu0Var2 = bu0Var8;
                z11 = z10;
                if ((i13 & 48) == 32) {
                    z12 = true;
                } else {
                    z12 = false;
                }
                zH = z11 | z12 | he0Var4.h(z71Var5) | he0Var4.h(rwVar) | he0Var4.h(ojVar) | he0Var4.h(a62Var);
                objL6 = he0Var4.L();
                if (zH) {
                    wi0Var3 = wi0Var2;
                    n62Var = n62Var3;
                    he0Var3 = he0Var4;
                    bu0Var3 = bu0Var2;
                    kd0 kd0Var16 = new kd0() { // from class: uv
                        @Override // defpackage.kd0
                        public final Object k(Object obj) {
                            x62 x62VarD;
                            s90 s90Var = (s90) obj;
                            bu0 bu0Var17 = bu0Var3;
                            boolean zB = bu0Var17.b();
                            boolean zA = s90Var.a();
                            nc2 nc2Var = nc2.a;
                            if (zB != zA) {
                                bu0Var17.f.setValue(Boolean.valueOf(s90Var.a()));
                                boolean zB2 = bu0Var17.b();
                                i62 i62Var12 = i62Var;
                                z71 z71Var17 = z71Var5;
                                if (zB2 && z2) {
                                    np0.L(n62Var, bu0Var17, i62Var12, wi0Var3, z71Var17);
                                } else {
                                    np0.p(bu0Var17);
                                }
                                if (s90Var.a() && (x62VarD = bu0Var17.d()) != null) {
                                    wi2.v(rwVar, null, new l7(ojVar, i62Var12, bu0Var17, x62VarD, z71Var17, null, (byte) 2), 3);
                                }
                                if (!s90Var.a()) {
                                    a62Var.d(null);
                                }
                            }
                            return nc2Var;
                        }
                    };
                    i62Var4 = i62Var;
                    rwVar = rwVar;
                    ojVar2 = ojVar;
                    z13 = z2;
                    he0Var3.g0(kd0Var16);
                    objL6 = kd0Var16;
                } else {
                    wi0Var3 = wi0Var2;
                    n62Var = n62Var3;
                    he0Var3 = he0Var4;
                    bu0Var3 = bu0Var2;
                    kd0 kd0Var17 = new kd0() { // from class: uv
                        @Override // defpackage.kd0
                        public final Object k(Object obj) {
                            x62 x62VarD;
                            s90 s90Var = (s90) obj;
                            bu0 bu0Var17 = bu0Var3;
                            boolean zB = bu0Var17.b();
                            boolean zA = s90Var.a();
                            nc2 nc2Var = nc2.a;
                            if (zB != zA) {
                                bu0Var17.f.setValue(Boolean.valueOf(s90Var.a()));
                                boolean zB2 = bu0Var17.b();
                                i62 i62Var12 = i62Var;
                                z71 z71Var17 = z71Var5;
                                if (zB2 && z2) {
                                    np0.L(n62Var, bu0Var17, i62Var12, wi0Var3, z71Var17);
                                } else {
                                    np0.p(bu0Var17);
                                }
                                if (s90Var.a() && (x62VarD = bu0Var17.d()) != null) {
                                    wi2.v(rwVar, null, new l7(ojVar, i62Var12, bu0Var17, x62VarD, z71Var17, null, (byte) 2), 3);
                                }
                                if (!s90Var.a()) {
                                    a62Var.d(null);
                                }
                            }
                            return nc2Var;
                        }
                    };
                    i62Var4 = i62Var;
                    rwVar = rwVar;
                    ojVar2 = ojVar;
                    z13 = z2;
                    he0Var3.g0(kd0Var17);
                    objL6 = kd0Var17;
                }
                p01 p01VarP4 = wi2.p(to1.J(wa2.p(o90Var), (kd0) objL6), z13, f21Var);
                d31VarQ = u71.q(Boolean.valueOf(z13), he0Var3);
                boolean zF10 = he0Var3.f(d31VarQ) | he0Var3.h(bu0Var3) | he0Var3.h(n62Var) | he0Var3.h(a62Var);
                if (i11 > 32) {
                    bu0Var4 = bu0Var3;
                    if ((i13 & 48) != 32) {
                        z14 = true;
                    } else {
                        z14 = false;
                    }
                } else {
                    bu0Var4 = bu0Var3;
                    if ((i13 & 48) != 32) {
                        z14 = true;
                    } else {
                        z14 = false;
                    }
                }
                z15 = zF10 | z14;
                Object objL26 = he0Var3.L();
                if (z15) {
                    rw rwVar10 = rwVar;
                    a62Var2 = a62Var;
                    z71Var = z71Var5;
                    rwVar2 = rwVar10;
                    bu0Var5 = bu0Var4;
                    l7Var = new l7(bu0Var5, d31VarQ, n62Var, a62Var2, wi0Var3, null, (byte) 1);
                    he0Var3.g0(l7Var);
                } else {
                    rw rwVar11 = rwVar;
                    a62Var2 = a62Var;
                    z71Var = z71Var5;
                    rwVar2 = rwVar11;
                    bu0Var5 = bu0Var4;
                    l7Var = new l7(bu0Var5, d31VarQ, n62Var, a62Var2, wi0Var3, null, (byte) 1);
                    he0Var3.g0(l7Var);
                }
                qk.e((od0) l7Var, he0Var3, nc2.a);
                zH2 = he0Var3.h(bu0Var5);
                objL7 = he0Var3.L();
                if (zH2) {
                    objL7 = new rv(bu0Var5, (byte) 1);
                    he0Var3.g0(objL7);
                } else {
                    objL7 = new rv(bu0Var5, (byte) 1);
                    he0Var3.g0(objL7);
                }
                s6 s6Var5 = new s6((kd0) objL7, (byte) 2);
                m01VarT = m01.a;
                p01VarA = o22.a(m01VarT, 8675309, s6Var5);
                boolean zH118 = he0Var3.h(bu0Var5);
                if (i9 == 16384) {
                    z16 = true;
                } else {
                    z16 = false;
                }
                boolean z215 = zH118 | z16;
                if (i8 == 2048) {
                    z17 = true;
                } else {
                    z17 = false;
                }
                zH3 = z215 | z17 | he0Var3.h(z71Var) | he0Var3.h(a62Var2);
                objL8 = he0Var3.L();
                if (zH3) {
                    z71 z71Var17 = z71Var;
                    p01Var2 = p01VarA;
                    mv mvVar8 = new mv(bu0Var5, o90Var, z2, a62Var2, z71Var17);
                    z71Var2 = z71Var17;
                    he0Var3.g0(mvVar8);
                    objL8 = mvVar8;
                } else {
                    z71 z71Var18 = z71Var;
                    p01Var2 = p01VarA;
                    mv mvVar9 = new mv(bu0Var5, o90Var, z2, a62Var2, z71Var18);
                    z71Var2 = z71Var18;
                    he0Var3.g0(mvVar9);
                    objL8 = mvVar9;
                }
                kd0Var3 = (kd0) objL8;
                if (z2) {
                    p01VarT = to1.t(p01Var2, new av(kd0Var3, f21Var, (byte) 4));
                } else {
                    p01VarT = p01Var2;
                }
                dx1 dx1Var5 = a62Var2.A;
                y52 y52Var5 = a62Var2.z;
                zH4 = he0Var3.h(a62Var2);
                objL9 = he0Var3.L();
                if (zH4) {
                    objL9 = new s6(a62Var2, (byte) 1);
                    he0Var3.g0(objL9);
                } else {
                    objL9 = new s6(a62Var2, (byte) 1);
                    he0Var3.g0(objL9);
                }
                p01 p01VarC13 = p01VarT.c(new n22(dx1Var5, y52Var5, (PointerInputEventHandler) objL9, 4));
                ch1.a.getClass();
                p01 p01VarC14 = p01VarC13.c(new ah1());
                boolean zH119 = he0Var3.h(bu0Var5);
                if (i10 == 4) {
                    z18 = true;
                } else {
                    z18 = false;
                }
                zH5 = zH119 | z18 | he0Var3.h(z71Var2);
                objL10 = he0Var3.L();
                if (zH5) {
                    objL10 = new ia((Object) bu0Var5, (Object) i62Var4, (Object) z71Var2, (byte) 3);
                    he0Var3.g0(objL10);
                } else {
                    objL10 = new ia((Object) bu0Var5, (Object) i62Var4, (Object) z71Var2, (byte) 3);
                    he0Var3.g0(objL10);
                }
                final p01 p01VarL5 = yi.l(m01VarT, (kd0) objL10);
                boolean zH1110 = he0Var3.h(bu0Var5);
                if (i8 == 2048) {
                    z19 = true;
                } else {
                    z19 = false;
                }
                boolean zF11 = zH1110 | z19 | he0Var3.f(mg2Var) | he0Var3.h(a62Var2);
                if (i10 == 4) {
                    z20 = true;
                } else {
                    z20 = false;
                }
                zH6 = zF11 | z20 | he0Var3.h(z71Var2);
                objL11 = he0Var3.L();
                if (zH6) {
                    final i62 i62Var12 = i62Var4;
                    z71Var3 = z71Var2;
                    bu0Var6 = bu0Var5;
                    kd0 kd0Var18 = new kd0() { // from class: nv
                        @Override // defpackage.kd0
                        public final Object k(Object obj) {
                            r62 r62Var2;
                            lq0 lq0Var;
                            lq0 lq0Var2;
                            bu0 bu0Var17 = bu0Var6;
                            jd1 jd1Var = bu0Var17.o;
                            lq0 lq0Var3 = (lq0) obj;
                            bu0Var17.h = lq0Var3;
                            x62 x62VarD = bu0Var17.d();
                            if (x62VarD != null) {
                                x62VarD.b = lq0Var3;
                            }
                            if (z2) {
                                tf0 tf0VarA = bu0Var17.a();
                                tf0 tf0Var = tf0.g;
                                a62 a62Var4 = a62Var2;
                                i62 i62Var13 = i62Var12;
                                if (tf0VarA == tf0Var) {
                                    if (((Boolean) bu0Var17.l.getValue()).booleanValue() && ((Boolean) ((tt0) mg2Var).a.getValue()).booleanValue()) {
                                        a62Var4.s();
                                    } else {
                                        a62Var4.m();
                                    }
                                    bu0Var17.m.setValue(Boolean.valueOf(dw1.q(a62Var4, true)));
                                    bu0Var17.n.setValue(Boolean.valueOf(dw1.q(a62Var4, false)));
                                    jd1Var.setValue(Boolean.valueOf(d72.c(i62Var13.b)));
                                } else if (bu0Var17.a() == tf0.h) {
                                    jd1Var.setValue(Boolean.valueOf(dw1.q(a62Var4, true)));
                                }
                                z71 z71Var19 = z71Var3;
                                np0.B(bu0Var17, i62Var13, z71Var19);
                                x62 x62VarD2 = bu0Var17.d();
                                if (x62VarD2 != null && (r62Var2 = bu0Var17.e) != null && bu0Var17.b() && (lq0Var = x62VarD2.b) != null && lq0Var.B() && (lq0Var2 = x62VarD2.c) != null) {
                                    w62 w62Var = x62VarD2.a;
                                    zj zjVar = new zj(lq0Var, (byte) 2);
                                    rl1 rl1VarP = qa1.p(lq0Var);
                                    rl1 rl1VarM = lq0Var.M(lq0Var2, false);
                                    if (sm.d((r62) r62Var2.a.b.get(), r62Var2)) {
                                        r62Var2.b.a(i62Var13, z71Var19, w62Var, zjVar, rl1VarP, rl1VarM);
                                    }
                                }
                            }
                            return nc2.a;
                        }
                    };
                    he0Var3.g0(kd0Var18);
                    objL11 = kd0Var18;
                } else {
                    final i62 i62Var13 = i62Var4;
                    z71Var3 = z71Var2;
                    bu0Var6 = bu0Var5;
                    kd0 kd0Var19 = new kd0() { // from class: nv
                        @Override // defpackage.kd0
                        public final Object k(Object obj) {
                            r62 r62Var2;
                            lq0 lq0Var;
                            lq0 lq0Var2;
                            bu0 bu0Var17 = bu0Var6;
                            jd1 jd1Var = bu0Var17.o;
                            lq0 lq0Var3 = (lq0) obj;
                            bu0Var17.h = lq0Var3;
                            x62 x62VarD = bu0Var17.d();
                            if (x62VarD != null) {
                                x62VarD.b = lq0Var3;
                            }
                            if (z2) {
                                tf0 tf0VarA = bu0Var17.a();
                                tf0 tf0Var = tf0.g;
                                a62 a62Var4 = a62Var2;
                                i62 i62Var14 = i62Var13;
                                if (tf0VarA == tf0Var) {
                                    if (((Boolean) bu0Var17.l.getValue()).booleanValue() && ((Boolean) ((tt0) mg2Var).a.getValue()).booleanValue()) {
                                        a62Var4.s();
                                    } else {
                                        a62Var4.m();
                                    }
                                    bu0Var17.m.setValue(Boolean.valueOf(dw1.q(a62Var4, true)));
                                    bu0Var17.n.setValue(Boolean.valueOf(dw1.q(a62Var4, false)));
                                    jd1Var.setValue(Boolean.valueOf(d72.c(i62Var14.b)));
                                } else if (bu0Var17.a() == tf0.h) {
                                    jd1Var.setValue(Boolean.valueOf(dw1.q(a62Var4, true)));
                                }
                                z71 z71Var19 = z71Var3;
                                np0.B(bu0Var17, i62Var14, z71Var19);
                                x62 x62VarD2 = bu0Var17.d();
                                if (x62VarD2 != null && (r62Var2 = bu0Var17.e) != null && bu0Var17.b() && (lq0Var = x62VarD2.b) != null && lq0Var.B() && (lq0Var2 = x62VarD2.c) != null) {
                                    w62 w62Var = x62VarD2.a;
                                    zj zjVar = new zj(lq0Var, (byte) 2);
                                    rl1 rl1VarP = qa1.p(lq0Var);
                                    rl1 rl1VarM = lq0Var.M(lq0Var2, false);
                                    if (sm.d((r62) r62Var2.a.b.get(), r62Var2)) {
                                        r62Var2.b.a(i62Var14, z71Var19, w62Var, zjVar, rl1VarP, rl1VarM);
                                    }
                                }
                            }
                            return nc2.a;
                        }
                    };
                    he0Var3.g0(kd0Var19);
                    objL11 = kd0Var19;
                }
                final p01 p01VarY5 = wi2.y(m01VarT, (kd0) objL11);
                bu0 bu0Var17 = bu0Var6;
                a62Var3 = a62Var2;
                b2 = 2;
                n62Var2 = n62Var;
                bw bwVar5 = new bw(h92Var, i62Var, bu0Var17, z2, cg2Var instanceof ud1, z71Var3, a62Var3, wi0Var, o90Var);
                bu0Var7 = bu0Var17;
                if (!z2) {
                    z21 = false;
                } else {
                    z21 = false;
                }
                if (z21) {
                    is0 is0Var5 = new is0(xy1Var, bu0Var7, i62Var, z71Var3, (byte) 2);
                    bu0Var7 = bu0Var7;
                    p01VarT2 = to1.t(m01VarT, is0Var5);
                } else {
                    p01VarT2 = m01VarT;
                }
                zH7 = he0Var3.h(a62Var3);
                objL12 = he0Var3.L();
                if (zH7) {
                    objL12 = new lv(a62Var3, (byte) 0);
                    he0Var3.g0(objL12);
                } else {
                    objL12 = new lv(a62Var3, (byte) 0);
                    he0Var3.g0(objL12);
                }
                qk.c(a62Var3, (kd0) objL12, he0Var3);
                boolean zH1111 = he0Var3.h(bu0Var7) | he0Var3.h(n62Var2);
                if (i10 == 4) {
                    z22 = true;
                } else {
                    z22 = false;
                }
                z23 = zH1111 | z22 | ((i11 <= 32 && he0Var3.f(wi0Var)) || (i13 & 48) == 32);
                objL13 = he0Var3.L();
                if (z23) {
                    qv qvVar8 = new qv(bu0Var7, n62Var2, i62Var, wi0Var, (byte) 0);
                    wi0Var4 = wi0Var;
                    he0Var3.g0(qvVar8);
                    objL13 = qvVar8;
                } else {
                    qv qvVar9 = new qv(bu0Var7, n62Var2, i62Var, wi0Var, (byte) 0);
                    wi0Var4 = wi0Var;
                    he0Var3.g0(qvVar9);
                    objL13 = qvVar9;
                }
                qk.c(wi0Var4, (kd0) objL13, he0Var3);
                final kd0 rvVar5 = bu0Var7.v;
                if (i2 == 1) {
                    z24 = true;
                } else {
                    z24 = false;
                }
                final int i114 = wi0Var4.e;
                p01 p01VarT7 = to1.t(m01VarT, new pd0() { // from class: i52
                    @Override // defpackage.pd0
                    public final Object d(Object obj, Object obj2, Object obj3) {
                        he0 he0Var5 = (he0) obj2;
                        ((Integer) obj3).getClass();
                        he0Var5.W(851809892);
                        Object objL27 = he0Var5.L();
                        wg wgVar4 = fs.a;
                        if (objL27 == wgVar4) {
                            objL27 = new c72();
                            he0Var5.g0(objL27);
                        }
                        c72 c72Var = (c72) objL27;
                        Object objL28 = he0Var5.L();
                        if (objL28 == wgVar4) {
                            objL28 = new rx();
                            he0Var5.g0(objL28);
                        }
                        h52 h52Var = new h52(bu0Var7, a62Var3, i62Var, z212, z24, c72Var, z71Var3, lc2Var, (rx) objL28, rvVar5, i114);
                        boolean zH1112 = he0Var5.h(h52Var);
                        Object objL29 = he0Var5.L();
                        if (zH1112 || objL29 == wgVar4) {
                            j jVar = new j(1, h52Var, h52.class, "process", "process-ZmokQxo(Landroid/view/KeyEvent;)Z", 0, (byte) 5);
                            he0Var5.g0(jVar);
                            objL29 = jVar;
                        }
                        p01 p01VarJ = d91.J((kd0) ((zd0) objL29));
                        he0Var5.p(false);
                        return p01VarJ;
                    }
                });
                i12 = wi0Var4.d;
                if (i12 == 7) {
                    z25 = false;
                } else {
                    z25 = true;
                }
                boolean zBooleanValue5 = ((Boolean) d31VarQ.getValue()).booleanValue();
                zG = he0Var3.g(z25) | he0Var3.h(n7Var);
                objL14 = he0Var3.L();
                if (zG) {
                    objL14 = new jt(z25, n7Var, b2);
                    he0Var3.g0(objL14);
                } else {
                    objL14 = new jt(z25, n7Var, b2);
                    he0Var3.g0(objL14);
                }
                p01 p01VarR5 = d91.R(zBooleanValue5, z25, (zc0) objL14);
                xy1Var2 = (ak) he0Var3.j(eg.a);
                j4 = ((vo) he0Var3.j(eg.b)).a;
                jB = to1.b(1308617531);
                int i115 = vo.h;
                if (!yb2.a(j4, jB)) {
                    xy1Var2 = new xy1(j4);
                }
                zH8 = he0Var3.h(bu0Var7) | he0Var3.f(xy1Var2);
                objL15 = he0Var3.L();
                if (zH8) {
                    objL15 = new h((Object) bu0Var7, xy1Var2, (byte) 5);
                    he0Var3.g0(objL15);
                } else {
                    objL15 = new h((Object) bu0Var7, xy1Var2, (byte) 5);
                    he0Var3.g0(objL15);
                }
                p01 p01VarK5 = d91.K(tm0.E(p01Var.c(yi.n(m01VarT, (kd0) objL15)), n7Var, bu0Var7, a62Var3).c(p01VarR5).c(p01VarP4), new aw(j90Var, bu0Var7));
                b3 = 0;
                final r52 r52Var6 = r52Var;
                p01 p01VarC15 = wi2.y(d91.K(p01VarK5, new aw(bu0Var7, a62Var3, b3)).c(p01VarT7).c(new es(new pd0() { // from class: o52
                    @Override // defpackage.pd0
                    public final Object d(Object obj, Object obj2, Object obj3) {
                        r52 r52Var7 = r52Var6;
                        jd1 jd1Var = r52Var7.f;
                        he0 he0Var5 = (he0) obj2;
                        ((Integer) obj3).getClass();
                        he0Var5.W(-2137546592);
                        boolean z30 = ((ua1) jd1Var.getValue()) == ua1.f || !(he0Var5.j(xs.n) == mq0.g);
                        boolean zF12 = he0Var5.f(r52Var7);
                        Object objL27 = he0Var5.L();
                        wg wgVar4 = fs.a;
                        if (zF12 || objL27 == wgVar4) {
                            objL27 = new rv1(r52Var7, (byte) 8);
                            he0Var5.g0(objL27);
                        }
                        d31 d31VarQ2 = u71.q((kd0) objL27, he0Var5);
                        Object objL28 = he0Var5.L();
                        if (objL28 == wgVar4) {
                            wy wyVar = new wy(new u9(d31VarQ2, (byte) 7));
                            he0Var5.g0(wyVar);
                            objL28 = wyVar;
                        }
                        ns1 ns1Var = (ns1) objL28;
                        boolean zF13 = he0Var5.f(ns1Var) | he0Var5.f(r52Var7);
                        Object objL29 = he0Var5.L();
                        if (zF13 || objL29 == wgVar4) {
                            objL29 = new q52(ns1Var, r52Var7);
                            he0Var5.g0(objL29);
                        }
                        p01 p01VarA2 = gs1.a((q52) objL29, (ua1) jd1Var.getValue(), z2 && r52Var7.b.g() != 0.0f, z30, f21Var);
                        he0Var5.p(false);
                        return p01VarA2;
                    }
                })).c(p01VarC14).c(bwVar5), new rv(bu0Var7, b3)).c(new e3(new jm(a62Var3, rwVar2, (byte) 19)));
                if (z2) {
                    b3 = 1;
                }
                if (b3 != 0) {
                    m01VarT = to1.t(m01VarT, new yl((Object) a62Var3, (byte) 7));
                }
                final p01 r110 = m01VarT;
                final boolean r111 = b3;
                final z71 z71Var19 = z71Var3;
                final oj ojVar7 = ojVar2;
                final p01 p01Var7 = p01VarT2;
                final bu0 bu0Var18 = bu0Var7;
                od0 od0Var5 = new od0() { // from class: sv
                    @Override // defpackage.od0
                    public final Object g(Object obj, Object obj2) {
                        he0 he0Var5 = (he0) obj;
                        int iIntValue = ((Integer) obj2).intValue();
                        if (he0Var5.O(iIntValue & 1, (iIntValue & 3) != 2)) {
                            final bu0 bu0Var19 = bu0Var18;
                            final k72 k72Var4 = k72Var;
                            boolean z30 = i3;
                            final int i116 = i2;
                            final r52 r52Var7 = r52Var6;
                            final i62 i62Var14 = i62Var;
                            final cg2 cg2Var2 = cg2Var;
                            final p01 p01Var8 = p01Var7;
                            final p01 p01Var9 = p01VarL5;
                            final p01 p01Var10 = p01VarY5;
                            final p01 p01Var11 = r110;
                            final oj ojVar8 = ojVar7;
                            final a62 a62Var4 = a62Var3;
                            final boolean z31 = r111;
                            final kd0 kd0Var110 = kd0Var2;
                            final z71 z71Var110 = z71Var19;
                            final yz yzVar4 = yzVar3;
                            final int i117 = z30 ? 1 : 0;
                            uqVar.d(tm0.R(-44346382, new od0() { // from class: ov
                                @Override // defpackage.od0
                                public final Object g(Object obj3, Object obj4) {
                                    Object obj5;
                                    p01 ne2Var;
                                    final i62 i62Var15 = i62Var14;
                                    long j8 = i62Var15.b;
                                    he0 he0Var6 = (he0) obj3;
                                    int iIntValue2 = ((Integer) obj4).intValue();
                                    if (he0Var6.O(iIntValue2 & 1, (iIntValue2 & 3) != 2)) {
                                        final bu0 bu0Var110 = bu0Var19;
                                        p01 p01VarC16 = jx1.c(m01.a, ((h20) bu0Var110.g.getValue()).f, Float.NaN);
                                        boolean z32 = i117;
                                        final int i20 = i116;
                                        final k72 k72Var5 = k72Var4;
                                        final int i21 = z32 ? 1 : 0;
                                        p01 p01VarC17 = p01VarC16.c(new es(new pd0() { // from class: ig0
                                            @Override // defpackage.pd0
                                            public final Object d(Object obj6, Object obj7, Object obj8) {
                                                he0 he0Var7 = (he0) obj7;
                                                ((Integer) obj8).getClass();
                                                he0Var7.W(408240218);
                                                boolean z33 = i21;
                                                int i22 = i20;
                                                vy0.Y(z33 ? 1 : 0, i22);
                                                m01 m01Var = m01.a;
                                                if (z33 && i22 == Integer.MAX_VALUE) {
                                                    he0Var7.p(false);
                                                    return m01Var;
                                                }
                                                yz yzVar5 = (yz) he0Var7.j(xs.h);
                                                aa0 aa0Var3 = (aa0) he0Var7.j(xs.k);
                                                mq0 mq0Var = (mq0) he0Var7.j(xs.n);
                                                k72 k72Var6 = k72Var5;
                                                boolean zF12 = he0Var7.f(k72Var6) | he0Var7.d(mq0Var.ordinal());
                                                Object objL27 = he0Var7.L();
                                                wg wgVar4 = fs.a;
                                                Object obj9 = objL27;
                                                if (zF12 || objL27 == wgVar4) {
                                                    k72 k72VarP = ra1.p(k72Var6, mq0Var);
                                                    he0Var7.g0(k72VarP);
                                                    obj9 = k72VarP;
                                                }
                                                k72 k72Var7 = (k72) obj9;
                                                boolean zF13 = he0Var7.f(aa0Var3) | he0Var7.f(k72Var7);
                                                Object objL28 = he0Var7.L();
                                                Object obj10 = objL28;
                                                if (zF13 || objL28 == wgVar4) {
                                                    cz1 cz1Var = k72Var7.a;
                                                    w22 w22Var = cz1Var.f;
                                                    ya0 ya0Var = cz1Var.c;
                                                    if (ya0Var == null) {
                                                        ya0Var = ya0.h;
                                                    }
                                                    wa0 wa0Var = cz1Var.d;
                                                    int i23 = wa0Var != null ? wa0Var.a : 0;
                                                    xa0 xa0Var = cz1Var.e;
                                                    hb2 hb2VarB = ((ba0) aa0Var3).b(w22Var, ya0Var, i23, xa0Var != null ? xa0Var.a : 65535);
                                                    he0Var7.g0(hb2VarB);
                                                    obj10 = hb2VarB;
                                                }
                                                wz1 wz1Var = (wz1) obj10;
                                                boolean zF14 = he0Var7.f(wz1Var.getValue()) | he0Var7.f(yzVar5) | he0Var7.f(aa0Var3) | he0Var7.f(k72Var6) | he0Var7.d(mq0Var.ordinal());
                                                Object objL29 = he0Var7.L();
                                                Object obj11 = objL29;
                                                if (zF14 || objL29 == wgVar4) {
                                                    Integer numValueOf = Integer.valueOf((int) (y42.a(k72Var7, yzVar5, aa0Var3, y42.a, 1) & 4294967295L));
                                                    he0Var7.g0(numValueOf);
                                                    obj11 = numValueOf;
                                                }
                                                int iIntValue3 = ((Number) obj11).intValue();
                                                boolean zF15 = he0Var7.f(k72Var6) | he0Var7.f(yzVar5) | he0Var7.f(aa0Var3) | he0Var7.d(mq0Var.ordinal()) | he0Var7.f(wz1Var.getValue());
                                                Object objL210 = he0Var7.L();
                                                Object obj12 = objL210;
                                                if (zF15 || objL210 == wgVar4) {
                                                    StringBuilder sb = new StringBuilder();
                                                    String str = y42.a;
                                                    sb.append(str);
                                                    sb.append('\n');
                                                    sb.append(str);
                                                    Integer numValueOf2 = Integer.valueOf((int) (y42.a(k72Var7, yzVar5, aa0Var3, sb.toString(), 2) & 4294967295L));
                                                    he0Var7.g0(numValueOf2);
                                                    obj12 = numValueOf2;
                                                }
                                                int iIntValue4 = ((Number) obj12).intValue() - iIntValue3;
                                                Integer numValueOf3 = z33 ? null : Integer.valueOf((((z33 ? 1 : 0) - 1) * iIntValue4) + iIntValue3);
                                                Integer numValueOf4 = i22 != Integer.MAX_VALUE ? Integer.valueOf(((i22 - 1) * iIntValue4) + iIntValue3) : null;
                                                p01 p01VarC18 = jx1.c(m01Var, numValueOf3 != null ? yzVar5.m0(numValueOf3.intValue()) : Float.NaN, numValueOf4 != null ? yzVar5.m0(numValueOf4.intValue()) : Float.NaN);
                                                he0Var7.p(false);
                                                return p01VarC18;
                                            }
                                        }));
                                        boolean zH1112 = he0Var6.h(bu0Var110);
                                        Object objL27 = he0Var6.L();
                                        if (zH1112 || objL27 == fs.a) {
                                            obj5 = objL27;
                                            v8 v8Var = new v8(bu0Var110, (byte) 7);
                                            he0Var6.g0(v8Var);
                                            obj5 = v8Var;
                                        }
                                        obj5 = objL27;
                                        zc0 zc0Var = (zc0) obj5;
                                        r52 r52Var8 = r52Var7;
                                        ua1 ua1Var3 = (ua1) r52Var8.f.getValue();
                                        int i22 = d72.c;
                                        int iF = (int) (j8 >> 32);
                                        long j9 = r52Var8.e;
                                        if (iF == ((int) (j9 >> 32)) && (iF = (int) (j8 & 4294967295L)) == ((int) (4294967295L & j9))) {
                                            iF = d72.f(j8);
                                        }
                                        r52Var8.e = j8;
                                        h92 h92VarA2 = jd2.a(cg2Var2, i62Var15.a);
                                        int iOrdinal = ua1Var3.ordinal();
                                        if (iOrdinal == 0) {
                                            ne2Var = new ne2(r52Var8, iF, h92VarA2, zc0Var);
                                        } else {
                                            if (iOrdinal != 1) {
                                                dk.n();
                                                return null;
                                            }
                                            ne2Var = new tg0(r52Var8, iF, h92VarA2, zc0Var);
                                        }
                                        p01 p01VarH = yi.h(to1.t(tm0.m(p01VarC17).c(ne2Var).c(p01Var8).c(p01Var9), new yl((Object) k72Var5, (byte) 8)).c(p01Var10).c(p01Var11), ojVar8);
                                        final a62 a62Var5 = a62Var4;
                                        final boolean z33 = z31;
                                        final kd0 kd0Var111 = kd0Var110;
                                        final z71 z71Var111 = z71Var110;
                                        final yz yzVar5 = yzVar4;
                                        qa1.a(p01VarH, tm0.R(1412697320, new od0() { // from class: pv
                                            /* JADX WARN: Code duplicated, block: B:20:0x008f  */
                                            @Override // defpackage.od0
                                            public final Object g(Object obj6, Object obj7) {
                                                boolean z34;
                                                he0 he0Var7 = (he0) obj6;
                                                int iIntValue3 = ((Integer) obj7).intValue();
                                                if (he0Var7.O(iIntValue3 & 1, (iIntValue3 & 3) != 2)) {
                                                    bu0 bu0Var111 = bu0Var110;
                                                    vv vvVar = new vv(bu0Var111, kd0Var111, i62Var15, z71Var111, yzVar5, i20);
                                                    int iHashCode = Long.hashCode(he0Var7.T);
                                                    xe1 xe1VarL = he0Var7.l();
                                                    p01 p01VarI = to1.I(he0Var7, m01.a);
                                                    zr.d.getClass();
                                                    ws wsVar = yr.b;
                                                    he0Var7.Z();
                                                    if (he0Var7.S) {
                                                        he0Var7.k(wsVar);
                                                    } else {
                                                        he0Var7.j0();
                                                    }
                                                    dw1.z(yr.e, he0Var7, vvVar);
                                                    dw1.z(yr.d, he0Var7, xe1VarL);
                                                    dw1.p(he0Var7, Integer.valueOf(iHashCode), yr.f);
                                                    dw1.w(he0Var7, yr.g);
                                                    dw1.z(yr.c, he0Var7, p01VarI);
                                                    he0Var7.p(true);
                                                    tf0 tf0VarA = bu0Var111.a();
                                                    tf0 tf0Var = tf0.f;
                                                    boolean z35 = z33;
                                                    if (tf0VarA != tf0Var && bu0Var111.c() != null) {
                                                        lq0 lq0VarC = bu0Var111.c();
                                                        lq0VarC.getClass();
                                                        z34 = lq0VarC.B() && z35;
                                                    }
                                                    a62 a62Var6 = a62Var5;
                                                    np0.g(a62Var6, z34, he0Var7, 0);
                                                    if (bu0Var111.a() == tf0.h && z35) {
                                                        he0Var7.W(-714666198);
                                                        np0.h(a62Var6, he0Var7, 0);
                                                    } else {
                                                        he0Var7.W(-747377894);
                                                    }
                                                    he0Var7.p(false);
                                                } else {
                                                    he0Var7.R();
                                                }
                                                return nc2.a;
                                            }
                                        }, he0Var6), he0Var6, 48);
                                    } else {
                                        he0Var6.R();
                                    }
                                    return nc2.a;
                                }
                            }, he0Var5), he0Var5, 6);
                        } else {
                            he0Var5.R();
                        }
                        return nc2.a;
                    }
                };
                he0Var2 = he0Var;
                d(p01VarC15, a62Var3, tm0.R(-814563849, od0Var5, he0Var2), he0Var2, 384);
            } else {
                j2 = j5;
                sk0Var.h = new s40(xbVar2, j2);
                z4 = true;
            }
            z5 = false;
            if (d72Var3 == null) {
                s40 s40Var5 = (s40) sk0Var.h;
                s40Var5.d = -1;
                s40Var5.e = -1;
            } else {
                j3 = d72Var3.a;
                if (!d72.c(j3)) {
                    ((s40) sk0Var.h).e(d72.f(j3), d72.e(j3));
                }
                if (z4) {
                    s40 s40Var6 = (s40) sk0Var.h;
                    s40Var6.d = -1;
                    s40Var6.e = -1;
                    i62Var2 = i62Var;
                    i62VarA = i62.a(i62Var2, null, 0L, 3);
                } else {
                    s40 s40Var7 = (s40) sk0Var.h;
                    s40Var7.d = -1;
                    s40Var7.e = -1;
                    i62Var2 = i62Var;
                    i62VarA = i62.a(i62Var2, null, 0L, 3);
                }
                i62Var3 = (i62) sk0Var.g;
                sk0Var.g = i62VarA;
                if (r62Var != null) {
                    r62Var.a(i62Var3, i62VarA);
                }
                objL = he0Var4.L();
                wgVar2 = wgVar;
                if (objL == wgVar2) {
                    objL = new lc2();
                    he0Var4.g0(objL);
                }
                lc2Var = (lc2) objL;
                jCurrentTimeMillis = System.currentTimeMillis();
                if (lc2Var.e) {
                    lc2Var.d = Long.valueOf(jCurrentTimeMillis);
                    lc2Var.a(i62Var2);
                } else {
                    l2 = lc2Var.d;
                    if (jCurrentTimeMillis > (l2 != null ? l2.longValue() : 0L) + 5000) {
                        lc2Var.d = Long.valueOf(jCurrentTimeMillis);
                        lc2Var.a(i62Var2);
                    }
                }
                objL2 = he0Var4.L();
                if (objL2 == wgVar2) {
                    objL2 = qk.y(he0Var4);
                    he0Var4.g0(objL2);
                }
                rwVar = (rw) objL2;
                objL3 = he0Var4.L();
                if (objL3 == wgVar2) {
                    objL3 = new oj();
                    he0Var4.g0(objL3);
                }
                ojVar = (oj) objL3;
                objL4 = he0Var4.L();
                if (objL4 == wgVar2) {
                    objL4 = new a62(lc2Var);
                    he0Var4.g0(objL4);
                }
                a62Var = (a62) objL4;
                a62Var.b = z71Var5;
                a62Var.f = cg2Var;
                a62Var.c = bu0Var8.v;
                a62Var.d = bu0Var8;
                a62Var.e.setValue(i62Var2);
                a62Var.w = new d72(j2);
                a62Var.h = (eo) he0Var4.j(xs.f);
                a62Var.i = rwVar;
                a62Var.k = (ag0) he0Var4.j(xs.l);
                a62Var.l = o90Var;
                final boolean z216 = true;
                a62Var.m.setValue(true);
                a62Var.n.setValue(Boolean.valueOf(z2));
                he0Var4.W(1966756105);
                ow0Var = k72Var3.a.k;
                k40 k40Var3 = ng1.a;
                he0Var4.W(430530635);
                if (Build.VERSION.SDK_INT < 28) {
                    he0Var4.p(false);
                    z6 = false;
                    ig1Var = null;
                } else {
                    context = (Context) he0Var4.j(r5.b);
                    iwVar = (iw) he0Var4.j(ng1.a);
                    zF = he0Var4.f(iwVar) | he0Var4.f(context) | he0Var4.f(ow0Var);
                    objL5 = he0Var4.L();
                    if (zF) {
                        ng1.b.getClass();
                        objL5 = new mg1(iwVar, context, xt1.f, ow0Var);
                        he0Var4.g0(objL5);
                    } else {
                        ng1.b.getClass();
                        objL5 = new mg1(iwVar, context, xt1.f, ow0Var);
                        he0Var4.g0(objL5);
                    }
                    ig1Var = (ig1) objL5;
                    z6 = false;
                    he0Var4.p(false);
                }
                a62Var.j = ig1Var;
                he0Var4.p(z6);
                bu0Var8.b();
                boolean zH21 = he0Var4.h(bu0Var8);
                i8 = i13 & 7168;
                if (i8 == 2048) {
                    z7 = true;
                } else {
                    z7 = false;
                }
                boolean z217 = zH21 | z7;
                i9 = i13 & 57344;
                if (i9 == 16384) {
                    z8 = true;
                } else {
                    z8 = false;
                }
                boolean zH1112 = z217 | z8 | he0Var4.h(n62Var3);
                i10 = i14;
                if (i10 == 4) {
                    z9 = true;
                } else {
                    z9 = false;
                }
                z10 = zH1112 | z9;
                i11 = (i13 & 112) ^ 48;
                if (i11 > 32) {
                    wi0Var2 = wi0Var;
                    if (!he0Var4.f(wi0Var2)) {
                        bu0Var2 = bu0Var8;
                        z11 = z10;
                    }
                    z12 = true;
                    zH = z11 | z12 | he0Var4.h(z71Var5) | he0Var4.h(rwVar) | he0Var4.h(ojVar) | he0Var4.h(a62Var);
                    objL6 = he0Var4.L();
                    if (zH) {
                        wi0Var3 = wi0Var2;
                        n62Var = n62Var3;
                        he0Var3 = he0Var4;
                        bu0Var3 = bu0Var2;
                        kd0 kd0Var110 = new kd0() { // from class: uv
                            @Override // defpackage.kd0
                            public final Object k(Object obj) {
                                x62 x62VarD;
                                s90 s90Var = (s90) obj;
                                bu0 bu0Var19 = bu0Var3;
                                boolean zB = bu0Var19.b();
                                boolean zA = s90Var.a();
                                nc2 nc2Var = nc2.a;
                                if (zB != zA) {
                                    bu0Var19.f.setValue(Boolean.valueOf(s90Var.a()));
                                    boolean zB2 = bu0Var19.b();
                                    i62 i62Var14 = i62Var;
                                    z71 z71Var110 = z71Var5;
                                    if (zB2 && z2) {
                                        np0.L(n62Var, bu0Var19, i62Var14, wi0Var3, z71Var110);
                                    } else {
                                        np0.p(bu0Var19);
                                    }
                                    if (s90Var.a() && (x62VarD = bu0Var19.d()) != null) {
                                        wi2.v(rwVar, null, new l7(ojVar, i62Var14, bu0Var19, x62VarD, z71Var110, null, (byte) 2), 3);
                                    }
                                    if (!s90Var.a()) {
                                        a62Var.d(null);
                                    }
                                }
                                return nc2Var;
                            }
                        };
                        i62Var4 = i62Var;
                        rwVar = rwVar;
                        ojVar2 = ojVar;
                        z13 = z2;
                        he0Var3.g0(kd0Var110);
                        objL6 = kd0Var110;
                    } else {
                        wi0Var3 = wi0Var2;
                        n62Var = n62Var3;
                        he0Var3 = he0Var4;
                        bu0Var3 = bu0Var2;
                        kd0 kd0Var111 = new kd0() { // from class: uv
                            @Override // defpackage.kd0
                            public final Object k(Object obj) {
                                x62 x62VarD;
                                s90 s90Var = (s90) obj;
                                bu0 bu0Var19 = bu0Var3;
                                boolean zB = bu0Var19.b();
                                boolean zA = s90Var.a();
                                nc2 nc2Var = nc2.a;
                                if (zB != zA) {
                                    bu0Var19.f.setValue(Boolean.valueOf(s90Var.a()));
                                    boolean zB2 = bu0Var19.b();
                                    i62 i62Var14 = i62Var;
                                    z71 z71Var110 = z71Var5;
                                    if (zB2 && z2) {
                                        np0.L(n62Var, bu0Var19, i62Var14, wi0Var3, z71Var110);
                                    } else {
                                        np0.p(bu0Var19);
                                    }
                                    if (s90Var.a() && (x62VarD = bu0Var19.d()) != null) {
                                        wi2.v(rwVar, null, new l7(ojVar, i62Var14, bu0Var19, x62VarD, z71Var110, null, (byte) 2), 3);
                                    }
                                    if (!s90Var.a()) {
                                        a62Var.d(null);
                                    }
                                }
                                return nc2Var;
                            }
                        };
                        i62Var4 = i62Var;
                        rwVar = rwVar;
                        ojVar2 = ojVar;
                        z13 = z2;
                        he0Var3.g0(kd0Var111);
                        objL6 = kd0Var111;
                    }
                    p01 p01VarP5 = wi2.p(to1.J(wa2.p(o90Var), (kd0) objL6), z13, f21Var);
                    d31VarQ = u71.q(Boolean.valueOf(z13), he0Var3);
                    boolean zF12 = he0Var3.f(d31VarQ) | he0Var3.h(bu0Var3) | he0Var3.h(n62Var) | he0Var3.h(a62Var);
                    if (i11 > 32) {
                        bu0Var4 = bu0Var3;
                        if ((i13 & 48) != 32) {
                            z14 = true;
                        } else {
                            z14 = false;
                        }
                    } else {
                        bu0Var4 = bu0Var3;
                        if ((i13 & 48) != 32) {
                            z14 = true;
                        } else {
                            z14 = false;
                        }
                    }
                    z15 = zF12 | z14;
                    Object objL27 = he0Var3.L();
                    if (z15) {
                        rw rwVar12 = rwVar;
                        a62Var2 = a62Var;
                        z71Var = z71Var5;
                        rwVar2 = rwVar12;
                        bu0Var5 = bu0Var4;
                        l7Var = new l7(bu0Var5, d31VarQ, n62Var, a62Var2, wi0Var3, null, (byte) 1);
                        he0Var3.g0(l7Var);
                    } else {
                        rw rwVar13 = rwVar;
                        a62Var2 = a62Var;
                        z71Var = z71Var5;
                        rwVar2 = rwVar13;
                        bu0Var5 = bu0Var4;
                        l7Var = new l7(bu0Var5, d31VarQ, n62Var, a62Var2, wi0Var3, null, (byte) 1);
                        he0Var3.g0(l7Var);
                    }
                    qk.e((od0) l7Var, he0Var3, nc2.a);
                    zH2 = he0Var3.h(bu0Var5);
                    objL7 = he0Var3.L();
                    if (zH2) {
                        objL7 = new rv(bu0Var5, (byte) 1);
                        he0Var3.g0(objL7);
                    } else {
                        objL7 = new rv(bu0Var5, (byte) 1);
                        he0Var3.g0(objL7);
                    }
                    s6 s6Var6 = new s6((kd0) objL7, (byte) 2);
                    m01VarT = m01.a;
                    p01VarA = o22.a(m01VarT, 8675309, s6Var6);
                    boolean zH1113 = he0Var3.h(bu0Var5);
                    if (i9 == 16384) {
                        z16 = true;
                    } else {
                        z16 = false;
                    }
                    boolean z218 = zH1113 | z16;
                    if (i8 == 2048) {
                        z17 = true;
                    } else {
                        z17 = false;
                    }
                    zH3 = z218 | z17 | he0Var3.h(z71Var) | he0Var3.h(a62Var2);
                    objL8 = he0Var3.L();
                    if (zH3) {
                        z71 z71Var110 = z71Var;
                        p01Var2 = p01VarA;
                        mv mvVar10 = new mv(bu0Var5, o90Var, z2, a62Var2, z71Var110);
                        z71Var2 = z71Var110;
                        he0Var3.g0(mvVar10);
                        objL8 = mvVar10;
                    } else {
                        z71 z71Var111 = z71Var;
                        p01Var2 = p01VarA;
                        mv mvVar11 = new mv(bu0Var5, o90Var, z2, a62Var2, z71Var111);
                        z71Var2 = z71Var111;
                        he0Var3.g0(mvVar11);
                        objL8 = mvVar11;
                    }
                    kd0Var3 = (kd0) objL8;
                    if (z2) {
                        p01VarT = to1.t(p01Var2, new av(kd0Var3, f21Var, (byte) 4));
                    } else {
                        p01VarT = p01Var2;
                    }
                    dx1 dx1Var6 = a62Var2.A;
                    y52 y52Var6 = a62Var2.z;
                    zH4 = he0Var3.h(a62Var2);
                    objL9 = he0Var3.L();
                    if (zH4) {
                        objL9 = new s6(a62Var2, (byte) 1);
                        he0Var3.g0(objL9);
                    } else {
                        objL9 = new s6(a62Var2, (byte) 1);
                        he0Var3.g0(objL9);
                    }
                    p01 p01VarC16 = p01VarT.c(new n22(dx1Var6, y52Var6, (PointerInputEventHandler) objL9, 4));
                    ch1.a.getClass();
                    p01 p01VarC17 = p01VarC16.c(new ah1());
                    boolean zH1114 = he0Var3.h(bu0Var5);
                    if (i10 == 4) {
                        z18 = true;
                    } else {
                        z18 = false;
                    }
                    zH5 = zH1114 | z18 | he0Var3.h(z71Var2);
                    objL10 = he0Var3.L();
                    if (zH5) {
                        objL10 = new ia((Object) bu0Var5, (Object) i62Var4, (Object) z71Var2, (byte) 3);
                        he0Var3.g0(objL10);
                    } else {
                        objL10 = new ia((Object) bu0Var5, (Object) i62Var4, (Object) z71Var2, (byte) 3);
                        he0Var3.g0(objL10);
                    }
                    final p01 p01VarL6 = yi.l(m01VarT, (kd0) objL10);
                    boolean zH1115 = he0Var3.h(bu0Var5);
                    if (i8 == 2048) {
                        z19 = true;
                    } else {
                        z19 = false;
                    }
                    boolean zF13 = zH1115 | z19 | he0Var3.f(mg2Var) | he0Var3.h(a62Var2);
                    if (i10 == 4) {
                        z20 = true;
                    } else {
                        z20 = false;
                    }
                    zH6 = zF13 | z20 | he0Var3.h(z71Var2);
                    objL11 = he0Var3.L();
                    if (zH6) {
                        final i62 i62Var14 = i62Var4;
                        z71Var3 = z71Var2;
                        bu0Var6 = bu0Var5;
                        kd0 kd0Var112 = new kd0() { // from class: nv
                            @Override // defpackage.kd0
                            public final Object k(Object obj) {
                                r62 r62Var2;
                                lq0 lq0Var;
                                lq0 lq0Var2;
                                bu0 bu0Var19 = bu0Var6;
                                jd1 jd1Var = bu0Var19.o;
                                lq0 lq0Var3 = (lq0) obj;
                                bu0Var19.h = lq0Var3;
                                x62 x62VarD = bu0Var19.d();
                                if (x62VarD != null) {
                                    x62VarD.b = lq0Var3;
                                }
                                if (z2) {
                                    tf0 tf0VarA = bu0Var19.a();
                                    tf0 tf0Var = tf0.g;
                                    a62 a62Var4 = a62Var2;
                                    i62 i62Var15 = i62Var14;
                                    if (tf0VarA == tf0Var) {
                                        if (((Boolean) bu0Var19.l.getValue()).booleanValue() && ((Boolean) ((tt0) mg2Var).a.getValue()).booleanValue()) {
                                            a62Var4.s();
                                        } else {
                                            a62Var4.m();
                                        }
                                        bu0Var19.m.setValue(Boolean.valueOf(dw1.q(a62Var4, true)));
                                        bu0Var19.n.setValue(Boolean.valueOf(dw1.q(a62Var4, false)));
                                        jd1Var.setValue(Boolean.valueOf(d72.c(i62Var15.b)));
                                    } else if (bu0Var19.a() == tf0.h) {
                                        jd1Var.setValue(Boolean.valueOf(dw1.q(a62Var4, true)));
                                    }
                                    z71 z71Var112 = z71Var3;
                                    np0.B(bu0Var19, i62Var15, z71Var112);
                                    x62 x62VarD2 = bu0Var19.d();
                                    if (x62VarD2 != null && (r62Var2 = bu0Var19.e) != null && bu0Var19.b() && (lq0Var = x62VarD2.b) != null && lq0Var.B() && (lq0Var2 = x62VarD2.c) != null) {
                                        w62 w62Var = x62VarD2.a;
                                        zj zjVar = new zj(lq0Var, (byte) 2);
                                        rl1 rl1VarP = qa1.p(lq0Var);
                                        rl1 rl1VarM = lq0Var.M(lq0Var2, false);
                                        if (sm.d((r62) r62Var2.a.b.get(), r62Var2)) {
                                            r62Var2.b.a(i62Var15, z71Var112, w62Var, zjVar, rl1VarP, rl1VarM);
                                        }
                                    }
                                }
                                return nc2.a;
                            }
                        };
                        he0Var3.g0(kd0Var112);
                        objL11 = kd0Var112;
                    } else {
                        final i62 i62Var15 = i62Var4;
                        z71Var3 = z71Var2;
                        bu0Var6 = bu0Var5;
                        kd0 kd0Var113 = new kd0() { // from class: nv
                            @Override // defpackage.kd0
                            public final Object k(Object obj) {
                                r62 r62Var2;
                                lq0 lq0Var;
                                lq0 lq0Var2;
                                bu0 bu0Var19 = bu0Var6;
                                jd1 jd1Var = bu0Var19.o;
                                lq0 lq0Var3 = (lq0) obj;
                                bu0Var19.h = lq0Var3;
                                x62 x62VarD = bu0Var19.d();
                                if (x62VarD != null) {
                                    x62VarD.b = lq0Var3;
                                }
                                if (z2) {
                                    tf0 tf0VarA = bu0Var19.a();
                                    tf0 tf0Var = tf0.g;
                                    a62 a62Var4 = a62Var2;
                                    i62 i62Var16 = i62Var15;
                                    if (tf0VarA == tf0Var) {
                                        if (((Boolean) bu0Var19.l.getValue()).booleanValue() && ((Boolean) ((tt0) mg2Var).a.getValue()).booleanValue()) {
                                            a62Var4.s();
                                        } else {
                                            a62Var4.m();
                                        }
                                        bu0Var19.m.setValue(Boolean.valueOf(dw1.q(a62Var4, true)));
                                        bu0Var19.n.setValue(Boolean.valueOf(dw1.q(a62Var4, false)));
                                        jd1Var.setValue(Boolean.valueOf(d72.c(i62Var16.b)));
                                    } else if (bu0Var19.a() == tf0.h) {
                                        jd1Var.setValue(Boolean.valueOf(dw1.q(a62Var4, true)));
                                    }
                                    z71 z71Var112 = z71Var3;
                                    np0.B(bu0Var19, i62Var16, z71Var112);
                                    x62 x62VarD2 = bu0Var19.d();
                                    if (x62VarD2 != null && (r62Var2 = bu0Var19.e) != null && bu0Var19.b() && (lq0Var = x62VarD2.b) != null && lq0Var.B() && (lq0Var2 = x62VarD2.c) != null) {
                                        w62 w62Var = x62VarD2.a;
                                        zj zjVar = new zj(lq0Var, (byte) 2);
                                        rl1 rl1VarP = qa1.p(lq0Var);
                                        rl1 rl1VarM = lq0Var.M(lq0Var2, false);
                                        if (sm.d((r62) r62Var2.a.b.get(), r62Var2)) {
                                            r62Var2.b.a(i62Var16, z71Var112, w62Var, zjVar, rl1VarP, rl1VarM);
                                        }
                                    }
                                }
                                return nc2.a;
                            }
                        };
                        he0Var3.g0(kd0Var113);
                        objL11 = kd0Var113;
                    }
                    final p01 p01VarY6 = wi2.y(m01VarT, (kd0) objL11);
                    bu0 bu0Var19 = bu0Var6;
                    a62Var3 = a62Var2;
                    b2 = 2;
                    n62Var2 = n62Var;
                    bw bwVar6 = new bw(h92Var, i62Var, bu0Var19, z2, cg2Var instanceof ud1, z71Var3, a62Var3, wi0Var, o90Var);
                    bu0Var7 = bu0Var19;
                    if (!z2) {
                        z21 = false;
                    } else {
                        z21 = false;
                    }
                    if (z21) {
                        is0 is0Var6 = new is0(xy1Var, bu0Var7, i62Var, z71Var3, (byte) 2);
                        bu0Var7 = bu0Var7;
                        p01VarT2 = to1.t(m01VarT, is0Var6);
                    } else {
                        p01VarT2 = m01VarT;
                    }
                    zH7 = he0Var3.h(a62Var3);
                    objL12 = he0Var3.L();
                    if (zH7) {
                        objL12 = new lv(a62Var3, (byte) 0);
                        he0Var3.g0(objL12);
                    } else {
                        objL12 = new lv(a62Var3, (byte) 0);
                        he0Var3.g0(objL12);
                    }
                    qk.c(a62Var3, (kd0) objL12, he0Var3);
                    boolean zH1116 = he0Var3.h(bu0Var7) | he0Var3.h(n62Var2);
                    if (i10 == 4) {
                        z22 = true;
                    } else {
                        z22 = false;
                    }
                    z23 = zH1116 | z22 | ((i11 <= 32 && he0Var3.f(wi0Var)) || (i13 & 48) == 32);
                    objL13 = he0Var3.L();
                    if (z23) {
                        qv qvVar10 = new qv(bu0Var7, n62Var2, i62Var, wi0Var, (byte) 0);
                        wi0Var4 = wi0Var;
                        he0Var3.g0(qvVar10);
                        objL13 = qvVar10;
                    } else {
                        qv qvVar11 = new qv(bu0Var7, n62Var2, i62Var, wi0Var, (byte) 0);
                        wi0Var4 = wi0Var;
                        he0Var3.g0(qvVar11);
                        objL13 = qvVar11;
                    }
                    qk.c(wi0Var4, (kd0) objL13, he0Var3);
                    final kd0 rvVar6 = bu0Var7.v;
                    if (i2 == 1) {
                        z24 = true;
                    } else {
                        z24 = false;
                    }
                    final int i116 = wi0Var4.e;
                    p01 p01VarT8 = to1.t(m01VarT, new pd0() { // from class: i52
                        @Override // defpackage.pd0
                        public final Object d(Object obj, Object obj2, Object obj3) {
                            he0 he0Var5 = (he0) obj2;
                            ((Integer) obj3).getClass();
                            he0Var5.W(851809892);
                            Object objL28 = he0Var5.L();
                            wg wgVar4 = fs.a;
                            if (objL28 == wgVar4) {
                                objL28 = new c72();
                                he0Var5.g0(objL28);
                            }
                            c72 c72Var = (c72) objL28;
                            Object objL29 = he0Var5.L();
                            if (objL29 == wgVar4) {
                                objL29 = new rx();
                                he0Var5.g0(objL29);
                            }
                            h52 h52Var = new h52(bu0Var7, a62Var3, i62Var, z216, z24, c72Var, z71Var3, lc2Var, (rx) objL29, rvVar6, i116);
                            boolean zH1117 = he0Var5.h(h52Var);
                            Object objL210 = he0Var5.L();
                            if (zH1117 || objL210 == wgVar4) {
                                j jVar = new j(1, h52Var, h52.class, "process", "process-ZmokQxo(Landroid/view/KeyEvent;)Z", 0, (byte) 5);
                                he0Var5.g0(jVar);
                                objL210 = jVar;
                            }
                            p01 p01VarJ = d91.J((kd0) ((zd0) objL210));
                            he0Var5.p(false);
                            return p01VarJ;
                        }
                    });
                    i12 = wi0Var4.d;
                    if (i12 == 7) {
                        z25 = false;
                    } else {
                        z25 = true;
                    }
                    boolean zBooleanValue6 = ((Boolean) d31VarQ.getValue()).booleanValue();
                    zG = he0Var3.g(z25) | he0Var3.h(n7Var);
                    objL14 = he0Var3.L();
                    if (zG) {
                        objL14 = new jt(z25, n7Var, b2);
                        he0Var3.g0(objL14);
                    } else {
                        objL14 = new jt(z25, n7Var, b2);
                        he0Var3.g0(objL14);
                    }
                    p01 p01VarR6 = d91.R(zBooleanValue6, z25, (zc0) objL14);
                    xy1Var2 = (ak) he0Var3.j(eg.a);
                    j4 = ((vo) he0Var3.j(eg.b)).a;
                    jB = to1.b(1308617531);
                    int i117 = vo.h;
                    if (!yb2.a(j4, jB)) {
                        xy1Var2 = new xy1(j4);
                    }
                    zH8 = he0Var3.h(bu0Var7) | he0Var3.f(xy1Var2);
                    objL15 = he0Var3.L();
                    if (zH8) {
                        objL15 = new h((Object) bu0Var7, xy1Var2, (byte) 5);
                        he0Var3.g0(objL15);
                    } else {
                        objL15 = new h((Object) bu0Var7, xy1Var2, (byte) 5);
                        he0Var3.g0(objL15);
                    }
                    p01 p01VarK6 = d91.K(tm0.E(p01Var.c(yi.n(m01VarT, (kd0) objL15)), n7Var, bu0Var7, a62Var3).c(p01VarR6).c(p01VarP5), new aw(j90Var, bu0Var7));
                    b3 = 0;
                    final r52 r52Var7 = r52Var;
                    p01 p01VarC18 = wi2.y(d91.K(p01VarK6, new aw(bu0Var7, a62Var3, b3)).c(p01VarT8).c(new es(new pd0() { // from class: o52
                        @Override // defpackage.pd0
                        public final Object d(Object obj, Object obj2, Object obj3) {
                            r52 r52Var8 = r52Var7;
                            jd1 jd1Var = r52Var8.f;
                            he0 he0Var5 = (he0) obj2;
                            ((Integer) obj3).getClass();
                            he0Var5.W(-2137546592);
                            boolean z30 = ((ua1) jd1Var.getValue()) == ua1.f || !(he0Var5.j(xs.n) == mq0.g);
                            boolean zF14 = he0Var5.f(r52Var8);
                            Object objL28 = he0Var5.L();
                            wg wgVar4 = fs.a;
                            if (zF14 || objL28 == wgVar4) {
                                objL28 = new rv1(r52Var8, (byte) 8);
                                he0Var5.g0(objL28);
                            }
                            d31 d31VarQ2 = u71.q((kd0) objL28, he0Var5);
                            Object objL29 = he0Var5.L();
                            if (objL29 == wgVar4) {
                                wy wyVar = new wy(new u9(d31VarQ2, (byte) 7));
                                he0Var5.g0(wyVar);
                                objL29 = wyVar;
                            }
                            ns1 ns1Var = (ns1) objL29;
                            boolean zF15 = he0Var5.f(ns1Var) | he0Var5.f(r52Var8);
                            Object objL210 = he0Var5.L();
                            if (zF15 || objL210 == wgVar4) {
                                objL210 = new q52(ns1Var, r52Var8);
                                he0Var5.g0(objL210);
                            }
                            p01 p01VarA2 = gs1.a((q52) objL210, (ua1) jd1Var.getValue(), z2 && r52Var8.b.g() != 0.0f, z30, f21Var);
                            he0Var5.p(false);
                            return p01VarA2;
                        }
                    })).c(p01VarC17).c(bwVar6), new rv(bu0Var7, b3)).c(new e3(new jm(a62Var3, rwVar2, (byte) 19)));
                    if (z2) {
                        b3 = 1;
                    }
                    if (b3 != 0) {
                        m01VarT = to1.t(m01VarT, new yl((Object) a62Var3, (byte) 7));
                    }
                    final p01 r112 = m01VarT;
                    final boolean r113 = b3;
                    final z71 z71Var112 = z71Var3;
                    final oj ojVar8 = ojVar2;
                    final p01 p01Var8 = p01VarT2;
                    final bu0 bu0Var110 = bu0Var7;
                    od0 od0Var6 = new od0() { // from class: sv
                        @Override // defpackage.od0
                        public final Object g(Object obj, Object obj2) {
                            he0 he0Var5 = (he0) obj;
                            int iIntValue = ((Integer) obj2).intValue();
                            if (he0Var5.O(iIntValue & 1, (iIntValue & 3) != 2)) {
                                final bu0 bu0Var111 = bu0Var110;
                                final k72 k72Var4 = k72Var;
                                boolean z30 = i3;
                                final int i118 = i2;
                                final r52 r52Var8 = r52Var7;
                                final i62 i62Var16 = i62Var;
                                final cg2 cg2Var2 = cg2Var;
                                final p01 p01Var9 = p01Var8;
                                final p01 p01Var10 = p01VarL6;
                                final p01 p01Var11 = p01VarY6;
                                final p01 p01Var12 = r112;
                                final oj ojVar9 = ojVar8;
                                final a62 a62Var4 = a62Var3;
                                final boolean z31 = r113;
                                final kd0 kd0Var114 = kd0Var2;
                                final z71 z71Var113 = z71Var112;
                                final yz yzVar4 = yzVar3;
                                final int i119 = z30 ? 1 : 0;
                                uqVar.d(tm0.R(-44346382, new od0() { // from class: ov
                                    @Override // defpackage.od0
                                    public final Object g(Object obj3, Object obj4) {
                                        Object obj5;
                                        p01 ne2Var;
                                        final i62 i62Var17 = i62Var16;
                                        long j8 = i62Var17.b;
                                        he0 he0Var6 = (he0) obj3;
                                        int iIntValue2 = ((Integer) obj4).intValue();
                                        if (he0Var6.O(iIntValue2 & 1, (iIntValue2 & 3) != 2)) {
                                            final bu0 bu0Var112 = bu0Var111;
                                            p01 p01VarC19 = jx1.c(m01.a, ((h20) bu0Var112.g.getValue()).f, Float.NaN);
                                            boolean z32 = i119;
                                            final int i20 = i118;
                                            final k72 k72Var5 = k72Var4;
                                            final int i21 = z32 ? 1 : 0;
                                            p01 p01VarC110 = p01VarC19.c(new es(new pd0() { // from class: ig0
                                                @Override // defpackage.pd0
                                                public final Object d(Object obj6, Object obj7, Object obj8) {
                                                    he0 he0Var7 = (he0) obj7;
                                                    ((Integer) obj8).getClass();
                                                    he0Var7.W(408240218);
                                                    boolean z33 = i21;
                                                    int i22 = i20;
                                                    vy0.Y(z33 ? 1 : 0, i22);
                                                    m01 m01Var = m01.a;
                                                    if (z33 && i22 == Integer.MAX_VALUE) {
                                                        he0Var7.p(false);
                                                        return m01Var;
                                                    }
                                                    yz yzVar5 = (yz) he0Var7.j(xs.h);
                                                    aa0 aa0Var3 = (aa0) he0Var7.j(xs.k);
                                                    mq0 mq0Var = (mq0) he0Var7.j(xs.n);
                                                    k72 k72Var6 = k72Var5;
                                                    boolean zF14 = he0Var7.f(k72Var6) | he0Var7.d(mq0Var.ordinal());
                                                    Object objL28 = he0Var7.L();
                                                    wg wgVar4 = fs.a;
                                                    Object obj9 = objL28;
                                                    if (zF14 || objL28 == wgVar4) {
                                                        k72 k72VarP = ra1.p(k72Var6, mq0Var);
                                                        he0Var7.g0(k72VarP);
                                                        obj9 = k72VarP;
                                                    }
                                                    k72 k72Var7 = (k72) obj9;
                                                    boolean zF15 = he0Var7.f(aa0Var3) | he0Var7.f(k72Var7);
                                                    Object objL29 = he0Var7.L();
                                                    Object obj10 = objL29;
                                                    if (zF15 || objL29 == wgVar4) {
                                                        cz1 cz1Var = k72Var7.a;
                                                        w22 w22Var = cz1Var.f;
                                                        ya0 ya0Var = cz1Var.c;
                                                        if (ya0Var == null) {
                                                            ya0Var = ya0.h;
                                                        }
                                                        wa0 wa0Var = cz1Var.d;
                                                        int i23 = wa0Var != null ? wa0Var.a : 0;
                                                        xa0 xa0Var = cz1Var.e;
                                                        hb2 hb2VarB = ((ba0) aa0Var3).b(w22Var, ya0Var, i23, xa0Var != null ? xa0Var.a : 65535);
                                                        he0Var7.g0(hb2VarB);
                                                        obj10 = hb2VarB;
                                                    }
                                                    wz1 wz1Var = (wz1) obj10;
                                                    boolean zF16 = he0Var7.f(wz1Var.getValue()) | he0Var7.f(yzVar5) | he0Var7.f(aa0Var3) | he0Var7.f(k72Var6) | he0Var7.d(mq0Var.ordinal());
                                                    Object objL210 = he0Var7.L();
                                                    Object obj11 = objL210;
                                                    if (zF16 || objL210 == wgVar4) {
                                                        Integer numValueOf = Integer.valueOf((int) (y42.a(k72Var7, yzVar5, aa0Var3, y42.a, 1) & 4294967295L));
                                                        he0Var7.g0(numValueOf);
                                                        obj11 = numValueOf;
                                                    }
                                                    int iIntValue3 = ((Number) obj11).intValue();
                                                    boolean zF17 = he0Var7.f(k72Var6) | he0Var7.f(yzVar5) | he0Var7.f(aa0Var3) | he0Var7.d(mq0Var.ordinal()) | he0Var7.f(wz1Var.getValue());
                                                    Object objL211 = he0Var7.L();
                                                    Object obj12 = objL211;
                                                    if (zF17 || objL211 == wgVar4) {
                                                        StringBuilder sb = new StringBuilder();
                                                        String str = y42.a;
                                                        sb.append(str);
                                                        sb.append('\n');
                                                        sb.append(str);
                                                        Integer numValueOf2 = Integer.valueOf((int) (y42.a(k72Var7, yzVar5, aa0Var3, sb.toString(), 2) & 4294967295L));
                                                        he0Var7.g0(numValueOf2);
                                                        obj12 = numValueOf2;
                                                    }
                                                    int iIntValue4 = ((Number) obj12).intValue() - iIntValue3;
                                                    Integer numValueOf3 = z33 ? null : Integer.valueOf((((z33 ? 1 : 0) - 1) * iIntValue4) + iIntValue3);
                                                    Integer numValueOf4 = i22 != Integer.MAX_VALUE ? Integer.valueOf(((i22 - 1) * iIntValue4) + iIntValue3) : null;
                                                    p01 p01VarC111 = jx1.c(m01Var, numValueOf3 != null ? yzVar5.m0(numValueOf3.intValue()) : Float.NaN, numValueOf4 != null ? yzVar5.m0(numValueOf4.intValue()) : Float.NaN);
                                                    he0Var7.p(false);
                                                    return p01VarC111;
                                                }
                                            }));
                                            boolean zH1117 = he0Var6.h(bu0Var112);
                                            Object objL28 = he0Var6.L();
                                            if (zH1117 || objL28 == fs.a) {
                                                obj5 = objL28;
                                                v8 v8Var = new v8(bu0Var112, (byte) 7);
                                                he0Var6.g0(v8Var);
                                                obj5 = v8Var;
                                            }
                                            obj5 = objL28;
                                            zc0 zc0Var = (zc0) obj5;
                                            r52 r52Var9 = r52Var8;
                                            ua1 ua1Var3 = (ua1) r52Var9.f.getValue();
                                            int i22 = d72.c;
                                            int iF = (int) (j8 >> 32);
                                            long j9 = r52Var9.e;
                                            if (iF == ((int) (j9 >> 32)) && (iF = (int) (j8 & 4294967295L)) == ((int) (4294967295L & j9))) {
                                                iF = d72.f(j8);
                                            }
                                            r52Var9.e = j8;
                                            h92 h92VarA2 = jd2.a(cg2Var2, i62Var17.a);
                                            int iOrdinal = ua1Var3.ordinal();
                                            if (iOrdinal == 0) {
                                                ne2Var = new ne2(r52Var9, iF, h92VarA2, zc0Var);
                                            } else {
                                                if (iOrdinal != 1) {
                                                    dk.n();
                                                    return null;
                                                }
                                                ne2Var = new tg0(r52Var9, iF, h92VarA2, zc0Var);
                                            }
                                            p01 p01VarH = yi.h(to1.t(tm0.m(p01VarC110).c(ne2Var).c(p01Var9).c(p01Var10), new yl((Object) k72Var5, (byte) 8)).c(p01Var11).c(p01Var12), ojVar9);
                                            final a62 a62Var5 = a62Var4;
                                            final boolean z33 = z31;
                                            final kd0 kd0Var115 = kd0Var114;
                                            final z71 z71Var114 = z71Var113;
                                            final yz yzVar5 = yzVar4;
                                            qa1.a(p01VarH, tm0.R(1412697320, new od0() { // from class: pv
                                                /* JADX WARN: Code duplicated, block: B:20:0x008f  */
                                                @Override // defpackage.od0
                                                public final Object g(Object obj6, Object obj7) {
                                                    boolean z34;
                                                    he0 he0Var7 = (he0) obj6;
                                                    int iIntValue3 = ((Integer) obj7).intValue();
                                                    if (he0Var7.O(iIntValue3 & 1, (iIntValue3 & 3) != 2)) {
                                                        bu0 bu0Var113 = bu0Var112;
                                                        vv vvVar = new vv(bu0Var113, kd0Var115, i62Var17, z71Var114, yzVar5, i20);
                                                        int iHashCode = Long.hashCode(he0Var7.T);
                                                        xe1 xe1VarL = he0Var7.l();
                                                        p01 p01VarI = to1.I(he0Var7, m01.a);
                                                        zr.d.getClass();
                                                        ws wsVar = yr.b;
                                                        he0Var7.Z();
                                                        if (he0Var7.S) {
                                                            he0Var7.k(wsVar);
                                                        } else {
                                                            he0Var7.j0();
                                                        }
                                                        dw1.z(yr.e, he0Var7, vvVar);
                                                        dw1.z(yr.d, he0Var7, xe1VarL);
                                                        dw1.p(he0Var7, Integer.valueOf(iHashCode), yr.f);
                                                        dw1.w(he0Var7, yr.g);
                                                        dw1.z(yr.c, he0Var7, p01VarI);
                                                        he0Var7.p(true);
                                                        tf0 tf0VarA = bu0Var113.a();
                                                        tf0 tf0Var = tf0.f;
                                                        boolean z35 = z33;
                                                        if (tf0VarA != tf0Var && bu0Var113.c() != null) {
                                                            lq0 lq0VarC = bu0Var113.c();
                                                            lq0VarC.getClass();
                                                            z34 = lq0VarC.B() && z35;
                                                        }
                                                        a62 a62Var6 = a62Var5;
                                                        np0.g(a62Var6, z34, he0Var7, 0);
                                                        if (bu0Var113.a() == tf0.h && z35) {
                                                            he0Var7.W(-714666198);
                                                            np0.h(a62Var6, he0Var7, 0);
                                                        } else {
                                                            he0Var7.W(-747377894);
                                                        }
                                                        he0Var7.p(false);
                                                    } else {
                                                        he0Var7.R();
                                                    }
                                                    return nc2.a;
                                                }
                                            }, he0Var6), he0Var6, 48);
                                        } else {
                                            he0Var6.R();
                                        }
                                        return nc2.a;
                                    }
                                }, he0Var5), he0Var5, 6);
                            } else {
                                he0Var5.R();
                            }
                            return nc2.a;
                        }
                    };
                    he0Var2 = he0Var;
                    d(p01VarC18, a62Var3, tm0.R(-814563849, od0Var6, he0Var2), he0Var2, 384);
                } else {
                    wi0Var2 = wi0Var;
                }
                bu0Var2 = bu0Var8;
                z11 = z10;
                if ((i13 & 48) == 32) {
                    z12 = true;
                } else {
                    z12 = false;
                }
                zH = z11 | z12 | he0Var4.h(z71Var5) | he0Var4.h(rwVar) | he0Var4.h(ojVar) | he0Var4.h(a62Var);
                objL6 = he0Var4.L();
                if (zH) {
                    wi0Var3 = wi0Var2;
                    n62Var = n62Var3;
                    he0Var3 = he0Var4;
                    bu0Var3 = bu0Var2;
                    kd0 kd0Var114 = new kd0() { // from class: uv
                        @Override // defpackage.kd0
                        public final Object k(Object obj) {
                            x62 x62VarD;
                            s90 s90Var = (s90) obj;
                            bu0 bu0Var111 = bu0Var3;
                            boolean zB = bu0Var111.b();
                            boolean zA = s90Var.a();
                            nc2 nc2Var = nc2.a;
                            if (zB != zA) {
                                bu0Var111.f.setValue(Boolean.valueOf(s90Var.a()));
                                boolean zB2 = bu0Var111.b();
                                i62 i62Var16 = i62Var;
                                z71 z71Var113 = z71Var5;
                                if (zB2 && z2) {
                                    np0.L(n62Var, bu0Var111, i62Var16, wi0Var3, z71Var113);
                                } else {
                                    np0.p(bu0Var111);
                                }
                                if (s90Var.a() && (x62VarD = bu0Var111.d()) != null) {
                                    wi2.v(rwVar, null, new l7(ojVar, i62Var16, bu0Var111, x62VarD, z71Var113, null, (byte) 2), 3);
                                }
                                if (!s90Var.a()) {
                                    a62Var.d(null);
                                }
                            }
                            return nc2Var;
                        }
                    };
                    i62Var4 = i62Var;
                    rwVar = rwVar;
                    ojVar2 = ojVar;
                    z13 = z2;
                    he0Var3.g0(kd0Var114);
                    objL6 = kd0Var114;
                } else {
                    wi0Var3 = wi0Var2;
                    n62Var = n62Var3;
                    he0Var3 = he0Var4;
                    bu0Var3 = bu0Var2;
                    kd0 kd0Var115 = new kd0() { // from class: uv
                        @Override // defpackage.kd0
                        public final Object k(Object obj) {
                            x62 x62VarD;
                            s90 s90Var = (s90) obj;
                            bu0 bu0Var111 = bu0Var3;
                            boolean zB = bu0Var111.b();
                            boolean zA = s90Var.a();
                            nc2 nc2Var = nc2.a;
                            if (zB != zA) {
                                bu0Var111.f.setValue(Boolean.valueOf(s90Var.a()));
                                boolean zB2 = bu0Var111.b();
                                i62 i62Var16 = i62Var;
                                z71 z71Var113 = z71Var5;
                                if (zB2 && z2) {
                                    np0.L(n62Var, bu0Var111, i62Var16, wi0Var3, z71Var113);
                                } else {
                                    np0.p(bu0Var111);
                                }
                                if (s90Var.a() && (x62VarD = bu0Var111.d()) != null) {
                                    wi2.v(rwVar, null, new l7(ojVar, i62Var16, bu0Var111, x62VarD, z71Var113, null, (byte) 2), 3);
                                }
                                if (!s90Var.a()) {
                                    a62Var.d(null);
                                }
                            }
                            return nc2Var;
                        }
                    };
                    i62Var4 = i62Var;
                    rwVar = rwVar;
                    ojVar2 = ojVar;
                    z13 = z2;
                    he0Var3.g0(kd0Var115);
                    objL6 = kd0Var115;
                }
                p01 p01VarP6 = wi2.p(to1.J(wa2.p(o90Var), (kd0) objL6), z13, f21Var);
                d31VarQ = u71.q(Boolean.valueOf(z13), he0Var3);
                boolean zF14 = he0Var3.f(d31VarQ) | he0Var3.h(bu0Var3) | he0Var3.h(n62Var) | he0Var3.h(a62Var);
                if (i11 > 32) {
                    bu0Var4 = bu0Var3;
                    if ((i13 & 48) != 32) {
                        z14 = true;
                    } else {
                        z14 = false;
                    }
                } else {
                    bu0Var4 = bu0Var3;
                    if ((i13 & 48) != 32) {
                        z14 = true;
                    } else {
                        z14 = false;
                    }
                }
                z15 = zF14 | z14;
                Object objL28 = he0Var3.L();
                if (z15) {
                    rw rwVar14 = rwVar;
                    a62Var2 = a62Var;
                    z71Var = z71Var5;
                    rwVar2 = rwVar14;
                    bu0Var5 = bu0Var4;
                    l7Var = new l7(bu0Var5, d31VarQ, n62Var, a62Var2, wi0Var3, null, (byte) 1);
                    he0Var3.g0(l7Var);
                } else {
                    rw rwVar15 = rwVar;
                    a62Var2 = a62Var;
                    z71Var = z71Var5;
                    rwVar2 = rwVar15;
                    bu0Var5 = bu0Var4;
                    l7Var = new l7(bu0Var5, d31VarQ, n62Var, a62Var2, wi0Var3, null, (byte) 1);
                    he0Var3.g0(l7Var);
                }
                qk.e((od0) l7Var, he0Var3, nc2.a);
                zH2 = he0Var3.h(bu0Var5);
                objL7 = he0Var3.L();
                if (zH2) {
                    objL7 = new rv(bu0Var5, (byte) 1);
                    he0Var3.g0(objL7);
                } else {
                    objL7 = new rv(bu0Var5, (byte) 1);
                    he0Var3.g0(objL7);
                }
                s6 s6Var7 = new s6((kd0) objL7, (byte) 2);
                m01VarT = m01.a;
                p01VarA = o22.a(m01VarT, 8675309, s6Var7);
                boolean zH1117 = he0Var3.h(bu0Var5);
                if (i9 == 16384) {
                    z16 = true;
                } else {
                    z16 = false;
                }
                boolean z219 = zH1117 | z16;
                if (i8 == 2048) {
                    z17 = true;
                } else {
                    z17 = false;
                }
                zH3 = z219 | z17 | he0Var3.h(z71Var) | he0Var3.h(a62Var2);
                objL8 = he0Var3.L();
                if (zH3) {
                    z71 z71Var113 = z71Var;
                    p01Var2 = p01VarA;
                    mv mvVar12 = new mv(bu0Var5, o90Var, z2, a62Var2, z71Var113);
                    z71Var2 = z71Var113;
                    he0Var3.g0(mvVar12);
                    objL8 = mvVar12;
                } else {
                    z71 z71Var114 = z71Var;
                    p01Var2 = p01VarA;
                    mv mvVar13 = new mv(bu0Var5, o90Var, z2, a62Var2, z71Var114);
                    z71Var2 = z71Var114;
                    he0Var3.g0(mvVar13);
                    objL8 = mvVar13;
                }
                kd0Var3 = (kd0) objL8;
                if (z2) {
                    p01VarT = to1.t(p01Var2, new av(kd0Var3, f21Var, (byte) 4));
                } else {
                    p01VarT = p01Var2;
                }
                dx1 dx1Var7 = a62Var2.A;
                y52 y52Var7 = a62Var2.z;
                zH4 = he0Var3.h(a62Var2);
                objL9 = he0Var3.L();
                if (zH4) {
                    objL9 = new s6(a62Var2, (byte) 1);
                    he0Var3.g0(objL9);
                } else {
                    objL9 = new s6(a62Var2, (byte) 1);
                    he0Var3.g0(objL9);
                }
                p01 p01VarC19 = p01VarT.c(new n22(dx1Var7, y52Var7, (PointerInputEventHandler) objL9, 4));
                ch1.a.getClass();
                p01 p01VarC110 = p01VarC19.c(new ah1());
                boolean zH1118 = he0Var3.h(bu0Var5);
                if (i10 == 4) {
                    z18 = true;
                } else {
                    z18 = false;
                }
                zH5 = zH1118 | z18 | he0Var3.h(z71Var2);
                objL10 = he0Var3.L();
                if (zH5) {
                    objL10 = new ia((Object) bu0Var5, (Object) i62Var4, (Object) z71Var2, (byte) 3);
                    he0Var3.g0(objL10);
                } else {
                    objL10 = new ia((Object) bu0Var5, (Object) i62Var4, (Object) z71Var2, (byte) 3);
                    he0Var3.g0(objL10);
                }
                final p01 p01VarL7 = yi.l(m01VarT, (kd0) objL10);
                boolean zH1119 = he0Var3.h(bu0Var5);
                if (i8 == 2048) {
                    z19 = true;
                } else {
                    z19 = false;
                }
                boolean zF15 = zH1119 | z19 | he0Var3.f(mg2Var) | he0Var3.h(a62Var2);
                if (i10 == 4) {
                    z20 = true;
                } else {
                    z20 = false;
                }
                zH6 = zF15 | z20 | he0Var3.h(z71Var2);
                objL11 = he0Var3.L();
                if (zH6) {
                    final i62 i62Var16 = i62Var4;
                    z71Var3 = z71Var2;
                    bu0Var6 = bu0Var5;
                    kd0 kd0Var116 = new kd0() { // from class: nv
                        @Override // defpackage.kd0
                        public final Object k(Object obj) {
                            r62 r62Var2;
                            lq0 lq0Var;
                            lq0 lq0Var2;
                            bu0 bu0Var111 = bu0Var6;
                            jd1 jd1Var = bu0Var111.o;
                            lq0 lq0Var3 = (lq0) obj;
                            bu0Var111.h = lq0Var3;
                            x62 x62VarD = bu0Var111.d();
                            if (x62VarD != null) {
                                x62VarD.b = lq0Var3;
                            }
                            if (z2) {
                                tf0 tf0VarA = bu0Var111.a();
                                tf0 tf0Var = tf0.g;
                                a62 a62Var4 = a62Var2;
                                i62 i62Var17 = i62Var16;
                                if (tf0VarA == tf0Var) {
                                    if (((Boolean) bu0Var111.l.getValue()).booleanValue() && ((Boolean) ((tt0) mg2Var).a.getValue()).booleanValue()) {
                                        a62Var4.s();
                                    } else {
                                        a62Var4.m();
                                    }
                                    bu0Var111.m.setValue(Boolean.valueOf(dw1.q(a62Var4, true)));
                                    bu0Var111.n.setValue(Boolean.valueOf(dw1.q(a62Var4, false)));
                                    jd1Var.setValue(Boolean.valueOf(d72.c(i62Var17.b)));
                                } else if (bu0Var111.a() == tf0.h) {
                                    jd1Var.setValue(Boolean.valueOf(dw1.q(a62Var4, true)));
                                }
                                z71 z71Var115 = z71Var3;
                                np0.B(bu0Var111, i62Var17, z71Var115);
                                x62 x62VarD2 = bu0Var111.d();
                                if (x62VarD2 != null && (r62Var2 = bu0Var111.e) != null && bu0Var111.b() && (lq0Var = x62VarD2.b) != null && lq0Var.B() && (lq0Var2 = x62VarD2.c) != null) {
                                    w62 w62Var = x62VarD2.a;
                                    zj zjVar = new zj(lq0Var, (byte) 2);
                                    rl1 rl1VarP = qa1.p(lq0Var);
                                    rl1 rl1VarM = lq0Var.M(lq0Var2, false);
                                    if (sm.d((r62) r62Var2.a.b.get(), r62Var2)) {
                                        r62Var2.b.a(i62Var17, z71Var115, w62Var, zjVar, rl1VarP, rl1VarM);
                                    }
                                }
                            }
                            return nc2.a;
                        }
                    };
                    he0Var3.g0(kd0Var116);
                    objL11 = kd0Var116;
                } else {
                    final i62 i62Var17 = i62Var4;
                    z71Var3 = z71Var2;
                    bu0Var6 = bu0Var5;
                    kd0 kd0Var117 = new kd0() { // from class: nv
                        @Override // defpackage.kd0
                        public final Object k(Object obj) {
                            r62 r62Var2;
                            lq0 lq0Var;
                            lq0 lq0Var2;
                            bu0 bu0Var111 = bu0Var6;
                            jd1 jd1Var = bu0Var111.o;
                            lq0 lq0Var3 = (lq0) obj;
                            bu0Var111.h = lq0Var3;
                            x62 x62VarD = bu0Var111.d();
                            if (x62VarD != null) {
                                x62VarD.b = lq0Var3;
                            }
                            if (z2) {
                                tf0 tf0VarA = bu0Var111.a();
                                tf0 tf0Var = tf0.g;
                                a62 a62Var4 = a62Var2;
                                i62 i62Var18 = i62Var17;
                                if (tf0VarA == tf0Var) {
                                    if (((Boolean) bu0Var111.l.getValue()).booleanValue() && ((Boolean) ((tt0) mg2Var).a.getValue()).booleanValue()) {
                                        a62Var4.s();
                                    } else {
                                        a62Var4.m();
                                    }
                                    bu0Var111.m.setValue(Boolean.valueOf(dw1.q(a62Var4, true)));
                                    bu0Var111.n.setValue(Boolean.valueOf(dw1.q(a62Var4, false)));
                                    jd1Var.setValue(Boolean.valueOf(d72.c(i62Var18.b)));
                                } else if (bu0Var111.a() == tf0.h) {
                                    jd1Var.setValue(Boolean.valueOf(dw1.q(a62Var4, true)));
                                }
                                z71 z71Var115 = z71Var3;
                                np0.B(bu0Var111, i62Var18, z71Var115);
                                x62 x62VarD2 = bu0Var111.d();
                                if (x62VarD2 != null && (r62Var2 = bu0Var111.e) != null && bu0Var111.b() && (lq0Var = x62VarD2.b) != null && lq0Var.B() && (lq0Var2 = x62VarD2.c) != null) {
                                    w62 w62Var = x62VarD2.a;
                                    zj zjVar = new zj(lq0Var, (byte) 2);
                                    rl1 rl1VarP = qa1.p(lq0Var);
                                    rl1 rl1VarM = lq0Var.M(lq0Var2, false);
                                    if (sm.d((r62) r62Var2.a.b.get(), r62Var2)) {
                                        r62Var2.b.a(i62Var18, z71Var115, w62Var, zjVar, rl1VarP, rl1VarM);
                                    }
                                }
                            }
                            return nc2.a;
                        }
                    };
                    he0Var3.g0(kd0Var117);
                    objL11 = kd0Var117;
                }
                final p01 p01VarY7 = wi2.y(m01VarT, (kd0) objL11);
                bu0 bu0Var111 = bu0Var6;
                a62Var3 = a62Var2;
                b2 = 2;
                n62Var2 = n62Var;
                bw bwVar7 = new bw(h92Var, i62Var, bu0Var111, z2, cg2Var instanceof ud1, z71Var3, a62Var3, wi0Var, o90Var);
                bu0Var7 = bu0Var111;
                if (!z2) {
                    z21 = false;
                } else {
                    z21 = false;
                }
                if (z21) {
                    is0 is0Var7 = new is0(xy1Var, bu0Var7, i62Var, z71Var3, (byte) 2);
                    bu0Var7 = bu0Var7;
                    p01VarT2 = to1.t(m01VarT, is0Var7);
                } else {
                    p01VarT2 = m01VarT;
                }
                zH7 = he0Var3.h(a62Var3);
                objL12 = he0Var3.L();
                if (zH7) {
                    objL12 = new lv(a62Var3, (byte) 0);
                    he0Var3.g0(objL12);
                } else {
                    objL12 = new lv(a62Var3, (byte) 0);
                    he0Var3.g0(objL12);
                }
                qk.c(a62Var3, (kd0) objL12, he0Var3);
                boolean zH11110 = he0Var3.h(bu0Var7) | he0Var3.h(n62Var2);
                if (i10 == 4) {
                    z22 = true;
                } else {
                    z22 = false;
                }
                z23 = zH11110 | z22 | ((i11 <= 32 && he0Var3.f(wi0Var)) || (i13 & 48) == 32);
                objL13 = he0Var3.L();
                if (z23) {
                    qv qvVar12 = new qv(bu0Var7, n62Var2, i62Var, wi0Var, (byte) 0);
                    wi0Var4 = wi0Var;
                    he0Var3.g0(qvVar12);
                    objL13 = qvVar12;
                } else {
                    qv qvVar13 = new qv(bu0Var7, n62Var2, i62Var, wi0Var, (byte) 0);
                    wi0Var4 = wi0Var;
                    he0Var3.g0(qvVar13);
                    objL13 = qvVar13;
                }
                qk.c(wi0Var4, (kd0) objL13, he0Var3);
                final kd0 rvVar7 = bu0Var7.v;
                if (i2 == 1) {
                    z24 = true;
                } else {
                    z24 = false;
                }
                final int i118 = wi0Var4.e;
                p01 p01VarT9 = to1.t(m01VarT, new pd0() { // from class: i52
                    @Override // defpackage.pd0
                    public final Object d(Object obj, Object obj2, Object obj3) {
                        he0 he0Var5 = (he0) obj2;
                        ((Integer) obj3).getClass();
                        he0Var5.W(851809892);
                        Object objL29 = he0Var5.L();
                        wg wgVar4 = fs.a;
                        if (objL29 == wgVar4) {
                            objL29 = new c72();
                            he0Var5.g0(objL29);
                        }
                        c72 c72Var = (c72) objL29;
                        Object objL210 = he0Var5.L();
                        if (objL210 == wgVar4) {
                            objL210 = new rx();
                            he0Var5.g0(objL210);
                        }
                        h52 h52Var = new h52(bu0Var7, a62Var3, i62Var, z216, z24, c72Var, z71Var3, lc2Var, (rx) objL210, rvVar7, i118);
                        boolean zH11111 = he0Var5.h(h52Var);
                        Object objL211 = he0Var5.L();
                        if (zH11111 || objL211 == wgVar4) {
                            j jVar = new j(1, h52Var, h52.class, "process", "process-ZmokQxo(Landroid/view/KeyEvent;)Z", 0, (byte) 5);
                            he0Var5.g0(jVar);
                            objL211 = jVar;
                        }
                        p01 p01VarJ = d91.J((kd0) ((zd0) objL211));
                        he0Var5.p(false);
                        return p01VarJ;
                    }
                });
                i12 = wi0Var4.d;
                if (i12 == 7) {
                    z25 = false;
                } else {
                    z25 = true;
                }
                boolean zBooleanValue7 = ((Boolean) d31VarQ.getValue()).booleanValue();
                zG = he0Var3.g(z25) | he0Var3.h(n7Var);
                objL14 = he0Var3.L();
                if (zG) {
                    objL14 = new jt(z25, n7Var, b2);
                    he0Var3.g0(objL14);
                } else {
                    objL14 = new jt(z25, n7Var, b2);
                    he0Var3.g0(objL14);
                }
                p01 p01VarR7 = d91.R(zBooleanValue7, z25, (zc0) objL14);
                xy1Var2 = (ak) he0Var3.j(eg.a);
                j4 = ((vo) he0Var3.j(eg.b)).a;
                jB = to1.b(1308617531);
                int i119 = vo.h;
                if (!yb2.a(j4, jB)) {
                    xy1Var2 = new xy1(j4);
                }
                zH8 = he0Var3.h(bu0Var7) | he0Var3.f(xy1Var2);
                objL15 = he0Var3.L();
                if (zH8) {
                    objL15 = new h((Object) bu0Var7, xy1Var2, (byte) 5);
                    he0Var3.g0(objL15);
                } else {
                    objL15 = new h((Object) bu0Var7, xy1Var2, (byte) 5);
                    he0Var3.g0(objL15);
                }
                p01 p01VarK7 = d91.K(tm0.E(p01Var.c(yi.n(m01VarT, (kd0) objL15)), n7Var, bu0Var7, a62Var3).c(p01VarR7).c(p01VarP6), new aw(j90Var, bu0Var7));
                b3 = 0;
                final r52 r52Var8 = r52Var;
                p01 p01VarC111 = wi2.y(d91.K(p01VarK7, new aw(bu0Var7, a62Var3, b3)).c(p01VarT9).c(new es(new pd0() { // from class: o52
                    @Override // defpackage.pd0
                    public final Object d(Object obj, Object obj2, Object obj3) {
                        r52 r52Var9 = r52Var8;
                        jd1 jd1Var = r52Var9.f;
                        he0 he0Var5 = (he0) obj2;
                        ((Integer) obj3).getClass();
                        he0Var5.W(-2137546592);
                        boolean z30 = ((ua1) jd1Var.getValue()) == ua1.f || !(he0Var5.j(xs.n) == mq0.g);
                        boolean zF16 = he0Var5.f(r52Var9);
                        Object objL29 = he0Var5.L();
                        wg wgVar4 = fs.a;
                        if (zF16 || objL29 == wgVar4) {
                            objL29 = new rv1(r52Var9, (byte) 8);
                            he0Var5.g0(objL29);
                        }
                        d31 d31VarQ2 = u71.q((kd0) objL29, he0Var5);
                        Object objL210 = he0Var5.L();
                        if (objL210 == wgVar4) {
                            wy wyVar = new wy(new u9(d31VarQ2, (byte) 7));
                            he0Var5.g0(wyVar);
                            objL210 = wyVar;
                        }
                        ns1 ns1Var = (ns1) objL210;
                        boolean zF17 = he0Var5.f(ns1Var) | he0Var5.f(r52Var9);
                        Object objL211 = he0Var5.L();
                        if (zF17 || objL211 == wgVar4) {
                            objL211 = new q52(ns1Var, r52Var9);
                            he0Var5.g0(objL211);
                        }
                        p01 p01VarA2 = gs1.a((q52) objL211, (ua1) jd1Var.getValue(), z2 && r52Var9.b.g() != 0.0f, z30, f21Var);
                        he0Var5.p(false);
                        return p01VarA2;
                    }
                })).c(p01VarC110).c(bwVar7), new rv(bu0Var7, b3)).c(new e3(new jm(a62Var3, rwVar2, (byte) 19)));
                if (z2) {
                    b3 = 1;
                }
                if (b3 != 0) {
                    m01VarT = to1.t(m01VarT, new yl((Object) a62Var3, (byte) 7));
                }
                final p01 r114 = m01VarT;
                final boolean r115 = b3;
                final z71 z71Var115 = z71Var3;
                final oj ojVar9 = ojVar2;
                final p01 p01Var9 = p01VarT2;
                final bu0 bu0Var112 = bu0Var7;
                od0 od0Var7 = new od0() { // from class: sv
                    @Override // defpackage.od0
                    public final Object g(Object obj, Object obj2) {
                        he0 he0Var5 = (he0) obj;
                        int iIntValue = ((Integer) obj2).intValue();
                        if (he0Var5.O(iIntValue & 1, (iIntValue & 3) != 2)) {
                            final bu0 bu0Var113 = bu0Var112;
                            final k72 k72Var4 = k72Var;
                            boolean z30 = i3;
                            final int i1110 = i2;
                            final r52 r52Var9 = r52Var8;
                            final i62 i62Var18 = i62Var;
                            final cg2 cg2Var2 = cg2Var;
                            final p01 p01Var10 = p01Var9;
                            final p01 p01Var11 = p01VarL7;
                            final p01 p01Var12 = p01VarY7;
                            final p01 p01Var13 = r114;
                            final oj ojVar10 = ojVar9;
                            final a62 a62Var4 = a62Var3;
                            final boolean z31 = r115;
                            final kd0 kd0Var118 = kd0Var2;
                            final z71 z71Var116 = z71Var115;
                            final yz yzVar4 = yzVar3;
                            final int i1111 = z30 ? 1 : 0;
                            uqVar.d(tm0.R(-44346382, new od0() { // from class: ov
                                @Override // defpackage.od0
                                public final Object g(Object obj3, Object obj4) {
                                    Object obj5;
                                    p01 ne2Var;
                                    final i62 i62Var19 = i62Var18;
                                    long j8 = i62Var19.b;
                                    he0 he0Var6 = (he0) obj3;
                                    int iIntValue2 = ((Integer) obj4).intValue();
                                    if (he0Var6.O(iIntValue2 & 1, (iIntValue2 & 3) != 2)) {
                                        final bu0 bu0Var114 = bu0Var113;
                                        p01 p01VarC112 = jx1.c(m01.a, ((h20) bu0Var114.g.getValue()).f, Float.NaN);
                                        boolean z32 = i1111;
                                        final int i20 = i1110;
                                        final k72 k72Var5 = k72Var4;
                                        final int i21 = z32 ? 1 : 0;
                                        p01 p01VarC113 = p01VarC112.c(new es(new pd0() { // from class: ig0
                                            @Override // defpackage.pd0
                                            public final Object d(Object obj6, Object obj7, Object obj8) {
                                                he0 he0Var7 = (he0) obj7;
                                                ((Integer) obj8).getClass();
                                                he0Var7.W(408240218);
                                                boolean z33 = i21;
                                                int i22 = i20;
                                                vy0.Y(z33 ? 1 : 0, i22);
                                                m01 m01Var = m01.a;
                                                if (z33 && i22 == Integer.MAX_VALUE) {
                                                    he0Var7.p(false);
                                                    return m01Var;
                                                }
                                                yz yzVar5 = (yz) he0Var7.j(xs.h);
                                                aa0 aa0Var3 = (aa0) he0Var7.j(xs.k);
                                                mq0 mq0Var = (mq0) he0Var7.j(xs.n);
                                                k72 k72Var6 = k72Var5;
                                                boolean zF16 = he0Var7.f(k72Var6) | he0Var7.d(mq0Var.ordinal());
                                                Object objL29 = he0Var7.L();
                                                wg wgVar4 = fs.a;
                                                Object obj9 = objL29;
                                                if (zF16 || objL29 == wgVar4) {
                                                    k72 k72VarP = ra1.p(k72Var6, mq0Var);
                                                    he0Var7.g0(k72VarP);
                                                    obj9 = k72VarP;
                                                }
                                                k72 k72Var7 = (k72) obj9;
                                                boolean zF17 = he0Var7.f(aa0Var3) | he0Var7.f(k72Var7);
                                                Object objL210 = he0Var7.L();
                                                Object obj10 = objL210;
                                                if (zF17 || objL210 == wgVar4) {
                                                    cz1 cz1Var = k72Var7.a;
                                                    w22 w22Var = cz1Var.f;
                                                    ya0 ya0Var = cz1Var.c;
                                                    if (ya0Var == null) {
                                                        ya0Var = ya0.h;
                                                    }
                                                    wa0 wa0Var = cz1Var.d;
                                                    int i23 = wa0Var != null ? wa0Var.a : 0;
                                                    xa0 xa0Var = cz1Var.e;
                                                    hb2 hb2VarB = ((ba0) aa0Var3).b(w22Var, ya0Var, i23, xa0Var != null ? xa0Var.a : 65535);
                                                    he0Var7.g0(hb2VarB);
                                                    obj10 = hb2VarB;
                                                }
                                                wz1 wz1Var = (wz1) obj10;
                                                boolean zF18 = he0Var7.f(wz1Var.getValue()) | he0Var7.f(yzVar5) | he0Var7.f(aa0Var3) | he0Var7.f(k72Var6) | he0Var7.d(mq0Var.ordinal());
                                                Object objL211 = he0Var7.L();
                                                Object obj11 = objL211;
                                                if (zF18 || objL211 == wgVar4) {
                                                    Integer numValueOf = Integer.valueOf((int) (y42.a(k72Var7, yzVar5, aa0Var3, y42.a, 1) & 4294967295L));
                                                    he0Var7.g0(numValueOf);
                                                    obj11 = numValueOf;
                                                }
                                                int iIntValue3 = ((Number) obj11).intValue();
                                                boolean zF19 = he0Var7.f(k72Var6) | he0Var7.f(yzVar5) | he0Var7.f(aa0Var3) | he0Var7.d(mq0Var.ordinal()) | he0Var7.f(wz1Var.getValue());
                                                Object objL212 = he0Var7.L();
                                                Object obj12 = objL212;
                                                if (zF19 || objL212 == wgVar4) {
                                                    StringBuilder sb = new StringBuilder();
                                                    String str = y42.a;
                                                    sb.append(str);
                                                    sb.append('\n');
                                                    sb.append(str);
                                                    Integer numValueOf2 = Integer.valueOf((int) (y42.a(k72Var7, yzVar5, aa0Var3, sb.toString(), 2) & 4294967295L));
                                                    he0Var7.g0(numValueOf2);
                                                    obj12 = numValueOf2;
                                                }
                                                int iIntValue4 = ((Number) obj12).intValue() - iIntValue3;
                                                Integer numValueOf3 = z33 ? null : Integer.valueOf((((z33 ? 1 : 0) - 1) * iIntValue4) + iIntValue3);
                                                Integer numValueOf4 = i22 != Integer.MAX_VALUE ? Integer.valueOf(((i22 - 1) * iIntValue4) + iIntValue3) : null;
                                                p01 p01VarC114 = jx1.c(m01Var, numValueOf3 != null ? yzVar5.m0(numValueOf3.intValue()) : Float.NaN, numValueOf4 != null ? yzVar5.m0(numValueOf4.intValue()) : Float.NaN);
                                                he0Var7.p(false);
                                                return p01VarC114;
                                            }
                                        }));
                                        boolean zH11111 = he0Var6.h(bu0Var114);
                                        Object objL29 = he0Var6.L();
                                        if (zH11111 || objL29 == fs.a) {
                                            obj5 = objL29;
                                            v8 v8Var = new v8(bu0Var114, (byte) 7);
                                            he0Var6.g0(v8Var);
                                            obj5 = v8Var;
                                        }
                                        obj5 = objL29;
                                        zc0 zc0Var = (zc0) obj5;
                                        r52 r52Var10 = r52Var9;
                                        ua1 ua1Var3 = (ua1) r52Var10.f.getValue();
                                        int i22 = d72.c;
                                        int iF = (int) (j8 >> 32);
                                        long j9 = r52Var10.e;
                                        if (iF == ((int) (j9 >> 32)) && (iF = (int) (j8 & 4294967295L)) == ((int) (4294967295L & j9))) {
                                            iF = d72.f(j8);
                                        }
                                        r52Var10.e = j8;
                                        h92 h92VarA2 = jd2.a(cg2Var2, i62Var19.a);
                                        int iOrdinal = ua1Var3.ordinal();
                                        if (iOrdinal == 0) {
                                            ne2Var = new ne2(r52Var10, iF, h92VarA2, zc0Var);
                                        } else {
                                            if (iOrdinal != 1) {
                                                dk.n();
                                                return null;
                                            }
                                            ne2Var = new tg0(r52Var10, iF, h92VarA2, zc0Var);
                                        }
                                        p01 p01VarH = yi.h(to1.t(tm0.m(p01VarC113).c(ne2Var).c(p01Var10).c(p01Var11), new yl((Object) k72Var5, (byte) 8)).c(p01Var12).c(p01Var13), ojVar10);
                                        final a62 a62Var5 = a62Var4;
                                        final boolean z33 = z31;
                                        final kd0 kd0Var119 = kd0Var118;
                                        final z71 z71Var117 = z71Var116;
                                        final yz yzVar5 = yzVar4;
                                        qa1.a(p01VarH, tm0.R(1412697320, new od0() { // from class: pv
                                            /* JADX WARN: Code duplicated, block: B:20:0x008f  */
                                            @Override // defpackage.od0
                                            public final Object g(Object obj6, Object obj7) {
                                                boolean z34;
                                                he0 he0Var7 = (he0) obj6;
                                                int iIntValue3 = ((Integer) obj7).intValue();
                                                if (he0Var7.O(iIntValue3 & 1, (iIntValue3 & 3) != 2)) {
                                                    bu0 bu0Var115 = bu0Var114;
                                                    vv vvVar = new vv(bu0Var115, kd0Var119, i62Var19, z71Var117, yzVar5, i20);
                                                    int iHashCode = Long.hashCode(he0Var7.T);
                                                    xe1 xe1VarL = he0Var7.l();
                                                    p01 p01VarI = to1.I(he0Var7, m01.a);
                                                    zr.d.getClass();
                                                    ws wsVar = yr.b;
                                                    he0Var7.Z();
                                                    if (he0Var7.S) {
                                                        he0Var7.k(wsVar);
                                                    } else {
                                                        he0Var7.j0();
                                                    }
                                                    dw1.z(yr.e, he0Var7, vvVar);
                                                    dw1.z(yr.d, he0Var7, xe1VarL);
                                                    dw1.p(he0Var7, Integer.valueOf(iHashCode), yr.f);
                                                    dw1.w(he0Var7, yr.g);
                                                    dw1.z(yr.c, he0Var7, p01VarI);
                                                    he0Var7.p(true);
                                                    tf0 tf0VarA = bu0Var115.a();
                                                    tf0 tf0Var = tf0.f;
                                                    boolean z35 = z33;
                                                    if (tf0VarA != tf0Var && bu0Var115.c() != null) {
                                                        lq0 lq0VarC = bu0Var115.c();
                                                        lq0VarC.getClass();
                                                        z34 = lq0VarC.B() && z35;
                                                    }
                                                    a62 a62Var6 = a62Var5;
                                                    np0.g(a62Var6, z34, he0Var7, 0);
                                                    if (bu0Var115.a() == tf0.h && z35) {
                                                        he0Var7.W(-714666198);
                                                        np0.h(a62Var6, he0Var7, 0);
                                                    } else {
                                                        he0Var7.W(-747377894);
                                                    }
                                                    he0Var7.p(false);
                                                } else {
                                                    he0Var7.R();
                                                }
                                                return nc2.a;
                                            }
                                        }, he0Var6), he0Var6, 48);
                                    } else {
                                        he0Var6.R();
                                    }
                                    return nc2.a;
                                }
                            }, he0Var5), he0Var5, 6);
                        } else {
                            he0Var5.R();
                        }
                        return nc2.a;
                    }
                };
                he0Var2 = he0Var;
                d(p01VarC111, a62Var3, tm0.R(-814563849, od0Var7, he0Var2), he0Var2, 384);
            }
            if (z4) {
                s40 s40Var8 = (s40) sk0Var.h;
                s40Var8.d = -1;
                s40Var8.e = -1;
                i62Var2 = i62Var;
                i62VarA = i62.a(i62Var2, null, 0L, 3);
            } else {
                s40 s40Var9 = (s40) sk0Var.h;
                s40Var9.d = -1;
                s40Var9.e = -1;
                i62Var2 = i62Var;
                i62VarA = i62.a(i62Var2, null, 0L, 3);
            }
            i62Var3 = (i62) sk0Var.g;
            sk0Var.g = i62VarA;
            if (r62Var != null) {
                r62Var.a(i62Var3, i62VarA);
            }
            objL = he0Var4.L();
            wgVar2 = wgVar;
            if (objL == wgVar2) {
                objL = new lc2();
                he0Var4.g0(objL);
            }
            lc2Var = (lc2) objL;
            jCurrentTimeMillis = System.currentTimeMillis();
            if (lc2Var.e) {
                lc2Var.d = Long.valueOf(jCurrentTimeMillis);
                lc2Var.a(i62Var2);
            } else {
                l2 = lc2Var.d;
                if (jCurrentTimeMillis > (l2 != null ? l2.longValue() : 0L) + 5000) {
                    lc2Var.d = Long.valueOf(jCurrentTimeMillis);
                    lc2Var.a(i62Var2);
                }
            }
            objL2 = he0Var4.L();
            if (objL2 == wgVar2) {
                objL2 = qk.y(he0Var4);
                he0Var4.g0(objL2);
            }
            rwVar = (rw) objL2;
            objL3 = he0Var4.L();
            if (objL3 == wgVar2) {
                objL3 = new oj();
                he0Var4.g0(objL3);
            }
            ojVar = (oj) objL3;
            objL4 = he0Var4.L();
            if (objL4 == wgVar2) {
                objL4 = new a62(lc2Var);
                he0Var4.g0(objL4);
            }
            a62Var = (a62) objL4;
            a62Var.b = z71Var5;
            a62Var.f = cg2Var;
            a62Var.c = bu0Var8.v;
            a62Var.d = bu0Var8;
            a62Var.e.setValue(i62Var2);
            a62Var.w = new d72(j2);
            a62Var.h = (eo) he0Var4.j(xs.f);
            a62Var.i = rwVar;
            a62Var.k = (ag0) he0Var4.j(xs.l);
            a62Var.l = o90Var;
            final boolean z2110 = true;
            a62Var.m.setValue(true);
            a62Var.n.setValue(Boolean.valueOf(z2));
            he0Var4.W(1966756105);
            ow0Var = k72Var3.a.k;
            k40 k40Var4 = ng1.a;
            he0Var4.W(430530635);
            if (Build.VERSION.SDK_INT < 28) {
                he0Var4.p(false);
                z6 = false;
                ig1Var = null;
            } else {
                context = (Context) he0Var4.j(r5.b);
                iwVar = (iw) he0Var4.j(ng1.a);
                zF = he0Var4.f(iwVar) | he0Var4.f(context) | he0Var4.f(ow0Var);
                objL5 = he0Var4.L();
                if (zF) {
                    ng1.b.getClass();
                    objL5 = new mg1(iwVar, context, xt1.f, ow0Var);
                    he0Var4.g0(objL5);
                } else {
                    ng1.b.getClass();
                    objL5 = new mg1(iwVar, context, xt1.f, ow0Var);
                    he0Var4.g0(objL5);
                }
                ig1Var = (ig1) objL5;
                z6 = false;
                he0Var4.p(false);
            }
            a62Var.j = ig1Var;
            he0Var4.p(z6);
            bu0Var8.b();
            boolean zH22 = he0Var4.h(bu0Var8);
            i8 = i13 & 7168;
            if (i8 == 2048) {
                z7 = true;
            } else {
                z7 = false;
            }
            boolean z2111 = zH22 | z7;
            i9 = i13 & 57344;
            if (i9 == 16384) {
                z8 = true;
            } else {
                z8 = false;
            }
            boolean zH11111 = z2111 | z8 | he0Var4.h(n62Var3);
            i10 = i14;
            if (i10 == 4) {
                z9 = true;
            } else {
                z9 = false;
            }
            z10 = zH11111 | z9;
            i11 = (i13 & 112) ^ 48;
            if (i11 > 32) {
                wi0Var2 = wi0Var;
                if (!he0Var4.f(wi0Var2)) {
                    bu0Var2 = bu0Var8;
                    z11 = z10;
                }
                z12 = true;
                zH = z11 | z12 | he0Var4.h(z71Var5) | he0Var4.h(rwVar) | he0Var4.h(ojVar) | he0Var4.h(a62Var);
                objL6 = he0Var4.L();
                if (zH) {
                    wi0Var3 = wi0Var2;
                    n62Var = n62Var3;
                    he0Var3 = he0Var4;
                    bu0Var3 = bu0Var2;
                    kd0 kd0Var118 = new kd0() { // from class: uv
                        @Override // defpackage.kd0
                        public final Object k(Object obj) {
                            x62 x62VarD;
                            s90 s90Var = (s90) obj;
                            bu0 bu0Var113 = bu0Var3;
                            boolean zB = bu0Var113.b();
                            boolean zA = s90Var.a();
                            nc2 nc2Var = nc2.a;
                            if (zB != zA) {
                                bu0Var113.f.setValue(Boolean.valueOf(s90Var.a()));
                                boolean zB2 = bu0Var113.b();
                                i62 i62Var18 = i62Var;
                                z71 z71Var116 = z71Var5;
                                if (zB2 && z2) {
                                    np0.L(n62Var, bu0Var113, i62Var18, wi0Var3, z71Var116);
                                } else {
                                    np0.p(bu0Var113);
                                }
                                if (s90Var.a() && (x62VarD = bu0Var113.d()) != null) {
                                    wi2.v(rwVar, null, new l7(ojVar, i62Var18, bu0Var113, x62VarD, z71Var116, null, (byte) 2), 3);
                                }
                                if (!s90Var.a()) {
                                    a62Var.d(null);
                                }
                            }
                            return nc2Var;
                        }
                    };
                    i62Var4 = i62Var;
                    rwVar = rwVar;
                    ojVar2 = ojVar;
                    z13 = z2;
                    he0Var3.g0(kd0Var118);
                    objL6 = kd0Var118;
                } else {
                    wi0Var3 = wi0Var2;
                    n62Var = n62Var3;
                    he0Var3 = he0Var4;
                    bu0Var3 = bu0Var2;
                    kd0 kd0Var119 = new kd0() { // from class: uv
                        @Override // defpackage.kd0
                        public final Object k(Object obj) {
                            x62 x62VarD;
                            s90 s90Var = (s90) obj;
                            bu0 bu0Var113 = bu0Var3;
                            boolean zB = bu0Var113.b();
                            boolean zA = s90Var.a();
                            nc2 nc2Var = nc2.a;
                            if (zB != zA) {
                                bu0Var113.f.setValue(Boolean.valueOf(s90Var.a()));
                                boolean zB2 = bu0Var113.b();
                                i62 i62Var18 = i62Var;
                                z71 z71Var116 = z71Var5;
                                if (zB2 && z2) {
                                    np0.L(n62Var, bu0Var113, i62Var18, wi0Var3, z71Var116);
                                } else {
                                    np0.p(bu0Var113);
                                }
                                if (s90Var.a() && (x62VarD = bu0Var113.d()) != null) {
                                    wi2.v(rwVar, null, new l7(ojVar, i62Var18, bu0Var113, x62VarD, z71Var116, null, (byte) 2), 3);
                                }
                                if (!s90Var.a()) {
                                    a62Var.d(null);
                                }
                            }
                            return nc2Var;
                        }
                    };
                    i62Var4 = i62Var;
                    rwVar = rwVar;
                    ojVar2 = ojVar;
                    z13 = z2;
                    he0Var3.g0(kd0Var119);
                    objL6 = kd0Var119;
                }
                p01 p01VarP7 = wi2.p(to1.J(wa2.p(o90Var), (kd0) objL6), z13, f21Var);
                d31VarQ = u71.q(Boolean.valueOf(z13), he0Var3);
                boolean zF16 = he0Var3.f(d31VarQ) | he0Var3.h(bu0Var3) | he0Var3.h(n62Var) | he0Var3.h(a62Var);
                if (i11 > 32) {
                    bu0Var4 = bu0Var3;
                    if ((i13 & 48) != 32) {
                        z14 = true;
                    } else {
                        z14 = false;
                    }
                } else {
                    bu0Var4 = bu0Var3;
                    if ((i13 & 48) != 32) {
                        z14 = true;
                    } else {
                        z14 = false;
                    }
                }
                z15 = zF16 | z14;
                Object objL29 = he0Var3.L();
                if (z15) {
                    rw rwVar16 = rwVar;
                    a62Var2 = a62Var;
                    z71Var = z71Var5;
                    rwVar2 = rwVar16;
                    bu0Var5 = bu0Var4;
                    l7Var = new l7(bu0Var5, d31VarQ, n62Var, a62Var2, wi0Var3, null, (byte) 1);
                    he0Var3.g0(l7Var);
                } else {
                    rw rwVar17 = rwVar;
                    a62Var2 = a62Var;
                    z71Var = z71Var5;
                    rwVar2 = rwVar17;
                    bu0Var5 = bu0Var4;
                    l7Var = new l7(bu0Var5, d31VarQ, n62Var, a62Var2, wi0Var3, null, (byte) 1);
                    he0Var3.g0(l7Var);
                }
                qk.e((od0) l7Var, he0Var3, nc2.a);
                zH2 = he0Var3.h(bu0Var5);
                objL7 = he0Var3.L();
                if (zH2) {
                    objL7 = new rv(bu0Var5, (byte) 1);
                    he0Var3.g0(objL7);
                } else {
                    objL7 = new rv(bu0Var5, (byte) 1);
                    he0Var3.g0(objL7);
                }
                s6 s6Var8 = new s6((kd0) objL7, (byte) 2);
                m01VarT = m01.a;
                p01VarA = o22.a(m01VarT, 8675309, s6Var8);
                boolean zH11112 = he0Var3.h(bu0Var5);
                if (i9 == 16384) {
                    z16 = true;
                } else {
                    z16 = false;
                }
                boolean z2112 = zH11112 | z16;
                if (i8 == 2048) {
                    z17 = true;
                } else {
                    z17 = false;
                }
                zH3 = z2112 | z17 | he0Var3.h(z71Var) | he0Var3.h(a62Var2);
                objL8 = he0Var3.L();
                if (zH3) {
                    z71 z71Var116 = z71Var;
                    p01Var2 = p01VarA;
                    mv mvVar14 = new mv(bu0Var5, o90Var, z2, a62Var2, z71Var116);
                    z71Var2 = z71Var116;
                    he0Var3.g0(mvVar14);
                    objL8 = mvVar14;
                } else {
                    z71 z71Var117 = z71Var;
                    p01Var2 = p01VarA;
                    mv mvVar15 = new mv(bu0Var5, o90Var, z2, a62Var2, z71Var117);
                    z71Var2 = z71Var117;
                    he0Var3.g0(mvVar15);
                    objL8 = mvVar15;
                }
                kd0Var3 = (kd0) objL8;
                if (z2) {
                    p01VarT = to1.t(p01Var2, new av(kd0Var3, f21Var, (byte) 4));
                } else {
                    p01VarT = p01Var2;
                }
                dx1 dx1Var8 = a62Var2.A;
                y52 y52Var8 = a62Var2.z;
                zH4 = he0Var3.h(a62Var2);
                objL9 = he0Var3.L();
                if (zH4) {
                    objL9 = new s6(a62Var2, (byte) 1);
                    he0Var3.g0(objL9);
                } else {
                    objL9 = new s6(a62Var2, (byte) 1);
                    he0Var3.g0(objL9);
                }
                p01 p01VarC112 = p01VarT.c(new n22(dx1Var8, y52Var8, (PointerInputEventHandler) objL9, 4));
                ch1.a.getClass();
                p01 p01VarC113 = p01VarC112.c(new ah1());
                boolean zH11113 = he0Var3.h(bu0Var5);
                if (i10 == 4) {
                    z18 = true;
                } else {
                    z18 = false;
                }
                zH5 = zH11113 | z18 | he0Var3.h(z71Var2);
                objL10 = he0Var3.L();
                if (zH5) {
                    objL10 = new ia((Object) bu0Var5, (Object) i62Var4, (Object) z71Var2, (byte) 3);
                    he0Var3.g0(objL10);
                } else {
                    objL10 = new ia((Object) bu0Var5, (Object) i62Var4, (Object) z71Var2, (byte) 3);
                    he0Var3.g0(objL10);
                }
                final p01 p01VarL8 = yi.l(m01VarT, (kd0) objL10);
                boolean zH11114 = he0Var3.h(bu0Var5);
                if (i8 == 2048) {
                    z19 = true;
                } else {
                    z19 = false;
                }
                boolean zF17 = zH11114 | z19 | he0Var3.f(mg2Var) | he0Var3.h(a62Var2);
                if (i10 == 4) {
                    z20 = true;
                } else {
                    z20 = false;
                }
                zH6 = zF17 | z20 | he0Var3.h(z71Var2);
                objL11 = he0Var3.L();
                if (zH6) {
                    final i62 i62Var18 = i62Var4;
                    z71Var3 = z71Var2;
                    bu0Var6 = bu0Var5;
                    kd0 kd0Var1110 = new kd0() { // from class: nv
                        @Override // defpackage.kd0
                        public final Object k(Object obj) {
                            r62 r62Var2;
                            lq0 lq0Var;
                            lq0 lq0Var2;
                            bu0 bu0Var113 = bu0Var6;
                            jd1 jd1Var = bu0Var113.o;
                            lq0 lq0Var3 = (lq0) obj;
                            bu0Var113.h = lq0Var3;
                            x62 x62VarD = bu0Var113.d();
                            if (x62VarD != null) {
                                x62VarD.b = lq0Var3;
                            }
                            if (z2) {
                                tf0 tf0VarA = bu0Var113.a();
                                tf0 tf0Var = tf0.g;
                                a62 a62Var4 = a62Var2;
                                i62 i62Var19 = i62Var18;
                                if (tf0VarA == tf0Var) {
                                    if (((Boolean) bu0Var113.l.getValue()).booleanValue() && ((Boolean) ((tt0) mg2Var).a.getValue()).booleanValue()) {
                                        a62Var4.s();
                                    } else {
                                        a62Var4.m();
                                    }
                                    bu0Var113.m.setValue(Boolean.valueOf(dw1.q(a62Var4, true)));
                                    bu0Var113.n.setValue(Boolean.valueOf(dw1.q(a62Var4, false)));
                                    jd1Var.setValue(Boolean.valueOf(d72.c(i62Var19.b)));
                                } else if (bu0Var113.a() == tf0.h) {
                                    jd1Var.setValue(Boolean.valueOf(dw1.q(a62Var4, true)));
                                }
                                z71 z71Var118 = z71Var3;
                                np0.B(bu0Var113, i62Var19, z71Var118);
                                x62 x62VarD2 = bu0Var113.d();
                                if (x62VarD2 != null && (r62Var2 = bu0Var113.e) != null && bu0Var113.b() && (lq0Var = x62VarD2.b) != null && lq0Var.B() && (lq0Var2 = x62VarD2.c) != null) {
                                    w62 w62Var = x62VarD2.a;
                                    zj zjVar = new zj(lq0Var, (byte) 2);
                                    rl1 rl1VarP = qa1.p(lq0Var);
                                    rl1 rl1VarM = lq0Var.M(lq0Var2, false);
                                    if (sm.d((r62) r62Var2.a.b.get(), r62Var2)) {
                                        r62Var2.b.a(i62Var19, z71Var118, w62Var, zjVar, rl1VarP, rl1VarM);
                                    }
                                }
                            }
                            return nc2.a;
                        }
                    };
                    he0Var3.g0(kd0Var1110);
                    objL11 = kd0Var1110;
                } else {
                    final i62 i62Var19 = i62Var4;
                    z71Var3 = z71Var2;
                    bu0Var6 = bu0Var5;
                    kd0 kd0Var1111 = new kd0() { // from class: nv
                        @Override // defpackage.kd0
                        public final Object k(Object obj) {
                            r62 r62Var2;
                            lq0 lq0Var;
                            lq0 lq0Var2;
                            bu0 bu0Var113 = bu0Var6;
                            jd1 jd1Var = bu0Var113.o;
                            lq0 lq0Var3 = (lq0) obj;
                            bu0Var113.h = lq0Var3;
                            x62 x62VarD = bu0Var113.d();
                            if (x62VarD != null) {
                                x62VarD.b = lq0Var3;
                            }
                            if (z2) {
                                tf0 tf0VarA = bu0Var113.a();
                                tf0 tf0Var = tf0.g;
                                a62 a62Var4 = a62Var2;
                                i62 i62Var110 = i62Var19;
                                if (tf0VarA == tf0Var) {
                                    if (((Boolean) bu0Var113.l.getValue()).booleanValue() && ((Boolean) ((tt0) mg2Var).a.getValue()).booleanValue()) {
                                        a62Var4.s();
                                    } else {
                                        a62Var4.m();
                                    }
                                    bu0Var113.m.setValue(Boolean.valueOf(dw1.q(a62Var4, true)));
                                    bu0Var113.n.setValue(Boolean.valueOf(dw1.q(a62Var4, false)));
                                    jd1Var.setValue(Boolean.valueOf(d72.c(i62Var110.b)));
                                } else if (bu0Var113.a() == tf0.h) {
                                    jd1Var.setValue(Boolean.valueOf(dw1.q(a62Var4, true)));
                                }
                                z71 z71Var118 = z71Var3;
                                np0.B(bu0Var113, i62Var110, z71Var118);
                                x62 x62VarD2 = bu0Var113.d();
                                if (x62VarD2 != null && (r62Var2 = bu0Var113.e) != null && bu0Var113.b() && (lq0Var = x62VarD2.b) != null && lq0Var.B() && (lq0Var2 = x62VarD2.c) != null) {
                                    w62 w62Var = x62VarD2.a;
                                    zj zjVar = new zj(lq0Var, (byte) 2);
                                    rl1 rl1VarP = qa1.p(lq0Var);
                                    rl1 rl1VarM = lq0Var.M(lq0Var2, false);
                                    if (sm.d((r62) r62Var2.a.b.get(), r62Var2)) {
                                        r62Var2.b.a(i62Var110, z71Var118, w62Var, zjVar, rl1VarP, rl1VarM);
                                    }
                                }
                            }
                            return nc2.a;
                        }
                    };
                    he0Var3.g0(kd0Var1111);
                    objL11 = kd0Var1111;
                }
                final p01 p01VarY8 = wi2.y(m01VarT, (kd0) objL11);
                bu0 bu0Var113 = bu0Var6;
                a62Var3 = a62Var2;
                b2 = 2;
                n62Var2 = n62Var;
                bw bwVar8 = new bw(h92Var, i62Var, bu0Var113, z2, cg2Var instanceof ud1, z71Var3, a62Var3, wi0Var, o90Var);
                bu0Var7 = bu0Var113;
                if (!z2) {
                    z21 = false;
                } else {
                    z21 = false;
                }
                if (z21) {
                    is0 is0Var8 = new is0(xy1Var, bu0Var7, i62Var, z71Var3, (byte) 2);
                    bu0Var7 = bu0Var7;
                    p01VarT2 = to1.t(m01VarT, is0Var8);
                } else {
                    p01VarT2 = m01VarT;
                }
                zH7 = he0Var3.h(a62Var3);
                objL12 = he0Var3.L();
                if (zH7) {
                    objL12 = new lv(a62Var3, (byte) 0);
                    he0Var3.g0(objL12);
                } else {
                    objL12 = new lv(a62Var3, (byte) 0);
                    he0Var3.g0(objL12);
                }
                qk.c(a62Var3, (kd0) objL12, he0Var3);
                boolean zH11115 = he0Var3.h(bu0Var7) | he0Var3.h(n62Var2);
                if (i10 == 4) {
                    z22 = true;
                } else {
                    z22 = false;
                }
                z23 = zH11115 | z22 | ((i11 <= 32 && he0Var3.f(wi0Var)) || (i13 & 48) == 32);
                objL13 = he0Var3.L();
                if (z23) {
                    qv qvVar14 = new qv(bu0Var7, n62Var2, i62Var, wi0Var, (byte) 0);
                    wi0Var4 = wi0Var;
                    he0Var3.g0(qvVar14);
                    objL13 = qvVar14;
                } else {
                    qv qvVar15 = new qv(bu0Var7, n62Var2, i62Var, wi0Var, (byte) 0);
                    wi0Var4 = wi0Var;
                    he0Var3.g0(qvVar15);
                    objL13 = qvVar15;
                }
                qk.c(wi0Var4, (kd0) objL13, he0Var3);
                final kd0 rvVar8 = bu0Var7.v;
                if (i2 == 1) {
                    z24 = true;
                } else {
                    z24 = false;
                }
                final int i1110 = wi0Var4.e;
                p01 p01VarT10 = to1.t(m01VarT, new pd0() { // from class: i52
                    @Override // defpackage.pd0
                    public final Object d(Object obj, Object obj2, Object obj3) {
                        he0 he0Var5 = (he0) obj2;
                        ((Integer) obj3).getClass();
                        he0Var5.W(851809892);
                        Object objL210 = he0Var5.L();
                        wg wgVar4 = fs.a;
                        if (objL210 == wgVar4) {
                            objL210 = new c72();
                            he0Var5.g0(objL210);
                        }
                        c72 c72Var = (c72) objL210;
                        Object objL211 = he0Var5.L();
                        if (objL211 == wgVar4) {
                            objL211 = new rx();
                            he0Var5.g0(objL211);
                        }
                        h52 h52Var = new h52(bu0Var7, a62Var3, i62Var, z2110, z24, c72Var, z71Var3, lc2Var, (rx) objL211, rvVar8, i1110);
                        boolean zH11116 = he0Var5.h(h52Var);
                        Object objL212 = he0Var5.L();
                        if (zH11116 || objL212 == wgVar4) {
                            j jVar = new j(1, h52Var, h52.class, "process", "process-ZmokQxo(Landroid/view/KeyEvent;)Z", 0, (byte) 5);
                            he0Var5.g0(jVar);
                            objL212 = jVar;
                        }
                        p01 p01VarJ = d91.J((kd0) ((zd0) objL212));
                        he0Var5.p(false);
                        return p01VarJ;
                    }
                });
                i12 = wi0Var4.d;
                if (i12 == 7) {
                    z25 = false;
                } else {
                    z25 = true;
                }
                boolean zBooleanValue8 = ((Boolean) d31VarQ.getValue()).booleanValue();
                zG = he0Var3.g(z25) | he0Var3.h(n7Var);
                objL14 = he0Var3.L();
                if (zG) {
                    objL14 = new jt(z25, n7Var, b2);
                    he0Var3.g0(objL14);
                } else {
                    objL14 = new jt(z25, n7Var, b2);
                    he0Var3.g0(objL14);
                }
                p01 p01VarR8 = d91.R(zBooleanValue8, z25, (zc0) objL14);
                xy1Var2 = (ak) he0Var3.j(eg.a);
                j4 = ((vo) he0Var3.j(eg.b)).a;
                jB = to1.b(1308617531);
                int i1111 = vo.h;
                if (!yb2.a(j4, jB)) {
                    xy1Var2 = new xy1(j4);
                }
                zH8 = he0Var3.h(bu0Var7) | he0Var3.f(xy1Var2);
                objL15 = he0Var3.L();
                if (zH8) {
                    objL15 = new h((Object) bu0Var7, xy1Var2, (byte) 5);
                    he0Var3.g0(objL15);
                } else {
                    objL15 = new h((Object) bu0Var7, xy1Var2, (byte) 5);
                    he0Var3.g0(objL15);
                }
                p01 p01VarK8 = d91.K(tm0.E(p01Var.c(yi.n(m01VarT, (kd0) objL15)), n7Var, bu0Var7, a62Var3).c(p01VarR8).c(p01VarP7), new aw(j90Var, bu0Var7));
                b3 = 0;
                final r52 r52Var9 = r52Var;
                p01 p01VarC114 = wi2.y(d91.K(p01VarK8, new aw(bu0Var7, a62Var3, b3)).c(p01VarT10).c(new es(new pd0() { // from class: o52
                    @Override // defpackage.pd0
                    public final Object d(Object obj, Object obj2, Object obj3) {
                        r52 r52Var10 = r52Var9;
                        jd1 jd1Var = r52Var10.f;
                        he0 he0Var5 = (he0) obj2;
                        ((Integer) obj3).getClass();
                        he0Var5.W(-2137546592);
                        boolean z30 = ((ua1) jd1Var.getValue()) == ua1.f || !(he0Var5.j(xs.n) == mq0.g);
                        boolean zF18 = he0Var5.f(r52Var10);
                        Object objL210 = he0Var5.L();
                        wg wgVar4 = fs.a;
                        if (zF18 || objL210 == wgVar4) {
                            objL210 = new rv1(r52Var10, (byte) 8);
                            he0Var5.g0(objL210);
                        }
                        d31 d31VarQ2 = u71.q((kd0) objL210, he0Var5);
                        Object objL211 = he0Var5.L();
                        if (objL211 == wgVar4) {
                            wy wyVar = new wy(new u9(d31VarQ2, (byte) 7));
                            he0Var5.g0(wyVar);
                            objL211 = wyVar;
                        }
                        ns1 ns1Var = (ns1) objL211;
                        boolean zF19 = he0Var5.f(ns1Var) | he0Var5.f(r52Var10);
                        Object objL212 = he0Var5.L();
                        if (zF19 || objL212 == wgVar4) {
                            objL212 = new q52(ns1Var, r52Var10);
                            he0Var5.g0(objL212);
                        }
                        p01 p01VarA2 = gs1.a((q52) objL212, (ua1) jd1Var.getValue(), z2 && r52Var10.b.g() != 0.0f, z30, f21Var);
                        he0Var5.p(false);
                        return p01VarA2;
                    }
                })).c(p01VarC113).c(bwVar8), new rv(bu0Var7, b3)).c(new e3(new jm(a62Var3, rwVar2, (byte) 19)));
                if (z2) {
                    b3 = 1;
                }
                if (b3 != 0) {
                    m01VarT = to1.t(m01VarT, new yl((Object) a62Var3, (byte) 7));
                }
                final p01 r116 = m01VarT;
                final boolean r117 = b3;
                final z71 z71Var118 = z71Var3;
                final oj ojVar10 = ojVar2;
                final p01 p01Var10 = p01VarT2;
                final bu0 bu0Var114 = bu0Var7;
                od0 od0Var8 = new od0() { // from class: sv
                    @Override // defpackage.od0
                    public final Object g(Object obj, Object obj2) {
                        he0 he0Var5 = (he0) obj;
                        int iIntValue = ((Integer) obj2).intValue();
                        if (he0Var5.O(iIntValue & 1, (iIntValue & 3) != 2)) {
                            final bu0 bu0Var115 = bu0Var114;
                            final k72 k72Var4 = k72Var;
                            boolean z30 = i3;
                            final int i1112 = i2;
                            final r52 r52Var10 = r52Var9;
                            final i62 i62Var110 = i62Var;
                            final cg2 cg2Var2 = cg2Var;
                            final p01 p01Var11 = p01Var10;
                            final p01 p01Var12 = p01VarL8;
                            final p01 p01Var13 = p01VarY8;
                            final p01 p01Var14 = r116;
                            final oj ojVar11 = ojVar10;
                            final a62 a62Var4 = a62Var3;
                            final boolean z31 = r117;
                            final kd0 kd0Var1112 = kd0Var2;
                            final z71 z71Var119 = z71Var118;
                            final yz yzVar4 = yzVar3;
                            final int i1113 = z30 ? 1 : 0;
                            uqVar.d(tm0.R(-44346382, new od0() { // from class: ov
                                @Override // defpackage.od0
                                public final Object g(Object obj3, Object obj4) {
                                    Object obj5;
                                    p01 ne2Var;
                                    final i62 i62Var111 = i62Var110;
                                    long j8 = i62Var111.b;
                                    he0 he0Var6 = (he0) obj3;
                                    int iIntValue2 = ((Integer) obj4).intValue();
                                    if (he0Var6.O(iIntValue2 & 1, (iIntValue2 & 3) != 2)) {
                                        final bu0 bu0Var116 = bu0Var115;
                                        p01 p01VarC115 = jx1.c(m01.a, ((h20) bu0Var116.g.getValue()).f, Float.NaN);
                                        boolean z32 = i1113;
                                        final int i20 = i1112;
                                        final k72 k72Var5 = k72Var4;
                                        final int i21 = z32 ? 1 : 0;
                                        p01 p01VarC116 = p01VarC115.c(new es(new pd0() { // from class: ig0
                                            @Override // defpackage.pd0
                                            public final Object d(Object obj6, Object obj7, Object obj8) {
                                                he0 he0Var7 = (he0) obj7;
                                                ((Integer) obj8).getClass();
                                                he0Var7.W(408240218);
                                                boolean z33 = i21;
                                                int i22 = i20;
                                                vy0.Y(z33 ? 1 : 0, i22);
                                                m01 m01Var = m01.a;
                                                if (z33 && i22 == Integer.MAX_VALUE) {
                                                    he0Var7.p(false);
                                                    return m01Var;
                                                }
                                                yz yzVar5 = (yz) he0Var7.j(xs.h);
                                                aa0 aa0Var3 = (aa0) he0Var7.j(xs.k);
                                                mq0 mq0Var = (mq0) he0Var7.j(xs.n);
                                                k72 k72Var6 = k72Var5;
                                                boolean zF18 = he0Var7.f(k72Var6) | he0Var7.d(mq0Var.ordinal());
                                                Object objL210 = he0Var7.L();
                                                wg wgVar4 = fs.a;
                                                Object obj9 = objL210;
                                                if (zF18 || objL210 == wgVar4) {
                                                    k72 k72VarP = ra1.p(k72Var6, mq0Var);
                                                    he0Var7.g0(k72VarP);
                                                    obj9 = k72VarP;
                                                }
                                                k72 k72Var7 = (k72) obj9;
                                                boolean zF19 = he0Var7.f(aa0Var3) | he0Var7.f(k72Var7);
                                                Object objL211 = he0Var7.L();
                                                Object obj10 = objL211;
                                                if (zF19 || objL211 == wgVar4) {
                                                    cz1 cz1Var = k72Var7.a;
                                                    w22 w22Var = cz1Var.f;
                                                    ya0 ya0Var = cz1Var.c;
                                                    if (ya0Var == null) {
                                                        ya0Var = ya0.h;
                                                    }
                                                    wa0 wa0Var = cz1Var.d;
                                                    int i23 = wa0Var != null ? wa0Var.a : 0;
                                                    xa0 xa0Var = cz1Var.e;
                                                    hb2 hb2VarB = ((ba0) aa0Var3).b(w22Var, ya0Var, i23, xa0Var != null ? xa0Var.a : 65535);
                                                    he0Var7.g0(hb2VarB);
                                                    obj10 = hb2VarB;
                                                }
                                                wz1 wz1Var = (wz1) obj10;
                                                boolean zF110 = he0Var7.f(wz1Var.getValue()) | he0Var7.f(yzVar5) | he0Var7.f(aa0Var3) | he0Var7.f(k72Var6) | he0Var7.d(mq0Var.ordinal());
                                                Object objL212 = he0Var7.L();
                                                Object obj11 = objL212;
                                                if (zF110 || objL212 == wgVar4) {
                                                    Integer numValueOf = Integer.valueOf((int) (y42.a(k72Var7, yzVar5, aa0Var3, y42.a, 1) & 4294967295L));
                                                    he0Var7.g0(numValueOf);
                                                    obj11 = numValueOf;
                                                }
                                                int iIntValue3 = ((Number) obj11).intValue();
                                                boolean zF111 = he0Var7.f(k72Var6) | he0Var7.f(yzVar5) | he0Var7.f(aa0Var3) | he0Var7.d(mq0Var.ordinal()) | he0Var7.f(wz1Var.getValue());
                                                Object objL213 = he0Var7.L();
                                                Object obj12 = objL213;
                                                if (zF111 || objL213 == wgVar4) {
                                                    StringBuilder sb = new StringBuilder();
                                                    String str = y42.a;
                                                    sb.append(str);
                                                    sb.append('\n');
                                                    sb.append(str);
                                                    Integer numValueOf2 = Integer.valueOf((int) (y42.a(k72Var7, yzVar5, aa0Var3, sb.toString(), 2) & 4294967295L));
                                                    he0Var7.g0(numValueOf2);
                                                    obj12 = numValueOf2;
                                                }
                                                int iIntValue4 = ((Number) obj12).intValue() - iIntValue3;
                                                Integer numValueOf3 = z33 ? null : Integer.valueOf((((z33 ? 1 : 0) - 1) * iIntValue4) + iIntValue3);
                                                Integer numValueOf4 = i22 != Integer.MAX_VALUE ? Integer.valueOf(((i22 - 1) * iIntValue4) + iIntValue3) : null;
                                                p01 p01VarC117 = jx1.c(m01Var, numValueOf3 != null ? yzVar5.m0(numValueOf3.intValue()) : Float.NaN, numValueOf4 != null ? yzVar5.m0(numValueOf4.intValue()) : Float.NaN);
                                                he0Var7.p(false);
                                                return p01VarC117;
                                            }
                                        }));
                                        boolean zH11116 = he0Var6.h(bu0Var116);
                                        Object objL210 = he0Var6.L();
                                        if (zH11116 || objL210 == fs.a) {
                                            obj5 = objL210;
                                            v8 v8Var = new v8(bu0Var116, (byte) 7);
                                            he0Var6.g0(v8Var);
                                            obj5 = v8Var;
                                        }
                                        obj5 = objL210;
                                        zc0 zc0Var = (zc0) obj5;
                                        r52 r52Var11 = r52Var10;
                                        ua1 ua1Var3 = (ua1) r52Var11.f.getValue();
                                        int i22 = d72.c;
                                        int iF = (int) (j8 >> 32);
                                        long j9 = r52Var11.e;
                                        if (iF == ((int) (j9 >> 32)) && (iF = (int) (j8 & 4294967295L)) == ((int) (4294967295L & j9))) {
                                            iF = d72.f(j8);
                                        }
                                        r52Var11.e = j8;
                                        h92 h92VarA2 = jd2.a(cg2Var2, i62Var111.a);
                                        int iOrdinal = ua1Var3.ordinal();
                                        if (iOrdinal == 0) {
                                            ne2Var = new ne2(r52Var11, iF, h92VarA2, zc0Var);
                                        } else {
                                            if (iOrdinal != 1) {
                                                dk.n();
                                                return null;
                                            }
                                            ne2Var = new tg0(r52Var11, iF, h92VarA2, zc0Var);
                                        }
                                        p01 p01VarH = yi.h(to1.t(tm0.m(p01VarC116).c(ne2Var).c(p01Var11).c(p01Var12), new yl((Object) k72Var5, (byte) 8)).c(p01Var13).c(p01Var14), ojVar11);
                                        final a62 a62Var5 = a62Var4;
                                        final boolean z33 = z31;
                                        final kd0 kd0Var1113 = kd0Var1112;
                                        final z71 z71Var1110 = z71Var119;
                                        final yz yzVar5 = yzVar4;
                                        qa1.a(p01VarH, tm0.R(1412697320, new od0() { // from class: pv
                                            /* JADX WARN: Code duplicated, block: B:20:0x008f  */
                                            @Override // defpackage.od0
                                            public final Object g(Object obj6, Object obj7) {
                                                boolean z34;
                                                he0 he0Var7 = (he0) obj6;
                                                int iIntValue3 = ((Integer) obj7).intValue();
                                                if (he0Var7.O(iIntValue3 & 1, (iIntValue3 & 3) != 2)) {
                                                    bu0 bu0Var117 = bu0Var116;
                                                    vv vvVar = new vv(bu0Var117, kd0Var1113, i62Var111, z71Var1110, yzVar5, i20);
                                                    int iHashCode = Long.hashCode(he0Var7.T);
                                                    xe1 xe1VarL = he0Var7.l();
                                                    p01 p01VarI = to1.I(he0Var7, m01.a);
                                                    zr.d.getClass();
                                                    ws wsVar = yr.b;
                                                    he0Var7.Z();
                                                    if (he0Var7.S) {
                                                        he0Var7.k(wsVar);
                                                    } else {
                                                        he0Var7.j0();
                                                    }
                                                    dw1.z(yr.e, he0Var7, vvVar);
                                                    dw1.z(yr.d, he0Var7, xe1VarL);
                                                    dw1.p(he0Var7, Integer.valueOf(iHashCode), yr.f);
                                                    dw1.w(he0Var7, yr.g);
                                                    dw1.z(yr.c, he0Var7, p01VarI);
                                                    he0Var7.p(true);
                                                    tf0 tf0VarA = bu0Var117.a();
                                                    tf0 tf0Var = tf0.f;
                                                    boolean z35 = z33;
                                                    if (tf0VarA != tf0Var && bu0Var117.c() != null) {
                                                        lq0 lq0VarC = bu0Var117.c();
                                                        lq0VarC.getClass();
                                                        z34 = lq0VarC.B() && z35;
                                                    }
                                                    a62 a62Var6 = a62Var5;
                                                    np0.g(a62Var6, z34, he0Var7, 0);
                                                    if (bu0Var117.a() == tf0.h && z35) {
                                                        he0Var7.W(-714666198);
                                                        np0.h(a62Var6, he0Var7, 0);
                                                    } else {
                                                        he0Var7.W(-747377894);
                                                    }
                                                    he0Var7.p(false);
                                                } else {
                                                    he0Var7.R();
                                                }
                                                return nc2.a;
                                            }
                                        }, he0Var6), he0Var6, 48);
                                    } else {
                                        he0Var6.R();
                                    }
                                    return nc2.a;
                                }
                            }, he0Var5), he0Var5, 6);
                        } else {
                            he0Var5.R();
                        }
                        return nc2.a;
                    }
                };
                he0Var2 = he0Var;
                d(p01VarC114, a62Var3, tm0.R(-814563849, od0Var8, he0Var2), he0Var2, 384);
            } else {
                wi0Var2 = wi0Var;
            }
            bu0Var2 = bu0Var8;
            z11 = z10;
            if ((i13 & 48) == 32) {
                z12 = true;
            } else {
                z12 = false;
            }
            zH = z11 | z12 | he0Var4.h(z71Var5) | he0Var4.h(rwVar) | he0Var4.h(ojVar) | he0Var4.h(a62Var);
            objL6 = he0Var4.L();
            if (zH) {
                wi0Var3 = wi0Var2;
                n62Var = n62Var3;
                he0Var3 = he0Var4;
                bu0Var3 = bu0Var2;
                kd0 kd0Var1112 = new kd0() { // from class: uv
                    @Override // defpackage.kd0
                    public final Object k(Object obj) {
                        x62 x62VarD;
                        s90 s90Var = (s90) obj;
                        bu0 bu0Var115 = bu0Var3;
                        boolean zB = bu0Var115.b();
                        boolean zA = s90Var.a();
                        nc2 nc2Var = nc2.a;
                        if (zB != zA) {
                            bu0Var115.f.setValue(Boolean.valueOf(s90Var.a()));
                            boolean zB2 = bu0Var115.b();
                            i62 i62Var110 = i62Var;
                            z71 z71Var119 = z71Var5;
                            if (zB2 && z2) {
                                np0.L(n62Var, bu0Var115, i62Var110, wi0Var3, z71Var119);
                            } else {
                                np0.p(bu0Var115);
                            }
                            if (s90Var.a() && (x62VarD = bu0Var115.d()) != null) {
                                wi2.v(rwVar, null, new l7(ojVar, i62Var110, bu0Var115, x62VarD, z71Var119, null, (byte) 2), 3);
                            }
                            if (!s90Var.a()) {
                                a62Var.d(null);
                            }
                        }
                        return nc2Var;
                    }
                };
                i62Var4 = i62Var;
                rwVar = rwVar;
                ojVar2 = ojVar;
                z13 = z2;
                he0Var3.g0(kd0Var1112);
                objL6 = kd0Var1112;
            } else {
                wi0Var3 = wi0Var2;
                n62Var = n62Var3;
                he0Var3 = he0Var4;
                bu0Var3 = bu0Var2;
                kd0 kd0Var1113 = new kd0() { // from class: uv
                    @Override // defpackage.kd0
                    public final Object k(Object obj) {
                        x62 x62VarD;
                        s90 s90Var = (s90) obj;
                        bu0 bu0Var115 = bu0Var3;
                        boolean zB = bu0Var115.b();
                        boolean zA = s90Var.a();
                        nc2 nc2Var = nc2.a;
                        if (zB != zA) {
                            bu0Var115.f.setValue(Boolean.valueOf(s90Var.a()));
                            boolean zB2 = bu0Var115.b();
                            i62 i62Var110 = i62Var;
                            z71 z71Var119 = z71Var5;
                            if (zB2 && z2) {
                                np0.L(n62Var, bu0Var115, i62Var110, wi0Var3, z71Var119);
                            } else {
                                np0.p(bu0Var115);
                            }
                            if (s90Var.a() && (x62VarD = bu0Var115.d()) != null) {
                                wi2.v(rwVar, null, new l7(ojVar, i62Var110, bu0Var115, x62VarD, z71Var119, null, (byte) 2), 3);
                            }
                            if (!s90Var.a()) {
                                a62Var.d(null);
                            }
                        }
                        return nc2Var;
                    }
                };
                i62Var4 = i62Var;
                rwVar = rwVar;
                ojVar2 = ojVar;
                z13 = z2;
                he0Var3.g0(kd0Var1113);
                objL6 = kd0Var1113;
            }
            p01 p01VarP8 = wi2.p(to1.J(wa2.p(o90Var), (kd0) objL6), z13, f21Var);
            d31VarQ = u71.q(Boolean.valueOf(z13), he0Var3);
            boolean zF18 = he0Var3.f(d31VarQ) | he0Var3.h(bu0Var3) | he0Var3.h(n62Var) | he0Var3.h(a62Var);
            if (i11 > 32) {
                bu0Var4 = bu0Var3;
                if ((i13 & 48) != 32) {
                    z14 = true;
                } else {
                    z14 = false;
                }
            } else {
                bu0Var4 = bu0Var3;
                if ((i13 & 48) != 32) {
                    z14 = true;
                } else {
                    z14 = false;
                }
            }
            z15 = zF18 | z14;
            Object objL210 = he0Var3.L();
            if (z15) {
                rw rwVar18 = rwVar;
                a62Var2 = a62Var;
                z71Var = z71Var5;
                rwVar2 = rwVar18;
                bu0Var5 = bu0Var4;
                l7Var = new l7(bu0Var5, d31VarQ, n62Var, a62Var2, wi0Var3, null, (byte) 1);
                he0Var3.g0(l7Var);
            } else {
                rw rwVar19 = rwVar;
                a62Var2 = a62Var;
                z71Var = z71Var5;
                rwVar2 = rwVar19;
                bu0Var5 = bu0Var4;
                l7Var = new l7(bu0Var5, d31VarQ, n62Var, a62Var2, wi0Var3, null, (byte) 1);
                he0Var3.g0(l7Var);
            }
            qk.e((od0) l7Var, he0Var3, nc2.a);
            zH2 = he0Var3.h(bu0Var5);
            objL7 = he0Var3.L();
            if (zH2) {
                objL7 = new rv(bu0Var5, (byte) 1);
                he0Var3.g0(objL7);
            } else {
                objL7 = new rv(bu0Var5, (byte) 1);
                he0Var3.g0(objL7);
            }
            s6 s6Var9 = new s6((kd0) objL7, (byte) 2);
            m01VarT = m01.a;
            p01VarA = o22.a(m01VarT, 8675309, s6Var9);
            boolean zH11116 = he0Var3.h(bu0Var5);
            if (i9 == 16384) {
                z16 = true;
            } else {
                z16 = false;
            }
            boolean z2113 = zH11116 | z16;
            if (i8 == 2048) {
                z17 = true;
            } else {
                z17 = false;
            }
            zH3 = z2113 | z17 | he0Var3.h(z71Var) | he0Var3.h(a62Var2);
            objL8 = he0Var3.L();
            if (zH3) {
                z71 z71Var119 = z71Var;
                p01Var2 = p01VarA;
                mv mvVar16 = new mv(bu0Var5, o90Var, z2, a62Var2, z71Var119);
                z71Var2 = z71Var119;
                he0Var3.g0(mvVar16);
                objL8 = mvVar16;
            } else {
                z71 z71Var1110 = z71Var;
                p01Var2 = p01VarA;
                mv mvVar17 = new mv(bu0Var5, o90Var, z2, a62Var2, z71Var1110);
                z71Var2 = z71Var1110;
                he0Var3.g0(mvVar17);
                objL8 = mvVar17;
            }
            kd0Var3 = (kd0) objL8;
            if (z2) {
                p01VarT = to1.t(p01Var2, new av(kd0Var3, f21Var, (byte) 4));
            } else {
                p01VarT = p01Var2;
            }
            dx1 dx1Var9 = a62Var2.A;
            y52 y52Var9 = a62Var2.z;
            zH4 = he0Var3.h(a62Var2);
            objL9 = he0Var3.L();
            if (zH4) {
                objL9 = new s6(a62Var2, (byte) 1);
                he0Var3.g0(objL9);
            } else {
                objL9 = new s6(a62Var2, (byte) 1);
                he0Var3.g0(objL9);
            }
            p01 p01VarC115 = p01VarT.c(new n22(dx1Var9, y52Var9, (PointerInputEventHandler) objL9, 4));
            ch1.a.getClass();
            p01 p01VarC116 = p01VarC115.c(new ah1());
            boolean zH11117 = he0Var3.h(bu0Var5);
            if (i10 == 4) {
                z18 = true;
            } else {
                z18 = false;
            }
            zH5 = zH11117 | z18 | he0Var3.h(z71Var2);
            objL10 = he0Var3.L();
            if (zH5) {
                objL10 = new ia((Object) bu0Var5, (Object) i62Var4, (Object) z71Var2, (byte) 3);
                he0Var3.g0(objL10);
            } else {
                objL10 = new ia((Object) bu0Var5, (Object) i62Var4, (Object) z71Var2, (byte) 3);
                he0Var3.g0(objL10);
            }
            final p01 p01VarL9 = yi.l(m01VarT, (kd0) objL10);
            boolean zH11118 = he0Var3.h(bu0Var5);
            if (i8 == 2048) {
                z19 = true;
            } else {
                z19 = false;
            }
            boolean zF19 = zH11118 | z19 | he0Var3.f(mg2Var) | he0Var3.h(a62Var2);
            if (i10 == 4) {
                z20 = true;
            } else {
                z20 = false;
            }
            zH6 = zF19 | z20 | he0Var3.h(z71Var2);
            objL11 = he0Var3.L();
            if (zH6) {
                final i62 i62Var110 = i62Var4;
                z71Var3 = z71Var2;
                bu0Var6 = bu0Var5;
                kd0 kd0Var1114 = new kd0() { // from class: nv
                    @Override // defpackage.kd0
                    public final Object k(Object obj) {
                        r62 r62Var2;
                        lq0 lq0Var;
                        lq0 lq0Var2;
                        bu0 bu0Var115 = bu0Var6;
                        jd1 jd1Var = bu0Var115.o;
                        lq0 lq0Var3 = (lq0) obj;
                        bu0Var115.h = lq0Var3;
                        x62 x62VarD = bu0Var115.d();
                        if (x62VarD != null) {
                            x62VarD.b = lq0Var3;
                        }
                        if (z2) {
                            tf0 tf0VarA = bu0Var115.a();
                            tf0 tf0Var = tf0.g;
                            a62 a62Var4 = a62Var2;
                            i62 i62Var111 = i62Var110;
                            if (tf0VarA == tf0Var) {
                                if (((Boolean) bu0Var115.l.getValue()).booleanValue() && ((Boolean) ((tt0) mg2Var).a.getValue()).booleanValue()) {
                                    a62Var4.s();
                                } else {
                                    a62Var4.m();
                                }
                                bu0Var115.m.setValue(Boolean.valueOf(dw1.q(a62Var4, true)));
                                bu0Var115.n.setValue(Boolean.valueOf(dw1.q(a62Var4, false)));
                                jd1Var.setValue(Boolean.valueOf(d72.c(i62Var111.b)));
                            } else if (bu0Var115.a() == tf0.h) {
                                jd1Var.setValue(Boolean.valueOf(dw1.q(a62Var4, true)));
                            }
                            z71 z71Var1111 = z71Var3;
                            np0.B(bu0Var115, i62Var111, z71Var1111);
                            x62 x62VarD2 = bu0Var115.d();
                            if (x62VarD2 != null && (r62Var2 = bu0Var115.e) != null && bu0Var115.b() && (lq0Var = x62VarD2.b) != null && lq0Var.B() && (lq0Var2 = x62VarD2.c) != null) {
                                w62 w62Var = x62VarD2.a;
                                zj zjVar = new zj(lq0Var, (byte) 2);
                                rl1 rl1VarP = qa1.p(lq0Var);
                                rl1 rl1VarM = lq0Var.M(lq0Var2, false);
                                if (sm.d((r62) r62Var2.a.b.get(), r62Var2)) {
                                    r62Var2.b.a(i62Var111, z71Var1111, w62Var, zjVar, rl1VarP, rl1VarM);
                                }
                            }
                        }
                        return nc2.a;
                    }
                };
                he0Var3.g0(kd0Var1114);
                objL11 = kd0Var1114;
            } else {
                final i62 i62Var111 = i62Var4;
                z71Var3 = z71Var2;
                bu0Var6 = bu0Var5;
                kd0 kd0Var1115 = new kd0() { // from class: nv
                    @Override // defpackage.kd0
                    public final Object k(Object obj) {
                        r62 r62Var2;
                        lq0 lq0Var;
                        lq0 lq0Var2;
                        bu0 bu0Var115 = bu0Var6;
                        jd1 jd1Var = bu0Var115.o;
                        lq0 lq0Var3 = (lq0) obj;
                        bu0Var115.h = lq0Var3;
                        x62 x62VarD = bu0Var115.d();
                        if (x62VarD != null) {
                            x62VarD.b = lq0Var3;
                        }
                        if (z2) {
                            tf0 tf0VarA = bu0Var115.a();
                            tf0 tf0Var = tf0.g;
                            a62 a62Var4 = a62Var2;
                            i62 i62Var112 = i62Var111;
                            if (tf0VarA == tf0Var) {
                                if (((Boolean) bu0Var115.l.getValue()).booleanValue() && ((Boolean) ((tt0) mg2Var).a.getValue()).booleanValue()) {
                                    a62Var4.s();
                                } else {
                                    a62Var4.m();
                                }
                                bu0Var115.m.setValue(Boolean.valueOf(dw1.q(a62Var4, true)));
                                bu0Var115.n.setValue(Boolean.valueOf(dw1.q(a62Var4, false)));
                                jd1Var.setValue(Boolean.valueOf(d72.c(i62Var112.b)));
                            } else if (bu0Var115.a() == tf0.h) {
                                jd1Var.setValue(Boolean.valueOf(dw1.q(a62Var4, true)));
                            }
                            z71 z71Var1111 = z71Var3;
                            np0.B(bu0Var115, i62Var112, z71Var1111);
                            x62 x62VarD2 = bu0Var115.d();
                            if (x62VarD2 != null && (r62Var2 = bu0Var115.e) != null && bu0Var115.b() && (lq0Var = x62VarD2.b) != null && lq0Var.B() && (lq0Var2 = x62VarD2.c) != null) {
                                w62 w62Var = x62VarD2.a;
                                zj zjVar = new zj(lq0Var, (byte) 2);
                                rl1 rl1VarP = qa1.p(lq0Var);
                                rl1 rl1VarM = lq0Var.M(lq0Var2, false);
                                if (sm.d((r62) r62Var2.a.b.get(), r62Var2)) {
                                    r62Var2.b.a(i62Var112, z71Var1111, w62Var, zjVar, rl1VarP, rl1VarM);
                                }
                            }
                        }
                        return nc2.a;
                    }
                };
                he0Var3.g0(kd0Var1115);
                objL11 = kd0Var1115;
            }
            final p01 p01VarY9 = wi2.y(m01VarT, (kd0) objL11);
            bu0 bu0Var115 = bu0Var6;
            a62Var3 = a62Var2;
            b2 = 2;
            n62Var2 = n62Var;
            bw bwVar9 = new bw(h92Var, i62Var, bu0Var115, z2, cg2Var instanceof ud1, z71Var3, a62Var3, wi0Var, o90Var);
            bu0Var7 = bu0Var115;
            if (!z2) {
                z21 = false;
            } else {
                z21 = false;
            }
            if (z21) {
                is0 is0Var9 = new is0(xy1Var, bu0Var7, i62Var, z71Var3, (byte) 2);
                bu0Var7 = bu0Var7;
                p01VarT2 = to1.t(m01VarT, is0Var9);
            } else {
                p01VarT2 = m01VarT;
            }
            zH7 = he0Var3.h(a62Var3);
            objL12 = he0Var3.L();
            if (zH7) {
                objL12 = new lv(a62Var3, (byte) 0);
                he0Var3.g0(objL12);
            } else {
                objL12 = new lv(a62Var3, (byte) 0);
                he0Var3.g0(objL12);
            }
            qk.c(a62Var3, (kd0) objL12, he0Var3);
            boolean zH11119 = he0Var3.h(bu0Var7) | he0Var3.h(n62Var2);
            if (i10 == 4) {
                z22 = true;
            } else {
                z22 = false;
            }
            z23 = zH11119 | z22 | ((i11 <= 32 && he0Var3.f(wi0Var)) || (i13 & 48) == 32);
            objL13 = he0Var3.L();
            if (z23) {
                qv qvVar16 = new qv(bu0Var7, n62Var2, i62Var, wi0Var, (byte) 0);
                wi0Var4 = wi0Var;
                he0Var3.g0(qvVar16);
                objL13 = qvVar16;
            } else {
                qv qvVar17 = new qv(bu0Var7, n62Var2, i62Var, wi0Var, (byte) 0);
                wi0Var4 = wi0Var;
                he0Var3.g0(qvVar17);
                objL13 = qvVar17;
            }
            qk.c(wi0Var4, (kd0) objL13, he0Var3);
            final kd0 rvVar9 = bu0Var7.v;
            if (i2 == 1) {
                z24 = true;
            } else {
                z24 = false;
            }
            final int i1112 = wi0Var4.e;
            p01 p01VarT11 = to1.t(m01VarT, new pd0() { // from class: i52
                @Override // defpackage.pd0
                public final Object d(Object obj, Object obj2, Object obj3) {
                    he0 he0Var5 = (he0) obj2;
                    ((Integer) obj3).getClass();
                    he0Var5.W(851809892);
                    Object objL211 = he0Var5.L();
                    wg wgVar4 = fs.a;
                    if (objL211 == wgVar4) {
                        objL211 = new c72();
                        he0Var5.g0(objL211);
                    }
                    c72 c72Var = (c72) objL211;
                    Object objL212 = he0Var5.L();
                    if (objL212 == wgVar4) {
                        objL212 = new rx();
                        he0Var5.g0(objL212);
                    }
                    h52 h52Var = new h52(bu0Var7, a62Var3, i62Var, z2110, z24, c72Var, z71Var3, lc2Var, (rx) objL212, rvVar9, i1112);
                    boolean zH111110 = he0Var5.h(h52Var);
                    Object objL213 = he0Var5.L();
                    if (zH111110 || objL213 == wgVar4) {
                        j jVar = new j(1, h52Var, h52.class, "process", "process-ZmokQxo(Landroid/view/KeyEvent;)Z", 0, (byte) 5);
                        he0Var5.g0(jVar);
                        objL213 = jVar;
                    }
                    p01 p01VarJ = d91.J((kd0) ((zd0) objL213));
                    he0Var5.p(false);
                    return p01VarJ;
                }
            });
            i12 = wi0Var4.d;
            if (i12 == 7) {
                z25 = false;
            } else {
                z25 = true;
            }
            boolean zBooleanValue9 = ((Boolean) d31VarQ.getValue()).booleanValue();
            zG = he0Var3.g(z25) | he0Var3.h(n7Var);
            objL14 = he0Var3.L();
            if (zG) {
                objL14 = new jt(z25, n7Var, b2);
                he0Var3.g0(objL14);
            } else {
                objL14 = new jt(z25, n7Var, b2);
                he0Var3.g0(objL14);
            }
            p01 p01VarR9 = d91.R(zBooleanValue9, z25, (zc0) objL14);
            xy1Var2 = (ak) he0Var3.j(eg.a);
            j4 = ((vo) he0Var3.j(eg.b)).a;
            jB = to1.b(1308617531);
            int i1113 = vo.h;
            if (!yb2.a(j4, jB)) {
                xy1Var2 = new xy1(j4);
            }
            zH8 = he0Var3.h(bu0Var7) | he0Var3.f(xy1Var2);
            objL15 = he0Var3.L();
            if (zH8) {
                objL15 = new h((Object) bu0Var7, xy1Var2, (byte) 5);
                he0Var3.g0(objL15);
            } else {
                objL15 = new h((Object) bu0Var7, xy1Var2, (byte) 5);
                he0Var3.g0(objL15);
            }
            p01 p01VarK9 = d91.K(tm0.E(p01Var.c(yi.n(m01VarT, (kd0) objL15)), n7Var, bu0Var7, a62Var3).c(p01VarR9).c(p01VarP8), new aw(j90Var, bu0Var7));
            b3 = 0;
            final r52 r52Var10 = r52Var;
            p01 p01VarC117 = wi2.y(d91.K(p01VarK9, new aw(bu0Var7, a62Var3, b3)).c(p01VarT11).c(new es(new pd0() { // from class: o52
                @Override // defpackage.pd0
                public final Object d(Object obj, Object obj2, Object obj3) {
                    r52 r52Var11 = r52Var10;
                    jd1 jd1Var = r52Var11.f;
                    he0 he0Var5 = (he0) obj2;
                    ((Integer) obj3).getClass();
                    he0Var5.W(-2137546592);
                    boolean z30 = ((ua1) jd1Var.getValue()) == ua1.f || !(he0Var5.j(xs.n) == mq0.g);
                    boolean zF110 = he0Var5.f(r52Var11);
                    Object objL211 = he0Var5.L();
                    wg wgVar4 = fs.a;
                    if (zF110 || objL211 == wgVar4) {
                        objL211 = new rv1(r52Var11, (byte) 8);
                        he0Var5.g0(objL211);
                    }
                    d31 d31VarQ2 = u71.q((kd0) objL211, he0Var5);
                    Object objL212 = he0Var5.L();
                    if (objL212 == wgVar4) {
                        wy wyVar = new wy(new u9(d31VarQ2, (byte) 7));
                        he0Var5.g0(wyVar);
                        objL212 = wyVar;
                    }
                    ns1 ns1Var = (ns1) objL212;
                    boolean zF111 = he0Var5.f(ns1Var) | he0Var5.f(r52Var11);
                    Object objL213 = he0Var5.L();
                    if (zF111 || objL213 == wgVar4) {
                        objL213 = new q52(ns1Var, r52Var11);
                        he0Var5.g0(objL213);
                    }
                    p01 p01VarA2 = gs1.a((q52) objL213, (ua1) jd1Var.getValue(), z2 && r52Var11.b.g() != 0.0f, z30, f21Var);
                    he0Var5.p(false);
                    return p01VarA2;
                }
            })).c(p01VarC116).c(bwVar9), new rv(bu0Var7, b3)).c(new e3(new jm(a62Var3, rwVar2, (byte) 19)));
            if (z2) {
                b3 = 1;
            }
            if (b3 != 0) {
                m01VarT = to1.t(m01VarT, new yl((Object) a62Var3, (byte) 7));
            }
            final p01 r118 = m01VarT;
            final boolean r119 = b3;
            final z71 z71Var1111 = z71Var3;
            final oj ojVar11 = ojVar2;
            final p01 p01Var11 = p01VarT2;
            final bu0 bu0Var116 = bu0Var7;
            od0 od0Var9 = new od0() { // from class: sv
                @Override // defpackage.od0
                public final Object g(Object obj, Object obj2) {
                    he0 he0Var5 = (he0) obj;
                    int iIntValue = ((Integer) obj2).intValue();
                    if (he0Var5.O(iIntValue & 1, (iIntValue & 3) != 2)) {
                        final bu0 bu0Var117 = bu0Var116;
                        final k72 k72Var4 = k72Var;
                        boolean z30 = i3;
                        final int i1114 = i2;
                        final r52 r52Var11 = r52Var10;
                        final i62 i62Var112 = i62Var;
                        final cg2 cg2Var2 = cg2Var;
                        final p01 p01Var12 = p01Var11;
                        final p01 p01Var13 = p01VarL9;
                        final p01 p01Var14 = p01VarY9;
                        final p01 p01Var15 = r118;
                        final oj ojVar12 = ojVar11;
                        final a62 a62Var4 = a62Var3;
                        final boolean z31 = r119;
                        final kd0 kd0Var1116 = kd0Var2;
                        final z71 z71Var1112 = z71Var1111;
                        final yz yzVar4 = yzVar3;
                        final int i1115 = z30 ? 1 : 0;
                        uqVar.d(tm0.R(-44346382, new od0() { // from class: ov
                            @Override // defpackage.od0
                            public final Object g(Object obj3, Object obj4) {
                                Object obj5;
                                p01 ne2Var;
                                final i62 i62Var113 = i62Var112;
                                long j8 = i62Var113.b;
                                he0 he0Var6 = (he0) obj3;
                                int iIntValue2 = ((Integer) obj4).intValue();
                                if (he0Var6.O(iIntValue2 & 1, (iIntValue2 & 3) != 2)) {
                                    final bu0 bu0Var118 = bu0Var117;
                                    p01 p01VarC118 = jx1.c(m01.a, ((h20) bu0Var118.g.getValue()).f, Float.NaN);
                                    boolean z32 = i1115;
                                    final int i20 = i1114;
                                    final k72 k72Var5 = k72Var4;
                                    final int i21 = z32 ? 1 : 0;
                                    p01 p01VarC119 = p01VarC118.c(new es(new pd0() { // from class: ig0
                                        @Override // defpackage.pd0
                                        public final Object d(Object obj6, Object obj7, Object obj8) {
                                            he0 he0Var7 = (he0) obj7;
                                            ((Integer) obj8).getClass();
                                            he0Var7.W(408240218);
                                            boolean z33 = i21;
                                            int i22 = i20;
                                            vy0.Y(z33 ? 1 : 0, i22);
                                            m01 m01Var = m01.a;
                                            if (z33 && i22 == Integer.MAX_VALUE) {
                                                he0Var7.p(false);
                                                return m01Var;
                                            }
                                            yz yzVar5 = (yz) he0Var7.j(xs.h);
                                            aa0 aa0Var3 = (aa0) he0Var7.j(xs.k);
                                            mq0 mq0Var = (mq0) he0Var7.j(xs.n);
                                            k72 k72Var6 = k72Var5;
                                            boolean zF110 = he0Var7.f(k72Var6) | he0Var7.d(mq0Var.ordinal());
                                            Object objL211 = he0Var7.L();
                                            wg wgVar4 = fs.a;
                                            Object obj9 = objL211;
                                            if (zF110 || objL211 == wgVar4) {
                                                k72 k72VarP = ra1.p(k72Var6, mq0Var);
                                                he0Var7.g0(k72VarP);
                                                obj9 = k72VarP;
                                            }
                                            k72 k72Var7 = (k72) obj9;
                                            boolean zF111 = he0Var7.f(aa0Var3) | he0Var7.f(k72Var7);
                                            Object objL212 = he0Var7.L();
                                            Object obj10 = objL212;
                                            if (zF111 || objL212 == wgVar4) {
                                                cz1 cz1Var = k72Var7.a;
                                                w22 w22Var = cz1Var.f;
                                                ya0 ya0Var = cz1Var.c;
                                                if (ya0Var == null) {
                                                    ya0Var = ya0.h;
                                                }
                                                wa0 wa0Var = cz1Var.d;
                                                int i23 = wa0Var != null ? wa0Var.a : 0;
                                                xa0 xa0Var = cz1Var.e;
                                                hb2 hb2VarB = ((ba0) aa0Var3).b(w22Var, ya0Var, i23, xa0Var != null ? xa0Var.a : 65535);
                                                he0Var7.g0(hb2VarB);
                                                obj10 = hb2VarB;
                                            }
                                            wz1 wz1Var = (wz1) obj10;
                                            boolean zF112 = he0Var7.f(wz1Var.getValue()) | he0Var7.f(yzVar5) | he0Var7.f(aa0Var3) | he0Var7.f(k72Var6) | he0Var7.d(mq0Var.ordinal());
                                            Object objL213 = he0Var7.L();
                                            Object obj11 = objL213;
                                            if (zF112 || objL213 == wgVar4) {
                                                Integer numValueOf = Integer.valueOf((int) (y42.a(k72Var7, yzVar5, aa0Var3, y42.a, 1) & 4294967295L));
                                                he0Var7.g0(numValueOf);
                                                obj11 = numValueOf;
                                            }
                                            int iIntValue3 = ((Number) obj11).intValue();
                                            boolean zF113 = he0Var7.f(k72Var6) | he0Var7.f(yzVar5) | he0Var7.f(aa0Var3) | he0Var7.d(mq0Var.ordinal()) | he0Var7.f(wz1Var.getValue());
                                            Object objL214 = he0Var7.L();
                                            Object obj12 = objL214;
                                            if (zF113 || objL214 == wgVar4) {
                                                StringBuilder sb = new StringBuilder();
                                                String str = y42.a;
                                                sb.append(str);
                                                sb.append('\n');
                                                sb.append(str);
                                                Integer numValueOf2 = Integer.valueOf((int) (y42.a(k72Var7, yzVar5, aa0Var3, sb.toString(), 2) & 4294967295L));
                                                he0Var7.g0(numValueOf2);
                                                obj12 = numValueOf2;
                                            }
                                            int iIntValue4 = ((Number) obj12).intValue() - iIntValue3;
                                            Integer numValueOf3 = z33 ? null : Integer.valueOf((((z33 ? 1 : 0) - 1) * iIntValue4) + iIntValue3);
                                            Integer numValueOf4 = i22 != Integer.MAX_VALUE ? Integer.valueOf(((i22 - 1) * iIntValue4) + iIntValue3) : null;
                                            p01 p01VarC1110 = jx1.c(m01Var, numValueOf3 != null ? yzVar5.m0(numValueOf3.intValue()) : Float.NaN, numValueOf4 != null ? yzVar5.m0(numValueOf4.intValue()) : Float.NaN);
                                            he0Var7.p(false);
                                            return p01VarC1110;
                                        }
                                    }));
                                    boolean zH111110 = he0Var6.h(bu0Var118);
                                    Object objL211 = he0Var6.L();
                                    if (zH111110 || objL211 == fs.a) {
                                        obj5 = objL211;
                                        v8 v8Var = new v8(bu0Var118, (byte) 7);
                                        he0Var6.g0(v8Var);
                                        obj5 = v8Var;
                                    }
                                    obj5 = objL211;
                                    zc0 zc0Var = (zc0) obj5;
                                    r52 r52Var12 = r52Var11;
                                    ua1 ua1Var3 = (ua1) r52Var12.f.getValue();
                                    int i22 = d72.c;
                                    int iF = (int) (j8 >> 32);
                                    long j9 = r52Var12.e;
                                    if (iF == ((int) (j9 >> 32)) && (iF = (int) (j8 & 4294967295L)) == ((int) (4294967295L & j9))) {
                                        iF = d72.f(j8);
                                    }
                                    r52Var12.e = j8;
                                    h92 h92VarA2 = jd2.a(cg2Var2, i62Var113.a);
                                    int iOrdinal = ua1Var3.ordinal();
                                    if (iOrdinal == 0) {
                                        ne2Var = new ne2(r52Var12, iF, h92VarA2, zc0Var);
                                    } else {
                                        if (iOrdinal != 1) {
                                            dk.n();
                                            return null;
                                        }
                                        ne2Var = new tg0(r52Var12, iF, h92VarA2, zc0Var);
                                    }
                                    p01 p01VarH = yi.h(to1.t(tm0.m(p01VarC119).c(ne2Var).c(p01Var12).c(p01Var13), new yl((Object) k72Var5, (byte) 8)).c(p01Var14).c(p01Var15), ojVar12);
                                    final a62 a62Var5 = a62Var4;
                                    final boolean z33 = z31;
                                    final kd0 kd0Var1117 = kd0Var1116;
                                    final z71 z71Var1113 = z71Var1112;
                                    final yz yzVar5 = yzVar4;
                                    qa1.a(p01VarH, tm0.R(1412697320, new od0() { // from class: pv
                                        /* JADX WARN: Code duplicated, block: B:20:0x008f  */
                                        @Override // defpackage.od0
                                        public final Object g(Object obj6, Object obj7) {
                                            boolean z34;
                                            he0 he0Var7 = (he0) obj6;
                                            int iIntValue3 = ((Integer) obj7).intValue();
                                            if (he0Var7.O(iIntValue3 & 1, (iIntValue3 & 3) != 2)) {
                                                bu0 bu0Var119 = bu0Var118;
                                                vv vvVar = new vv(bu0Var119, kd0Var1117, i62Var113, z71Var1113, yzVar5, i20);
                                                int iHashCode = Long.hashCode(he0Var7.T);
                                                xe1 xe1VarL = he0Var7.l();
                                                p01 p01VarI = to1.I(he0Var7, m01.a);
                                                zr.d.getClass();
                                                ws wsVar = yr.b;
                                                he0Var7.Z();
                                                if (he0Var7.S) {
                                                    he0Var7.k(wsVar);
                                                } else {
                                                    he0Var7.j0();
                                                }
                                                dw1.z(yr.e, he0Var7, vvVar);
                                                dw1.z(yr.d, he0Var7, xe1VarL);
                                                dw1.p(he0Var7, Integer.valueOf(iHashCode), yr.f);
                                                dw1.w(he0Var7, yr.g);
                                                dw1.z(yr.c, he0Var7, p01VarI);
                                                he0Var7.p(true);
                                                tf0 tf0VarA = bu0Var119.a();
                                                tf0 tf0Var = tf0.f;
                                                boolean z35 = z33;
                                                if (tf0VarA != tf0Var && bu0Var119.c() != null) {
                                                    lq0 lq0VarC = bu0Var119.c();
                                                    lq0VarC.getClass();
                                                    z34 = lq0VarC.B() && z35;
                                                }
                                                a62 a62Var6 = a62Var5;
                                                np0.g(a62Var6, z34, he0Var7, 0);
                                                if (bu0Var119.a() == tf0.h && z35) {
                                                    he0Var7.W(-714666198);
                                                    np0.h(a62Var6, he0Var7, 0);
                                                } else {
                                                    he0Var7.W(-747377894);
                                                }
                                                he0Var7.p(false);
                                            } else {
                                                he0Var7.R();
                                            }
                                            return nc2.a;
                                        }
                                    }, he0Var6), he0Var6, 48);
                                } else {
                                    he0Var6.R();
                                }
                                return nc2.a;
                            }
                        }, he0Var5), he0Var5, 6);
                    } else {
                        he0Var5.R();
                    }
                    return nc2.a;
                }
            };
            he0Var2 = he0Var;
            d(p01VarC117, a62Var3, tm0.R(-814563849, od0Var9, he0Var2), he0Var2, 384);
        } else {
            he0Var2 = he0Var4;
            he0Var2.R();
        }
        el1 el1VarR = he0Var2.r();
        if (el1VarR != null) {
            el1VarR.d = new od0() { // from class: tv
                @Override // defpackage.od0
                public final Object g(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iV = ib1.v(i4 | 1);
                    int iV2 = ib1.v(i5);
                    i62 i62Var20 = i62Var;
                    kd0 kd0Var20 = kd0Var;
                    p01 p01Var12 = p01Var;
                    k72 k72Var4 = k72Var;
                    cg2 cg2Var2 = cg2Var;
                    kd0 kd0Var21 = kd0Var2;
                    f21 f21Var2 = f21Var;
                    xy1 xy1Var3 = xy1Var;
                    boolean z30 = z;
                    int i20 = i2;
                    boolean z31 = i3;
                    wi0 wi0Var5 = wi0Var;
                    up0 up0Var2 = up0Var;
                    boolean z32 = z2;
                    uq uqVar2 = uqVar;
                    np0.c(i62Var20, kd0Var20, p01Var12, k72Var4, cg2Var2, kd0Var21, f21Var2, xy1Var3, z30, i20, z31 ? 1 : 0, wi0Var5, up0Var2, z32, uqVar2, (he0) obj, iV, iV2);
                    return nc2.a;
                }
            };
        }
    }

    public static final void d(p01 p01Var, a62 a62Var, uq uqVar, he0 he0Var, int i2) {
        he0Var.X(2036174316);
        int i3 = (he0Var.f(p01Var) ? 4 : 2) | i2 | (he0Var.h(a62Var) ? 32 : 16);
        if (he0Var.O(i3 & 1, (i3 & 147) != 146)) {
            cz0 cz0VarC = gj.c(o3.g, true);
            int iHashCode = Long.hashCode(he0Var.T);
            xe1 xe1VarL = he0Var.l();
            p01 p01VarI = to1.I(he0Var, p01Var);
            zr.d.getClass();
            ws wsVar = yr.b;
            he0Var.Z();
            if (he0Var.S) {
                he0Var.k(wsVar);
            } else {
                he0Var.j0();
            }
            dw1.z(yr.e, he0Var, cz0VarC);
            dw1.z(yr.d, he0Var, xe1VarL);
            dw1.p(he0Var, Integer.valueOf(iHashCode), yr.f);
            dw1.w(he0Var, yr.g);
            dw1.z(yr.c, he0Var, p01VarI);
            sm.b(a62Var, uqVar, he0Var, (i3 >> 3) & 126);
            he0Var.p(true);
        } else {
            he0Var.R();
        }
        el1 el1VarR = he0Var.r();
        if (el1VarR != null) {
            el1VarR.d = new t9(p01Var, a62Var, uqVar, i2, (byte) 1);
        }
    }

    public static final void e(Boolean bool, Object obj, pu0 pu0Var, kd0 kd0Var, he0 he0Var, int i2) {
        int i3;
        he0Var.X(696924721);
        if ((i2 & 6) == 0) {
            i3 = (he0Var.h(bool) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= he0Var.h(obj) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i3 |= 128;
        }
        if ((i2 & 3072) == 0) {
            i3 |= he0Var.h(kd0Var) ? 2048 : 1024;
        }
        if (he0Var.O(i3 & 1, (i3 & 1171) != 1170)) {
            he0Var.T();
            if ((i2 & 1) == 0 || he0Var.y()) {
                pu0Var = (pu0) he0Var.j(iw0.a);
            } else {
                he0Var.R();
            }
            int i4 = i3 & (-897);
            he0Var.q();
            boolean zF = he0Var.f(bool) | he0Var.f(obj) | he0Var.f(pu0Var);
            Object objL = he0Var.L();
            if (zF || objL == fs.a) {
                objL = new wu0(pu0Var.g());
                he0Var.g0(objL);
            }
            f(pu0Var, (wu0) objL, kd0Var, he0Var, (i4 >> 3) & 896);
        } else {
            he0Var.R();
        }
        pu0 pu0Var2 = pu0Var;
        el1 el1VarR = he0Var.r();
        if (el1VarR != null) {
            el1VarR.d = new qq(bool, obj, pu0Var2, kd0Var, i2);
        }
    }

    public static final void f(pu0 pu0Var, wu0 wu0Var, kd0 kd0Var, he0 he0Var, int i2) {
        int i3;
        he0Var.X(228371534);
        if ((i2 & 6) == 0) {
            i3 = (he0Var.h(pu0Var) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= he0Var.h(wu0Var) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i3 |= he0Var.h(kd0Var) ? 256 : 128;
        }
        if (he0Var.O(i3 & 1, (i3 & 147) != 146)) {
            boolean zH = he0Var.h(wu0Var) | ((i3 & 896) == 256) | he0Var.h(pu0Var);
            Object objL = he0Var.L();
            if (zH || objL == fs.a) {
                objL = new ia((Object) pu0Var, (Object) wu0Var, (Object) kd0Var, (byte) 7);
                he0Var.g0(objL);
            }
            qk.d(pu0Var, wu0Var, (kd0) objL, he0Var);
        } else {
            he0Var.R();
        }
        el1 el1VarR = he0Var.r();
        if (el1VarR != null) {
            el1VarR.d = new x8((Object) pu0Var, (Object) wu0Var, (wd0) kd0Var, i2, (byte) 7);
        }
    }

    public static final void g(a62 a62Var, boolean z, he0 he0Var, int i2) {
        x62 x62VarD;
        he0Var.X(626339208);
        int i3 = (he0Var.h(a62Var) ? 4 : 2) | i2 | (he0Var.g(z) ? 32 : 16);
        byte b2 = 1;
        if (!he0Var.O(i3 & 1, (i3 & 19) != 18)) {
            he0Var.R();
        } else if (z) {
            he0Var.W(1530097388);
            bu0 bu0Var = a62Var.d;
            w62 w62Var = null;
            if (bu0Var != null && (x62VarD = bu0Var.d()) != null) {
                w62 w62Var2 = x62VarD.a;
                bu0 bu0Var2 = a62Var.d;
                if (!(bu0Var2 != null ? bu0Var2.p : true)) {
                    w62Var = w62Var2;
                }
            }
            if (w62Var == null) {
                he0Var.W(1530097387);
            } else {
                he0Var.W(1530097388);
                if (d72.c(a62Var.l().b)) {
                    he0Var.W(2062097806);
                } else {
                    he0Var.W(2109807302);
                    int iR = a62Var.b.r((int) (a62Var.l().b >> 32));
                    int iR2 = a62Var.b.r((int) (a62Var.l().b & 4294967295L));
                    gn1 gn1VarA = w62Var.a(iR);
                    gn1 gn1VarA2 = w62Var.a(Math.max(iR2 - 1, 0));
                    bu0 bu0Var3 = a62Var.d;
                    if (bu0Var3 == null || !((Boolean) bu0Var3.m.getValue()).booleanValue()) {
                        he0Var.W(2062097806);
                    } else {
                        he0Var.W(2110225306);
                        dw1.a(true, gn1VarA, a62Var, he0Var, ((i3 << 6) & 896) | 6);
                    }
                    he0Var.p(false);
                    bu0 bu0Var4 = a62Var.d;
                    if (bu0Var4 == null || !((Boolean) bu0Var4.n.getValue()).booleanValue()) {
                        he0Var.W(2062097806);
                    } else {
                        he0Var.W(2110574459);
                        dw1.a(false, gn1VarA2, a62Var, he0Var, ((i3 << 6) & 896) | 6);
                    }
                    he0Var.p(false);
                }
                he0Var.p(false);
                bu0 bu0Var5 = a62Var.d;
                if (bu0Var5 != null) {
                    jd1 jd1Var = bu0Var5.l;
                    if (!sm.d(a62Var.u.a.g, a62Var.l().a.g)) {
                        jd1Var.setValue(Boolean.FALSE);
                    }
                    if (bu0Var5.b()) {
                        if (((Boolean) jd1Var.getValue()).booleanValue()) {
                            a62Var.s();
                        } else {
                            a62Var.m();
                        }
                    }
                }
            }
            he0Var.p(false);
            he0Var.p(false);
        } else {
            he0Var.W(1989076778);
            he0Var.p(false);
            a62Var.m();
        }
        el1 el1VarR = he0Var.r();
        if (el1VarR != null) {
            el1VarR.d = new c6(a62Var, z, i2, b2);
        }
    }

    public static final void h(a62 a62Var, he0 he0Var, int i2) {
        xb xbVarK;
        he0Var.X(-1436003720);
        byte b2 = 2;
        int i3 = (he0Var.h(a62Var) ? 4 : 2) | i2;
        if (he0Var.O(i3 & 1, (i3 & 3) != 2)) {
            bu0 bu0Var = a62Var.d;
            if (bu0Var == null || !((Boolean) bu0Var.o.getValue()).booleanValue() || (xbVarK = a62Var.k()) == null || xbVarK.g.length() <= 0) {
                he0Var.W(2132946858);
            } else {
                he0Var.W(-2112351432);
                boolean zF = he0Var.f(a62Var);
                Object objL = he0Var.L();
                Object obj = fs.a;
                if (zF || objL == obj) {
                    objL = new w52(a62Var);
                    he0Var.g0(objL);
                }
                v42 v42Var = (v42) objL;
                yz yzVar = (yz) he0Var.j(xs.h);
                z71 z71Var = a62Var.b;
                long j2 = a62Var.l().b;
                int i4 = d72.c;
                int iR = z71Var.r((int) (j2 >> 32));
                bu0 bu0Var2 = a62Var.d;
                x62 x62VarD = bu0Var2 != null ? bu0Var2.d() : null;
                x62VarD.getClass();
                w62 w62Var = x62VarD.a;
                rl1 rl1VarC = w62Var.c(za1.m(iR, 0, w62Var.a.a.g.length()));
                long jFloatToRawIntBits = (((long) Float.floatToRawIntBits((yzVar.y(2.0f) / 2.0f) + rl1VarC.a)) << 32) | (((long) Float.floatToRawIntBits(rl1VarC.d)) & 4294967295L);
                boolean zE = he0Var.e(jFloatToRawIntBits);
                Object objL2 = he0Var.L();
                if (zE || objL2 == obj) {
                    objL2 = new wv(jFloatToRawIntBits);
                    he0Var.g0(objL2);
                }
                a81 a81Var = (a81) objL2;
                boolean zH = he0Var.h(v42Var) | he0Var.h(a62Var);
                Object objL3 = he0Var.L();
                if (zH || objL3 == obj) {
                    objL3 = new zv(v42Var, a62Var);
                    he0Var.g0(objL3);
                }
                p01 p01VarA = o22.a(m01.a, v42Var, (PointerInputEventHandler) objL3);
                boolean zE2 = he0Var.e(jFloatToRawIntBits);
                Object objL4 = he0Var.L();
                if (zE2 || objL4 == obj) {
                    objL4 = new d6(jFloatToRawIntBits, b2);
                    he0Var.g0(objL4);
                }
                f6.a(a81Var, qu1.a(p01VarA, (kd0) objL4), 0L, he0Var, 0);
            }
            he0Var.p(false);
        } else {
            he0Var.R();
        }
        el1 el1VarR = he0Var.r();
        if (el1VarR != null) {
            el1VarR.d = new u7(a62Var, i2, (byte) 3);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v2, types: [ok1, wr] */
    /* JADX WARN: Type inference failed for: r6v0, types: [java.lang.Integer] */
    /* JADX WARN: Type inference failed for: r6v1 */
    /* JADX WARN: Type inference failed for: r6v2, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r6v3, types: [be0] */
    /* JADX WARN: Type inference failed for: r6v7, types: [java.lang.Integer] */
    public static final List i(sx1 sx1Var, Integer num, int i2, Integer num2) {
        int iD;
        int iR;
        q21 q21Var;
        if (sx1Var.w || sx1Var.o() == 0) {
            return t50.f;
        }
        ?? ok1Var = new ok1(sx1Var);
        if (num2 != null) {
            iD = num2.intValue();
        } else {
            iD = sx1Var.v;
            if (iD < 0) {
                iD = sx1Var.D(sx1Var.b, i2);
            }
        }
        if (num == 0) {
            int iM = sx1Var.i - sx1Var.M(sx1Var.b, sx1Var.q(i2));
            d21 d21Var = sx1Var.s;
            num = Integer.valueOf(iM + ((d21Var == null || (q21Var = (q21) d21Var.b(i2)) == null) ? 0 : q21Var.b));
        }
        int iQ = sx1Var.q(i2) * 5;
        int[] iArr = sx1Var.b;
        if (iQ < iArr.length) {
            iR = sx1Var.r(i2);
        } else {
            int iD2 = iD >= 0 ? sx1Var.D(iArr, iD) : iD;
            iR = sx1Var.r(iD);
            int i3 = iD;
            iD = iD2;
            i2 = i3;
        }
        while (i2 >= 0) {
            ok1Var.g(iR, (sx1Var.b[(sx1Var.q(i2) * 5) + 1] & 536870912) != 0 ? sx1Var.s(i2) : fs.a, sx1Var.N(i2), num);
            num = sx1Var.b(i2);
            if (iD >= 0) {
                int iD3 = sx1Var.D(sx1Var.b, iD);
                iR = sx1Var.r(iD);
                int i4 = iD;
                iD = iD3;
                i2 = i4;
            } else {
                i2 = iD;
            }
        }
        return (ArrayList) ok1Var.a;
    }

    public static void j(String str) {
        if (str.length() <= 0) {
            dk.i("name is empty");
            return;
        }
        int length = str.length();
        for (int i2 = 0; i2 < length; i2++) {
            char cCharAt = str.charAt(i2);
            if ('!' > cCharAt || cCharAt >= 127) {
                dk.e(cd2.g("Unexpected char %#04x at %d in header name: %s", Integer.valueOf(cCharAt), Integer.valueOf(i2), str));
                return;
            }
        }
    }

    public static void k(String str, String str2) {
        int length = str.length();
        for (int i2 = 0; i2 < length; i2++) {
            char cCharAt = str.charAt(i2);
            if (cCharAt != '\t' && (' ' > cCharAt || cCharAt >= 127)) {
                dk.e(cd2.g("Unexpected char %#04x at %d in %s value", Integer.valueOf(cCharAt), Integer.valueOf(i2), str2).concat(cd2.l(str2) ? "" : ": ".concat(str)));
                return;
            }
        }
    }

    public static final void l(ReadableByteChannel readableByteChannel, Throwable th) throws IllegalAccessException, IOException, InvocationTargetException {
        if (readableByteChannel != null) {
            if (th == null) {
                readableByteChannel.close();
                return;
            }
            try {
                readableByteChannel.close();
            } catch (Throwable th2) {
                d91.i(th, th2);
            }
        }
    }

    public static final Object m(ez1 ez1Var, int i2) {
        Object obj;
        ez1Var.getClass();
        int iG = sm.g(ez1Var.i, i2, ez1Var.g);
        if (iG < 0 || (obj = ez1Var.h[iG]) == t) {
            return null;
        }
        return obj;
    }

    public static byte[] n(byte[] bArr) {
        Deflater deflater = new Deflater(1);
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        try {
            DeflaterOutputStream deflaterOutputStream = new DeflaterOutputStream(byteArrayOutputStream, deflater);
            try {
                deflaterOutputStream.write(bArr);
                deflaterOutputStream.close();
                deflater.end();
                return byteArrayOutputStream.toByteArray();
            } catch (Throwable th) {
                try {
                    deflaterOutputStream.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
                throw th;
            }
        } catch (Throwable th3) {
            deflater.end();
            throw th3;
        }
    }

    public static ka0 o(Context context) {
        ProviderInfo providerInfo;
        ia0 ia0Var;
        ApplicationInfo applicationInfo;
        byte b2 = 12;
        wg fyVar = Build.VERSION.SDK_INT >= 28 ? new fy(b2) : new wg(b2);
        PackageManager packageManager = context.getPackageManager();
        u71.i(packageManager, "Package manager required to locate emoji font provider");
        Iterator<ResolveInfo> it = packageManager.queryIntentContentProviders(new Intent("androidx.content.action.LOAD_EMOJI_FONT"), 0).iterator();
        while (true) {
            if (!it.hasNext()) {
                providerInfo = null;
                break;
            }
            providerInfo = it.next().providerInfo;
            if (providerInfo != null && (applicationInfo = providerInfo.applicationInfo) != null && (applicationInfo.flags & 1) == 1) {
                break;
            }
        }
        if (providerInfo == null) {
            ia0Var = null;
        } else {
            try {
                String str = providerInfo.authority;
                String str2 = providerInfo.packageName;
                Signature[] signatureArrH = fyVar.h(packageManager, str2);
                ArrayList arrayList = new ArrayList();
                for (Signature signature : signatureArrH) {
                    arrayList.add(signature.toByteArray());
                }
                ia0Var = new ia0(str, str2, "emojicompat-emoji-font", Collections.singletonList(arrayList), null, null);
            } catch (PackageManager.NameNotFoundException e2) {
                Log.wtf("emoji2.text.DefaultEmojiConfig", e2);
                ia0Var = null;
            }
        }
        if (ia0Var == null) {
            return null;
        }
        return new ka0(new ja0(context, ia0Var));
    }

    public static final void p(bu0 bu0Var) {
        r62 r62Var = bu0Var.e;
        if (r62Var != null) {
            bu0Var.v.k(i62.a((i62) bu0Var.d.g, null, 0L, 3));
            n62 n62Var = r62Var.a;
            AtomicReference atomicReference = n62Var.b;
            while (!atomicReference.compareAndSet(r62Var, null)) {
                if (atomicReference.get() != r62Var) {
                }
            }
            n62Var.a.g();
        }
        bu0Var.e = null;
    }

    public static final Integer q(ox1 ox1Var, ns nsVar, int i2, int i3) {
        Integer numQ;
        int[] iArr = ox1Var.b;
        while (true) {
            if (i2 >= i3) {
                return null;
            }
            int i4 = iArr[(i2 * 5) + 3] + i2;
            if (ox1Var.j(i2) && ox1Var.i(i2) == 206 && sm.d(ox1Var.p(iArr, i2), ks.e)) {
                Object objH = ox1Var.h(i2, 0);
                le0 le0Var = objH instanceof le0 ? (le0) objH : null;
                jm1 jm1Var = le0Var != null ? le0Var.a : null;
                ee0 ee0Var = jm1Var instanceof ee0 ? (ee0) jm1Var : null;
                if (ee0Var != null && ee0Var.f == nsVar) {
                    return Integer.valueOf(i2);
                }
            }
            if (ox1Var.d(i2) && (numQ = q(ox1Var, nsVar, i2 + 1, i4)) != null) {
                return Integer.valueOf(numQ.intValue());
            }
            i2 = i4;
        }
    }

    public static final void r(ez1 ez1Var) {
        int i2 = ez1Var.i;
        int[] iArr = ez1Var.g;
        Object[] objArr = ez1Var.h;
        int i3 = 0;
        for (int i4 = 0; i4 < i2; i4++) {
            Object obj = objArr[i4];
            if (obj != t) {
                if (i4 != i3) {
                    iArr[i3] = iArr[i4];
                    objArr[i3] = obj;
                    objArr[i4] = null;
                }
                i3++;
            }
        }
        ez1Var.f = false;
        ez1Var.i = i3;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public static final Class s(tn tnVar) {
        Class cls = tnVar.a;
        if (cls.isPrimitive()) {
            String name = cls.getName();
            switch (name.hashCode()) {
                case -1325958191:
                    if (name.equals("double")) {
                        return Double.class;
                    }
                    break;
                case 104431:
                    if (name.equals("int")) {
                        return Integer.class;
                    }
                    break;
                case 3039496:
                    if (name.equals("byte")) {
                        return Byte.class;
                    }
                    break;
                case 3052374:
                    if (name.equals("char")) {
                        return Character.class;
                    }
                    break;
                case 3327612:
                    if (name.equals("long")) {
                        return Long.class;
                    }
                    break;
                case 3625364:
                    if (name.equals("void")) {
                        return Void.class;
                    }
                    break;
                case 64711720:
                    if (name.equals("boolean")) {
                        return Boolean.class;
                    }
                    break;
                case 97526364:
                    if (name.equals("float")) {
                        return Float.class;
                    }
                    break;
                case 109413500:
                    if (name.equals("short")) {
                        return Short.class;
                    }
                    break;
            }
        }
        return cls;
    }

    public static final long t(KeyEvent keyEvent) {
        return to1.e(keyEvent.getKeyCode());
    }

    public static final Object u(xy0 xy0Var) {
        Object objJ = xy0Var.j();
        qq0 qq0Var = objJ instanceof qq0 ? (qq0) objJ : null;
        if (qq0Var != null) {
            return qq0Var.t;
        }
        return null;
    }

    public static Intent v(Context context, ComponentName componentName) throws PackageManager.NameNotFoundException {
        String strW = w(context, componentName);
        if (strW == null) {
            return null;
        }
        ComponentName componentName2 = new ComponentName(componentName.getPackageName(), strW);
        return w(context, componentName2) == null ? Intent.makeMainActivity(componentName2) : new Intent().setComponent(componentName2);
    }

    public static String w(Context context, ComponentName componentName) throws PackageManager.NameNotFoundException {
        String string;
        ActivityInfo activityInfo = context.getPackageManager().getActivityInfo(componentName, Build.VERSION.SDK_INT >= 29 ? 269222528 : 787072);
        String str = activityInfo.parentActivityName;
        if (str != null) {
            return str;
        }
        Bundle bundle = activityInfo.metaData;
        if (bundle == null || (string = bundle.getString("android.support.PARENT_ACTIVITY")) == null) {
            return null;
        }
        if (string.charAt(0) != '.') {
            return string;
        }
        return context.getPackageName() + string;
    }

    public static final long x(p1 p1Var) {
        DragEvent dragEvent = (DragEvent) p1Var.g;
        float x = dragEvent.getX();
        float y = dragEvent.getY();
        return (((long) Float.floatToRawIntBits(x)) << 32) | (((long) Float.floatToRawIntBits(y)) & 4294967295L);
    }

    public static final int y(KeyEvent keyEvent) {
        int action = keyEvent.getAction();
        if (action != 0) {
            return action != 1 ? 0 : 1;
        }
        return 2;
    }

    public static final z z(Object[] objArr) {
        objArr.getClass();
        return new z(objArr);
    }

    public void D(CharSequence charSequence) {
    }

    public void E(bi biVar) {
    }
}
