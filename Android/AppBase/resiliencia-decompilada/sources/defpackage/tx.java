package defpackage;

import android.R;
import android.content.Context;
import android.os.Build;
import android.os.Bundle;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.view.View;
import android.view.inputmethod.EditorInfo;
import java.io.File;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.MappedByteBuffer;
import java.security.cert.Certificate;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.Set;
import java.util.UUID;
import javax.net.ssl.SSLPeerUnverifiedException;
import javax.net.ssl.SSLSession;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public abstract class tx implements Decoder, ls {
    public static final int[] a = {R.attr.name, R.attr.tint, R.attr.height, R.attr.width, R.attr.alpha, R.attr.autoMirrored, R.attr.tintMode, R.attr.viewportWidth, R.attr.viewportHeight};
    public static final int[] b = {R.attr.name, R.attr.pivotX, R.attr.pivotY, R.attr.scaleX, R.attr.scaleY, R.attr.rotation, R.attr.translateX, R.attr.translateY};
    public static final int[] c = {R.attr.name, R.attr.fillColor, R.attr.pathData, R.attr.strokeColor, R.attr.strokeWidth, R.attr.trimPathStart, R.attr.trimPathEnd, R.attr.trimPathOffset, R.attr.strokeLineCap, R.attr.strokeLineJoin, R.attr.strokeMiterLimit, R.attr.strokeAlpha, R.attr.fillAlpha, R.attr.fillType};
    public static final int[] d = {R.attr.name, R.attr.pathData};
    public static final float[][] e = {new float[]{0.401288f, 0.650173f, -0.051461f}, new float[]{-0.250268f, 1.204414f, 0.045854f}, new float[]{-0.002079f, 0.048952f, 0.953127f}};
    public static final float[][] f = {new float[]{1.8620678f, -1.0112547f, 0.14918678f}, new float[]{0.38752654f, 0.62144744f, -0.00897398f}, new float[]{-0.0158415f, -0.03412294f, 1.0499644f}};
    public static final float[] g = {95.047f, 100.0f, 108.883f};
    public static final float[][] h = {new float[]{0.41233894f, 0.35762063f, 0.18051042f}, new float[]{0.2126f, 0.7152f, 0.0722f}, new float[]{0.01932141f, 0.11916382f, 0.9503448f}};
    public static final Object i = new Object();
    public static final xi0 j = new xi0(false);
    public static final ig2 k = new ig2(0.31006f, 0.31616f);
    public static final ig2 l = new ig2(0.34567f, 0.3585f);
    public static final ig2 m = new ig2(0.32168f, 0.33767f);
    public static final ig2 n = new ig2(0.31271f, 0.32902f);
    public static final float[] o = {0.964212f, 1.0f, 0.825188f};
    public static final bp p = bp.k;
    public static final long[] q = new long[0];

    public static nb D(int i2, float f2) {
        if ((i2 & 2) != 0) {
            f2 = 0.0f;
        }
        return new nb(d91.s, Float.valueOf(0.0f), new ob(f2), Long.MIN_VALUE, Long.MIN_VALUE, false);
    }

    public static final z5 E(String str) {
        Set setSingleton = Collections.singleton(str);
        setSingleton.getClass();
        return new z5(setSingleton);
    }

    public static final void F(zc0 zc0Var, z00 z00Var, uq uqVar, he0 he0Var, int i2) {
        Object obj;
        byte b2;
        Object obj2;
        he0Var.X(826668973);
        int i3 = i2 | (he0Var.h(zc0Var) ? 4 : 2) | (he0Var.f(z00Var) ? 32 : 16);
        byte b3 = 1;
        if (he0Var.O(i3 & 1, (i3 & 147) != 146)) {
            View view = (View) he0Var.j(r5.f);
            yz yzVar = (yz) he0Var.j(xs.h);
            mq0 mq0Var = (mq0) he0Var.j(xs.n);
            fe0 fe0VarF = sm.F(he0Var);
            d31 d31VarQ = u71.q(uqVar, he0Var);
            Object[] objArr = new Object[0];
            Object objL = he0Var.L();
            Object obj3 = fs.a;
            if (objL == obj3) {
                obj = objL;
                Object obj4 = q5.m;
                he0Var.g0(obj4);
                obj = obj4;
            }
            obj = objL;
            UUID uuid = (UUID) na1.p(Arrays.copyOf(objArr, 0), d91.q, (zc0) obj, he0Var, 3456);
            z00Var.getClass();
            boolean zD = he0Var.d(2) | he0Var.f(view) | he0Var.f(yzVar) | he0Var.f(null);
            Object objL2 = he0Var.L();
            if (zD || objL2 == obj3) {
                b10 b10Var = new b10(zc0Var, z00Var, view, mq0Var, yzVar, uuid);
                uq uqVar2 = new uq(-1338939603, true, new u(d31VarQ, b3));
                w00 w00Var = b10Var.m;
                w00Var.setParentCompositionContext(fe0VarF);
                w00Var.p.setValue(uqVar2);
                w00Var.t = true;
                w00Var.e();
                he0Var.g0(b10Var);
                objL2 = b10Var;
            }
            b10 b10Var2 = (b10) objL2;
            boolean zH = he0Var.h(b10Var2);
            Object objL3 = he0Var.L();
            if (zH || objL3 == obj3) {
                b2 = 0;
                Object h6Var = new h6(b10Var2, b2);
                he0Var.g0(h6Var);
                obj2 = h6Var;
            } else {
                b2 = 0;
                obj2 = objL3;
            }
            qk.c(b10Var2, (kd0) obj2, he0Var);
            int i4 = (he0Var.h(b10Var2) ? 1 : 0) | ((i3 & 14) == 4 ? (byte) 1 : b2) | ((i3 & 112) != 32 ? b2 : (byte) 1) | (he0Var.d(mq0Var.ordinal()) ? 1 : 0);
            Object objL4 = he0Var.L();
            Object obj5 = objL4;
            if (i4 != 0 || objL4 == obj3) {
                Object i6Var = new i6(b10Var2, zc0Var, z00Var, mq0Var);
                he0Var.g0(i6Var);
                obj5 = i6Var;
            }
            qk.j((zc0) obj5, he0Var);
        } else {
            he0Var.R();
        }
        el1 el1VarR = he0Var.r();
        if (el1VarR != null) {
            el1VarR.d = new j6(zc0Var, z00Var, uqVar, i2, (byte) 0);
        }
    }

    public static final void G(p01 p01Var, od0 od0Var, he0 he0Var, int i2) {
        he0Var.X(1090521195);
        int i3 = (he0Var.f(p01Var) ? 4 : 2) | i2 | (he0Var.h(od0Var) ? 32 : 16);
        byte b2 = 0;
        if (he0Var.O(i3 & 1, (i3 & 19) != 18)) {
            Object objL = he0Var.L();
            if (objL == fs.a) {
                objL = l6.b;
                he0Var.g0(objL);
            }
            cz0 cz0Var = (cz0) objL;
            int iHashCode = Long.hashCode(he0Var.T);
            xe1 xe1VarL = he0Var.l();
            p01 p01VarI = to1.I(he0Var, p01Var);
            zr.d.getClass();
            ws wsVar = yr.b;
            int i4 = (((((i3 << 3) & 112) | (((i3 >> 3) & 14) | 384)) << 6) & 896) | 6;
            he0Var.Z();
            if (he0Var.S) {
                he0Var.k(wsVar);
            } else {
                he0Var.j0();
            }
            dw1.z(yr.e, he0Var, cz0Var);
            dw1.z(yr.d, he0Var, xe1VarL);
            dw1.z(yr.f, he0Var, Integer.valueOf(iHashCode));
            dw1.w(he0Var, yr.g);
            dw1.z(yr.c, he0Var, p01VarI);
            od0Var.g(he0Var, Integer.valueOf((i4 >> 6) & 14));
            he0Var.p(true);
        } else {
            he0Var.R();
        }
        el1 el1VarR = he0Var.r();
        if (el1VarR != null) {
            el1VarR.d = new m6(p01Var, od0Var, i2, b2);
        }
    }

    public static final void H(uq uqVar, he0 he0Var, int i2) {
        he0Var.X(-709502251);
        byte b2 = 8;
        if (he0Var.O(i2 & 1, (i2 & 3) != 2)) {
            k40 k40Var = cq1.a;
            aq1 aq1Var = (aq1) he0Var.j(k40Var);
            zp1 zp1VarX = dw1.x(he0Var);
            Object[] objArr = {aq1Var};
            byte b3 = 11;
            c81 c81Var = new c81(new re((byte) 13), new h(aq1Var, zp1VarX, b3), b2);
            boolean zH = he0Var.h(aq1Var) | he0Var.h(zp1VarX);
            Object objL = he0Var.L();
            if (zH || objL == fs.a) {
                objL = new k9(aq1Var, zp1VarX, b3);
                he0Var.g0(objL);
            }
            pt0 pt0Var = (pt0) na1.q(objArr, c81Var, (zc0) objL, he0Var, 0);
            wi2.a(k40Var.a(pt0Var), tm0.R(-412824043, new jm(uqVar, pt0Var, (byte) 10), he0Var), he0Var, 56);
        } else {
            he0Var.R();
        }
        el1 el1VarR = he0Var.r();
        if (el1VarR != null) {
            el1VarR.d = new u7(uqVar, i2, b2);
        }
    }

    public static final void I(gh1 gh1Var, lj0 lj0Var, ua1 ua1Var, kj0 kj0Var, tj0 tj0Var, long j2) {
        float fIntBitsToFloat;
        ArrayList arrayList = tj0Var.b;
        long j3 = lj0Var.c;
        boolean z = lj0Var.d;
        float fIntBitsToFloat2 = Float.intBitsToFloat((int) (j3 >> 32));
        float fIntBitsToFloat3 = Float.intBitsToFloat((int) (lj0Var.c & 4294967295L));
        boolean z2 = lj0Var.h;
        if (!z2 && z) {
            tj0Var.a = 0;
            arrayList.clear();
        }
        if (!M(lj0Var) && (z2 || !z)) {
            if (arrayList.size() == 3) {
                int i2 = tj0Var.a;
                tj0Var.a = i2 + 1;
                arrayList.set(i2, lj0Var);
            } else {
                arrayList.add(lj0Var);
            }
            if (tj0Var.a == 3) {
                tj0Var.a = 0;
            }
            ArrayList arrayList2 = new ArrayList(arrayList.size());
            int size = arrayList.size();
            for (int i3 = 0; i3 < size; i3++) {
                arrayList2.add(Float.valueOf(Float.intBitsToFloat((int) (((lj0) arrayList.get(i3)).c >> 32))));
            }
            fIntBitsToFloat2 = (float) oo.d0(arrayList2);
            ArrayList arrayList3 = new ArrayList(arrayList.size());
            int size2 = arrayList.size();
            for (int i4 = 0; i4 < size2; i4++) {
                arrayList3.add(Float.valueOf(Float.intBitsToFloat((int) (((lj0) arrayList.get(i4)).c & 4294967295L))));
            }
            fIntBitsToFloat3 = (float) oo.d0(arrayList3);
        }
        long jFloatToRawIntBits = (((long) Float.floatToRawIntBits(fIntBitsToFloat2)) << 32) | (((long) Float.floatToRawIntBits(fIntBitsToFloat3)) & 4294967295L);
        if (ua1Var != null) {
            int i5 = kj0Var.a;
            if (i5 == 1) {
                fIntBitsToFloat = Float.intBitsToFloat((int) (jFloatToRawIntBits >> 32));
            } else if (i5 == 2) {
                fIntBitsToFloat = Float.intBitsToFloat((int) (jFloatToRawIntBits & 4294967295L));
            }
            jFloatToRawIntBits = ua1Var == ua1.g ? (((long) Float.floatToRawIntBits(fIntBitsToFloat)) << 32) | (((long) Float.floatToRawIntBits(0.0f)) & 4294967295L) : (((long) Float.floatToRawIntBits(0.0f)) << 32) | (((long) Float.floatToRawIntBits(fIntBitsToFloat)) & 4294967295L);
        }
        ((hz) gh1Var.g).a(lj0Var.b, x71.e(jFloatToRawIntBits, j2));
    }

    public static final j02 J(Decoder decoder) {
        decoder.getClass();
        j02 j02Var = decoder instanceof j02 ? (j02) decoder : null;
        if (j02Var != null) {
            return j02Var;
        }
        dk.p(bm1.a(decoder.getClass()), "This serializer can be used only with Json format.Expected Decoder to be JsonDecoder, got ");
        return null;
    }

    public static final void K(Encoder encoder) {
        encoder.getClass();
        if ((encoder instanceof k02 ? (k02) encoder : null) != null) {
            return;
        }
        dk.p(bm1.a(encoder.getClass()), "This serializer can be used only with Json format.Expected Encoder to be JsonEncoder, got ");
    }

    public static final int L(ox0 ox0Var, q3 q3Var) {
        ox0 ox0VarV0 = ox0Var.v0();
        if (ox0VarV0 == null) {
            kk0.b("Child of " + ox0Var + " cannot be null when calculating alignment line");
        }
        if (ox0Var.z0().a().containsKey(q3Var)) {
            Integer num = (Integer) ox0Var.z0().a().get(q3Var);
            if (num != null) {
                return num.intValue();
            }
        } else {
            int iF0 = ox0VarV0.f0(q3Var);
            if (iF0 != Integer.MIN_VALUE) {
                ox0VarV0.o = true;
                ox0Var.p = true;
                ox0Var.F0();
                ox0VarV0.o = false;
                ox0Var.p = false;
                return iF0 + ((int) (q3Var instanceof pg0 ? ox0VarV0.B0() & 4294967295L : ox0VarV0.B0() >> 32));
            }
        }
        return Integer.MIN_VALUE;
    }

    public static final boolean M(lj0 lj0Var) {
        return lj0Var.h && !lj0Var.d;
    }

    /* JADX WARN: Failed to clean up code after switch over string restore
    jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r0v0 int, still in use, count: 3, list:
  (r0v0 int) from 0x0007: SWITCH (r0v0 int)
 case -1811142716: goto B:118:0x0130
 case -1811142715: goto B:113:0x0123
 case -1811142714: goto B:108:0x0116
 case -1811142713: goto B:103:0x0109
 case -1811142712: goto B:98:0x00fc
 case -1811142711: goto B:93:0x00ef
 case -1811142710: goto B:88:0x00e2
 case -1811142709: goto B:83:0x00d5
 case -1811142708: goto B:78:0x00c8
 case -1811142707: goto B:73:0x00bb
 default: goto B:5:0x000a A[RegionRef:SW:4] (LINE:8)
  (r0v0 int) from 0x000a: SWITCH (r0v0 int)
 case -1811142685: goto B:68:0x00ae
 case -1811142684: goto B:63:0x00a1
 case -1811142683: goto B:58:0x0094
 default: goto B:6:0x000d A[RegionRef:SW:5] (LINE:11)
  (r0v0 int) from 0x000d: SWITCH (r0v0 int)
 case 80123371: goto B:53:0x0087
 case 80123372: goto B:48:0x007a
 case 80123373: goto B:43:0x006d
 case 80123374: goto B:38:0x0060
 case 80123375: goto B:33:0x0053
 case 80123376: goto B:28:0x0046
 case 80123377: goto B:23:0x0039
 case 80123378: goto B:18:0x002c
 case 80123379: goto B:13:0x001f
 case 80123380: goto B:8:0x0012
 default: goto B:331:? A[RegionRef:SW:6] (LINE:14)
    	at jadx.core.utils.InsnRemover.removeSsaVar(InsnRemover.java:164)
    	at jadx.core.utils.InsnRemover.unbindResult(InsnRemover.java:129)
    	at jadx.core.utils.InsnRemover.unbindInsn(InsnRemover.java:93)
    	at jadx.core.utils.InsnRemover.remove(InsnRemover.java:226)
    	at jadx.core.utils.InsnRemover.remove(InsnRemover.java:215)
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.replaceWithMergedSwitch(SwitchOverStringVisitor.java:355)
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.restoreSwitchOverString(SwitchOverStringVisitor.java:111)
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.visitRegion(SwitchOverStringVisitor.java:72)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:140)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterative(DepthRegionTraversal.java:47)
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.visit(SwitchOverStringVisitor.java:66)
     */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public static String N(String str) {
        switch (str) {
            case "kotlin.jvm.internal.DoubleCompanionObject":
                return "kotlin.Double.Companion";
            case "java.lang.Integer":
                return "kotlin.Int";
            case "java.lang.Cloneable":
                return "kotlin.Cloneable";
            case "java.lang.annotation.Annotation":
                return "kotlin.Annotation";
            case "java.lang.Comparable":
                return "kotlin.Comparable";
            case "java.util.Map":
                return "kotlin.collections.Map";
            case "java.util.Set":
                return "kotlin.collections.Set";
            case "double":
                return "kotlin.Double";
            case "kotlin.jvm.internal.ByteCompanionObject":
                return "kotlin.Byte.Companion";
            case "java.lang.CharSequence":
                return "kotlin.CharSequence";
            case "java.util.Collection":
                return "kotlin.collections.Collection";
            case "java.lang.Float":
                return "kotlin.Float";
            case "java.lang.Short":
                return "kotlin.Short";
            case "kotlin.jvm.internal.CharCompanionObject":
                return "kotlin.Char.Companion";
            case "kotlin.jvm.internal.LongCompanionObject":
                return "kotlin.Long.Companion";
            case "java.util.Map$Entry":
                return "kotlin.collections.Map.Entry";
            case "int":
                return "kotlin.Int";
            case "byte":
                return "kotlin.Byte";
            case "char":
                return "kotlin.Char";
            case "long":
                return "kotlin.Long";
            case "boolean":
                return "kotlin.Boolean";
            case "java.util.List":
                return "kotlin.collections.List";
            case "kotlin.jvm.internal.ShortCompanionObject":
                return "kotlin.Short.Companion";
            case "float":
                return "kotlin.Float";
            case "short":
                return "kotlin.Short";
            case "java.lang.Character":
                return "kotlin.Char";
            case "kotlin.jvm.internal.EnumCompanionObject":
                return "kotlin.Enum.Companion";
            case "java.lang.Boolean":
                return "kotlin.Boolean";
            case "java.lang.Byte":
                return "kotlin.Byte";
            case "java.lang.Enum":
                return "kotlin.Enum";
            case "java.lang.Long":
                return "kotlin.Long";
            case "kotlin.jvm.internal.FloatCompanionObject":
                return "kotlin.Float.Companion";
            case "java.util.Iterator":
                return "kotlin.collections.Iterator";
            case "java.util.ListIterator":
                return "kotlin.collections.ListIterator";
            case "kotlin.jvm.internal.StringCompanionObject":
                return "kotlin.String.Companion";
            case "java.lang.Double":
                return "kotlin.Double";
            case "java.lang.Number":
                return "kotlin.Number";
            case "java.lang.Object":
                return "kotlin.Any";
            case "java.lang.String":
                return "kotlin.String";
            case "java.lang.Iterable":
                return "kotlin.collections.Iterable";
            case "kotlin.jvm.internal.BooleanCompanionObject":
                return "kotlin.Boolean.Companion";
            case "java.lang.Throwable":
                return "kotlin.Throwable";
            case "kotlin.jvm.internal.IntCompanionObject":
                return "kotlin.Int.Companion";
            default:
                switch (str) {
                    case -1811142716:
                        if (str.equals("kotlin.jvm.functions.Function10")) {
                            return "kotlin.Function10";
                        }
                        return null;
                    case -1811142715:
                        if (str.equals("kotlin.jvm.functions.Function11")) {
                            return "kotlin.Function11";
                        }
                        return null;
                    case -1811142714:
                        if (str.equals("kotlin.jvm.functions.Function12")) {
                            return "kotlin.Function12";
                        }
                        return null;
                    case -1811142713:
                        if (str.equals("kotlin.jvm.functions.Function13")) {
                            return "kotlin.Function13";
                        }
                        return null;
                    case -1811142712:
                        if (str.equals("kotlin.jvm.functions.Function14")) {
                            return "kotlin.Function14";
                        }
                        return null;
                    case -1811142711:
                        if (str.equals("kotlin.jvm.functions.Function15")) {
                            return "kotlin.Function15";
                        }
                        return null;
                    case -1811142710:
                        if (str.equals("kotlin.jvm.functions.Function16")) {
                            return "kotlin.Function16";
                        }
                        return null;
                    case -1811142709:
                        if (str.equals("kotlin.jvm.functions.Function17")) {
                            return "kotlin.Function17";
                        }
                        return null;
                    case -1811142708:
                        if (str.equals("kotlin.jvm.functions.Function18")) {
                            return "kotlin.Function18";
                        }
                        return null;
                    case -1811142707:
                        if (str.equals("kotlin.jvm.functions.Function19")) {
                            return "kotlin.Function19";
                        }
                        return null;
                    default:
                        switch (str) {
                            case -1811142685:
                                if (str.equals("kotlin.jvm.functions.Function20")) {
                                    return "kotlin.Function20";
                                }
                                return null;
                            case -1811142684:
                                if (str.equals("kotlin.jvm.functions.Function21")) {
                                    return "kotlin.Function21";
                                }
                                return null;
                            case -1811142683:
                                if (str.equals("kotlin.jvm.functions.Function22")) {
                                    return "kotlin.Function22";
                                }
                                return null;
                            default:
                                switch (str) {
                                    case 80123371:
                                        if (str.equals("kotlin.jvm.functions.Function0")) {
                                            return "kotlin.Function0";
                                        }
                                        return null;
                                    case 80123372:
                                        if (str.equals("kotlin.jvm.functions.Function1")) {
                                            return "kotlin.Function1";
                                        }
                                        return null;
                                    case 80123373:
                                        if (str.equals("kotlin.jvm.functions.Function2")) {
                                            return "kotlin.Function2";
                                        }
                                        return null;
                                    case 80123374:
                                        if (str.equals("kotlin.jvm.functions.Function3")) {
                                            return "kotlin.Function3";
                                        }
                                        return null;
                                    case 80123375:
                                        if (str.equals("kotlin.jvm.functions.Function4")) {
                                            return "kotlin.Function4";
                                        }
                                        return null;
                                    case 80123376:
                                        if (str.equals("kotlin.jvm.functions.Function5")) {
                                            return "kotlin.Function5";
                                        }
                                        return null;
                                    case 80123377:
                                        if (str.equals("kotlin.jvm.functions.Function6")) {
                                            return "kotlin.Function6";
                                        }
                                        return null;
                                    case 80123378:
                                        if (str.equals("kotlin.jvm.functions.Function7")) {
                                            return "kotlin.Function7";
                                        }
                                        return null;
                                    case 80123379:
                                        if (str.equals("kotlin.jvm.functions.Function8")) {
                                            return "kotlin.Function8";
                                        }
                                        return null;
                                    case 80123380:
                                        if (str.equals("kotlin.jvm.functions.Function9")) {
                                            return "kotlin.Function9";
                                        }
                                        return null;
                                    default:
                                        return null;
                                }
                        }
                }
        }
    }

    public static final int O(long j2, long j3) {
        boolean zF0 = f0(j2);
        if (zF0 != f0(j3)) {
            return zF0 ? -1 : 1;
        }
        int iSignum = (int) Math.signum(Z(j2) - Z(j3));
        if (Math.min(Z(j2), Z(j3)) >= 0.0f && e0(j2) != e0(j3)) {
            return e0(j2) ? -1 : 1;
        }
        return iSignum;
    }

    public static final boolean P(rl1 rl1Var, float f2, float f3) {
        float f4 = rl1Var.a;
        if (f2 > rl1Var.c || f4 > f2) {
            return false;
        }
        return f3 <= rl1Var.d && rl1Var.b <= f3;
    }

    public static nb Q(nb nbVar, float f2) {
        float f3 = ((ob) nbVar.h).a;
        return new nb(nbVar.f, Float.valueOf(f2), new ob(f3), nbVar.i, nbVar.j, nbVar.k);
    }

    public static final t41 R(Context context) {
        context.getClass();
        t41 t41Var = new t41(context);
        e41 e41Var = t41Var.b;
        w51 w51Var = e41Var.s;
        w51Var.a(new jr(w51Var));
        w51 w51Var2 = e41Var.s;
        w51Var2.a(new lr());
        w51Var2.a(new y00());
        return t41Var;
    }

    public static boolean T(File file) {
        if (!file.isDirectory()) {
            file.delete();
            return true;
        }
        File[] fileArrListFiles = file.listFiles();
        if (fileArrListFiles == null) {
            return false;
        }
        boolean z = true;
        for (File file2 : fileArrListFiles) {
            z = T(file2) && z;
        }
        return z;
    }

    public static final t90 U(t90 t90Var) {
        t90 t90VarF = ((m90) ((b5) to1.R(t90Var)).getFocusOwner()).f();
        if (t90VarF == null || !t90VarF.s) {
            return null;
        }
        return t90VarF;
    }

    public static final rl1 V(t90 t90Var) {
        s61 s61Var;
        if (t90Var.s && (s61Var = t90Var.m) != null) {
            lq0 lq0VarA = qk.A(s61Var);
            if (!lq0VarA.B()) {
                lq0VarA = null;
            }
            if (lq0VarA != null) {
                return t90Var.H0(lq0VarA);
            }
        }
        return rl1.e;
    }

    public static xf0 W(SSLSession sSLSession) throws IOException {
        List listJ;
        List listJ2 = t50.f;
        String cipherSuite = sSLSession.getCipherSuite();
        if (cipherSuite == null) {
            dk.t("cipherSuite == null");
            return null;
        }
        if (cipherSuite.equals("TLS_NULL_WITH_NULL_NULL") ? true : cipherSuite.equals("SSL_NULL_WITH_NULL_NULL")) {
            dk.v("cipherSuite == ".concat(cipherSuite));
            return null;
        }
        qn qnVarG = qn.b.g(cipherSuite);
        String protocol = sSLSession.getProtocol();
        if (protocol == null) {
            dk.t("tlsVersion == null");
            return null;
        }
        if ("NONE".equals(protocol)) {
            dk.v("tlsVersion == NONE");
            return null;
        }
        k82 k82VarE = t61.e(protocol);
        try {
            Certificate[] peerCertificates = sSLSession.getPeerCertificates();
            listJ = peerCertificates != null ? cd2.j(Arrays.copyOf(peerCertificates, peerCertificates.length)) : listJ2;
        } catch (SSLPeerUnverifiedException unused) {
        }
        Certificate[] localCertificates = sSLSession.getLocalCertificates();
        if (localCertificates != null) {
            listJ2 = cd2.j(Arrays.copyOf(localCertificates, localCertificates.length));
        }
        return new xf0(k82VarE, qnVarG, listJ2, new g8(listJ, (byte) 5));
    }

    public static final t90 X(t90 t90Var) {
        boolean z = t90Var.f.s;
        if (z) {
            if (!z) {
                kk0.b("visitChildren called on an unattached node");
            }
            f31 f31Var = new f31(new o01[16]);
            o01 o01Var = t90Var.f;
            o01 o01Var2 = o01Var.k;
            if (o01Var2 == null) {
                to1.i(f31Var, o01Var);
            } else {
                f31Var.b(o01Var2);
            }
            while (true) {
                int i2 = f31Var.h;
                if (i2 == 0) {
                    break;
                }
                o01 o01VarM = (o01) f31Var.k(i2 - 1);
                if ((o01VarM.i & 1024) == 0) {
                    to1.i(f31Var, o01VarM);
                } else {
                    while (o01VarM != null) {
                        if ((o01VarM.h & 1024) != 0) {
                            f31 f31Var2 = null;
                            while (o01VarM != null) {
                                if (o01VarM instanceof t90) {
                                    t90 t90Var2 = (t90) o01VarM;
                                    if (t90Var2.f.s) {
                                        int iOrdinal = t90Var2.J0().ordinal();
                                        if (iOrdinal == 0 || iOrdinal == 1 || iOrdinal == 2) {
                                            return t90Var2;
                                        }
                                        if (iOrdinal != 3) {
                                            dk.n();
                                            return null;
                                        }
                                    }
                                } else if ((o01VarM.h & 1024) != 0 && (o01VarM instanceof oz)) {
                                    int i3 = 0;
                                    for (o01 o01Var3 = ((oz) o01VarM).u; o01Var3 != null; o01Var3 = o01Var3.k) {
                                        if ((o01Var3.h & 1024) != 0) {
                                            i3++;
                                            if (i3 == 1) {
                                                o01VarM = o01Var3;
                                            } else {
                                                if (f31Var2 == null) {
                                                    f31Var2 = new f31(new o01[16]);
                                                }
                                                if (o01VarM != null) {
                                                    f31Var2.b(o01VarM);
                                                    o01VarM = null;
                                                }
                                                f31Var2.b(o01Var3);
                                            }
                                        }
                                    }
                                    if (i3 == 1) {
                                    }
                                }
                                o01VarM = to1.M(f31Var2);
                            }
                            break;
                        }
                        o01VarM = o01VarM.k;
                    }
                }
            }
        }
        return null;
    }

    public static final String[] Y(tu tuVar) {
        tuVar.getClass();
        return (String[]) ((z5) tuVar).b.toArray(new String[0]);
    }

    public static final float Z(long j2) {
        return Float.intBitsToFloat((int) (j2 >> 32));
    }

    public static final String a0(Object obj) {
        return Integer.toHexString(System.identityHashCode(obj));
    }

    public static int b0(float f2) {
        if (f2 < 1.0f) {
            return -16777216;
        }
        if (f2 > 99.0f) {
            return -1;
        }
        float f3 = (f2 + 16.0f) / 116.0f;
        float f4 = f2 > 8.0f ? f3 * f3 * f3 : f2 / 903.2963f;
        float f5 = f3 * f3 * f3;
        boolean z = f5 > 0.008856452f;
        float f6 = z ? f5 : ((f3 * 116.0f) - 16.0f) / 903.2963f;
        if (!z) {
            f5 = ((f3 * 116.0f) - 16.0f) / 903.2963f;
        }
        float[] fArr = g;
        return ip.a(f6 * fArr[0], f4 * fArr[1], f5 * fArr[2]);
    }

    public static final boolean c0(t90 t90Var) {
        dr0 dr0Var;
        s61 s61Var;
        dr0 dr0Var2;
        s61 s61Var2 = t90Var.m;
        return (s61Var2 == null || (dr0Var = s61Var2.t) == null || !dr0Var.I() || (s61Var = t90Var.m) == null || (dr0Var2 = s61Var.t) == null || !dr0Var2.H()) ? false : true;
    }

    public static boolean d0(String str) {
        return ("Connection".equalsIgnoreCase(str) || "Keep-Alive".equalsIgnoreCase(str) || "Proxy-Authenticate".equalsIgnoreCase(str) || "Proxy-Authorization".equalsIgnoreCase(str) || "TE".equalsIgnoreCase(str) || "Trailers".equalsIgnoreCase(str) || "Transfer-Encoding".equalsIgnoreCase(str) || "Upgrade".equalsIgnoreCase(str)) ? false : true;
    }

    public static final boolean e0(long j2) {
        return (j2 & 2) != 0;
    }

    public static final boolean f0(long j2) {
        return (j2 & 1) != 0;
    }

    public static final p01 g0(p01 p01Var, fp0 fp0Var, ss0 ss0Var, ua1 ua1Var, boolean z) {
        return p01Var.c(new ts0(fp0Var, ss0Var, ua1Var, z));
    }

    public static float h0(int i2) {
        float f2 = i2 / 255.0f;
        return (f2 <= 0.04045f ? f2 / 12.92f : (float) Math.pow((f2 + 0.055f) / 1.055f, 2.4000000953674316d)) * 100.0f;
    }

    public static p01 i0(p01 p01Var, fc1 fc1Var, ii iiVar) {
        return p01Var.c(new gc1(fc1Var, iiVar));
    }

    public static final long j0(lj0 lj0Var, ua1 ua1Var, kj0 kj0Var) {
        float fIntBitsToFloat;
        long jFloatToRawIntBits;
        long j2;
        if (ua1Var == null) {
            return lj0Var.c;
        }
        int i2 = kj0Var.a;
        if (i2 == 1) {
            fIntBitsToFloat = Float.intBitsToFloat((int) (lj0Var.c >> 32));
        } else {
            if (i2 != 2) {
                return lj0Var.c;
            }
            fIntBitsToFloat = Float.intBitsToFloat((int) (lj0Var.c & 4294967295L));
        }
        if (ua1Var == ua1.g) {
            long jFloatToRawIntBits2 = Float.floatToRawIntBits(fIntBitsToFloat);
            jFloatToRawIntBits = Float.floatToRawIntBits(0.0f);
            j2 = jFloatToRawIntBits2 << 32;
        } else {
            long jFloatToRawIntBits3 = Float.floatToRawIntBits(0.0f);
            jFloatToRawIntBits = Float.floatToRawIntBits(fIntBitsToFloat);
            j2 = jFloatToRawIntBits3 << 32;
        }
        return j2 | (4294967295L & jFloatToRawIntBits);
    }

    public static final long k0(lj0 lj0Var, ua1 ua1Var, kj0 kj0Var) {
        float fIntBitsToFloat;
        long j2 = lj0Var.g;
        if (ua1Var == null) {
            return j2;
        }
        int i2 = kj0Var.a;
        if (i2 == 1) {
            fIntBitsToFloat = Float.intBitsToFloat((int) (j2 >> 32));
        } else {
            if (i2 != 2) {
                return j2;
            }
            fIntBitsToFloat = Float.intBitsToFloat((int) (j2 & 4294967295L));
        }
        if (ua1Var == ua1.g) {
            return (((long) Float.floatToRawIntBits(fIntBitsToFloat)) << 32) | (((long) Float.floatToRawIntBits(0.0f)) & 4294967295L);
        }
        return (((long) Float.floatToRawIntBits(fIntBitsToFloat)) & 4294967295L) | (Float.floatToRawIntBits(0.0f) << 32);
    }

    public static f01 l0(MappedByteBuffer mappedByteBuffer) throws IOException {
        long j2;
        ByteBuffer byteBufferDuplicate = mappedByteBuffer.duplicate();
        byteBufferDuplicate.order(ByteOrder.BIG_ENDIAN);
        byteBufferDuplicate.position(byteBufferDuplicate.position() + 4);
        int i2 = byteBufferDuplicate.getShort() & 65535;
        if (i2 > 100) {
            dk.v("Cannot read metadata.");
            return null;
        }
        byteBufferDuplicate.position(byteBufferDuplicate.position() + 6);
        int i3 = 0;
        while (true) {
            if (i3 >= i2) {
                j2 = -1;
                break;
            }
            int i4 = byteBufferDuplicate.getInt();
            byteBufferDuplicate.position(byteBufferDuplicate.position() + 4);
            j2 = ((long) byteBufferDuplicate.getInt()) & 4294967295L;
            byteBufferDuplicate.position(byteBufferDuplicate.position() + 4);
            if (1835365473 == i4) {
                break;
            }
            i3++;
        }
        if (j2 != -1) {
            byteBufferDuplicate.position(byteBufferDuplicate.position() + ((int) (j2 - ((long) byteBufferDuplicate.position()))));
            byteBufferDuplicate.position(byteBufferDuplicate.position() + 12);
            long j3 = ((long) byteBufferDuplicate.getInt()) & 4294967295L;
            for (int i5 = 0; i5 < j3; i5++) {
                int i6 = byteBufferDuplicate.getInt();
                long j4 = ((long) byteBufferDuplicate.getInt()) & 4294967295L;
                byteBufferDuplicate.getInt();
                if (1164798569 == i6 || 1701669481 == i6) {
                    byteBufferDuplicate.position((int) (j4 + j2));
                    f01 f01Var = new f01();
                    byteBufferDuplicate.order(ByteOrder.LITTLE_ENDIAN);
                    int iPosition = byteBufferDuplicate.position() + byteBufferDuplicate.getInt(byteBufferDuplicate.position());
                    f01Var.i = byteBufferDuplicate;
                    f01Var.f = iPosition;
                    int i7 = iPosition - byteBufferDuplicate.getInt(iPosition);
                    f01Var.g = i7;
                    f01Var.h = ((ByteBuffer) f01Var.i).getShort(i7);
                    return f01Var;
                }
            }
        }
        dk.v("Cannot read metadata.");
        return null;
    }

    public static final Object m0(Object obj) {
        return obj instanceof zp ? oa1.a(((zp) obj).a) : obj;
    }

    public static void n0(EditorInfo editorInfo, CharSequence charSequence) {
        int i2 = Build.VERSION.SDK_INT;
        if (i2 >= 30) {
            j1.g(editorInfo, charSequence);
            return;
        }
        charSequence.getClass();
        if (i2 >= 30) {
            j1.g(editorInfo, charSequence);
            return;
        }
        int i3 = editorInfo.initialSelStart;
        int i4 = editorInfo.initialSelEnd;
        int i5 = i3 > i4 ? i4 : i3;
        if (i3 <= i4) {
            i3 = i4;
        }
        int length = charSequence.length();
        if (i5 < 0 || i3 > length) {
            o0(editorInfo, null, 0, 0);
            return;
        }
        int i6 = editorInfo.inputType & 4095;
        if (i6 == 129 || i6 == 225 || i6 == 18) {
            o0(editorInfo, null, 0, 0);
            return;
        }
        if (length <= 2048) {
            o0(editorInfo, charSequence, i5, i3);
            return;
        }
        int i7 = i3 - i5;
        int i8 = i7 > 1024 ? 0 : i7;
        int i9 = 2048 - i8;
        int iMin = Math.min(charSequence.length() - i3, i9 - Math.min(i5, (int) (((double) i9) * 0.8d)));
        int iMin2 = Math.min(i5, i9 - iMin);
        int i10 = i5 - iMin2;
        if (Character.isLowSurrogate(charSequence.charAt(i10))) {
            i10++;
            iMin2--;
        }
        if (Character.isHighSurrogate(charSequence.charAt((i3 + iMin) - 1))) {
            iMin--;
        }
        int i11 = iMin2 + i8;
        o0(editorInfo, i8 != i7 ? TextUtils.concat(charSequence.subSequence(i10, i10 + iMin2), charSequence.subSequence(i3, iMin + i3)) : charSequence.subSequence(i10, i11 + iMin + i10), iMin2, i11);
    }

    public static void o0(EditorInfo editorInfo, CharSequence charSequence, int i2, int i3) {
        if (editorInfo.extras == null) {
            editorInfo.extras = new Bundle();
        }
        editorInfo.extras.putCharSequence("androidx.core.view.inputmethod.EditorInfoCompat.CONTENT_SURROUNDING_TEXT", charSequence != null ? new SpannableStringBuilder(charSequence) : null);
        editorInfo.extras.putInt("androidx.core.view.inputmethod.EditorInfoCompat.CONTENT_SELECTION_HEAD", i2);
        editorInfo.extras.putInt("androidx.core.view.inputmethod.EditorInfoCompat.CONTENT_SELECTION_END", i3);
    }

    /* JADX WARN: Failed to clean up code after switch over string restore
    jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r0v0 int, still in use, count: 3, list:
  (r0v0 int) from 0x0007: SWITCH (r0v0 int)
 case -1811142716: goto B:118:0x0130
 case -1811142715: goto B:113:0x0123
 case -1811142714: goto B:108:0x0116
 case -1811142713: goto B:103:0x0109
 case -1811142712: goto B:98:0x00fc
 case -1811142711: goto B:93:0x00ef
 case -1811142710: goto B:88:0x00e2
 case -1811142709: goto B:83:0x00d5
 case -1811142708: goto B:78:0x00c8
 case -1811142707: goto B:73:0x00bb
 default: goto B:5:0x000a A[RegionRef:SW:4] (LINE:8)
  (r0v0 int) from 0x000a: SWITCH (r0v0 int)
 case -1811142685: goto B:68:0x00ae
 case -1811142684: goto B:63:0x00a1
 case -1811142683: goto B:58:0x0094
 default: goto B:6:0x000d A[RegionRef:SW:5] (LINE:11)
  (r0v0 int) from 0x000d: SWITCH (r0v0 int)
 case 80123371: goto B:53:0x0087
 case 80123372: goto B:48:0x007a
 case 80123373: goto B:43:0x006d
 case 80123374: goto B:38:0x0060
 case 80123375: goto B:33:0x0053
 case 80123376: goto B:28:0x0046
 case 80123377: goto B:23:0x0039
 case 80123378: goto B:18:0x002c
 case 80123379: goto B:13:0x001f
 case 80123380: goto B:8:0x0012
 default: goto B:313:? A[RegionRef:SW:6] (LINE:14)
    	at jadx.core.utils.InsnRemover.removeSsaVar(InsnRemover.java:164)
    	at jadx.core.utils.InsnRemover.unbindResult(InsnRemover.java:129)
    	at jadx.core.utils.InsnRemover.unbindInsn(InsnRemover.java:93)
    	at jadx.core.utils.InsnRemover.remove(InsnRemover.java:226)
    	at jadx.core.utils.InsnRemover.remove(InsnRemover.java:215)
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.replaceWithMergedSwitch(SwitchOverStringVisitor.java:355)
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.restoreSwitchOverString(SwitchOverStringVisitor.java:111)
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.visitRegion(SwitchOverStringVisitor.java:72)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:140)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterative(DepthRegionTraversal.java:47)
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.visit(SwitchOverStringVisitor.java:66)
     */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public static String p0(String str) {
        switch (str) {
            case "kotlin.jvm.internal.DoubleCompanionObject":
                return "Companion";
            case "java.lang.Integer":
                return "Int";
            case "java.lang.Cloneable":
                return "Cloneable";
            case "java.lang.annotation.Annotation":
                return "Annotation";
            case "java.lang.Comparable":
                return "Comparable";
            case "java.util.Map":
                return "Map";
            case "java.util.Set":
                return "Set";
            case "double":
                return "Double";
            case "kotlin.jvm.internal.ByteCompanionObject":
                return "Companion";
            case "java.lang.CharSequence":
                return "CharSequence";
            case "java.util.Collection":
                return "Collection";
            case "java.lang.Float":
                return "Float";
            case "java.lang.Short":
                return "Short";
            case "kotlin.jvm.internal.CharCompanionObject":
                return "Companion";
            case "kotlin.jvm.internal.LongCompanionObject":
                return "Companion";
            case "java.util.Map$Entry":
                return "Entry";
            case "int":
                return "Int";
            case "byte":
                return "Byte";
            case "char":
                return "Char";
            case "long":
                return "Long";
            case "boolean":
                return "Boolean";
            case "java.util.List":
                return "List";
            case "kotlin.jvm.internal.ShortCompanionObject":
                return "Companion";
            case "float":
                return "Float";
            case "short":
                return "Short";
            case "java.lang.Character":
                return "Char";
            case "kotlin.jvm.internal.EnumCompanionObject":
                return "Companion";
            case "java.lang.Boolean":
                return "Boolean";
            case "java.lang.Byte":
                return "Byte";
            case "java.lang.Enum":
                return "Enum";
            case "java.lang.Long":
                return "Long";
            case "kotlin.jvm.internal.FloatCompanionObject":
                return "Companion";
            case "java.util.Iterator":
                return "Iterator";
            case "java.util.ListIterator":
                return "ListIterator";
            case "kotlin.jvm.internal.StringCompanionObject":
                return "Companion";
            case "java.lang.Double":
                return "Double";
            case "java.lang.Number":
                return "Number";
            case "java.lang.Object":
                return "Any";
            case "java.lang.String":
                return "String";
            case "java.lang.Iterable":
                return "Iterable";
            case "kotlin.jvm.internal.BooleanCompanionObject":
                return "Companion";
            case "java.lang.Throwable":
                return "Throwable";
            case "kotlin.jvm.internal.IntCompanionObject":
                return "Companion";
            default:
                switch (str) {
                    case -1811142716:
                        if (str.equals("kotlin.jvm.functions.Function10")) {
                            return "Function10";
                        }
                        return null;
                    case -1811142715:
                        if (str.equals("kotlin.jvm.functions.Function11")) {
                            return "Function11";
                        }
                        return null;
                    case -1811142714:
                        if (str.equals("kotlin.jvm.functions.Function12")) {
                            return "Function12";
                        }
                        return null;
                    case -1811142713:
                        if (str.equals("kotlin.jvm.functions.Function13")) {
                            return "Function13";
                        }
                        return null;
                    case -1811142712:
                        if (str.equals("kotlin.jvm.functions.Function14")) {
                            return "Function14";
                        }
                        return null;
                    case -1811142711:
                        if (str.equals("kotlin.jvm.functions.Function15")) {
                            return "Function15";
                        }
                        return null;
                    case -1811142710:
                        if (str.equals("kotlin.jvm.functions.Function16")) {
                            return "Function16";
                        }
                        return null;
                    case -1811142709:
                        if (str.equals("kotlin.jvm.functions.Function17")) {
                            return "Function17";
                        }
                        return null;
                    case -1811142708:
                        if (str.equals("kotlin.jvm.functions.Function18")) {
                            return "Function18";
                        }
                        return null;
                    case -1811142707:
                        if (str.equals("kotlin.jvm.functions.Function19")) {
                            return "Function19";
                        }
                        return null;
                    default:
                        switch (str) {
                            case -1811142685:
                                if (str.equals("kotlin.jvm.functions.Function20")) {
                                    return "Function20";
                                }
                                return null;
                            case -1811142684:
                                if (str.equals("kotlin.jvm.functions.Function21")) {
                                    return "Function21";
                                }
                                return null;
                            case -1811142683:
                                if (str.equals("kotlin.jvm.functions.Function22")) {
                                    return "Function22";
                                }
                                return null;
                            default:
                                switch (str) {
                                    case 80123371:
                                        if (str.equals("kotlin.jvm.functions.Function0")) {
                                            return "Function0";
                                        }
                                        return null;
                                    case 80123372:
                                        if (str.equals("kotlin.jvm.functions.Function1")) {
                                            return "Function1";
                                        }
                                        return null;
                                    case 80123373:
                                        if (str.equals("kotlin.jvm.functions.Function2")) {
                                            return "Function2";
                                        }
                                        return null;
                                    case 80123374:
                                        if (str.equals("kotlin.jvm.functions.Function3")) {
                                            return "Function3";
                                        }
                                        return null;
                                    case 80123375:
                                        if (str.equals("kotlin.jvm.functions.Function4")) {
                                            return "Function4";
                                        }
                                        return null;
                                    case 80123376:
                                        if (str.equals("kotlin.jvm.functions.Function5")) {
                                            return "Function5";
                                        }
                                        return null;
                                    case 80123377:
                                        if (str.equals("kotlin.jvm.functions.Function6")) {
                                            return "Function6";
                                        }
                                        return null;
                                    case 80123378:
                                        if (str.equals("kotlin.jvm.functions.Function7")) {
                                            return "Function7";
                                        }
                                        return null;
                                    case 80123379:
                                        if (str.equals("kotlin.jvm.functions.Function8")) {
                                            return "Function8";
                                        }
                                        return null;
                                    case 80123380:
                                        if (str.equals("kotlin.jvm.functions.Function9")) {
                                            return "Function9";
                                        }
                                        return null;
                                    default:
                                        return null;
                                }
                        }
                }
        }
    }

    public static nn1 q0(nn1 nn1Var) {
        if ((nn1Var != null ? nn1Var.l : null) == null) {
            return nn1Var;
        }
        ln1 ln1VarK = nn1Var.k();
        ln1VarK.g = null;
        return ln1VarK.a();
    }

    public static final p01 r0(p01 p01Var, c81 c81Var, t52 t52Var, u52 u52Var, lv lvVar) {
        return p01Var.c(new p42(c81Var, t52Var, u52Var, lvVar));
    }

    public static final String s0(gv gvVar) {
        Object rn1Var;
        if (gvVar instanceof g10) {
            return ((g10) gvVar).toString();
        }
        try {
            rn1Var = gvVar + '@' + a0(gvVar);
        } catch (Throwable th) {
            rn1Var = new rn1(th);
        }
        if (sn1.a(rn1Var) != null) {
            rn1Var = gvVar.getClass().getName() + '@' + a0(gvVar);
        }
        return (String) rn1Var;
    }

    public static float t0() {
        return ((float) Math.pow(0.5689655172413793d, 3.0d)) * 100.0f;
    }

    @Override // kotlinx.serialization.encoding.Decoder
    public String A() {
        S();
        throw null;
    }

    @Override // kotlinx.serialization.encoding.Decoder
    public float B() {
        S();
        throw null;
    }

    @Override // kotlinx.serialization.encoding.Decoder
    public double C() {
        S();
        throw null;
    }

    public void S() {
        throw new wv1(bm1.a(getClass()) + " can't retrieve untyped values");
    }

    @Override // kotlinx.serialization.encoding.Decoder
    public ls a(SerialDescriptor serialDescriptor) {
        serialDescriptor.getClass();
        return this;
    }

    public void b(SerialDescriptor serialDescriptor) {
        serialDescriptor.getClass();
    }

    @Override // kotlinx.serialization.encoding.Decoder
    public abstract long d();

    @Override // defpackage.ls
    public Decoder e(cj1 cj1Var, int i2) {
        return o(cj1Var.i(i2));
    }

    @Override // kotlinx.serialization.encoding.Decoder
    public boolean f() {
        S();
        throw null;
    }

    @Override // defpackage.ls
    public String g(SerialDescriptor serialDescriptor, int i2) {
        serialDescriptor.getClass();
        return A();
    }

    @Override // kotlinx.serialization.encoding.Decoder
    public boolean h() {
        return true;
    }

    @Override // kotlinx.serialization.encoding.Decoder
    public char i() {
        S();
        throw null;
    }

    @Override // kotlinx.serialization.encoding.Decoder
    public int j(SerialDescriptor serialDescriptor) {
        serialDescriptor.getClass();
        S();
        throw null;
    }

    @Override // defpackage.ls
    public double m(cj1 cj1Var, int i2) {
        return C();
    }

    @Override // defpackage.ls
    public char n(cj1 cj1Var, int i2) {
        return i();
    }

    @Override // kotlinx.serialization.encoding.Decoder
    public Decoder o(SerialDescriptor serialDescriptor) {
        serialDescriptor.getClass();
        return this;
    }

    @Override // defpackage.ls
    public long p(cj1 cj1Var, int i2) {
        return d();
    }

    @Override // defpackage.ls
    public float q(cj1 cj1Var, int i2) {
        return B();
    }

    public Object s(SerialDescriptor serialDescriptor, int i2, KSerializer kSerializer, Object obj) {
        serialDescriptor.getClass();
        kSerializer.getClass();
        return l(kSerializer);
    }

    @Override // defpackage.ls
    public byte t(cj1 cj1Var, int i2) {
        return y();
    }

    @Override // kotlinx.serialization.encoding.Decoder
    public abstract int u();

    @Override // defpackage.ls
    public short v(cj1 cj1Var, int i2) {
        return z();
    }

    @Override // defpackage.ls
    public int w(SerialDescriptor serialDescriptor, int i2) {
        serialDescriptor.getClass();
        return u();
    }

    @Override // defpackage.ls
    public boolean x(cj1 cj1Var, int i2) {
        return f();
    }

    @Override // kotlinx.serialization.encoding.Decoder
    public abstract byte y();

    @Override // kotlinx.serialization.encoding.Decoder
    public abstract short z();
}
