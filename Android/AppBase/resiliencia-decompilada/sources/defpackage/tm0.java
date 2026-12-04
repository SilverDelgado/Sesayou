package defpackage;

import android.app.KeyguardManager;
import android.content.Context;
import android.content.SharedPreferences;
import android.hardware.biometrics.BiometricManager;
import android.os.Build;
import android.os.Handler;
import android.text.TextUtils;
import android.util.Base64;
import android.util.Log;
import android.view.inputmethod.HandwritingGesture;
import es.uma.seguridad.appbase.MainActivity;
import es.uma.seguridad.appbase.R;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;
import java.util.concurrent.Executor;
import javax.crypto.Cipher;
import javax.crypto.spec.GCMParameterSpec;
import sun.misc.Unsafe;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public abstract class tm0 {
    public static final l50 n;
    public static final l50 o;
    public static final l50 p;
    public static final ob a = new ob(Float.POSITIVE_INFINITY);
    public static final pb b = new pb(Float.POSITIVE_INFINITY, Float.POSITIVE_INFINITY);
    public static final qb c = new qb(Float.POSITIVE_INFINITY, Float.POSITIVE_INFINITY, Float.POSITIVE_INFINITY);
    public static final rb d = new rb(Float.POSITIVE_INFINITY, Float.POSITIVE_INFINITY, Float.POSITIVE_INFINITY, Float.POSITIVE_INFINITY);
    public static final ob e = new ob(Float.NEGATIVE_INFINITY);
    public static final pb f = new pb(Float.NEGATIVE_INFINITY, Float.NEGATIVE_INFINITY);
    public static final qb g = new qb(Float.NEGATIVE_INFINITY, Float.NEGATIVE_INFINITY, Float.NEGATIVE_INFINITY);
    public static final rb h = new rb(Float.NEGATIVE_INFINITY, Float.NEGATIVE_INFINITY, Float.NEGATIVE_INFINITY, Float.NEGATIVE_INFINITY);
    public static final float[][] i = {new float[]{0.401288f, 0.650173f, -0.051461f}, new float[]{-0.250268f, 1.204414f, 0.045854f}, new float[]{-0.002079f, 0.048952f, 0.953127f}};
    public static final float[][] j = {new float[]{1.8620678f, -1.0112547f, 0.14918678f}, new float[]{0.38752654f, 0.62144744f, -0.00897398f}, new float[]{-0.0158415f, -0.03412294f, 1.0499644f}};
    public static final float[] k = {95.047f, 100.0f, 108.883f};
    public static final double[][] l = {new double[]{0.41233895d, 0.35762064d, 0.18051042d}, new double[]{0.2126d, 0.7152d, 0.0722d}, new double[]{0.01932141d, 0.11916382d, 0.95034478d}};
    public static final double[][] m = {new double[]{3.2413774792388685d, -1.5376652402851851d, -0.49885366846268053d}, new double[]{-0.9691452513005321d, 1.8758853451067872d, 0.04156585616912061d}, new double[]{0.05562093689691305d, -0.20395524564742123d, 1.0571799111220335d}};
    public static final int[] q = {1, 10, 100, 1000, 10000, 100000, 1000000, 10000000, 100000000, 1000000000};
    public static final int[] r = {1, 2, 4, 5, 7, 8, 10, 11, 13, 14};
    public static final int[] s = {3, 6};
    public static final int[] t = {1, 2, 4, 5, 7, 8};
    public static final StackTraceElement[] u = new StackTraceElement[0];
    public static final Object v = new Object();
    public static final j8 w = new j8(1022);

    static {
        byte b2 = 1;
        n = new l50("CLOSED", b2);
        o = new l50("REMOVED_TASK", b2);
        p = new l50("CLOSED_EMPTY", b2);
    }

    public static final int A(py1 py1Var) {
        b02 b02Var = py1Var.f;
        b02Var.getClass();
        return ((b02) dy1.f(b02Var)).e;
    }

    public static int B(float f2) {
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
        float[] fArr = k;
        return ip.a(f6 * fArr[0], f4 * fArr[1], f5 * fArr[2]);
    }

    public static final void C(oc ocVar, String str) {
        ocVar.l(ocVar.b - 1, "Trailing comma before the end of JSON ".concat(str), "Trailing commas are non-complaint JSON and not allowed by default. Use 'allowTrailingComma = true' in 'Json {}' builder to support them.");
        throw null;
    }

    public static final void D(uq0 uq0Var) {
        to1.Q(uq0Var).E();
    }

    public static final p01 E(p01 p01Var, n7 n7Var, bu0 bu0Var, a62 a62Var) {
        return p01Var.c(new ut0(n7Var, bu0Var, a62Var));
    }

    public static float F(int i2) {
        float f2 = i2 / 255.0f;
        return (f2 <= 0.04045f ? f2 / 12.92f : (float) Math.pow((f2 + 0.055f) / 1.055f, 2.4000000953674316d)) * 100.0f;
    }

    public static final CharSequence G(int i2, CharSequence charSequence) {
        charSequence.getClass();
        if (charSequence.length() >= 200) {
            if (i2 != -1) {
                int i3 = i2 - 30;
                int i4 = i2 + 30;
                String str = i3 <= 0 ? "" : ".....";
                String str2 = i4 >= charSequence.length() ? "" : ".....";
                StringBuilder sb = new StringBuilder(str);
                if (i3 < 0) {
                    i3 = 0;
                }
                int length = charSequence.length();
                if (i4 > length) {
                    i4 = length;
                }
                sb.append(charSequence.subSequence(i3, i4).toString());
                sb.append(str2);
                return sb.toString();
            }
            int length2 = charSequence.length() - 60;
            if (length2 > 0) {
                return "....." + charSequence.subSequence(length2, charSequence.length()).toString();
            }
        }
        return charSequence;
    }

    public static final boolean H(py1 py1Var, kd0 kd0Var) {
        int i2;
        h0 h0Var;
        Object objK;
        ux1 ux1VarH;
        boolean zI;
        do {
            synchronized (v) {
                b02 b02Var = py1Var.f;
                b02Var.getClass();
                b02 b02Var2 = (b02) dy1.f(b02Var);
                i2 = b02Var2.d;
                h0Var = b02Var2.c;
            }
            h0Var.getClass();
            if1 if1VarE = h0Var.e();
            objK = kd0Var.k(if1VarE);
            h0 h0VarC = if1VarE.c();
            if (sm.d(h0VarC, h0Var)) {
                break;
            }
            b02 b02Var3 = py1Var.f;
            b02Var3.getClass();
            synchronized (dy1.c) {
                ux1VarH = dy1.h();
                zI = i((b02) dy1.w(b02Var3, py1Var, ux1VarH), i2, h0VarC, true);
            }
            dy1.l(ux1VarH, py1Var);
        } while (!zI);
        return ((Boolean) objK).booleanValue();
    }

    public static final String I(Number number, String str) {
        StringBuilder sb = new StringBuilder("Unexpected special floating-point value ");
        sb.append(number);
        return hz1.p(sb, str != null ? hz1.m(" with key ", str, ". ") : ". ", "By default, non-finite floating point values are prohibited because they do not conform JSON specification.");
    }

    public static final ci L(String str, String str2, int i2, kd0 kd0Var) {
        char cCharAt = str.charAt(i2);
        if (((Boolean) kd0Var.k(Character.valueOf(cCharAt))).booleanValue()) {
            return null;
        }
        return M(str, "Expected " + str2 + ", but got '" + cCharAt + "' at position " + i2);
    }

    public static final ci M(String str, String str2) {
        return new ci(str2 + " when parsing an Instant from \"" + U(str, 64) + '\"', str);
    }

    public static final int N(String str, int i2) {
        return (str.charAt(i2 + 1) - '0') + ((str.charAt(i2) - '0') * 10);
    }

    public static final void O(MainActivity mainActivity, String str, String str2, Cipher cipher, kd0 kd0Var, kd0 kd0Var2) {
        int i2 = Build.VERSION.SDK_INT;
        Executor executorF = i2 >= 28 ? vu.f(mainActivity) : new q7(new Handler(mainActivity.getMainLooper()), (byte) 3);
        executorF.getClass();
        ek1 ek1Var = new ek1(kd0Var2, kd0Var);
        dc0 dc0Var = ((qb0) mainActivity.z.g).I;
        kf2 kf2VarF = mainActivity.f();
        if2 if2VarJ = t61.j(mainActivity);
        yw ywVarI = t61.i(mainActivity);
        if2VarJ.getClass();
        ywVarI.getClass();
        a4 a4Var = new a4(kf2VarF, if2VarJ, ywVarI);
        tn tnVarA = bm1.a(gi.class);
        String strB = tnVarA.b();
        if (strB == null) {
            dk.i("Local and anonymous classes can not be ViewModels");
            return;
        }
        gi giVar = (gi) a4Var.w(tnVarA, "androidx.lifecycle.ViewModelProvider.DefaultKey:".concat(strB));
        giVar.b = executorF;
        giVar.c = ek1Var;
        if (TextUtils.isEmpty(str)) {
            dk.i("Title must be set and non-empty.");
            return;
        }
        int iA = 0;
        if (!wa2.w(0)) {
            StringBuilder sbQ = hz1.q(i2, "Authenticator combination is unsupported on API ", ": ");
            sbQ.append(String.valueOf(0));
            throw new IllegalArgumentException(sbQ.toString());
        }
        if (TextUtils.isEmpty("Cancelar")) {
            dk.i("Negative text must be set and non-empty.");
            return;
        }
        TextUtils.isEmpty("Cancelar");
        ci ciVar = new ci(str, str2);
        a4 a4Var2 = new a4(cipher);
        int iQ = wa2.q(ciVar, a4Var2);
        if ((iQ & 255) == 255) {
            dk.i("Crypto-based authentication is not supported for Class 2 (Weak) biometrics.");
            return;
        }
        if (i2 < 30 && wa2.u(iQ)) {
            dk.i("Crypto-based authentication is not supported for device credential prior to API 30.");
            return;
        }
        if (dc0Var.O()) {
            Log.e("BiometricPromptCompat", "Unable to start authentication. Called after onSaveInstanceState().");
            return;
        }
        yh yhVar = (yh) dc0Var.C("androidx.biometric.BiometricFragment");
        if (yhVar == null) {
            yhVar = new yh();
            pg pgVar = new pg(dc0Var);
            pgVar.f(0, yhVar, "androidx.biometric.BiometricFragment");
            pgVar.e(true, true);
            dc0Var.z(true);
            dc0Var.D();
        }
        MainActivity mainActivityH = yhVar.h();
        if (mainActivityH == null) {
            Log.e("BiometricFragment", "Not launching prompt. Client activity was null.");
            return;
        }
        yhVar.a0.d = ciVar;
        wa2.q(ciVar, a4Var2);
        yhVar.a0.e = a4Var2;
        boolean zK = yhVar.K();
        gi giVar2 = yhVar.a0;
        if (zK) {
            giVar2.i = yhVar.m(R.string.confirm_device_credential_password);
        } else {
            giVar2.i = null;
        }
        if (yhVar.K()) {
            Context applicationContext = mainActivityH.getApplicationContext();
            int i3 = Build.VERSION.SDK_INT;
            BiometricManager biometricManagerB = i3 >= 29 ? zh.b(applicationContext) : null;
            wg wgVar = i3 <= 29 ? new wg((byte) 18) : null;
            if (i2 >= 30) {
                if (biometricManagerB == null) {
                    Log.e("BiometricManager", "Failure in canAuthenticate(). BiometricManager was null.");
                    iA = 1;
                } else {
                    iA = ai.a(biometricManagerB, 255);
                }
            } else if (wa2.w(255)) {
                char c2 = '\f';
                if (zp0.a(applicationContext) == null) {
                    iA = c2;
                } else if (wa2.u(255)) {
                    KeyguardManager keyguardManagerA = zp0.a(applicationContext);
                    if (!(keyguardManagerA == null ? false : zp0.b(keyguardManagerA))) {
                        iA = 11;
                    }
                } else if (i2 != 29) {
                    if (i2 == 28) {
                        if (applicationContext != null && applicationContext.getPackageManager() != null && xb1.a(applicationContext.getPackageManager())) {
                            KeyguardManager keyguardManagerA2 = zp0.a(applicationContext);
                            if (keyguardManagerA2 != null ? zp0.b(keyguardManagerA2) : false) {
                                if (wgVar == null) {
                                    Log.e("BiometricManager", "Failure in canAuthenticate(). FingerprintManager was null.");
                                }
                                iA = -1;
                            } else if (wgVar == null) {
                                Log.e("BiometricManager", "Failure in canAuthenticate(). FingerprintManager was null.");
                                c2 = 1;
                            }
                        }
                    } else if (wgVar == null) {
                        Log.e("BiometricManager", "Failure in canAuthenticate(). FingerprintManager was null.");
                        iA = 1;
                    }
                    iA = c2;
                } else if (biometricManagerB == null) {
                    Log.e("BiometricManager", "Failure in canAuthenticate(). BiometricManager was null.");
                    iA = 1;
                } else {
                    iA = zh.a(biometricManagerB);
                }
            } else {
                iA = -2;
            }
            if (iA != 0) {
                yhVar.a0.l = true;
                yhVar.M();
                return;
            }
        }
        if (yhVar.a0.n) {
            yhVar.Z.postDelayed(new xh(yhVar), 600L);
        } else {
            yhVar.R();
        }
    }

    public static void P(long j2, xb xbVar, boolean z, q qVar) {
        if (z) {
            int i2 = d72.c;
            int iCharCount = (int) (j2 >> 32);
            int iCharCount2 = (int) (j2 & 4294967295L);
            int iCodePointBefore = iCharCount > 0 ? Character.codePointBefore(xbVar, iCharCount) : 10;
            int iCodePointAt = iCharCount2 < xbVar.g.length() ? Character.codePointAt(xbVar, iCharCount2) : 10;
            if (sm.z(iCodePointBefore) && (sm.y(iCodePointAt) || sm.x(iCodePointAt))) {
                do {
                    iCharCount -= Character.charCount(iCodePointBefore);
                    if (iCharCount == 0) {
                        break;
                    } else {
                        iCodePointBefore = Character.codePointBefore(xbVar, iCharCount);
                    }
                } while (sm.z(iCodePointBefore));
                j2 = qa1.c(iCharCount, iCharCount2);
            } else if (sm.z(iCodePointAt) && (sm.y(iCodePointBefore) || sm.x(iCodePointBefore))) {
                do {
                    iCharCount2 += Character.charCount(iCodePointAt);
                    if (iCharCount2 == xbVar.g.length()) {
                        break;
                    } else {
                        iCodePointAt = Character.codePointAt(xbVar, iCharCount2);
                    }
                } while (sm.z(iCodePointAt));
                j2 = qa1.c(iCharCount, iCharCount2);
            }
        }
        int i3 = (int) (4294967295L & j2);
        qVar.k(new zf0(new r40[]{new cw1(i3, i3), new vz(d72.d(j2), 0)}));
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0016  */
    public static final Object Q(so1 so1Var, boolean z, boolean z2, kd0 kd0Var, hv hvVar) {
        mx mxVar;
        iw iwVarQ;
        so1 so1Var2;
        boolean z3;
        boolean z4;
        kd0 kd0Var2;
        if (hvVar instanceof mx) {
            mxVar = (mx) hvVar;
            int i2 = mxVar.n;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                mxVar.n = i2 - Integer.MIN_VALUE;
            } else {
                mxVar = new mx(hvVar);
            }
        } else {
            mxVar = new mx(hvVar);
        }
        mx mxVar2 = mxVar;
        Object obj = mxVar2.m;
        int i3 = mxVar2.n;
        sw swVar = sw.f;
        if (i3 == 0) {
            oa1.s(obj);
            if (so1Var.g() && so1Var.i() && so1Var.h()) {
                nx nxVar = new nx(null, kd0Var, so1Var, z2, z);
                mxVar2.n = 1;
                Object objJ = so1Var.j(z, nxVar, mxVar2);
                if (objJ != swVar) {
                    return objJ;
                }
            } else {
                mxVar2.i = so1Var;
                mxVar2.j = kd0Var;
                mxVar2.k = z;
                mxVar2.l = z2;
                mxVar2.n = 2;
                iw iwVar = mxVar2.g;
                iwVar.getClass();
                b92 b92Var = (b92) iwVar.u(b92.g);
                iw iwVar2 = b92Var != null ? b92Var.f : null;
                if (!so1Var.g()) {
                    ev evVar = so1Var.a;
                    if (evVar == null) {
                        sm.L("coroutineScope");
                        throw null;
                    }
                    iw iwVar3 = evVar.f;
                    if (iwVar2 == null) {
                        iwVar2 = r50.f;
                    }
                    iwVarQ = iwVar3.q(iwVar2);
                } else if (iwVar2 != null) {
                    ev evVar2 = so1Var.a;
                    if (evVar2 == null) {
                        sm.L("coroutineScope");
                        throw null;
                    }
                    iwVarQ = evVar2.f.q(iwVar2);
                } else if (z2) {
                    iwVarQ = so1Var.b;
                    if (iwVarQ == null) {
                        sm.L("transactionContext");
                        throw null;
                    }
                } else {
                    ev evVar3 = so1Var.a;
                    if (evVar3 == null) {
                        sm.L("coroutineScope");
                        throw null;
                    }
                    iwVarQ = evVar3.f;
                }
                if (iwVarQ != swVar) {
                    so1Var2 = so1Var;
                    z3 = z2;
                    obj = iwVarQ;
                    z4 = z;
                    kd0Var2 = kd0Var;
                }
            }
        }
        if (i3 == 1) {
            oa1.s(obj);
            return obj;
        }
        if (i3 != 2) {
            if (i3 == 3) {
                oa1.s(obj);
                return obj;
            }
            dk.t("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        boolean z5 = mxVar2.l;
        boolean z6 = mxVar2.k;
        kd0 kd0Var3 = mxVar2.j;
        so1 so1Var3 = mxVar2.i;
        oa1.s(obj);
        z3 = z5;
        z4 = z6;
        kd0Var2 = kd0Var3;
        so1Var2 = so1Var3;
        lx lxVar = new lx(null, kd0Var2, so1Var2, z4, z3);
        mxVar2.i = null;
        mxVar2.j = null;
        mxVar2.n = 3;
        Object objG = wi2.G((iw) obj, lxVar, mxVar2);
        return objG == swVar ? swVar : objG;
    }

    public static final uq R(int i2, wd0 wd0Var, he0 he0Var) {
        Object objL = he0Var.L();
        if (objL == fs.a) {
            objL = new uq(i2, true, wd0Var);
            he0Var.g0(objL);
        }
        uq uqVar = (uq) objL;
        if (!sm.d(uqVar.h, wd0Var)) {
            boolean z = uqVar.h == null;
            uqVar.h = wd0Var;
            if (!z && uqVar.g) {
                el1 el1Var = uqVar.i;
                if (el1Var != null) {
                    ss ssVar = el1Var.a;
                    if (ssVar != null) {
                        ssVar.s(el1Var, null);
                    }
                    uqVar.i = null;
                }
                ArrayList arrayList = uqVar.j;
                if (arrayList != null) {
                    int size = arrayList.size();
                    for (int i3 = 0; i3 < size; i3++) {
                        el1 el1Var2 = (el1) arrayList.get(i3);
                        ss ssVar2 = el1Var2.a;
                        if (ssVar2 != null) {
                            ssVar2.s(el1Var2, null);
                        }
                    }
                    arrayList.clear();
                }
            }
        }
        return uqVar;
    }

    public static final Object S(t90 t90Var, int i2, kd0 kd0Var) {
        int i3;
        int i4;
        Object objK;
        o01 o01VarM;
        as0 as0VarI0;
        int size;
        int i5;
        o61 o61Var;
        if (!t90Var.f.s) {
            kk0.b("visitAncestors called on an unattached node");
        }
        o01 o01Var = t90Var.f.j;
        dr0 dr0VarQ = to1.Q(t90Var);
        loop0: while (true) {
            i3 = 0;
            i4 = 1;
            objK = null;
            if (dr0VarQ == null) {
                o01VarM = null;
                break;
            }
            if ((((o01) dr0VarQ.J.g).i & 1024) != 0) {
                while (o01Var != null) {
                    if ((o01Var.h & 1024) != 0) {
                        o01VarM = o01Var;
                        f31 f31Var = null;
                        while (o01VarM != null) {
                            if (o01VarM instanceof t90) {
                                break loop0;
                            }
                            if ((o01VarM.h & 1024) != 0 && (o01VarM instanceof oz)) {
                                int i6 = 0;
                                for (o01 o01Var2 = ((oz) o01VarM).u; o01Var2 != null; o01Var2 = o01Var2.k) {
                                    if ((o01Var2.h & 1024) != 0) {
                                        i6++;
                                        if (i6 == 1) {
                                            o01VarM = o01Var2;
                                        } else {
                                            if (f31Var == null) {
                                                f31Var = new f31(new o01[16]);
                                            }
                                            if (o01VarM != null) {
                                                f31Var.b(o01VarM);
                                                o01VarM = null;
                                            }
                                            f31Var.b(o01Var2);
                                        }
                                    }
                                }
                                if (i6 == 1) {
                                }
                            }
                            o01VarM = to1.M(f31Var);
                        }
                    }
                    o01Var = o01Var.j;
                }
            }
            dr0VarQ = dr0VarQ.u();
            o01Var = (dr0VarQ == null || (o61Var = dr0VarQ.J) == null) ? null : (d32) o61Var.f;
        }
        t90 t90Var2 = (t90) o01VarM;
        if ((t90Var2 == null || !sm.d(t90Var2.I0(), t90Var.I0())) && (as0VarI0 = t90Var.I0()) != null) {
            int i7 = 5;
            if (i2 != 5) {
                i7 = 6;
                if (i2 != 6) {
                    i7 = 3;
                    if (i2 != 3) {
                        i7 = 4;
                        if (i2 != 4) {
                            if (i2 == 1) {
                                i7 = 2;
                            } else if (i2 == 2) {
                                i7 = 1;
                            } else {
                                dk.t("Unsupported direction for beyond bounds layout");
                            }
                        }
                    }
                }
            }
            if (as0VarI0.t.a.g().n <= 0 || as0VarI0.t.a.g().k.isEmpty() || !as0VarI0.s) {
                return kd0Var.k(as0.w);
            }
            boolean zF0 = as0VarI0.F0(i7);
            ys0 ys0Var = as0VarI0.t;
            int iMin = zF0 ? Math.min(ys0Var.a.g().n - 1, ((ht0) oo.m0(ys0Var.a.g().k)).a) : Math.max(0, ((gd1) ys0Var.a.e.b).g());
            yl1 yl1Var = new yl1();
            lj ljVar = as0VarI0.u;
            ljVar.getClass();
            wr0 wr0Var = new wr0(iMin, iMin);
            ljVar.a.b(wr0Var);
            yl1Var.f = wr0Var;
            mt0 mt0Var = as0VarI0.t.a;
            if (mt0Var.g().k.isEmpty()) {
                i4 = 0;
            } else {
                gt0 gt0VarG = mt0Var.g();
                int iG = (int) (gt0VarG.o == ua1.f ? gt0VarG.g() & 4294967295L : gt0VarG.g() >> 32);
                gt0 gt0VarG2 = mt0Var.g();
                List list = gt0VarG2.k;
                if (list.isEmpty()) {
                    size = 0;
                } else {
                    int size2 = list.size();
                    int i8 = 0;
                    for (int i9 = 0; i9 < size2; i9++) {
                        i8 += ((ht0) list.get(i9)).k;
                    }
                    size = (i8 / list.size()) + gt0VarG2.q;
                }
                if (size != 0 && (i5 = iG / size) >= 1) {
                    i4 = i5;
                }
            }
            int i10 = i4 * 2;
            int i11 = as0VarI0.t.a.g().n;
            if (i10 > i11) {
                i10 = i11;
            }
            while (objK == null && as0VarI0.E0((wr0) yl1Var.f, i7) && i3 < i10) {
                wr0 wr0Var2 = (wr0) yl1Var.f;
                int i12 = wr0Var2.a;
                int i13 = wr0Var2.b;
                if (as0VarI0.F0(i7)) {
                    i13++;
                } else {
                    i12--;
                }
                lj ljVar2 = as0VarI0.u;
                ljVar2.getClass();
                wr0 wr0Var3 = new wr0(i12, i13);
                ljVar2.a.b(wr0Var3);
                as0VarI0.u.a.j((wr0) yl1Var.f);
                yl1Var.f = wr0Var3;
                i3++;
                to1.Q(as0VarI0).k();
                objK = kd0Var.k(new zr0(as0VarI0, yl1Var, i7));
            }
            as0VarI0.u.a.j((wr0) yl1Var.f);
            to1.Q(as0VarI0).k();
            return objK;
        }
        return null;
    }

    public static final String T(byte b2) {
        if (b2 == 1) {
            return "quotation mark '\"'";
        }
        if (b2 == 2) {
            return "string escape sequence '\\'";
        }
        if (b2 == 4) {
            return "comma ','";
        }
        if (b2 == 5) {
            return "colon ':'";
        }
        if (b2 == 6) {
            return "start of the object '{'";
        }
        if (b2 == 7) {
            return "end of the object '}'";
        }
        if (b2 == 8) {
            return "start of the array '['";
        }
        if (b2 == 9) {
            return "end of the array ']'";
        }
        if (b2 == 10) {
            return "end of the input";
        }
        return b2 == 127 ? "invalid token" : "valid token";
    }

    public static final String U(String str, int i2) {
        if (str.length() <= i2) {
            return str.toString();
        }
        return str.subSequence(0, i2).toString() + "...";
    }

    public static final void V(int i2, int i3) {
        if (i2 < 0 || i2 >= i3) {
            throw new IndexOutOfBoundsException("index (" + i2 + ") is out of bound of [0, " + i3 + ')');
        }
    }

    public static final long a(float f2, float f3) {
        return (((long) Float.floatToRawIntBits(f3)) & 4294967295L) | (Float.floatToRawIntBits(f2) << 32);
    }

    /*  JADX ERROR: Type inference failed
        jadx.core.utils.exceptions.JadxOverflowException: Type inference error: updates count limit reached with updateSeq = 34561. Try increasing type updates limit count.
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:79)
        */
    public static final void b(defpackage.t41 r47, defpackage.n41 r48, defpackage.p01 r49, defpackage.p3 r50, defpackage.kd0 r51, defpackage.kd0 r52, defpackage.kd0 r53, defpackage.kd0 r54, defpackage.od0 r55, defpackage.od0 r56, defpackage.he0 r57, int r58, int r59) {
        /*
            Method dump skipped, instruction units count: 3456
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.tm0.b(t41, n41, p01, p3, kd0, kd0, kd0, kd0, od0, od0, he0, int, int):void");
    }

    /*  JADX ERROR: Types fix failed
        jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r7v0 ??, new type: boolean
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryPossibleTypes(FixTypesVisitor.java:186)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.deduceType(FixTypesVisitor.java:245)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryDeduceTypes(FixTypesVisitor.java:224)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
        Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
        	... 5 more
        */
    public static final void c(defpackage.t41 r18, java.lang.String r19, defpackage.p01 r20, defpackage.p3 r21, defpackage.kd0 r22, defpackage.kd0 r23, defpackage.kd0 r24, defpackage.kd0 r25, defpackage.od0 r26, defpackage.od0 r27, defpackage.kd0 r28, defpackage.he0 r29, int r30) {
        /*
            Method dump skipped, instruction units count: 266
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.tm0.c(t41, java.lang.String, p01, p3, kd0, kd0, kd0, kd0, od0, od0, kd0, he0, int):void");
    }

    public static final void d(String str, String str2, String str3, String str4, zc0 zc0Var, he0 he0Var, int i2) {
        boolean z;
        he0 he0Var2 = he0Var;
        he0Var2.X(-617340398);
        int i3 = i2 | (he0Var2.f(str4) ? 2048 : 1024) | (he0Var2.h(zc0Var) ? 16384 : 8192);
        if (he0Var2.O(i3 & 1, (i3 & 9363) != 9362)) {
            p01 p01VarK = qk.K(jx1.b, 24.0f);
            lp lpVarA = jp.a(wi2.i, o3.s, he0Var2, 54);
            int iHashCode = Long.hashCode(he0Var2.T);
            xe1 xe1VarL = he0Var2.l();
            p01 p01VarI = to1.I(he0Var2, p01VarK);
            zr.d.getClass();
            ws wsVar = yr.b;
            he0Var2.Z();
            if (he0Var2.S) {
                he0Var2.k(wsVar);
            } else {
                he0Var2.j0();
            }
            dw1.z(yr.e, he0Var2, lpVarA);
            dw1.z(yr.d, he0Var2, xe1VarL);
            dw1.p(he0Var2, Integer.valueOf(iHashCode), yr.f);
            dw1.w(he0Var2, yr.g);
            dw1.z(yr.c, he0Var2, p01VarI);
            k40 k40Var = lb2.a;
            t62.b(str, null, 0L, 0L, 0L, 0L, 0, false, 0, 0, ((jb2) he0Var2.j(k40Var)).f, he0Var, 6, 131070);
            m01 m01Var = m01.a;
            qa1.b(he0Var, jx1.b(m01Var, 12.0f));
            t62.b(str2, null, 0L, 0L, 0L, 0L, 0, false, 0, 0, ((jb2) he0Var.j(k40Var)).k, he0Var, 6, 131070);
            he0Var2 = he0Var;
            qa1.b(he0Var2, jx1.b(m01Var, 24.0f));
            yi.a(zc0Var, null, false, null, null, null, null, R(208894956, new yl((Object) str3, (byte) 4), he0Var2), he0Var2, ((i3 >> 12) & 14) | 805306368, 510);
            if (str4 != null) {
                he0Var2.W(-1442672864);
                qa1.b(he0Var2, jx1.b(m01Var, 16.0f));
                t62.b(str4, null, ((ap) he0Var2.j(cp.a)).w, 0L, 0L, 0L, 0, false, 0, 0, null, he0Var, (i3 >> 9) & 14, 262138);
                he0Var2 = he0Var;
                z = false;
            } else {
                z = false;
                he0Var2.W(-1452372826);
            }
            he0Var2.p(z);
            he0Var2.p(true);
        } else {
            he0Var2.R();
        }
        el1 el1VarR = he0Var2.r();
        if (el1VarR != null) {
            el1VarR.d = new mm(str, str2, str3, str4, zc0Var, i2, (byte) 3);
        }
    }

    public static final void e(final MainActivity mainActivity, final mg mgVar, uq uqVar, he0 he0Var, int i2) {
        he0Var.X(-878876891);
        int i3 = i2 | (he0Var.h(mainActivity) ? 4 : 2) | (he0Var.h(mgVar) ? 32 : 16);
        final byte b2 = 1;
        final byte b3 = 0;
        if (he0Var.O(i3 & 1, (i3 & 147) != 146)) {
            d31 d31VarD = t61.d((qk1) mgVar.c, he0Var);
            Object objL = he0Var.L();
            wg wgVar = fs.a;
            if (objL == wgVar) {
                objL = u71.m(null);
                he0Var.g0(objL);
            }
            final d31 d31Var = (d31) objL;
            int iOrdinal = ((xv1) d31VarD.getValue()).ordinal();
            if (iOrdinal == 0) {
                he0Var.W(1507876208);
                uqVar.g(he0Var, 6);
                he0Var.p(false);
            } else if (iOrdinal == 1) {
                he0Var.W(1507886012);
                String str = (String) d31Var.getValue();
                boolean zH = he0Var.h(mgVar) | he0Var.h(mainActivity);
                Object objL2 = he0Var.L();
                if (zH || objL2 == wgVar) {
                    objL2 = new zc0() { // from class: ck1
                        @Override // defpackage.zc0
                        public final Object a() {
                            Cipher cipher;
                            Cipher cipher2;
                            byte b4 = b3;
                            nc2 nc2Var = nc2.a;
                            final d31 d31Var2 = d31Var;
                            final mg mgVar2 = mgVar;
                            switch (b4) {
                                case 0:
                                    MainActivity mainActivity2 = mainActivity;
                                    final byte b5 = 1;
                                    try {
                                        Cipher cipher3 = Cipher.getInstance("AES/GCM/NoPadding");
                                        cipher3.init(1, yi.J());
                                        cipher = cipher3;
                                    } catch (Exception unused) {
                                        d31Var2.setValue("No se puede proteger la sesión. Configura un PIN y registra una huella en los ajustes del dispositivo.");
                                        cipher = null;
                                    }
                                    if (cipher != null) {
                                        try {
                                            tm0.O(mainActivity2, "Proteger tu sesión", "Tu sesión se guardará cifrada", cipher, new kd0() { // from class: dk1
                                                @Override // defpackage.kd0
                                                public final Object k(Object obj) {
                                                    byte b6 = b5;
                                                    nc2 nc2Var2 = nc2.a;
                                                    d31 d31Var3 = d31Var2;
                                                    mg mgVar3 = mgVar2;
                                                    Cipher cipher4 = (Cipher) obj;
                                                    switch (b6) {
                                                        case 0:
                                                            cipher4.getClass();
                                                            try {
                                                                if (mgVar3.h(cipher4)) {
                                                                    d31Var3.setValue(null);
                                                                } else {
                                                                    d31Var3.setValue("La sesión guardada ya no se puede recuperar. Vuelve a iniciar sesión.");
                                                                }
                                                            } catch (Exception unused2) {
                                                                mgVar3.j();
                                                                d31Var3.setValue("No se ha podido recuperar la sesión guardada.");
                                                            }
                                                            break;
                                                        default:
                                                            cipher4.getClass();
                                                            try {
                                                                mgVar3.i(cipher4);
                                                                d31Var3.setValue(null);
                                                            } catch (Exception unused3) {
                                                                d31Var3.setValue("No se ha podido guardar la sesión cifrada.");
                                                            }
                                                            break;
                                                    }
                                                    return nc2Var2;
                                                    return nc2Var2;
                                                }
                                            }, new u9(d31Var2, (byte) 6));
                                        } catch (Exception unused2) {
                                            d31Var2.setValue("No se ha podido iniciar la autenticación biométrica.");
                                        }
                                    }
                                    break;
                                default:
                                    MainActivity mainActivity3 = mainActivity;
                                    try {
                                        String string = ((SharedPreferences) mgVar2.a).getString("datos", null);
                                        string.getClass();
                                        byte[] bArrDecode = Base64.decode(p02.U(string, ":"), 2);
                                        Cipher cipher4 = Cipher.getInstance("AES/GCM/NoPadding");
                                        cipher4.init(2, yi.J(), new GCMParameterSpec(128, bArrDecode));
                                        cipher2 = cipher4;
                                    } catch (Exception unused3) {
                                        mgVar2.j();
                                        d31Var2.setValue("La sesión guardada ya no se puede recuperar. Vuelve a iniciar sesión.");
                                        cipher2 = null;
                                    }
                                    if (cipher2 != null) {
                                        try {
                                            final byte b6 = 0;
                                            tm0.O(mainActivity3, "Desbloquear tus datos", "Usa tu huella para acceder", cipher2, new kd0() { // from class: dk1
                                                @Override // defpackage.kd0
                                                public final Object k(Object obj) {
                                                    byte b7 = b6;
                                                    nc2 nc2Var2 = nc2.a;
                                                    d31 d31Var3 = d31Var2;
                                                    mg mgVar3 = mgVar2;
                                                    Cipher cipher5 = (Cipher) obj;
                                                    switch (b7) {
                                                        case 0:
                                                            cipher5.getClass();
                                                            try {
                                                                if (mgVar3.h(cipher5)) {
                                                                    d31Var3.setValue(null);
                                                                } else {
                                                                    d31Var3.setValue("La sesión guardada ya no se puede recuperar. Vuelve a iniciar sesión.");
                                                                }
                                                            } catch (Exception unused4) {
                                                                mgVar3.j();
                                                                d31Var3.setValue("No se ha podido recuperar la sesión guardada.");
                                                            }
                                                            break;
                                                        default:
                                                            cipher5.getClass();
                                                            try {
                                                                mgVar3.i(cipher5);
                                                                d31Var3.setValue(null);
                                                            } catch (Exception unused5) {
                                                                d31Var3.setValue("No se ha podido guardar la sesión cifrada.");
                                                            }
                                                            break;
                                                    }
                                                    return nc2Var2;
                                                    return nc2Var2;
                                                }
                                            }, new u9(d31Var2, (byte) 5));
                                        } catch (Exception unused4) {
                                            d31Var2.setValue("No se ha podido iniciar la autenticación biométrica.");
                                        }
                                    }
                                    break;
                            }
                            return nc2Var;
                            return nc2Var;
                        }
                    };
                    he0Var.g0(objL2);
                }
                d("Proteger tu sesión", "Confirma con tu huella para guardar la sesión cifrada en este dispositivo.", "Confirmar", str, (zc0) objL2, he0Var, 438);
                he0Var.p(false);
            } else if (iOrdinal == 2) {
                he0Var.W(1507965136);
                String str2 = (String) d31Var.getValue();
                boolean zH2 = he0Var.h(mgVar) | he0Var.h(mainActivity);
                Object objL3 = he0Var.L();
                if (zH2 || objL3 == wgVar) {
                    objL3 = new zc0() { // from class: ck1
                        @Override // defpackage.zc0
                        public final Object a() {
                            Cipher cipher;
                            Cipher cipher2;
                            byte b4 = b2;
                            nc2 nc2Var = nc2.a;
                            final d31 d31Var2 = d31Var;
                            final mg mgVar2 = mgVar;
                            switch (b4) {
                                case 0:
                                    MainActivity mainActivity2 = mainActivity;
                                    final byte b5 = 1;
                                    try {
                                        Cipher cipher3 = Cipher.getInstance("AES/GCM/NoPadding");
                                        cipher3.init(1, yi.J());
                                        cipher = cipher3;
                                    } catch (Exception unused) {
                                        d31Var2.setValue("No se puede proteger la sesión. Configura un PIN y registra una huella en los ajustes del dispositivo.");
                                        cipher = null;
                                    }
                                    if (cipher != null) {
                                        try {
                                            tm0.O(mainActivity2, "Proteger tu sesión", "Tu sesión se guardará cifrada", cipher, new kd0() { // from class: dk1
                                                @Override // defpackage.kd0
                                                public final Object k(Object obj) {
                                                    byte b7 = b5;
                                                    nc2 nc2Var2 = nc2.a;
                                                    d31 d31Var3 = d31Var2;
                                                    mg mgVar3 = mgVar2;
                                                    Cipher cipher5 = (Cipher) obj;
                                                    switch (b7) {
                                                        case 0:
                                                            cipher5.getClass();
                                                            try {
                                                                if (mgVar3.h(cipher5)) {
                                                                    d31Var3.setValue(null);
                                                                } else {
                                                                    d31Var3.setValue("La sesión guardada ya no se puede recuperar. Vuelve a iniciar sesión.");
                                                                }
                                                            } catch (Exception unused4) {
                                                                mgVar3.j();
                                                                d31Var3.setValue("No se ha podido recuperar la sesión guardada.");
                                                            }
                                                            break;
                                                        default:
                                                            cipher5.getClass();
                                                            try {
                                                                mgVar3.i(cipher5);
                                                                d31Var3.setValue(null);
                                                            } catch (Exception unused5) {
                                                                d31Var3.setValue("No se ha podido guardar la sesión cifrada.");
                                                            }
                                                            break;
                                                    }
                                                    return nc2Var2;
                                                    return nc2Var2;
                                                }
                                            }, new u9(d31Var2, (byte) 6));
                                        } catch (Exception unused2) {
                                            d31Var2.setValue("No se ha podido iniciar la autenticación biométrica.");
                                        }
                                    }
                                    break;
                                default:
                                    MainActivity mainActivity3 = mainActivity;
                                    try {
                                        String string = ((SharedPreferences) mgVar2.a).getString("datos", null);
                                        string.getClass();
                                        byte[] bArrDecode = Base64.decode(p02.U(string, ":"), 2);
                                        Cipher cipher4 = Cipher.getInstance("AES/GCM/NoPadding");
                                        cipher4.init(2, yi.J(), new GCMParameterSpec(128, bArrDecode));
                                        cipher2 = cipher4;
                                    } catch (Exception unused3) {
                                        mgVar2.j();
                                        d31Var2.setValue("La sesión guardada ya no se puede recuperar. Vuelve a iniciar sesión.");
                                        cipher2 = null;
                                    }
                                    if (cipher2 != null) {
                                        try {
                                            final byte b6 = 0;
                                            tm0.O(mainActivity3, "Desbloquear tus datos", "Usa tu huella para acceder", cipher2, new kd0() { // from class: dk1
                                                @Override // defpackage.kd0
                                                public final Object k(Object obj) {
                                                    byte b7 = b6;
                                                    nc2 nc2Var2 = nc2.a;
                                                    d31 d31Var3 = d31Var2;
                                                    mg mgVar3 = mgVar2;
                                                    Cipher cipher5 = (Cipher) obj;
                                                    switch (b7) {
                                                        case 0:
                                                            cipher5.getClass();
                                                            try {
                                                                if (mgVar3.h(cipher5)) {
                                                                    d31Var3.setValue(null);
                                                                } else {
                                                                    d31Var3.setValue("La sesión guardada ya no se puede recuperar. Vuelve a iniciar sesión.");
                                                                }
                                                            } catch (Exception unused4) {
                                                                mgVar3.j();
                                                                d31Var3.setValue("No se ha podido recuperar la sesión guardada.");
                                                            }
                                                            break;
                                                        default:
                                                            cipher5.getClass();
                                                            try {
                                                                mgVar3.i(cipher5);
                                                                d31Var3.setValue(null);
                                                            } catch (Exception unused5) {
                                                                d31Var3.setValue("No se ha podido guardar la sesión cifrada.");
                                                            }
                                                            break;
                                                    }
                                                    return nc2Var2;
                                                    return nc2Var2;
                                                }
                                            }, new u9(d31Var2, (byte) 5));
                                        } catch (Exception unused4) {
                                            d31Var2.setValue("No se ha podido iniciar la autenticación biométrica.");
                                        }
                                    }
                                    break;
                            }
                            return nc2Var;
                            return nc2Var;
                        }
                    };
                    he0Var.g0(objL3);
                }
                d("Desbloquear tus datos", "Usa tu huella para abrir la sesión guardada en este dispositivo.", "Desbloquear", str2, (zc0) objL3, he0Var, 438);
                he0Var.p(false);
            } else if (iOrdinal != 3) {
                he0Var.W(1507878373);
                he0Var.p(false);
                dk.n();
                return;
            } else {
                he0Var.W(1507879568);
                uqVar.g(he0Var, 6);
                he0Var.p(false);
            }
        } else {
            he0Var.R();
        }
        el1 el1VarR = he0Var.r();
        if (el1VarR != null) {
            el1VarR.d = new t9(mainActivity, mgVar, uqVar, i2, (byte) 4);
        }
    }

    /* JADX WARN: Code duplicated, block: B:27:0x0026 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:28:0x0027  */
    /* JADX WARN: Code restructure failed: missing block: B:13:0x0011, code lost:
    
        if (r5 == false) goto L15;
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x0015, code lost:
    
        return r2 - r3;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final int f(int r2, int r3, int r4, boolean r5) {
        /*
            r0 = 0
            if (r3 < r4) goto L8
            if (r5 == 0) goto L6
            return r0
        L6:
            int r4 = r4 - r3
            return r4
        L8:
            if (r5 != 0) goto Ld
            if (r3 > r2) goto L16
            goto L11
        Ld:
            int r1 = r4 - r3
            if (r1 <= r2) goto L16
        L11:
            if (r5 == 0) goto L14
            goto L21
        L14:
            int r2 = r2 - r3
            return r2
        L16:
            if (r5 == 0) goto L1b
            if (r3 > r2) goto L24
            goto L1f
        L1b:
            int r1 = r4 - r3
            if (r1 <= r2) goto L24
        L1f:
            if (r5 != 0) goto L22
        L21:
            return r2
        L22:
            int r2 = r2 - r3
            return r2
        L24:
            if (r5 != 0) goto L27
            return r0
        L27:
            int r4 = r4 - r3
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.tm0.f(int, int, int, boolean):int");
    }

    public static final yj0 g(ak0 ak0Var, float f2, float f3, final xj0 xj0Var, he0 he0Var) {
        final Float fValueOf = Float.valueOf(f2);
        final Float fValueOf2 = Float.valueOf(f3);
        Object objL = he0Var.L();
        wg wgVar = fs.a;
        if (objL == wgVar) {
            objL = new yj0(ak0Var, fValueOf, fValueOf2, xj0Var);
            he0Var.g0(objL);
        }
        final yj0 yj0Var = (yj0) objL;
        boolean zH = he0Var.h(xj0Var);
        Object objL2 = he0Var.L();
        if (zH || objL2 == wgVar) {
            objL2 = new zc0() { // from class: bk0
                @Override // defpackage.zc0
                public final Object a() {
                    yj0 yj0Var2 = yj0Var;
                    Float f4 = yj0Var2.f;
                    Float f5 = fValueOf;
                    boolean zEquals = f5.equals(f4);
                    Float f6 = fValueOf2;
                    if (!zEquals || !f6.equals(yj0Var2.g)) {
                        yj0Var2.f = f5;
                        yj0Var2.g = f6;
                        yj0Var2.i = new n32(xj0Var, d91.s, f5, f6, null);
                        yj0Var2.m.b.setValue(Boolean.TRUE);
                        yj0Var2.j = false;
                        yj0Var2.k = true;
                    }
                    return nc2.a;
                }
            };
            he0Var.g0(objL2);
        }
        qk.j((zc0) objL2, he0Var);
        boolean zH2 = he0Var.h(ak0Var);
        Object objL3 = he0Var.L();
        if (zH2 || objL3 == wgVar) {
            objL3 = new h((Object) ak0Var, (Object) yj0Var, (byte) 9);
            he0Var.g0(objL3);
        }
        qk.c(yj0Var, (kd0) objL3, he0Var);
        return yj0Var;
    }

    public static int h(double d2) {
        double d3 = (d2 + 16.0d) / 116.0d;
        double d4 = d2 > 8.0d ? d3 * d3 * d3 : d2 / 903.2962962962963d;
        double d5 = d3 * d3 * d3;
        boolean z = d5 > 0.008856451679035631d;
        double d6 = z ? d5 : d2 / 903.2962962962963d;
        if (!z) {
            d5 = d2 / 903.2962962962963d;
        }
        float[] fArr = k;
        double d7 = d6 * ((double) fArr[0]);
        double d8 = d4 * ((double) fArr[1]);
        double d9 = d5 * ((double) fArr[2]);
        double[][] dArr = m;
        double[] dArr2 = dArr[0];
        double d10 = (dArr2[2] * d9) + (dArr2[1] * d8) + (dArr2[0] * d7);
        double[] dArr3 = dArr[1];
        double d11 = (dArr3[2] * d9) + (dArr3[1] * d8) + (dArr3[0] * d7);
        double[] dArr4 = dArr[2];
        return ((q(d10) & 255) << 16) | (-16777216) | ((q(d11) & 255) << 8) | (q((dArr4[2] * d9) + (dArr4[1] * d8) + (dArr4[0] * d7)) & 255);
    }

    public static final boolean i(b02 b02Var, int i2, h0 h0Var, boolean z) {
        boolean z2;
        synchronized (v) {
            try {
                int i3 = b02Var.d;
                if (i3 == i2) {
                    b02Var.c = h0Var;
                    z2 = true;
                    if (z) {
                        b02Var.e++;
                    }
                    b02Var.d = i3 + 1;
                } else {
                    z2 = false;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return z2;
    }

    public static final int j(int i2, int i3) {
        return i2 << (((i3 % 10) * 3) + 1);
    }

    public static final byte k(char c2) {
        if (c2 < '~') {
            return fn.b[c2];
        }
        return (byte) 0;
    }

    public static final p01 l(p01 p01Var, jw1 jw1Var) {
        return yi.D(p01Var, 0.0f, jw1Var, 518143);
    }

    public static final p01 m(p01 p01Var) {
        return yi.D(p01Var, 0.0f, null, 520191);
    }

    public static final boolean n(rl1 rl1Var, float f2, float f3) {
        float f4 = rl1Var.a;
        if (f2 > rl1Var.c || f4 > f2) {
            return false;
        }
        return f3 <= rl1Var.d && rl1Var.b <= f3;
    }

    public static final sb o(sb sbVar) {
        sb sbVarC = sbVar.c();
        int iB = sbVarC.b();
        for (int i2 = 0; i2 < iB; i2++) {
            sbVarC.e(i2, sbVar.a(i2));
        }
        return sbVarC;
    }

    public static final ba0 p(Context context) {
        v01 v01Var = new v01((byte) 24);
        context.getApplicationContext();
        return new ba0(v01Var, new z6(Build.VERSION.SDK_INT >= 31 ? za0.a.a(context) : 0));
    }

    public static int q(double d2) {
        double d3 = d2 / 100.0d;
        int iRound = (int) Math.round((d3 <= 0.0031308d ? d3 * 12.92d : (Math.pow(d3, 0.4166666666666667d) * 1.055d) - 0.055d) * 255.0d);
        if (iRound < 0) {
            return 0;
        }
        if (iRound > 255) {
            return 255;
        }
        return iRound;
    }

    public static int r(HandwritingGesture handwritingGesture, q qVar) {
        String fallbackText = handwritingGesture.getFallbackText();
        if (fallbackText == null) {
            return 3;
        }
        qVar.k(new pp(fallbackText, 1));
        return 5;
    }

    /* JADX WARN: Code duplicated, block: B:16:0x001d  */
    /* JADX WARN: Code duplicated, block: B:18:0x0029  */
    /* JADX WARN: Code duplicated, block: B:19:0x002b  */
    /* JADX WARN: Code duplicated, block: B:20:0x0035  */
    /* JADX WARN: Code duplicated, block: B:23:0x0042  */
    /* JADX WARN: Code duplicated, block: B:26:0x004e  */
    /* JADX WARN: Code duplicated, block: B:29:0x0060  */
    /* JADX WARN: Code duplicated, block: B:44:0x008b A[EDGE_INSN: B:44:0x008b->B:40:0x008b BREAK  A[LOOP:0: B:10:0x0011->B:48:?], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:50:0x0088 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:51:0x0073 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:54:0x006c A[SYNTHETIC] */
    public static final List s(fk0 fk0Var, int i2, int i3) {
        LinkedHashMap linkedHashMap;
        TreeMap treeMap;
        ic1 ic1Var;
        Iterator it;
        boolean z;
        int iIntValue;
        TreeMap treeMap2;
        if (i2 == i3) {
            return t50.f;
        }
        boolean z2 = i3 > i2;
        ArrayList arrayList = new ArrayList();
        do {
            if (!z2) {
                if (i2 <= i3) {
                    return arrayList;
                }
                linkedHashMap = fk0Var.a;
                if (z2) {
                    treeMap2 = (TreeMap) linkedHashMap.get(Integer.valueOf(i2));
                    if (treeMap2 == null) {
                        ic1Var = null;
                    } else {
                        ic1Var = new ic1(treeMap2, treeMap2.descendingKeySet());
                    }
                } else {
                    treeMap = (TreeMap) linkedHashMap.get(Integer.valueOf(i2));
                    if (treeMap == null) {
                        ic1Var = null;
                    } else {
                        ic1Var = new ic1(treeMap, treeMap.keySet());
                    }
                }
                if (ic1Var == null) {
                    Map map = (Map) ic1Var.f;
                    it = ((Iterable) ic1Var.g).iterator();
                    while (true) {
                        if (it.hasNext()) {
                            z = false;
                            break;
                            break;
                        }
                        iIntValue = ((Number) it.next()).intValue();
                        if (!z2) {
                            if (i2 + 1 <= iIntValue) {
                                continue;
                            }
                        } else if (i3 <= iIntValue) {
                            continue;
                        }
                    }
                } else {
                    break;
                    break;
                }
            } else {
                if (i2 >= i3) {
                    return arrayList;
                }
                linkedHashMap = fk0Var.a;
                if (z2) {
                    treeMap2 = (TreeMap) linkedHashMap.get(Integer.valueOf(i2));
                    if (treeMap2 == null) {
                        ic1Var = null;
                    } else {
                        ic1Var = new ic1(treeMap2, treeMap2.descendingKeySet());
                    }
                } else {
                    treeMap = (TreeMap) linkedHashMap.get(Integer.valueOf(i2));
                    if (treeMap == null) {
                        ic1Var = null;
                    } else {
                        ic1Var = new ic1(treeMap, treeMap.keySet());
                    }
                }
                if (ic1Var == null) {
                    Map map2 = (Map) ic1Var.f;
                    it = ((Iterable) ic1Var.g).iterator();
                    while (true) {
                        if (it.hasNext()) {
                            z = false;
                            break;
                        }
                        iIntValue = ((Number) it.next()).intValue();
                        if (!z2) {
                            if (i3 <= iIntValue && iIntValue < i2) {
                                Object obj = map2.get(Integer.valueOf(iIntValue));
                                obj.getClass();
                                arrayList.add(obj);
                                z = true;
                                i2 = iIntValue;
                                break;
                                break;
                            }
                        } else if (i2 + 1 <= iIntValue && iIntValue <= i3) {
                            Object obj2 = map2.get(Integer.valueOf(iIntValue));
                            obj2.getClass();
                            arrayList.add(obj2);
                            z = true;
                            i2 = iIntValue;
                            break;
                        }
                    }
                } else {
                    break;
                }
            }
        } while (z);
        return null;
    }

    public static final Object t(tt1 tt1Var, long j2, od0 od0Var) {
        Unsafe unsafe;
        long j3;
        while (true) {
            tt1 tt1Var2 = tt1Var;
            while (true) {
                if (tt1Var2.d >= j2 && !tt1Var2.c()) {
                    return tt1Var2;
                }
                Object objectVolatile = lf.a.getObjectVolatile(tt1Var2, ct.a);
                l50 l50Var = n;
                if (objectVolatile == l50Var) {
                    return l50Var;
                }
                tt1Var = (tt1) ((ct) objectVolatile);
                if (tt1Var != null) {
                    break;
                }
                tt1 tt1Var3 = (tt1) od0Var.g(Long.valueOf(tt1Var2.d + 1), tt1Var2);
                do {
                    unsafe = lf.a;
                    j3 = ct.a;
                    if (unsafe.compareAndSwapObject(tt1Var2, j3, (Object) null, tt1Var3)) {
                        if (tt1Var2.c()) {
                            tt1Var2.d();
                        }
                        tt1Var2 = tt1Var3;
                        break;
                    }
                } while (unsafe.getObjectVolatile(tt1Var2, j3) == null);
            }
        }
    }

    public static final String u(int i2, String str, String str2, String str3, String str4) {
        StringBuilder sb = new StringBuilder();
        if (i2 >= 0) {
            sb.append("Unexpected JSON token at offset " + i2 + ": ");
        }
        sb.append(str);
        if (str2 != null && !p02.O(str2)) {
            sb.append(" at path: ");
            sb.append(str2);
        }
        if (str3 != null && !p02.O(str3)) {
            sb.append("\n".concat(str3));
        }
        if (str4 != null) {
            sb.append("\nJSON input: ");
            sb.append(str4);
        }
        return sb.toString();
    }

    public static final void v(StringBuilder sb, StringBuilder sb2, int i2) {
        if (i2 < 10) {
            sb.append('0');
        }
        sb2.append(i2);
    }

    public static tl w(int i2) {
        oc0 oc0Var = oc0.k;
        float F = F((i2 >> 16) & 255);
        float F2 = F((i2 >> 8) & 255);
        float F3 = F(i2 & 255);
        double d2 = F;
        double[][] dArr = l;
        double[] dArr2 = dArr[0];
        double d3 = F2;
        double d4 = F3;
        double d5 = (dArr2[2] * d4) + (dArr2[1] * d3) + (dArr2[0] * d2);
        double[] dArr3 = dArr[1];
        double d6 = (dArr3[2] * d4) + (dArr3[1] * d3) + (dArr3[0] * d2);
        double[] dArr4 = dArr[2];
        float[] fArr = {(float) d5, (float) d6, (float) ((d4 * dArr4[2]) + (d3 * dArr4[1]) + (d2 * dArr4[0]))};
        float f2 = fArr[0];
        float[][] fArr2 = i;
        float[] fArr3 = fArr2[0];
        float f3 = fArr3[0] * f2;
        float f4 = fArr[1];
        float f5 = (fArr3[1] * f4) + f3;
        float f6 = fArr[2];
        float f7 = (fArr3[2] * f6) + f5;
        float[] fArr4 = fArr2[1];
        float f8 = (fArr4[2] * f6) + (fArr4[1] * f4) + (fArr4[0] * f2);
        float[] fArr5 = fArr2[2];
        float f9 = (f6 * fArr5[2]) + (f4 * fArr5[1]) + (f2 * fArr5[0]);
        float[] fArr6 = oc0Var.g;
        float f10 = oc0Var.e;
        float f11 = oc0Var.b;
        float f12 = fArr6[0] * f7;
        float f13 = fArr6[1] * f8;
        float f14 = fArr6[2] * f9;
        float f15 = oc0Var.h;
        float fPow = (float) Math.pow((Math.abs(f12) * f15) / 100.0f, 0.41999998688697815d);
        float fPow2 = (float) Math.pow((Math.abs(f13) * f15) / 100.0f, 0.41999998688697815d);
        float fPow3 = (float) Math.pow((Math.abs(f14) * f15) / 100.0f, 0.41999998688697815d);
        float fSignum = ((Math.signum(f12) * 400.0f) * fPow) / (fPow + 27.13f);
        float fSignum2 = ((Math.signum(f13) * 400.0f) * fPow2) / (fPow2 + 27.13f);
        float fSignum3 = ((Math.signum(f14) * 400.0f) * fPow3) / (fPow3 + 27.13f);
        float f16 = ((((-12.0f) * fSignum2) + (fSignum * 11.0f)) + fSignum3) / 11.0f;
        float f17 = ((fSignum + fSignum2) - (fSignum3 * 2.0f)) / 9.0f;
        float f18 = fSignum2 * 20.0f;
        float f19 = ((21.0f * fSignum3) + ((fSignum * 20.0f) + f18)) / 20.0f;
        float f20 = (((fSignum * 40.0f) + f18) + fSignum3) / 20.0f;
        float fAtan2 = (((float) Math.atan2(f17, f16)) * 180.0f) / 3.1415927f;
        if (fAtan2 < 0.0f) {
            fAtan2 += 360.0f;
        } else if (fAtan2 >= 360.0f) {
            fAtan2 -= 360.0f;
        }
        float f21 = fAtan2;
        float f22 = (f21 * 3.1415927f) / 180.0f;
        float fPow4 = ((float) Math.pow((f20 * oc0Var.c) / f11, oc0Var.j * f10)) * 100.0f;
        float fPow5 = ((float) Math.pow(((((((((float) Math.cos((((((double) f21) < 20.14d ? 360.0f + f21 : f21) * 3.1415927f) / 180.0f) + 2.0f)) + 3.8f) * 0.25f) * 3846.1538f) * oc0Var.f) * oc0Var.d) * ((float) Math.sqrt((f17 * f17) + (f16 * f16)))) / (f19 + 0.305f), 0.8999999761581421d)) * ((float) Math.pow(1.64f - ((float) Math.pow(0.28999999165534973d, oc0Var.a)), 0.7300000190734863d));
        float fSqrt = fPow5 * ((float) Math.sqrt(fPow4 / 100.0f));
        float f23 = oc0Var.i * fSqrt;
        Math.sqrt((fPow5 * f10) / (f11 + 4.0f));
        float f24 = (1.7f * fPow4) / ((0.007f * fPow4) + 1.0f);
        float fLog = ((float) Math.log((f23 * 0.0228f) + 1.0f)) * 43.85965f;
        double d7 = f22;
        return new tl(f21, fSqrt, fPow4, f24, fLog * ((float) Math.cos(d7)), fLog * ((float) Math.sin(d7)));
    }

    public static tl x(float f2, float f3, float f4) {
        oc0 oc0Var = oc0.k;
        float f5 = oc0Var.i * f3;
        Math.sqrt(((f3 / ((float) Math.sqrt(((double) f2) / 100.0d))) * oc0Var.e) / (oc0Var.b + 4.0f));
        float f6 = (1.7f * f2) / ((0.007f * f2) + 1.0f);
        float fLog = ((float) Math.log((((double) f5) * 0.0228d) + 1.0d)) * 43.85965f;
        double d2 = (3.1415927f * f4) / 180.0f;
        return new tl(f4, f3, f2, f6, fLog * ((float) Math.cos(d2)), fLog * ((float) Math.sin(d2)));
    }

    public static final int y(ya0 ya0Var, int i2) {
        boolean z = sm.j(ya0Var.f, ya0.g.f) >= 0;
        boolean z2 = i2 == 1;
        if (z2 && z) {
            return 3;
        }
        if (z) {
            return 1;
        }
        return z2 ? 2 : 0;
    }

    public static final b02 z(py1 py1Var) {
        b02 b02Var = py1Var.f;
        b02Var.getClass();
        return (b02) dy1.s(b02Var, py1Var);
    }

    public abstract void J(Throwable th);

    public abstract void K(a4 a4Var);
}
