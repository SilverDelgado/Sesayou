package defpackage;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Paint;
import android.os.Build;
import android.os.Trace;
import android.security.keystore.KeyGenParameterSpec;
import android.text.Layout;
import android.widget.EdgeEffect;
import es.uma.seguridad.appbase.R;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.FileInputStream;
import java.io.IOException;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.security.InvalidAlgorithmParameterException;
import java.security.KeyStore;
import java.security.KeyStoreException;
import java.security.NoSuchAlgorithmException;
import java.security.NoSuchProviderException;
import java.security.UnrecoverableEntryException;
import java.security.cert.CertificateException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.BitSet;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;
import javax.crypto.KeyGenerator;
import javax.crypto.SecretKey;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public abstract class yi {
    public static final bp A;
    public static final bp B;
    public static final bp C;
    public static final bp D;
    public static final bp E;
    public static final bp F;
    public static final bp G;
    public static final bp H;
    public static final bp I;
    public static final bp J;
    public static final byte[] K;
    public static final byte[] L;
    public static final sw0 M;
    public static final Object N;
    public static final Object O;
    public static final Object P;
    public static final Object Q;
    public static final Object R;
    public static d7 S;
    public static f4 T;
    public static hm U;
    public static final mh a = new mh(-1.0f);
    public static final mh b = new mh(1.0f);
    public static final uq c = new uq(1723661697, false, new re(2));
    public static final uq d = new uq(1060337139, false, new cr(3));
    public static final uq e = new uq(1160715050, false, new cr(4));
    public static yn1 f;
    public static final bp g;
    public static final lw1 h;
    public static final bp i;
    public static final bp j;
    public static final bp k;
    public static final bp l;
    public static final bp m;
    public static final bp n;
    public static final bp o;
    public static final bp p;
    public static final bp q;
    public static final bp r;
    public static final bp s;
    public static final bp t;
    public static final bp u;
    public static final bp v;
    public static final bp w;
    public static final bp x;
    public static final bp y;
    public static final bp z;

    static {
        bp bpVar = bp.k;
        g = bpVar;
        h = lw1.f;
        bp bpVar2 = bp.h;
        i = bpVar2;
        j = bpVar2;
        k = bpVar2;
        l = bpVar2;
        m = bpVar2;
        n = bpVar2;
        bp bpVar3 = bp.f;
        o = bpVar3;
        p = bpVar2;
        q = bpVar3;
        bp bpVar4 = bp.i;
        r = bpVar4;
        s = bpVar3;
        t = bpVar3;
        u = bpVar3;
        v = bpVar2;
        w = bpVar;
        x = bpVar4;
        y = bpVar;
        z = bpVar4;
        A = bpVar4;
        B = bpVar2;
        C = bpVar4;
        D = bpVar4;
        E = bpVar4;
        F = bpVar4;
        G = bpVar4;
        H = bp.j;
        I = bpVar4;
        J = bpVar4;
        K = new byte[]{112, 114, 111, 0};
        L = new byte[]{112, 114, 109, 0};
        M = new sw0((byte) 23);
        N = new Object();
        O = new Object();
        P = new Object();
        Q = new Object();
        R = new Object();
    }

    public static final int A(Layout layout, int i2, boolean z2) {
        if (i2 <= 0) {
            return 0;
        }
        if (i2 >= layout.getText().length()) {
            return layout.getLineCount() - 1;
        }
        int lineForOffset = layout.getLineForOffset(i2);
        int lineStart = layout.getLineStart(lineForOffset);
        int lineEnd = layout.getLineEnd(lineForOffset);
        if (lineStart == i2 || lineEnd == i2) {
            if (lineStart == i2) {
                if (z2) {
                    return lineForOffset - 1;
                }
            } else if (!z2) {
                return lineForOffset + 1;
            }
        }
        return lineForOffset;
    }

    public static final p01 B(p01 p01Var, kd0 kd0Var) {
        return p01Var.c(new ji(kd0Var));
    }

    public static final p01 C(p01 p01Var, float f2, float f3, long j2, jw1 jw1Var, boolean z2, long j3, long j4) {
        return p01Var.c(new cf0(f2, f3, j2, jw1Var, z2, j3, j4));
    }

    public static p01 D(p01 p01Var, float f2, jw1 jw1Var, int i2) {
        if ((i2 & 4) != 0) {
            f2 = 1.0f;
        }
        float f3 = f2;
        long j2 = g92.b;
        if ((i2 & 2048) != 0) {
            jw1Var = sm.j;
        }
        long j3 = ff0.a;
        return C(p01Var, f3, 0.0f, j2, jw1Var, true, j3, j3);
    }

    public static final boolean E(float[] fArr, float[] fArr2) {
        if (fArr.length < 16 || fArr2.length < 16) {
            return false;
        }
        float f2 = fArr[0];
        float f3 = fArr[1];
        float f4 = fArr[2];
        float f5 = fArr[3];
        float f6 = fArr[4];
        float f7 = fArr[5];
        float f8 = fArr[6];
        float f9 = fArr[7];
        float f10 = fArr[8];
        float f11 = fArr[9];
        float f12 = fArr[10];
        float f13 = fArr[11];
        float f14 = fArr[12];
        float f15 = fArr[13];
        float f16 = fArr[14];
        float f17 = fArr[15];
        float f18 = (f2 * f7) - (f3 * f6);
        float f19 = (f2 * f8) - (f4 * f6);
        float f20 = (f2 * f9) - (f5 * f6);
        float f21 = (f3 * f8) - (f4 * f7);
        float f22 = (f3 * f9) - (f5 * f7);
        float f23 = (f4 * f9) - (f5 * f8);
        float f24 = (f10 * f15) - (f11 * f14);
        float f25 = (f10 * f16) - (f12 * f14);
        float f26 = (f10 * f17) - (f13 * f14);
        float f27 = (f11 * f16) - (f12 * f15);
        float f28 = (f11 * f17) - (f13 * f15);
        float f29 = (f12 * f17) - (f13 * f16);
        float f30 = (f23 * f24) + (((f21 * f26) + ((f20 * f27) + ((f18 * f29) - (f19 * f28)))) - (f22 * f25));
        if (f30 != 0.0f) {
            float f31 = 1.0f / f30;
            fArr2[0] = ((f9 * f27) + ((f7 * f29) - (f8 * f28))) * f31;
            fArr2[1] = (((f4 * f28) + ((-f3) * f29)) - (f5 * f27)) * f31;
            fArr2[2] = ((f17 * f21) + ((f15 * f23) - (f16 * f22))) * f31;
            fArr2[3] = (((f12 * f22) + ((-f11) * f23)) - (f13 * f21)) * f31;
            float f32 = -f6;
            fArr2[4] = (((f8 * f26) + (f32 * f29)) - (f9 * f25)) * f31;
            fArr2[5] = ((f5 * f25) + ((f29 * f2) - (f4 * f26))) * f31;
            float f33 = -f14;
            fArr2[6] = (((f16 * f20) + (f33 * f23)) - (f17 * f19)) * f31;
            fArr2[7] = ((f13 * f19) + ((f23 * f10) - (f12 * f20))) * f31;
            fArr2[8] = ((f9 * f24) + ((f6 * f28) - (f7 * f26))) * f31;
            fArr2[9] = (((f26 * f3) + ((-f2) * f28)) - (f5 * f24)) * f31;
            fArr2[10] = ((f17 * f18) + ((f14 * f22) - (f15 * f20))) * f31;
            fArr2[11] = (((f20 * f11) + ((-f10) * f22)) - (f13 * f18)) * f31;
            fArr2[12] = (((f7 * f25) + (f32 * f27)) - (f8 * f24)) * f31;
            fArr2[13] = ((f4 * f24) + ((f2 * f27) - (f3 * f25))) * f31;
            fArr2[14] = (((f15 * f19) + (f33 * f21)) - (f16 * f18)) * f31;
            fArr2[15] = ((f12 * f18) + ((f10 * f21) - (f11 * f19))) * f31;
        }
        return !(f30 == 0.0f);
    }

    public static final boolean F(float[] fArr) {
        return fArr.length >= 16 && fArr[0] == 1.0f && fArr[1] == 0.0f && fArr[2] == 0.0f && fArr[3] == 0.0f && fArr[4] == 0.0f && fArr[5] == 1.0f && fArr[6] == 0.0f && fArr[7] == 0.0f && fArr[8] == 0.0f && fArr[9] == 0.0f && fArr[10] == 1.0f && fArr[11] == 0.0f && fArr[12] == 0.0f && fArr[13] == 0.0f && fArr[14] == 0.0f && fArr[15] == 1.0f;
    }

    /* JADX WARN: Code duplicated, block: B:38:0x006e  */
    public static final boolean G(tu1 tu1Var, Resources resources) {
        boolean z2;
        Object objG = tu1Var.d.f.g(xu1.a);
        dr0 dr0Var = null;
        if (objG == null) {
            objG = null;
        }
        List list = (List) objG;
        boolean z3 = ((list != null ? (String) oo.h0(list) : null) == null && z(tu1Var) == null && y(tu1Var, resources) == null && !x(tu1Var)) ? false : true;
        if (!p5.H(tu1Var)) {
            if (!tu1Var.d.h) {
                if (tu1Var.n() || !tu1.j(4, tu1Var).isEmpty()) {
                    z2 = false;
                } else {
                    for (dr0 dr0VarU = tu1Var.c.u(); dr0VarU != null; dr0VarU = dr0VarU.u()) {
                        pu1 pu1VarW = dr0VarU.w();
                        if (pu1VarW != null && pu1VarW.h) {
                            dr0Var = dr0VarU;
                            break;
                        }
                    }
                    if (dr0Var == null) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                }
                if (!z2 || !z3) {
                }
            }
            return true;
        }
        return false;
    }

    public static boolean H(char c2) {
        return Character.isWhitespace(c2) || Character.isSpaceChar(c2);
    }

    public static final p01 I(ys0 ys0Var, lj ljVar, ua1 ua1Var) {
        return new xr0(ys0Var, ljVar, ua1Var);
    }

    public static SecretKey J() throws NoSuchAlgorithmException, IOException, KeyStoreException, CertificateException, NoSuchProviderException, UnrecoverableEntryException, InvalidAlgorithmParameterException {
        KeyStore keyStore = KeyStore.getInstance("AndroidKeyStore");
        keyStore.load(null);
        KeyStore.Entry entry = keyStore.getEntry("clave_datos", null);
        KeyStore.SecretKeyEntry secretKeyEntry = entry instanceof KeyStore.SecretKeyEntry ? (KeyStore.SecretKeyEntry) entry : null;
        if (secretKeyEntry != null) {
            SecretKey secretKey = secretKeyEntry.getSecretKey();
            secretKey.getClass();
            return secretKey;
        }
        KeyGenerator keyGenerator = KeyGenerator.getInstance("AES", "AndroidKeyStore");
        keyGenerator.init(new KeyGenParameterSpec.Builder("clave_datos", 3).setBlockModes("GCM").setEncryptionPaddings("NoPadding").setKeySize(256).setUserAuthenticationRequired(true).setInvalidatedByBiometricEnrollment(true).build());
        SecretKey secretKeyGenerateKey = keyGenerator.generateKey();
        secretKeyGenerateKey.getClass();
        return secretKeyGenerateKey;
    }

    public static int[] K(ByteArrayInputStream byteArrayInputStream, int i2) {
        int[] iArr = new int[i2];
        int I2 = 0;
        for (int i3 = 0; i3 < i2; i3++) {
            I2 += (int) np0.I(byteArrayInputStream, 2);
            iArr[i3] = I2;
        }
        return iArr;
    }

    public static k00[] L(FileInputStream fileInputStream, byte[] bArr, byte[] bArr2, k00[] k00VarArr) throws IOException {
        byte[] bArr3 = qk.u;
        if (!Arrays.equals(bArr, bArr3)) {
            if (!Arrays.equals(bArr, qk.v)) {
                dk.t("Unsupported meta version");
                return null;
            }
            int I2 = (int) np0.I(fileInputStream, 2);
            byte[] bArrH = np0.H(fileInputStream, (int) np0.I(fileInputStream, 4), (int) np0.I(fileInputStream, 4));
            if (fileInputStream.read() > 0) {
                dk.t("Content found after the end of file");
                return null;
            }
            ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(bArrH);
            try {
                k00[] k00VarArrN = N(byteArrayInputStream, bArr2, I2, k00VarArr);
                byteArrayInputStream.close();
                return k00VarArrN;
            } catch (Throwable th) {
                try {
                    byteArrayInputStream.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
                throw th;
            }
        }
        if (Arrays.equals(qk.p, bArr2)) {
            dk.t("Requires new Baseline Profile Metadata. Please rebuild the APK with Android Gradle Plugin 7.2 Canary 7 or higher");
            return null;
        }
        if (!Arrays.equals(bArr, bArr3)) {
            dk.t("Unsupported meta version");
            return null;
        }
        int I3 = (int) np0.I(fileInputStream, 1);
        byte[] bArrH2 = np0.H(fileInputStream, (int) np0.I(fileInputStream, 4), (int) np0.I(fileInputStream, 4));
        if (fileInputStream.read() > 0) {
            dk.t("Content found after the end of file");
            return null;
        }
        ByteArrayInputStream byteArrayInputStream2 = new ByteArrayInputStream(bArrH2);
        try {
            k00[] k00VarArrM = M(byteArrayInputStream2, I3, k00VarArr);
            byteArrayInputStream2.close();
            return k00VarArrM;
        } catch (Throwable th3) {
            try {
                byteArrayInputStream2.close();
            } catch (Throwable th4) {
                th3.addSuppressed(th4);
            }
            throw th3;
        }
    }

    public static k00[] M(ByteArrayInputStream byteArrayInputStream, int i2, k00[] k00VarArr) {
        if (byteArrayInputStream.available() == 0) {
            return new k00[0];
        }
        if (i2 != k00VarArr.length) {
            dk.t("Mismatched number of dex files found in metadata");
            return null;
        }
        String[] strArr = new String[i2];
        int[] iArr = new int[i2];
        for (int i3 = 0; i3 < i2; i3++) {
            int I2 = (int) np0.I(byteArrayInputStream, 2);
            iArr[i3] = (int) np0.I(byteArrayInputStream, 2);
            strArr[i3] = new String(np0.G(byteArrayInputStream, I2), StandardCharsets.UTF_8);
        }
        for (int i4 = 0; i4 < i2; i4++) {
            k00 k00Var = k00VarArr[i4];
            if (!k00Var.b.equals(strArr[i4])) {
                dk.t("Order of dexfiles in metadata did not match baseline");
                return null;
            }
            int i5 = iArr[i4];
            k00Var.e = i5;
            k00Var.h = K(byteArrayInputStream, i5);
        }
        return k00VarArr;
    }

    public static k00[] N(ByteArrayInputStream byteArrayInputStream, byte[] bArr, int i2, k00[] k00VarArr) throws IOException {
        k00 k00Var;
        if (byteArrayInputStream.available() == 0) {
            return new k00[0];
        }
        if (i2 != k00VarArr.length) {
            dk.t("Mismatched number of dex files found in metadata");
            return null;
        }
        for (int i3 = 0; i3 < i2; i3++) {
            np0.I(byteArrayInputStream, 2);
            String str = new String(np0.G(byteArrayInputStream, (int) np0.I(byteArrayInputStream, 2)), StandardCharsets.UTF_8);
            long jI = np0.I(byteArrayInputStream, 4);
            int I2 = (int) np0.I(byteArrayInputStream, 2);
            if (k00VarArr.length <= 0) {
                k00Var = null;
                break;
            }
            int iIndexOf = str.indexOf("!");
            if (iIndexOf < 0) {
                iIndexOf = str.indexOf(":");
            }
            String strSubstring = iIndexOf > 0 ? str.substring(iIndexOf + 1) : str;
            int i4 = 0;
            while (true) {
                if (i4 >= k00VarArr.length) {
                    k00Var = null;
                    break;
                }
                if (k00VarArr[i4].b.equals(strSubstring)) {
                    k00Var = k00VarArr[i4];
                    break;
                }
                i4++;
            }
            if (k00Var == null) {
                dk.t("Missing profile key: ".concat(str));
                return null;
            }
            k00Var.d = jI;
            int[] iArrK = K(byteArrayInputStream, I2);
            if (Arrays.equals(bArr, qk.t)) {
                k00Var.e = I2;
                k00Var.h = iArrK;
            }
        }
        return k00VarArr;
    }

    public static k00[] O(FileInputStream fileInputStream, byte[] bArr, String str) throws IOException {
        if (!Arrays.equals(bArr, qk.q)) {
            dk.t("Unsupported version");
            return null;
        }
        int I2 = (int) np0.I(fileInputStream, 1);
        byte[] bArrH = np0.H(fileInputStream, (int) np0.I(fileInputStream, 4), (int) np0.I(fileInputStream, 4));
        if (fileInputStream.read() > 0) {
            dk.t("Content found after the end of file");
            return null;
        }
        ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(bArrH);
        try {
            k00[] k00VarArrP = P(byteArrayInputStream, str, I2);
            byteArrayInputStream.close();
            return k00VarArrP;
        } catch (Throwable th) {
            try {
                byteArrayInputStream.close();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }

    public static k00[] P(ByteArrayInputStream byteArrayInputStream, String str, int i2) throws IOException {
        int i3 = 0;
        if (byteArrayInputStream.available() == 0) {
            return new k00[0];
        }
        k00[] k00VarArr = new k00[i2];
        for (int i4 = 0; i4 < i2; i4++) {
            int I2 = (int) np0.I(byteArrayInputStream, 2);
            int I3 = (int) np0.I(byteArrayInputStream, 2);
            k00VarArr[i4] = new k00(str, new String(np0.G(byteArrayInputStream, I2), StandardCharsets.UTF_8), np0.I(byteArrayInputStream, 4), I3, (int) np0.I(byteArrayInputStream, 4), (int) np0.I(byteArrayInputStream, 4), new int[I3], new TreeMap());
        }
        int i5 = 0;
        while (i5 < i2) {
            k00 k00Var = k00VarArr[i5];
            int iAvailable = byteArrayInputStream.available();
            int i6 = k00Var.f;
            int i7 = k00Var.g;
            TreeMap treeMap = k00Var.i;
            int i8 = iAvailable - i6;
            int I4 = i3;
            while (byteArrayInputStream.available() > i8) {
                I4 += (int) np0.I(byteArrayInputStream, 2);
                treeMap.put(Integer.valueOf(I4), 1);
                int I5 = (int) np0.I(byteArrayInputStream, 2);
                while (I5 > 0) {
                    np0.I(byteArrayInputStream, 2);
                    int I6 = (int) np0.I(byteArrayInputStream, 1);
                    if (I6 != 6 && I6 != 7) {
                        while (I6 > 0) {
                            np0.I(byteArrayInputStream, 1);
                            int i9 = i3;
                            int i10 = i5;
                            for (int I7 = (int) np0.I(byteArrayInputStream, 1); I7 > 0; I7--) {
                                np0.I(byteArrayInputStream, 2);
                            }
                            I6--;
                            i3 = i9;
                            i5 = i10;
                        }
                    }
                    I5--;
                    i3 = i3;
                    i5 = i5;
                }
            }
            int i11 = i3;
            int i12 = i5;
            if (byteArrayInputStream.available() != i8) {
                dk.t("Read too much data during profile line parse");
                return null;
            }
            k00Var.h = K(byteArrayInputStream, k00Var.e);
            BitSet bitSetValueOf = BitSet.valueOf(np0.G(byteArrayInputStream, (((i7 * 2) + 7) & (-8)) / 8));
            for (int i13 = i11; i13 < i7; i13++) {
                int i14 = bitSetValueOf.get(i13) ? 2 : i11;
                if (bitSetValueOf.get(i13 + i7)) {
                    i14 |= 4;
                }
                if (i14 != 0) {
                    Integer numValueOf = (Integer) treeMap.get(Integer.valueOf(i13));
                    if (numValueOf == null) {
                        numValueOf = Integer.valueOf(i11);
                    }
                    treeMap.put(Integer.valueOf(i13), Integer.valueOf(i14 | numValueOf.intValue()));
                }
            }
            i5 = i12 + 1;
            i3 = i11;
        }
        return k00VarArr;
    }

    public static final void Q(zl zlVar, gv gvVar, boolean z2) {
        Object objL = zlVar.l();
        Throwable thD = zlVar.d(objL);
        Object rn1Var = thD != null ? new rn1(thD) : zlVar.g(objL);
        if (!z2) {
            gvVar.h(rn1Var);
            return;
        }
        gvVar.getClass();
        g10 g10Var = (g10) gvVar;
        hv hvVar = g10Var.j;
        Object obj = g10Var.l;
        iw iwVarF = hvVar.f();
        Object objP = sm.P(iwVarF, obj);
        kc2 kc2VarX = objP != sm.l ? to1.X(hvVar, iwVarF, objP) : null;
        try {
            hvVar.h(rn1Var);
        } finally {
            if (kc2VarX == null || kc2VarX.i0()) {
                sm.G(iwVarF, objP);
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:11:0x0021 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:12:0x0022  */
    public static final int R(wt1 wt1Var, int i2) {
        int i3;
        int[] iArr = wt1Var.k;
        int i4 = i2 + 1;
        int length = wt1Var.j.length - 1;
        int i5 = 0;
        while (i5 <= length) {
            i3 = (i5 + length) >>> 1;
            int i6 = iArr[i3];
            if (i6 < i4) {
                i5 = i3 + 1;
            } else {
                if (i6 <= i4) {
                    if (i3 >= 0) {
                        return i3;
                    }
                    return ~i3;
                }
                length = i3 - 1;
            }
        }
        i3 = (-i5) - 1;
        if (i3 >= 0) {
            return i3;
        }
        return ~i3;
    }

    public static final void S(String str, long j2) {
        if (Build.VERSION.SDK_INT >= 29) {
            Trace.setCounter(str, j2);
        }
    }

    public static boolean T(ByteArrayOutputStream byteArrayOutputStream, byte[] bArr, k00[] k00VarArr) throws IOException {
        int i2;
        int i3;
        int length;
        byte[] bArr2 = qk.t;
        byte[] bArr3 = qk.s;
        byte[] bArr4 = qk.p;
        int i4 = 0;
        if (!Arrays.equals(bArr, bArr4)) {
            byte[] bArr5 = qk.q;
            if (Arrays.equals(bArr, bArr5)) {
                byte[] bArrK = k(k00VarArr, bArr5);
                np0.R(byteArrayOutputStream, k00VarArr.length, 1);
                np0.R(byteArrayOutputStream, bArrK.length, 4);
                byte[] bArrN = np0.n(bArrK);
                np0.R(byteArrayOutputStream, bArrN.length, 4);
                byteArrayOutputStream.write(bArrN);
                return true;
            }
            if (Arrays.equals(bArr, bArr3)) {
                np0.R(byteArrayOutputStream, k00VarArr.length, 1);
                for (k00 k00Var : k00VarArr) {
                    int size = k00Var.i.size() * 4;
                    String strS = s(k00Var.a, k00Var.b, bArr3);
                    Charset charset = StandardCharsets.UTF_8;
                    np0.S(byteArrayOutputStream, strS.getBytes(charset).length);
                    np0.S(byteArrayOutputStream, k00Var.h.length);
                    np0.R(byteArrayOutputStream, size, 4);
                    np0.R(byteArrayOutputStream, k00Var.c, 4);
                    byteArrayOutputStream.write(strS.getBytes(charset));
                    Iterator it = k00Var.i.keySet().iterator();
                    while (it.hasNext()) {
                        np0.S(byteArrayOutputStream, ((Integer) it.next()).intValue());
                        np0.S(byteArrayOutputStream, 0);
                    }
                    for (int i5 : k00Var.h) {
                        np0.S(byteArrayOutputStream, i5);
                    }
                }
                return true;
            }
            byte[] bArr6 = qk.r;
            if (Arrays.equals(bArr, bArr6)) {
                byte[] bArrK2 = k(k00VarArr, bArr6);
                np0.R(byteArrayOutputStream, k00VarArr.length, 1);
                np0.R(byteArrayOutputStream, bArrK2.length, 4);
                byte[] bArrN2 = np0.n(bArrK2);
                np0.R(byteArrayOutputStream, bArrN2.length, 4);
                byteArrayOutputStream.write(bArrN2);
                return true;
            }
            if (!Arrays.equals(bArr, bArr2)) {
                return false;
            }
            np0.S(byteArrayOutputStream, k00VarArr.length);
            for (k00 k00Var2 : k00VarArr) {
                String str = k00Var2.a;
                TreeMap treeMap = k00Var2.i;
                String strS2 = s(str, k00Var2.b, bArr2);
                Charset charset2 = StandardCharsets.UTF_8;
                np0.S(byteArrayOutputStream, strS2.getBytes(charset2).length);
                np0.S(byteArrayOutputStream, treeMap.size());
                np0.S(byteArrayOutputStream, k00Var2.h.length);
                np0.R(byteArrayOutputStream, k00Var2.c, 4);
                byteArrayOutputStream.write(strS2.getBytes(charset2));
                Iterator it2 = treeMap.keySet().iterator();
                while (it2.hasNext()) {
                    np0.S(byteArrayOutputStream, ((Integer) it2.next()).intValue());
                }
                for (int i6 : k00Var2.h) {
                    np0.S(byteArrayOutputStream, i6);
                }
            }
            return true;
        }
        ArrayList arrayList = new ArrayList(3);
        ArrayList arrayList2 = new ArrayList(3);
        ByteArrayOutputStream byteArrayOutputStream2 = new ByteArrayOutputStream();
        try {
            np0.S(byteArrayOutputStream2, k00VarArr.length);
            int i7 = 2;
            int i8 = 2;
            for (k00 k00Var3 : k00VarArr) {
                np0.R(byteArrayOutputStream2, k00Var3.c, 4);
                np0.R(byteArrayOutputStream2, k00Var3.d, 4);
                np0.R(byteArrayOutputStream2, k00Var3.g, 4);
                String strS3 = s(k00Var3.a, k00Var3.b, bArr4);
                Charset charset3 = StandardCharsets.UTF_8;
                int length2 = strS3.getBytes(charset3).length;
                np0.S(byteArrayOutputStream2, length2);
                i8 = i8 + 14 + length2;
                byteArrayOutputStream2.write(strS3.getBytes(charset3));
            }
            byte[] byteArray = byteArrayOutputStream2.toByteArray();
            if (i8 != byteArray.length) {
                throw new IllegalStateException("Expected size " + i8 + ", does not match actual size " + byteArray.length);
            }
            ui2 ui2Var = new ui2(1, byteArray, false);
            byteArrayOutputStream2.close();
            arrayList.add(ui2Var);
            ByteArrayOutputStream byteArrayOutputStream3 = new ByteArrayOutputStream();
            int i9 = 0;
            int i10 = 0;
            while (i9 < k00VarArr.length) {
                try {
                    k00 k00Var4 = k00VarArr[i9];
                    np0.S(byteArrayOutputStream3, i9);
                    np0.S(byteArrayOutputStream3, k00Var4.e);
                    i10 = i10 + 4 + (k00Var4.e * i7);
                    int[] iArr = k00Var4.h;
                    int length3 = iArr.length;
                    int i11 = i4;
                    while (i4 < length3) {
                        int i12 = iArr[i4];
                        np0.S(byteArrayOutputStream3, i12 - i11);
                        i4++;
                        i7 = i7;
                        i11 = i12;
                    }
                    i9++;
                    i4 = 0;
                } catch (Throwable th) {
                    try {
                        byteArrayOutputStream3.close();
                        throw th;
                    } catch (Throwable th2) {
                        th.addSuppressed(th2);
                        throw th;
                    }
                }
            }
            int i13 = i7;
            byte[] byteArray2 = byteArrayOutputStream3.toByteArray();
            if (i10 != byteArray2.length) {
                throw new IllegalStateException("Expected size " + i10 + ", does not match actual size " + byteArray2.length);
            }
            ui2 ui2Var2 = new ui2(3, byteArray2, true);
            byteArrayOutputStream3.close();
            arrayList.add(ui2Var2);
            ByteArrayOutputStream byteArrayOutputStream4 = new ByteArrayOutputStream();
            int i14 = 0;
            for (int i15 = 0; i15 < k00VarArr.length; i15++) {
                try {
                    k00 k00Var5 = k00VarArr[i15];
                    Iterator it3 = k00Var5.i.entrySet().iterator();
                    int iIntValue = 0;
                    while (it3.hasNext()) {
                        iIntValue |= ((Integer) ((Map.Entry) it3.next()).getValue()).intValue();
                    }
                    ByteArrayOutputStream byteArrayOutputStream5 = new ByteArrayOutputStream();
                    try {
                        W(byteArrayOutputStream5, iIntValue, k00Var5);
                        byte[] byteArray3 = byteArrayOutputStream5.toByteArray();
                        byteArrayOutputStream5.close();
                        ByteArrayOutputStream byteArrayOutputStream6 = new ByteArrayOutputStream();
                        try {
                            X(byteArrayOutputStream6, k00Var5);
                            byte[] byteArray4 = byteArrayOutputStream6.toByteArray();
                            byteArrayOutputStream6.close();
                            np0.S(byteArrayOutputStream4, i15);
                            int length4 = byteArray3.length + 2 + byteArray4.length;
                            int i16 = i14 + 6;
                            np0.R(byteArrayOutputStream4, length4, 4);
                            np0.S(byteArrayOutputStream4, iIntValue);
                            byteArrayOutputStream4.write(byteArray3);
                            byteArrayOutputStream4.write(byteArray4);
                            i14 = i16 + length4;
                        } catch (Throwable th3) {
                            try {
                                byteArrayOutputStream6.close();
                                throw th3;
                            } catch (Throwable th4) {
                                th3.addSuppressed(th4);
                                throw th3;
                            }
                        }
                    } catch (Throwable th5) {
                        try {
                            byteArrayOutputStream5.close();
                            throw th5;
                        } catch (Throwable th6) {
                            th5.addSuppressed(th6);
                            throw th5;
                        }
                    }
                } catch (Throwable th7) {
                    try {
                        byteArrayOutputStream4.close();
                        throw th7;
                    } catch (Throwable th8) {
                        th7.addSuppressed(th8);
                        throw th7;
                    }
                }
            }
            byte[] byteArray5 = byteArrayOutputStream4.toByteArray();
            if (i14 != byteArray5.length) {
                throw new IllegalStateException("Expected size " + i14 + ", does not match actual size " + byteArray5.length);
            }
            ui2 ui2Var3 = new ui2(4, byteArray5, true);
            byteArrayOutputStream4.close();
            arrayList.add(ui2Var3);
            long size2 = 12 + ((long) (arrayList.size() * 16));
            np0.R(byteArrayOutputStream, arrayList.size(), 4);
            int i17 = 0;
            while (i17 < arrayList.size()) {
                ui2 ui2Var4 = (ui2) arrayList.get(i17);
                int i18 = ui2Var4.a;
                byte[] bArr7 = ui2Var4.b;
                if (i18 != 1) {
                    i2 = i13;
                    if (i18 == i2) {
                        i3 = 1;
                    } else if (i18 == 3) {
                        i3 = i2;
                    } else if (i18 == 4) {
                        i3 = 3;
                    } else {
                        if (i18 != 5) {
                            throw null;
                        }
                        i3 = 4;
                    }
                } else {
                    i2 = i13;
                    i3 = 0;
                }
                np0.R(byteArrayOutputStream, i3, 4);
                np0.R(byteArrayOutputStream, size2, 4);
                if (ui2Var4.c) {
                    long length5 = bArr7.length;
                    byte[] bArrN3 = np0.n(bArr7);
                    arrayList2.add(bArrN3);
                    np0.R(byteArrayOutputStream, bArrN3.length, 4);
                    np0.R(byteArrayOutputStream, length5, 4);
                    length = bArrN3.length;
                } else {
                    arrayList2.add(bArr7);
                    np0.R(byteArrayOutputStream, bArr7.length, 4);
                    np0.R(byteArrayOutputStream, 0L, 4);
                    length = bArr7.length;
                }
                size2 += (long) length;
                i17++;
                i13 = i2;
            }
            for (int i19 = 0; i19 < arrayList2.size(); i19++) {
                byteArrayOutputStream.write((byte[]) arrayList2.get(i19));
            }
            return true;
        } catch (Throwable th9) {
            try {
                byteArrayOutputStream2.close();
                throw th9;
            } catch (Throwable th10) {
                th9.addSuppressed(th10);
                throw th9;
            }
        }
    }

    public static void U(ByteArrayOutputStream byteArrayOutputStream, k00 k00Var) throws IOException {
        X(byteArrayOutputStream, k00Var);
        int i2 = k00Var.g;
        int[] iArr = k00Var.h;
        int length = iArr.length;
        int i3 = 0;
        int i4 = 0;
        while (i3 < length) {
            int i5 = iArr[i3];
            np0.S(byteArrayOutputStream, i5 - i4);
            i3++;
            i4 = i5;
        }
        byte[] bArr = new byte[(((i2 * 2) + 7) & (-8)) / 8];
        for (Map.Entry entry : k00Var.i.entrySet()) {
            int iIntValue = ((Integer) entry.getKey()).intValue();
            int iIntValue2 = ((Integer) entry.getValue()).intValue();
            if ((iIntValue2 & 2) != 0) {
                int i6 = iIntValue / 8;
                bArr[i6] = (byte) (bArr[i6] | (1 << (iIntValue % 8)));
            }
            if ((iIntValue2 & 4) != 0) {
                int i7 = iIntValue + i2;
                int i8 = i7 / 8;
                bArr[i8] = (byte) ((1 << (i7 % 8)) | bArr[i8]);
            }
        }
        byteArrayOutputStream.write(bArr);
    }

    public static void V(ByteArrayOutputStream byteArrayOutputStream, k00 k00Var, String str) throws IOException {
        Charset charset = StandardCharsets.UTF_8;
        np0.S(byteArrayOutputStream, str.getBytes(charset).length);
        np0.S(byteArrayOutputStream, k00Var.e);
        np0.R(byteArrayOutputStream, k00Var.f, 4);
        np0.R(byteArrayOutputStream, k00Var.c, 4);
        np0.R(byteArrayOutputStream, k00Var.g, 4);
        byteArrayOutputStream.write(str.getBytes(charset));
    }

    public static void W(ByteArrayOutputStream byteArrayOutputStream, int i2, k00 k00Var) throws IOException {
        int i3 = k00Var.g;
        byte[] bArr = new byte[(((Integer.bitCount(i2 & (-2)) * i3) + 7) & (-8)) / 8];
        for (Map.Entry entry : k00Var.i.entrySet()) {
            int iIntValue = ((Integer) entry.getKey()).intValue();
            int iIntValue2 = ((Integer) entry.getValue()).intValue();
            int i4 = 0;
            for (int i5 = 1; i5 <= 4; i5 <<= 1) {
                if (i5 != 1 && (i5 & i2) != 0) {
                    if ((i5 & iIntValue2) == i5) {
                        int i6 = (i4 * i3) + iIntValue;
                        int i7 = i6 / 8;
                        bArr[i7] = (byte) ((1 << (i6 % 8)) | bArr[i7]);
                    }
                    i4++;
                }
            }
        }
        byteArrayOutputStream.write(bArr);
    }

    public static void X(ByteArrayOutputStream byteArrayOutputStream, k00 k00Var) throws IOException {
        int i2 = 0;
        for (Map.Entry entry : k00Var.i.entrySet()) {
            int iIntValue = ((Integer) entry.getKey()).intValue();
            if ((((Integer) entry.getValue()).intValue() & 1) != 0) {
                np0.S(byteArrayOutputStream, iIntValue - i2);
                np0.S(byteArrayOutputStream, 0);
                i2 = iIntValue;
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:100:0x010a  */
    /* JADX WARN: Code duplicated, block: B:104:0x0119  */
    /* JADX WARN: Code duplicated, block: B:105:0x011c  */
    /* JADX WARN: Code duplicated, block: B:108:0x0125  */
    /* JADX WARN: Code duplicated, block: B:110:0x0132  */
    /* JADX WARN: Code duplicated, block: B:124:0x0154 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:125:0x0156  */
    /* JADX WARN: Code duplicated, block: B:127:0x015b  */
    /* JADX WARN: Code duplicated, block: B:130:0x0161  */
    /* JADX WARN: Code duplicated, block: B:133:0x0170  */
    /* JADX WARN: Code duplicated, block: B:135:0x017e  */
    /* JADX WARN: Code duplicated, block: B:136:0x01ad  */
    /* JADX WARN: Code duplicated, block: B:138:0x01b2  */
    /* JADX WARN: Code duplicated, block: B:141:0x01b7  */
    /* JADX WARN: Code duplicated, block: B:143:0x01c6  */
    /* JADX WARN: Code duplicated, block: B:144:0x01c9  */
    /* JADX WARN: Code duplicated, block: B:148:0x01e0  */
    /* JADX WARN: Code duplicated, block: B:151:0x01f1  */
    /* JADX WARN: Code duplicated, block: B:152:0x01f4  */
    /* JADX WARN: Code duplicated, block: B:154:0x01f8  */
    /* JADX WARN: Code duplicated, block: B:155:0x01fb  */
    /* JADX WARN: Code duplicated, block: B:157:0x01ff  */
    /* JADX WARN: Code duplicated, block: B:158:0x0218  */
    /* JADX WARN: Code duplicated, block: B:160:0x022d  */
    /* JADX WARN: Code duplicated, block: B:163:0x0243 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:166:0x024b  */
    /* JADX WARN: Code duplicated, block: B:169:0x0266  */
    /* JADX WARN: Code duplicated, block: B:170:0x0269  */
    /* JADX WARN: Code duplicated, block: B:178:0x027a  */
    /* JADX WARN: Code duplicated, block: B:179:0x028f  */
    /* JADX WARN: Code duplicated, block: B:182:0x02a8  */
    /* JADX WARN: Code duplicated, block: B:184:0x02ae  */
    /* JADX WARN: Code duplicated, block: B:190:0x02bf  */
    /* JADX WARN: Code duplicated, block: B:192:0x02c5  */
    /* JADX WARN: Code duplicated, block: B:198:0x02d9 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:201:0x02e1  */
    /* JADX WARN: Code duplicated, block: B:204:0x0304  */
    /* JADX WARN: Code duplicated, block: B:205:0x0311  */
    /* JADX WARN: Code duplicated, block: B:208:0x0319  */
    /* JADX WARN: Code duplicated, block: B:211:0x033d  */
    /* JADX WARN: Code duplicated, block: B:213:0x0349  */
    /* JADX WARN: Code duplicated, block: B:215:0x035b  */
    /* JADX WARN: Code duplicated, block: B:217:0x03ab  */
    /* JADX WARN: Code duplicated, block: B:220:0x03bc  */
    /* JADX WARN: Code duplicated, block: B:222:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:23:0x0041  */
    /* JADX WARN: Code duplicated, block: B:25:0x0046  */
    /* JADX WARN: Code duplicated, block: B:27:0x004a  */
    /* JADX WARN: Code duplicated, block: B:29:0x0052  */
    /* JADX WARN: Code duplicated, block: B:30:0x0055  */
    /* JADX WARN: Code duplicated, block: B:34:0x005c  */
    /* JADX WARN: Code duplicated, block: B:36:0x0060  */
    /* JADX WARN: Code duplicated, block: B:38:0x0068  */
    /* JADX WARN: Code duplicated, block: B:39:0x006b  */
    /* JADX WARN: Code duplicated, block: B:42:0x0071  */
    /* JADX WARN: Code duplicated, block: B:45:0x0077  */
    /* JADX WARN: Code duplicated, block: B:47:0x007b  */
    /* JADX WARN: Code duplicated, block: B:49:0x0083  */
    /* JADX WARN: Code duplicated, block: B:50:0x0086  */
    /* JADX WARN: Code duplicated, block: B:53:0x008c  */
    /* JADX WARN: Code duplicated, block: B:56:0x0093  */
    /* JADX WARN: Code duplicated, block: B:58:0x0097  */
    /* JADX WARN: Code duplicated, block: B:60:0x009f  */
    /* JADX WARN: Code duplicated, block: B:61:0x00a2  */
    /* JADX WARN: Code duplicated, block: B:64:0x00a8  */
    /* JADX WARN: Code duplicated, block: B:67:0x00b1  */
    /* JADX WARN: Code duplicated, block: B:68:0x00b4  */
    /* JADX WARN: Code duplicated, block: B:70:0x00b8  */
    /* JADX WARN: Code duplicated, block: B:72:0x00be  */
    /* JADX WARN: Code duplicated, block: B:73:0x00c1  */
    /* JADX WARN: Code duplicated, block: B:77:0x00ca  */
    /* JADX WARN: Code duplicated, block: B:78:0x00cf  */
    /* JADX WARN: Code duplicated, block: B:80:0x00d5  */
    /* JADX WARN: Code duplicated, block: B:82:0x00db  */
    /* JADX WARN: Code duplicated, block: B:83:0x00de  */
    /* JADX WARN: Code duplicated, block: B:87:0x00e8  */
    /* JADX WARN: Code duplicated, block: B:88:0x00eb  */
    /* JADX WARN: Code duplicated, block: B:90:0x00ef  */
    /* JADX WARN: Code duplicated, block: B:92:0x00f6  */
    /* JADX WARN: Code duplicated, block: B:93:0x00f9  */
    /* JADX WARN: Code duplicated, block: B:97:0x0101  */
    /* JADX WARN: Code duplicated, block: B:99:0x0107  */
    public static final void a(final zc0 zc0Var, p01 p01Var, boolean z2, jw1 jw1Var, tk tkVar, wk wkVar, ac1 ac1Var, uq uqVar, he0 he0Var, final int i2, final int i3) {
        int i4;
        p01 p01Var2;
        int i5;
        boolean z3;
        int i6;
        jw1 jw1VarA;
        tk tkVar2;
        wk wkVar2;
        int i7;
        int i8;
        int i9;
        int i10;
        boolean z4;
        boolean z5;
        uq uqVar2;
        final ac1 ac1Var2;
        final boolean z6;
        final jw1 jw1Var2;
        tk tkVar3;
        final wk wkVar3;
        el1 el1VarR;
        int i11;
        ac1 ac1Var3;
        int i12;
        ac1 ac1Var4;
        ap apVar;
        tk tkVar4;
        Object objL;
        Object obj;
        f21 f21Var;
        long j2;
        long j3;
        int i13;
        Object objL2;
        py1 py1Var;
        boolean zF;
        float f2;
        Object objL3;
        im0 im0Var;
        float f3;
        Object objL4;
        la laVar;
        boolean zH;
        Object objL5;
        boolean z7;
        wk wkVar4;
        nb nbVar;
        float f4;
        Object objL6;
        f21 f21Var2;
        Object objL7;
        int i14;
        he0Var.X(-1310015664);
        if ((i2 & 6) == 0) {
            i4 = (he0Var.h(zc0Var) ? 4 : 2) | i2;
        } else {
            i4 = i2;
        }
        int i15 = i3 & 2;
        if (i15 == 0) {
            if ((i2 & 48) == 0) {
                p01Var2 = p01Var;
                i4 |= he0Var.f(p01Var2) ? 32 : 16;
            }
            i5 = i3 & 4;
            if (i5 != 0) {
                if ((i2 & 384) == 0) {
                    z3 = z2;
                    if (he0Var.g(z3)) {
                        i6 = 256;
                    } else {
                        i6 = 128;
                    }
                    i4 |= i6;
                }
                if ((i2 & 3072) == 0) {
                    if ((i3 & 8) == 0) {
                        jw1VarA = jw1Var;
                        int i16 = he0Var.f(jw1VarA) ? 2048 : 1024;
                        i4 |= i16;
                    } else {
                        jw1VarA = jw1Var;
                    }
                    i4 |= i16;
                } else {
                    jw1VarA = jw1Var;
                }
                if ((i2 & 24576) == 0) {
                    if ((i3 & 16) == 0) {
                        tkVar2 = tkVar;
                        int i17 = he0Var.f(tkVar2) ? 16384 : 8192;
                        i4 |= i17;
                    } else {
                        tkVar2 = tkVar;
                    }
                    i4 |= i17;
                } else {
                    tkVar2 = tkVar;
                }
                if ((196608 & i2) == 0) {
                    if ((i3 & 32) == 0) {
                        wkVar2 = wkVar;
                        int i18 = he0Var.f(wkVar2) ? 131072 : 65536;
                        i4 |= i18;
                    } else {
                        wkVar2 = wkVar;
                    }
                    i4 |= i18;
                } else {
                    wkVar2 = wkVar;
                }
                if ((i3 & 64) != 0) {
                    i4 |= 1572864;
                } else if ((i2 & 1572864) == 0) {
                    if (he0Var.f(null)) {
                        i7 = 1048576;
                    } else {
                        i7 = 524288;
                    }
                    i4 |= i7;
                }
                i8 = i3 & 128;
                if (i8 != 0) {
                    i4 |= 12582912;
                } else if ((i2 & 12582912) == 0) {
                    if (he0Var.f(ac1Var)) {
                        i9 = 8388608;
                    } else {
                        i9 = 4194304;
                    }
                    i4 |= i9;
                }
                if ((i3 & 256) != 0) {
                    i4 |= 100663296;
                } else if ((i2 & 100663296) == 0) {
                    if (he0Var.f(null)) {
                        i10 = 67108864;
                    } else {
                        i10 = 33554432;
                    }
                    i4 |= i10;
                }
                if ((805306368 & i2) == 0) {
                    if (he0Var.h(uqVar)) {
                        i14 = 536870912;
                    } else {
                        i14 = 268435456;
                    }
                    i4 |= i14;
                }
                z4 = true;
                if ((306783379 & i4) != 306783378) {
                    z5 = true;
                } else {
                    z5 = false;
                }
                if (he0Var.O(i4 & 1, z5)) {
                    he0Var.T();
                    i11 = -458753;
                    if ((i2 & 1) != 0 || he0Var.y()) {
                        if (i15 != 0) {
                            p01Var2 = m01.a;
                        }
                        if (i5 != 0) {
                            z3 = true;
                        }
                        if ((i3 & 8) != 0) {
                            cc1 cc1Var = uk.a;
                            i4 &= -7169;
                            jw1VarA = ow1.a(qk.g, he0Var);
                        }
                        if ((i3 & 16) != 0) {
                            cc1 cc1Var2 = uk.a;
                            apVar = (ap) he0Var.j(cp.a);
                            tkVar4 = apVar.W;
                            if (tkVar4 == null) {
                                tkVar4 = new tk(cp.c(apVar, np0.c), cp.c(apVar, np0.i), vo.b(np0.e, cp.c(apVar, np0.d)), vo.b(np0.g, cp.c(apVar, np0.f)));
                                apVar.W = tkVar4;
                            }
                            i4 &= -57345;
                            tkVar2 = tkVar4;
                        } else {
                            i11 = -458753;
                        }
                        if ((i3 & 32) != 0) {
                            cc1 cc1Var3 = uk.a;
                            i4 &= i11;
                            wkVar2 = new wk(np0.h);
                        }
                        if (i8 != 0) {
                            ac1Var3 = uk.a;
                        } else {
                            ac1Var3 = ac1Var;
                        }
                        i12 = i4;
                        ac1Var4 = ac1Var3;
                        tkVar3 = tkVar2;
                    } else {
                        he0Var.R();
                        if ((i3 & 8) != 0) {
                            i4 &= -7169;
                        }
                        if ((i3 & 16) != 0) {
                            i4 &= -57345;
                        }
                        if ((i3 & 32) != 0) {
                            i4 &= -458753;
                        }
                        i12 = i4;
                        tkVar3 = tkVar2;
                        ac1Var4 = ac1Var;
                    }
                    jw1 jw1Var3 = jw1VarA;
                    he0Var.q();
                    he0Var.W(1691738187);
                    objL = he0Var.L();
                    obj = fs.a;
                    if (objL == obj) {
                        objL = new f21();
                        he0Var.g0(objL);
                    }
                    f21Var = (f21) objL;
                    he0Var.p(false);
                    ac1 ac1Var5 = ac1Var4;
                    if (z3) {
                        j2 = tkVar3.a;
                    } else {
                        j2 = tkVar3.c;
                    }
                    if (z3) {
                        j3 = tkVar3.b;
                    } else {
                        j3 = tkVar3.d;
                    }
                    if (wkVar2 == null) {
                        he0Var.W(1691921830);
                        he0Var.p(false);
                        tkVar3 = tkVar3;
                        j2 = j2;
                        f21Var = f21Var;
                        z7 = z3;
                        wkVar4 = wkVar2;
                        f2 = 0.0f;
                        nbVar = null;
                    } else {
                        he0Var.W(-499611205);
                        i13 = ((i12 >> 9) & 896) | ((i12 >> 6) & 14);
                        objL2 = he0Var.L();
                        if (objL2 == obj) {
                            objL2 = new py1();
                            he0Var.g0(objL2);
                        }
                        py1Var = (py1) objL2;
                        zF = he0Var.f(f21Var);
                        f2 = 0.0f;
                        objL3 = he0Var.L();
                        if (zF || objL3 == obj) {
                            objL3 = new i(f21Var, py1Var, null, (byte) 5);
                            he0Var.g0(objL3);
                        }
                        qk.e((od0) objL3, he0Var, f21Var);
                        im0Var = (im0) oo.n0(py1Var);
                        if (z3 || (im0Var instanceof yi1) || !(im0Var instanceof xg0)) {
                            f3 = 0.0f;
                        } else {
                            f3 = wkVar2.a;
                        }
                        objL4 = he0Var.L();
                        if (objL4 == obj) {
                            objL4 = new la(new h20(f3), d91.u, null, 12);
                            he0Var.g0(objL4);
                        }
                        laVar = (la) objL4;
                        h20 h20Var = new h20(f3);
                        boolean zH2 = he0Var.h(laVar) | he0Var.c(f3) | ((((i13 & 14) ^ 6) <= 4 && he0Var.g(z3)) || (i13 & 6) == 4);
                        if ((((i13 & 896) ^ 384) > 256 || !he0Var.f(wkVar2)) && (i13 & 384) != 256) {
                        }
                        zH = zH2 | z4 | he0Var.h(im0Var);
                        objL5 = he0Var.L();
                        if (!zH || objL5 == obj) {
                            z7 = z3;
                            wkVar4 = wkVar2;
                            objL5 = new vk(laVar, f3, z7, wkVar4, im0Var, null);
                            he0Var.g0(objL5);
                        } else {
                            z7 = z3;
                            wkVar4 = wkVar2;
                        }
                        qk.e((od0) objL5, he0Var, h20Var);
                        nbVar = laVar.c;
                        he0Var.p(false);
                    }
                    if (nbVar != null) {
                        f4 = ((h20) nbVar.g.getValue()).f;
                    } else {
                        f4 = f2;
                    }
                    objL6 = he0Var.L();
                    if (objL6 == obj) {
                        objL6 = new q2((byte) 8);
                        he0Var.g0(objL6);
                    }
                    p01 p01VarA = qu1.a(p01Var2, (kd0) objL6);
                    uqVar2 = uqVar;
                    uq uqVarR = tm0.R(-535639973, new al(j3, ac1Var5, uqVar2), he0Var);
                    k40 k40Var = h22.a;
                    if (f21Var == null) {
                        he0Var.W(-1701037204);
                        objL7 = he0Var.L();
                        if (objL7 == obj) {
                            objL7 = new f21();
                            he0Var.g0(objL7);
                        }
                        he0Var.p(false);
                        f21Var2 = (f21) objL7;
                    } else {
                        he0Var.W(2023337163);
                        he0Var.p(false);
                        f21Var2 = f21Var;
                    }
                    ak1 ak1Var = h22.a;
                    float f5 = ((h20) he0Var.j(ak1Var)).f + f2;
                    wi2.d(new sc[]{ku.a.a(new vo(j3)), ak1Var.a(new h20(f5))}, tm0.R(849208527, new g22(p01VarA, jw1Var3, j2, f5, f21Var2, z7, zc0Var, f4, uqVarR), he0Var), he0Var, 56);
                    ac1Var2 = ac1Var5;
                    jw1Var2 = jw1Var3;
                    z6 = z7;
                    wkVar3 = wkVar4;
                } else {
                    uqVar2 = uqVar;
                    he0Var.R();
                    ac1Var2 = ac1Var;
                    z6 = z3;
                    jw1Var2 = jw1VarA;
                    tkVar3 = tkVar2;
                    wkVar3 = wkVar2;
                }
                el1VarR = he0Var.r();
                if (el1VarR != null) {
                    final uq uqVar3 = uqVar2;
                    final p01 p01Var3 = p01Var2;
                    final tk tkVar5 = tkVar3;
                    el1VarR.d = new od0() { // from class: xk
                        @Override // defpackage.od0
                        public final Object g(Object obj2, Object obj3) {
                            ((Integer) obj3).getClass();
                            yi.a(zc0Var, p01Var3, z6, jw1Var2, tkVar5, wkVar3, ac1Var2, uqVar3, (he0) obj2, ib1.v(i2 | 1), i3);
                            return nc2.a;
                        }
                    };
                }
            }
            i4 |= 384;
            z3 = z2;
            if ((i2 & 3072) == 0) {
                if ((i3 & 8) == 0) {
                    jw1VarA = jw1Var;
                    if (he0Var.f(jw1VarA)) {
                    }
                    i4 |= i16;
                } else {
                    jw1VarA = jw1Var;
                }
                i4 |= i16;
            } else {
                jw1VarA = jw1Var;
            }
            if ((i2 & 24576) == 0) {
                if ((i3 & 16) == 0) {
                    tkVar2 = tkVar;
                    if (he0Var.f(tkVar2)) {
                    }
                    i4 |= i17;
                } else {
                    tkVar2 = tkVar;
                }
                i4 |= i17;
            } else {
                tkVar2 = tkVar;
            }
            if ((196608 & i2) == 0) {
                if ((i3 & 32) == 0) {
                    wkVar2 = wkVar;
                    if (he0Var.f(wkVar2)) {
                    }
                    i4 |= i18;
                } else {
                    wkVar2 = wkVar;
                }
                i4 |= i18;
            } else {
                wkVar2 = wkVar;
            }
            if ((i3 & 64) != 0) {
                i4 |= 1572864;
            } else if ((i2 & 1572864) == 0) {
                if (he0Var.f(null)) {
                    i7 = 1048576;
                } else {
                    i7 = 524288;
                }
                i4 |= i7;
            }
            i8 = i3 & 128;
            if (i8 != 0) {
                i4 |= 12582912;
            } else if ((i2 & 12582912) == 0) {
                if (he0Var.f(ac1Var)) {
                    i9 = 8388608;
                } else {
                    i9 = 4194304;
                }
                i4 |= i9;
            }
            if ((i3 & 256) != 0) {
                i4 |= 100663296;
            } else if ((i2 & 100663296) == 0) {
                if (he0Var.f(null)) {
                    i10 = 67108864;
                } else {
                    i10 = 33554432;
                }
                i4 |= i10;
            }
            if ((805306368 & i2) == 0) {
                if (he0Var.h(uqVar)) {
                    i14 = 536870912;
                } else {
                    i14 = 268435456;
                }
                i4 |= i14;
            }
            z4 = true;
            if ((306783379 & i4) != 306783378) {
                z5 = true;
            } else {
                z5 = false;
            }
            if (he0Var.O(i4 & 1, z5)) {
                he0Var.T();
                i11 = -458753;
                if ((i2 & 1) != 0) {
                    if (i15 != 0) {
                        p01Var2 = m01.a;
                    }
                    if (i5 != 0) {
                        z3 = true;
                    }
                    if ((i3 & 8) != 0) {
                        cc1 cc1Var4 = uk.a;
                        i4 &= -7169;
                        jw1VarA = ow1.a(qk.g, he0Var);
                    }
                    if ((i3 & 16) != 0) {
                        cc1 cc1Var5 = uk.a;
                        apVar = (ap) he0Var.j(cp.a);
                        tkVar4 = apVar.W;
                        if (tkVar4 == null) {
                            tkVar4 = new tk(cp.c(apVar, np0.c), cp.c(apVar, np0.i), vo.b(np0.e, cp.c(apVar, np0.d)), vo.b(np0.g, cp.c(apVar, np0.f)));
                            apVar.W = tkVar4;
                        }
                        i4 &= -57345;
                        tkVar2 = tkVar4;
                    } else {
                        i11 = -458753;
                    }
                    if ((i3 & 32) != 0) {
                        cc1 cc1Var6 = uk.a;
                        i4 &= i11;
                        wkVar2 = new wk(np0.h);
                    }
                    if (i8 != 0) {
                        ac1Var3 = uk.a;
                    } else {
                        ac1Var3 = ac1Var;
                    }
                    i12 = i4;
                    ac1Var4 = ac1Var3;
                    tkVar3 = tkVar2;
                } else {
                    if (i15 != 0) {
                        p01Var2 = m01.a;
                    }
                    if (i5 != 0) {
                        z3 = true;
                    }
                    if ((i3 & 8) != 0) {
                        cc1 cc1Var7 = uk.a;
                        i4 &= -7169;
                        jw1VarA = ow1.a(qk.g, he0Var);
                    }
                    if ((i3 & 16) != 0) {
                        cc1 cc1Var8 = uk.a;
                        apVar = (ap) he0Var.j(cp.a);
                        tkVar4 = apVar.W;
                        if (tkVar4 == null) {
                            tkVar4 = new tk(cp.c(apVar, np0.c), cp.c(apVar, np0.i), vo.b(np0.e, cp.c(apVar, np0.d)), vo.b(np0.g, cp.c(apVar, np0.f)));
                            apVar.W = tkVar4;
                        }
                        i4 &= -57345;
                        tkVar2 = tkVar4;
                    } else {
                        i11 = -458753;
                    }
                    if ((i3 & 32) != 0) {
                        cc1 cc1Var9 = uk.a;
                        i4 &= i11;
                        wkVar2 = new wk(np0.h);
                    }
                    if (i8 != 0) {
                        ac1Var3 = uk.a;
                    } else {
                        ac1Var3 = ac1Var;
                    }
                    i12 = i4;
                    ac1Var4 = ac1Var3;
                    tkVar3 = tkVar2;
                }
                jw1 jw1Var4 = jw1VarA;
                he0Var.q();
                he0Var.W(1691738187);
                objL = he0Var.L();
                obj = fs.a;
                if (objL == obj) {
                    objL = new f21();
                    he0Var.g0(objL);
                }
                f21Var = (f21) objL;
                he0Var.p(false);
                ac1 ac1Var6 = ac1Var4;
                if (z3) {
                    j2 = tkVar3.a;
                } else {
                    j2 = tkVar3.c;
                }
                if (z3) {
                    j3 = tkVar3.b;
                } else {
                    j3 = tkVar3.d;
                }
                if (wkVar2 == null) {
                    he0Var.W(1691921830);
                    he0Var.p(false);
                    tkVar3 = tkVar3;
                    j2 = j2;
                    f21Var = f21Var;
                    z7 = z3;
                    wkVar4 = wkVar2;
                    f2 = 0.0f;
                    nbVar = null;
                } else {
                    he0Var.W(-499611205);
                    i13 = ((i12 >> 9) & 896) | ((i12 >> 6) & 14);
                    objL2 = he0Var.L();
                    if (objL2 == obj) {
                        objL2 = new py1();
                        he0Var.g0(objL2);
                    }
                    py1Var = (py1) objL2;
                    zF = he0Var.f(f21Var);
                    f2 = 0.0f;
                    objL3 = he0Var.L();
                    if (zF) {
                        objL3 = new i(f21Var, py1Var, null, (byte) 5);
                        he0Var.g0(objL3);
                    } else {
                        objL3 = new i(f21Var, py1Var, null, (byte) 5);
                        he0Var.g0(objL3);
                    }
                    qk.e((od0) objL3, he0Var, f21Var);
                    im0Var = (im0) oo.n0(py1Var);
                    if (z3) {
                        f3 = 0.0f;
                    } else {
                        f3 = wkVar2.a;
                    }
                    objL4 = he0Var.L();
                    if (objL4 == obj) {
                        objL4 = new la(new h20(f3), d91.u, null, 12);
                        he0Var.g0(objL4);
                    }
                    laVar = (la) objL4;
                    h20 h20Var2 = new h20(f3);
                    boolean zH3 = he0Var.h(laVar) | he0Var.c(f3) | ((((i13 & 14) ^ 6) <= 4 && he0Var.g(z3)) || (i13 & 6) == 4);
                    z4 = ((i13 & 896) ^ 384) > 256 ? false : false;
                    zH = zH3 | z4 | he0Var.h(im0Var);
                    objL5 = he0Var.L();
                    if (zH) {
                        z7 = z3;
                        wkVar4 = wkVar2;
                        objL5 = new vk(laVar, f3, z7, wkVar4, im0Var, null);
                        he0Var.g0(objL5);
                    } else {
                        z7 = z3;
                        wkVar4 = wkVar2;
                        objL5 = new vk(laVar, f3, z7, wkVar4, im0Var, null);
                        he0Var.g0(objL5);
                    }
                    qk.e((od0) objL5, he0Var, h20Var2);
                    nbVar = laVar.c;
                    he0Var.p(false);
                }
                if (nbVar != null) {
                    f4 = ((h20) nbVar.g.getValue()).f;
                } else {
                    f4 = f2;
                }
                objL6 = he0Var.L();
                if (objL6 == obj) {
                    objL6 = new q2((byte) 8);
                    he0Var.g0(objL6);
                }
                p01 p01VarA2 = qu1.a(p01Var2, (kd0) objL6);
                uqVar2 = uqVar;
                uq uqVarR2 = tm0.R(-535639973, new al(j3, ac1Var6, uqVar2), he0Var);
                k40 k40Var2 = h22.a;
                if (f21Var == null) {
                    he0Var.W(-1701037204);
                    objL7 = he0Var.L();
                    if (objL7 == obj) {
                        objL7 = new f21();
                        he0Var.g0(objL7);
                    }
                    he0Var.p(false);
                    f21Var2 = (f21) objL7;
                } else {
                    he0Var.W(2023337163);
                    he0Var.p(false);
                    f21Var2 = f21Var;
                }
                ak1 ak1Var2 = h22.a;
                float f6 = ((h20) he0Var.j(ak1Var2)).f + f2;
                wi2.d(new sc[]{ku.a.a(new vo(j3)), ak1Var2.a(new h20(f6))}, tm0.R(849208527, new g22(p01VarA2, jw1Var4, j2, f6, f21Var2, z7, zc0Var, f4, uqVarR2), he0Var), he0Var, 56);
                ac1Var2 = ac1Var6;
                jw1Var2 = jw1Var4;
                z6 = z7;
                wkVar3 = wkVar4;
            } else {
                uqVar2 = uqVar;
                he0Var.R();
                ac1Var2 = ac1Var;
                z6 = z3;
                jw1Var2 = jw1VarA;
                tkVar3 = tkVar2;
                wkVar3 = wkVar2;
            }
            el1VarR = he0Var.r();
            if (el1VarR != null) {
                final uq uqVar4 = uqVar2;
                final p01 p01Var4 = p01Var2;
                final tk tkVar6 = tkVar3;
                el1VarR.d = new od0() { // from class: xk
                    @Override // defpackage.od0
                    public final Object g(Object obj2, Object obj3) {
                        ((Integer) obj3).getClass();
                        yi.a(zc0Var, p01Var4, z6, jw1Var2, tkVar6, wkVar3, ac1Var2, uqVar4, (he0) obj2, ib1.v(i2 | 1), i3);
                        return nc2.a;
                    }
                };
            }
        }
        i4 |= 48;
        p01Var2 = p01Var;
        i5 = i3 & 4;
        if (i5 != 0) {
            if ((i2 & 384) == 0) {
                z3 = z2;
                if (he0Var.g(z3)) {
                    i6 = 256;
                } else {
                    i6 = 128;
                }
                i4 |= i6;
            }
            if ((i2 & 3072) == 0) {
                if ((i3 & 8) == 0) {
                    jw1VarA = jw1Var;
                    if (he0Var.f(jw1VarA)) {
                    }
                    i4 |= i16;
                } else {
                    jw1VarA = jw1Var;
                }
                i4 |= i16;
            } else {
                jw1VarA = jw1Var;
            }
            if ((i2 & 24576) == 0) {
                if ((i3 & 16) == 0) {
                    tkVar2 = tkVar;
                    if (he0Var.f(tkVar2)) {
                    }
                    i4 |= i17;
                } else {
                    tkVar2 = tkVar;
                }
                i4 |= i17;
            } else {
                tkVar2 = tkVar;
            }
            if ((196608 & i2) == 0) {
                if ((i3 & 32) == 0) {
                    wkVar2 = wkVar;
                    if (he0Var.f(wkVar2)) {
                    }
                    i4 |= i18;
                } else {
                    wkVar2 = wkVar;
                }
                i4 |= i18;
            } else {
                wkVar2 = wkVar;
            }
            if ((i3 & 64) != 0) {
                i4 |= 1572864;
            } else if ((i2 & 1572864) == 0) {
                if (he0Var.f(null)) {
                    i7 = 1048576;
                } else {
                    i7 = 524288;
                }
                i4 |= i7;
            }
            i8 = i3 & 128;
            if (i8 != 0) {
                i4 |= 12582912;
            } else if ((i2 & 12582912) == 0) {
                if (he0Var.f(ac1Var)) {
                    i9 = 8388608;
                } else {
                    i9 = 4194304;
                }
                i4 |= i9;
            }
            if ((i3 & 256) != 0) {
                i4 |= 100663296;
            } else if ((i2 & 100663296) == 0) {
                if (he0Var.f(null)) {
                    i10 = 67108864;
                } else {
                    i10 = 33554432;
                }
                i4 |= i10;
            }
            if ((805306368 & i2) == 0) {
                if (he0Var.h(uqVar)) {
                    i14 = 536870912;
                } else {
                    i14 = 268435456;
                }
                i4 |= i14;
            }
            z4 = true;
            if ((306783379 & i4) != 306783378) {
                z5 = true;
            } else {
                z5 = false;
            }
            if (he0Var.O(i4 & 1, z5)) {
                he0Var.T();
                i11 = -458753;
                if ((i2 & 1) != 0) {
                    if (i15 != 0) {
                        p01Var2 = m01.a;
                    }
                    if (i5 != 0) {
                        z3 = true;
                    }
                    if ((i3 & 8) != 0) {
                        cc1 cc1Var10 = uk.a;
                        i4 &= -7169;
                        jw1VarA = ow1.a(qk.g, he0Var);
                    }
                    if ((i3 & 16) != 0) {
                        cc1 cc1Var11 = uk.a;
                        apVar = (ap) he0Var.j(cp.a);
                        tkVar4 = apVar.W;
                        if (tkVar4 == null) {
                            tkVar4 = new tk(cp.c(apVar, np0.c), cp.c(apVar, np0.i), vo.b(np0.e, cp.c(apVar, np0.d)), vo.b(np0.g, cp.c(apVar, np0.f)));
                            apVar.W = tkVar4;
                        }
                        i4 &= -57345;
                        tkVar2 = tkVar4;
                    } else {
                        i11 = -458753;
                    }
                    if ((i3 & 32) != 0) {
                        cc1 cc1Var12 = uk.a;
                        i4 &= i11;
                        wkVar2 = new wk(np0.h);
                    }
                    if (i8 != 0) {
                        ac1Var3 = uk.a;
                    } else {
                        ac1Var3 = ac1Var;
                    }
                    i12 = i4;
                    ac1Var4 = ac1Var3;
                    tkVar3 = tkVar2;
                } else {
                    if (i15 != 0) {
                        p01Var2 = m01.a;
                    }
                    if (i5 != 0) {
                        z3 = true;
                    }
                    if ((i3 & 8) != 0) {
                        cc1 cc1Var13 = uk.a;
                        i4 &= -7169;
                        jw1VarA = ow1.a(qk.g, he0Var);
                    }
                    if ((i3 & 16) != 0) {
                        cc1 cc1Var14 = uk.a;
                        apVar = (ap) he0Var.j(cp.a);
                        tkVar4 = apVar.W;
                        if (tkVar4 == null) {
                            tkVar4 = new tk(cp.c(apVar, np0.c), cp.c(apVar, np0.i), vo.b(np0.e, cp.c(apVar, np0.d)), vo.b(np0.g, cp.c(apVar, np0.f)));
                            apVar.W = tkVar4;
                        }
                        i4 &= -57345;
                        tkVar2 = tkVar4;
                    } else {
                        i11 = -458753;
                    }
                    if ((i3 & 32) != 0) {
                        cc1 cc1Var15 = uk.a;
                        i4 &= i11;
                        wkVar2 = new wk(np0.h);
                    }
                    if (i8 != 0) {
                        ac1Var3 = uk.a;
                    } else {
                        ac1Var3 = ac1Var;
                    }
                    i12 = i4;
                    ac1Var4 = ac1Var3;
                    tkVar3 = tkVar2;
                }
                jw1 jw1Var5 = jw1VarA;
                he0Var.q();
                he0Var.W(1691738187);
                objL = he0Var.L();
                obj = fs.a;
                if (objL == obj) {
                    objL = new f21();
                    he0Var.g0(objL);
                }
                f21Var = (f21) objL;
                he0Var.p(false);
                ac1 ac1Var7 = ac1Var4;
                if (z3) {
                    j2 = tkVar3.a;
                } else {
                    j2 = tkVar3.c;
                }
                if (z3) {
                    j3 = tkVar3.b;
                } else {
                    j3 = tkVar3.d;
                }
                if (wkVar2 == null) {
                    he0Var.W(1691921830);
                    he0Var.p(false);
                    tkVar3 = tkVar3;
                    j2 = j2;
                    f21Var = f21Var;
                    z7 = z3;
                    wkVar4 = wkVar2;
                    f2 = 0.0f;
                    nbVar = null;
                } else {
                    he0Var.W(-499611205);
                    i13 = ((i12 >> 9) & 896) | ((i12 >> 6) & 14);
                    objL2 = he0Var.L();
                    if (objL2 == obj) {
                        objL2 = new py1();
                        he0Var.g0(objL2);
                    }
                    py1Var = (py1) objL2;
                    zF = he0Var.f(f21Var);
                    f2 = 0.0f;
                    objL3 = he0Var.L();
                    if (zF) {
                        objL3 = new i(f21Var, py1Var, null, (byte) 5);
                        he0Var.g0(objL3);
                    } else {
                        objL3 = new i(f21Var, py1Var, null, (byte) 5);
                        he0Var.g0(objL3);
                    }
                    qk.e((od0) objL3, he0Var, f21Var);
                    im0Var = (im0) oo.n0(py1Var);
                    if (z3) {
                        f3 = 0.0f;
                    } else {
                        f3 = wkVar2.a;
                    }
                    objL4 = he0Var.L();
                    if (objL4 == obj) {
                        objL4 = new la(new h20(f3), d91.u, null, 12);
                        he0Var.g0(objL4);
                    }
                    laVar = (la) objL4;
                    h20 h20Var3 = new h20(f3);
                    boolean zH4 = he0Var.h(laVar) | he0Var.c(f3) | ((((i13 & 14) ^ 6) <= 4 && he0Var.g(z3)) || (i13 & 6) == 4);
                    if (((i13 & 896) ^ 384) > 256) {
                    }
                    zH = zH4 | z4 | he0Var.h(im0Var);
                    objL5 = he0Var.L();
                    if (zH) {
                        z7 = z3;
                        wkVar4 = wkVar2;
                        objL5 = new vk(laVar, f3, z7, wkVar4, im0Var, null);
                        he0Var.g0(objL5);
                    } else {
                        z7 = z3;
                        wkVar4 = wkVar2;
                        objL5 = new vk(laVar, f3, z7, wkVar4, im0Var, null);
                        he0Var.g0(objL5);
                    }
                    qk.e((od0) objL5, he0Var, h20Var3);
                    nbVar = laVar.c;
                    he0Var.p(false);
                }
                if (nbVar != null) {
                    f4 = ((h20) nbVar.g.getValue()).f;
                } else {
                    f4 = f2;
                }
                objL6 = he0Var.L();
                if (objL6 == obj) {
                    objL6 = new q2((byte) 8);
                    he0Var.g0(objL6);
                }
                p01 p01VarA3 = qu1.a(p01Var2, (kd0) objL6);
                uqVar2 = uqVar;
                uq uqVarR3 = tm0.R(-535639973, new al(j3, ac1Var7, uqVar2), he0Var);
                k40 k40Var3 = h22.a;
                if (f21Var == null) {
                    he0Var.W(-1701037204);
                    objL7 = he0Var.L();
                    if (objL7 == obj) {
                        objL7 = new f21();
                        he0Var.g0(objL7);
                    }
                    he0Var.p(false);
                    f21Var2 = (f21) objL7;
                } else {
                    he0Var.W(2023337163);
                    he0Var.p(false);
                    f21Var2 = f21Var;
                }
                ak1 ak1Var3 = h22.a;
                float f7 = ((h20) he0Var.j(ak1Var3)).f + f2;
                wi2.d(new sc[]{ku.a.a(new vo(j3)), ak1Var3.a(new h20(f7))}, tm0.R(849208527, new g22(p01VarA3, jw1Var5, j2, f7, f21Var2, z7, zc0Var, f4, uqVarR3), he0Var), he0Var, 56);
                ac1Var2 = ac1Var7;
                jw1Var2 = jw1Var5;
                z6 = z7;
                wkVar3 = wkVar4;
            } else {
                uqVar2 = uqVar;
                he0Var.R();
                ac1Var2 = ac1Var;
                z6 = z3;
                jw1Var2 = jw1VarA;
                tkVar3 = tkVar2;
                wkVar3 = wkVar2;
            }
            el1VarR = he0Var.r();
            if (el1VarR != null) {
                final uq uqVar5 = uqVar2;
                final p01 p01Var5 = p01Var2;
                final tk tkVar7 = tkVar3;
                el1VarR.d = new od0() { // from class: xk
                    @Override // defpackage.od0
                    public final Object g(Object obj2, Object obj3) {
                        ((Integer) obj3).getClass();
                        yi.a(zc0Var, p01Var5, z6, jw1Var2, tkVar7, wkVar3, ac1Var2, uqVar5, (he0) obj2, ib1.v(i2 | 1), i3);
                        return nc2.a;
                    }
                };
            }
        }
        i4 |= 384;
        z3 = z2;
        if ((i2 & 3072) == 0) {
            if ((i3 & 8) == 0) {
                jw1VarA = jw1Var;
                if (he0Var.f(jw1VarA)) {
                }
                i4 |= i16;
            } else {
                jw1VarA = jw1Var;
            }
            i4 |= i16;
        } else {
            jw1VarA = jw1Var;
        }
        if ((i2 & 24576) == 0) {
            if ((i3 & 16) == 0) {
                tkVar2 = tkVar;
                if (he0Var.f(tkVar2)) {
                }
                i4 |= i17;
            } else {
                tkVar2 = tkVar;
            }
            i4 |= i17;
        } else {
            tkVar2 = tkVar;
        }
        if ((196608 & i2) == 0) {
            if ((i3 & 32) == 0) {
                wkVar2 = wkVar;
                if (he0Var.f(wkVar2)) {
                }
                i4 |= i18;
            } else {
                wkVar2 = wkVar;
            }
            i4 |= i18;
        } else {
            wkVar2 = wkVar;
        }
        if ((i3 & 64) != 0) {
            i4 |= 1572864;
        } else if ((i2 & 1572864) == 0) {
            if (he0Var.f(null)) {
                i7 = 1048576;
            } else {
                i7 = 524288;
            }
            i4 |= i7;
        }
        i8 = i3 & 128;
        if (i8 != 0) {
            i4 |= 12582912;
        } else if ((i2 & 12582912) == 0) {
            if (he0Var.f(ac1Var)) {
                i9 = 8388608;
            } else {
                i9 = 4194304;
            }
            i4 |= i9;
        }
        if ((i3 & 256) != 0) {
            i4 |= 100663296;
        } else if ((i2 & 100663296) == 0) {
            if (he0Var.f(null)) {
                i10 = 67108864;
            } else {
                i10 = 33554432;
            }
            i4 |= i10;
        }
        if ((805306368 & i2) == 0) {
            if (he0Var.h(uqVar)) {
                i14 = 536870912;
            } else {
                i14 = 268435456;
            }
            i4 |= i14;
        }
        z4 = true;
        if ((306783379 & i4) != 306783378) {
            z5 = true;
        } else {
            z5 = false;
        }
        if (he0Var.O(i4 & 1, z5)) {
            he0Var.T();
            i11 = -458753;
            if ((i2 & 1) != 0) {
                if (i15 != 0) {
                    p01Var2 = m01.a;
                }
                if (i5 != 0) {
                    z3 = true;
                }
                if ((i3 & 8) != 0) {
                    cc1 cc1Var16 = uk.a;
                    i4 &= -7169;
                    jw1VarA = ow1.a(qk.g, he0Var);
                }
                if ((i3 & 16) != 0) {
                    cc1 cc1Var17 = uk.a;
                    apVar = (ap) he0Var.j(cp.a);
                    tkVar4 = apVar.W;
                    if (tkVar4 == null) {
                        tkVar4 = new tk(cp.c(apVar, np0.c), cp.c(apVar, np0.i), vo.b(np0.e, cp.c(apVar, np0.d)), vo.b(np0.g, cp.c(apVar, np0.f)));
                        apVar.W = tkVar4;
                    }
                    i4 &= -57345;
                    tkVar2 = tkVar4;
                } else {
                    i11 = -458753;
                }
                if ((i3 & 32) != 0) {
                    cc1 cc1Var18 = uk.a;
                    i4 &= i11;
                    wkVar2 = new wk(np0.h);
                }
                if (i8 != 0) {
                    ac1Var3 = uk.a;
                } else {
                    ac1Var3 = ac1Var;
                }
                i12 = i4;
                ac1Var4 = ac1Var3;
                tkVar3 = tkVar2;
            } else {
                if (i15 != 0) {
                    p01Var2 = m01.a;
                }
                if (i5 != 0) {
                    z3 = true;
                }
                if ((i3 & 8) != 0) {
                    cc1 cc1Var19 = uk.a;
                    i4 &= -7169;
                    jw1VarA = ow1.a(qk.g, he0Var);
                }
                if ((i3 & 16) != 0) {
                    cc1 cc1Var110 = uk.a;
                    apVar = (ap) he0Var.j(cp.a);
                    tkVar4 = apVar.W;
                    if (tkVar4 == null) {
                        tkVar4 = new tk(cp.c(apVar, np0.c), cp.c(apVar, np0.i), vo.b(np0.e, cp.c(apVar, np0.d)), vo.b(np0.g, cp.c(apVar, np0.f)));
                        apVar.W = tkVar4;
                    }
                    i4 &= -57345;
                    tkVar2 = tkVar4;
                } else {
                    i11 = -458753;
                }
                if ((i3 & 32) != 0) {
                    cc1 cc1Var111 = uk.a;
                    i4 &= i11;
                    wkVar2 = new wk(np0.h);
                }
                if (i8 != 0) {
                    ac1Var3 = uk.a;
                } else {
                    ac1Var3 = ac1Var;
                }
                i12 = i4;
                ac1Var4 = ac1Var3;
                tkVar3 = tkVar2;
            }
            jw1 jw1Var6 = jw1VarA;
            he0Var.q();
            he0Var.W(1691738187);
            objL = he0Var.L();
            obj = fs.a;
            if (objL == obj) {
                objL = new f21();
                he0Var.g0(objL);
            }
            f21Var = (f21) objL;
            he0Var.p(false);
            ac1 ac1Var8 = ac1Var4;
            if (z3) {
                j2 = tkVar3.a;
            } else {
                j2 = tkVar3.c;
            }
            if (z3) {
                j3 = tkVar3.b;
            } else {
                j3 = tkVar3.d;
            }
            if (wkVar2 == null) {
                he0Var.W(1691921830);
                he0Var.p(false);
                tkVar3 = tkVar3;
                j2 = j2;
                f21Var = f21Var;
                z7 = z3;
                wkVar4 = wkVar2;
                f2 = 0.0f;
                nbVar = null;
            } else {
                he0Var.W(-499611205);
                i13 = ((i12 >> 9) & 896) | ((i12 >> 6) & 14);
                objL2 = he0Var.L();
                if (objL2 == obj) {
                    objL2 = new py1();
                    he0Var.g0(objL2);
                }
                py1Var = (py1) objL2;
                zF = he0Var.f(f21Var);
                f2 = 0.0f;
                objL3 = he0Var.L();
                if (zF) {
                    objL3 = new i(f21Var, py1Var, null, (byte) 5);
                    he0Var.g0(objL3);
                } else {
                    objL3 = new i(f21Var, py1Var, null, (byte) 5);
                    he0Var.g0(objL3);
                }
                qk.e((od0) objL3, he0Var, f21Var);
                im0Var = (im0) oo.n0(py1Var);
                if (z3) {
                    f3 = 0.0f;
                } else {
                    f3 = wkVar2.a;
                }
                objL4 = he0Var.L();
                if (objL4 == obj) {
                    objL4 = new la(new h20(f3), d91.u, null, 12);
                    he0Var.g0(objL4);
                }
                laVar = (la) objL4;
                h20 h20Var4 = new h20(f3);
                boolean zH5 = he0Var.h(laVar) | he0Var.c(f3) | ((((i13 & 14) ^ 6) <= 4 && he0Var.g(z3)) || (i13 & 6) == 4);
                if (((i13 & 896) ^ 384) > 256) {
                }
                zH = zH5 | z4 | he0Var.h(im0Var);
                objL5 = he0Var.L();
                if (zH) {
                    z7 = z3;
                    wkVar4 = wkVar2;
                    objL5 = new vk(laVar, f3, z7, wkVar4, im0Var, null);
                    he0Var.g0(objL5);
                } else {
                    z7 = z3;
                    wkVar4 = wkVar2;
                    objL5 = new vk(laVar, f3, z7, wkVar4, im0Var, null);
                    he0Var.g0(objL5);
                }
                qk.e((od0) objL5, he0Var, h20Var4);
                nbVar = laVar.c;
                he0Var.p(false);
            }
            if (nbVar != null) {
                f4 = ((h20) nbVar.g.getValue()).f;
            } else {
                f4 = f2;
            }
            objL6 = he0Var.L();
            if (objL6 == obj) {
                objL6 = new q2((byte) 8);
                he0Var.g0(objL6);
            }
            p01 p01VarA4 = qu1.a(p01Var2, (kd0) objL6);
            uqVar2 = uqVar;
            uq uqVarR4 = tm0.R(-535639973, new al(j3, ac1Var8, uqVar2), he0Var);
            k40 k40Var4 = h22.a;
            if (f21Var == null) {
                he0Var.W(-1701037204);
                objL7 = he0Var.L();
                if (objL7 == obj) {
                    objL7 = new f21();
                    he0Var.g0(objL7);
                }
                he0Var.p(false);
                f21Var2 = (f21) objL7;
            } else {
                he0Var.W(2023337163);
                he0Var.p(false);
                f21Var2 = f21Var;
            }
            ak1 ak1Var4 = h22.a;
            float f8 = ((h20) he0Var.j(ak1Var4)).f + f2;
            wi2.d(new sc[]{ku.a.a(new vo(j3)), ak1Var4.a(new h20(f8))}, tm0.R(849208527, new g22(p01VarA4, jw1Var6, j2, f8, f21Var2, z7, zc0Var, f4, uqVarR4), he0Var), he0Var, 56);
            ac1Var2 = ac1Var8;
            jw1Var2 = jw1Var6;
            z6 = z7;
            wkVar3 = wkVar4;
        } else {
            uqVar2 = uqVar;
            he0Var.R();
            ac1Var2 = ac1Var;
            z6 = z3;
            jw1Var2 = jw1VarA;
            tkVar3 = tkVar2;
            wkVar3 = wkVar2;
        }
        el1VarR = he0Var.r();
        if (el1VarR != null) {
            final uq uqVar6 = uqVar2;
            final p01 p01Var6 = p01Var2;
            final tk tkVar8 = tkVar3;
            el1VarR.d = new od0() { // from class: xk
                @Override // defpackage.od0
                public final Object g(Object obj2, Object obj3) {
                    ((Integer) obj3).getClass();
                    yi.a(zc0Var, p01Var6, z6, jw1Var2, tkVar8, wkVar3, ac1Var2, uqVar6, (he0) obj2, ib1.v(i2 | 1), i3);
                    return nc2.a;
                }
            };
        }
    }

    public static final void b(a62 a62Var, uq uqVar, he0 he0Var, int i2) {
        int i3;
        p01 p01VarR0;
        he0Var.X(1533506138);
        byte b2 = 2;
        if ((i2 & 6) == 0) {
            i3 = (he0Var.h(a62Var) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= he0Var.h(uqVar) ? 32 : 16;
        }
        byte b3 = 0;
        if (he0Var.O(i3 & 1, (i3 & 19) != 18)) {
            he0Var.W(-885604480);
            if (a62Var.i()) {
                gv gvVar = null;
                p01VarR0 = tx.r0(p5.X(new s52(a62Var, gvVar, b3)), a62Var.y, new t52(a62Var, null), new u52(a62Var, gvVar, b3), new lv(a62Var, b2));
            } else {
                p01VarR0 = m01.a;
            }
            na1.b(p01VarR0, uqVar, he0Var, i3 & 112);
            he0Var.p(false);
        } else {
            he0Var.R();
        }
        el1 el1VarR = he0Var.r();
        if (el1VarR != null) {
            el1VarR.d = new qp(a62Var, uqVar, i2, b3);
        }
    }

    public static final void c(final Object obj, final int i2, final ns0 ns0Var, final uq uqVar, he0 he0Var, final int i3) {
        int i4;
        he0Var.X(872548579);
        if ((i3 & 6) == 0) {
            i4 = (he0Var.h(obj) ? 4 : 2) | i3;
        } else {
            i4 = i3;
        }
        if ((i3 & 48) == 0) {
            i4 |= he0Var.d(i2) ? 32 : 16;
        }
        if ((i3 & 384) == 0) {
            i4 |= he0Var.h(ns0Var) ? 256 : 128;
        }
        if ((i3 & 3072) == 0) {
            i4 |= he0Var.h(uqVar) ? 2048 : 1024;
        }
        if (he0Var.O(i4 & 1, (i4 & 1171) != 1170)) {
            boolean zF = he0Var.f(obj) | he0Var.f(ns0Var);
            Object objL = he0Var.L();
            Object obj2 = fs.a;
            if (zF || objL == obj2) {
                objL = new ls0(obj, ns0Var);
                he0Var.g0(objL);
            }
            ls0 ls0Var = (ls0) objL;
            ls0Var.c = i2;
            jd1 jd1Var = ls0Var.g;
            ak1 ak1Var = nf1.a;
            ls0 ls0Var2 = (ls0) he0Var.j(ak1Var);
            ux1 ux1VarJ = ib1.j();
            kd0 kd0VarE = ux1VarJ != null ? ux1VarJ.e() : null;
            ux1 ux1VarL = ib1.l(ux1VarJ);
            try {
                if (ls0Var2 != ((ls0) jd1Var.getValue())) {
                    jd1Var.setValue(ls0Var2);
                    if (ls0Var.d > 0) {
                        ls0 ls0Var3 = ls0Var.e;
                        if (ls0Var3 != null) {
                            ls0Var3.b();
                        }
                        if (ls0Var2 != null) {
                            ls0Var2.a();
                        } else {
                            ls0Var2 = null;
                        }
                        ls0Var.e = ls0Var2;
                    }
                }
                ib1.s(ux1VarJ, ux1VarL, kd0VarE);
                boolean zF2 = he0Var.f(ls0Var);
                Object objL2 = he0Var.L();
                if (zF2 || objL2 == obj2) {
                    objL2 = new q(ls0Var, (byte) 13);
                    he0Var.g0(objL2);
                }
                qk.c(ls0Var, (kd0) objL2, he0Var);
                wi2.a(ak1Var.a(ls0Var), uqVar, he0Var, ((i4 >> 6) & 112) | 8);
            } catch (Throwable th) {
                ib1.s(ux1VarJ, ux1VarL, kd0VarE);
                throw th;
            }
        } else {
            he0Var.R();
        }
        el1 el1VarR = he0Var.r();
        if (el1VarR != null) {
            el1VarR.d = new od0() { // from class: ms0
                @Override // defpackage.od0
                public final Object g(Object obj3, Object obj4) {
                    ((Integer) obj4).getClass();
                    yi.c(obj, i2, ns0Var, uqVar, (he0) obj3, ib1.v(i3 | 1));
                    return nc2.a;
                }
            };
        }
    }

    public static final void d(p01 p01Var, ak1 ak1Var, uq uqVar, he0 he0Var, int i2) {
        int i3;
        uq uqVar2 = wi2.j;
        he0Var.X(-714464401);
        if ((i2 & 6) == 0) {
            i3 = (he0Var.f(p01Var) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= he0Var.f(ak1Var) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i3 |= he0Var.h(uqVar2) ? 256 : 128;
        }
        if ((i2 & 3072) == 0) {
            i3 |= he0Var.h(uqVar) ? 2048 : 1024;
        }
        if (he0Var.O(i3 & 1, (i3 & 1171) != 1170)) {
            Object objL = he0Var.L();
            if (objL == fs.a) {
                Object jd1Var = new jd1(null, v01.i);
                he0Var.g0(jd1Var);
                objL = jd1Var;
            }
            dh dhVarG = g(uqVar2, he0Var, (i3 >> 6) & 14);
            wi2.a(ak1Var.a(dhVarG), tm0.R(274270255, new eh(p01Var, (d31) objL, uqVar, dhVarG), he0Var), he0Var, 56);
        } else {
            he0Var.R();
        }
        el1 el1VarR = he0Var.r();
        if (el1VarR != null) {
            el1VarR.d = new x8((Object) p01Var, (Object) ak1Var, (wd0) uqVar, i2, (byte) 1);
        }
    }

    public static final void e(final zc0 zc0Var, p01 p01Var, boolean z2, jw1 jw1Var, tk tkVar, ac1 ac1Var, final uq uqVar, he0 he0Var, final int i2) {
        final p01 p01Var2;
        final boolean z3;
        final jw1 jw1Var2;
        final tk tkVar2;
        final ac1 ac1Var2;
        tk tkVar3;
        int i3;
        p01 p01Var3;
        ac1 ac1Var3;
        jw1 jw1Var3;
        boolean z4;
        tk tkVar4;
        he0Var.X(-1061374109);
        int i4 = i2 | (he0Var.h(zc0Var) ? 4 : 2) | 115025328;
        if (he0Var.O(i4 & 1, (306783379 & i4) != 306783378)) {
            he0Var.T();
            if ((i2 & 1) == 0 || he0Var.y()) {
                cc1 cc1Var = uk.a;
                jw1 jw1VarA = ow1.a(qk.g, he0Var);
                ap apVar = (ap) he0Var.j(cp.a);
                tk tkVar5 = apVar.X;
                if (tkVar5 == null) {
                    long j2 = vo.f;
                    tkVar3 = new tk(j2, cp.c(apVar, bp.k), j2, vo.b(wi2.q, cp.c(apVar, wi2.p)));
                    apVar.X = tkVar3;
                } else {
                    tkVar3 = tkVar5;
                }
                cc1 cc1Var2 = uk.b;
                i3 = i4 & (-64513);
                p01Var3 = m01.a;
                ac1Var3 = cc1Var2;
                jw1Var3 = jw1VarA;
                z4 = true;
                tkVar4 = tkVar3;
            } else {
                he0Var.R();
                z4 = z2;
                jw1Var3 = jw1Var;
                tkVar4 = tkVar;
                ac1Var3 = ac1Var;
                i3 = i4 & (-64513);
                p01Var3 = p01Var;
            }
            he0Var.q();
            a(zc0Var, p01Var3, z4, jw1Var3, tkVar4, null, ac1Var3, uqVar, he0Var, i3 & 2147483646, 0);
            jw1Var2 = jw1Var3;
            ac1Var2 = ac1Var3;
            p01Var2 = p01Var3;
            tkVar2 = tkVar4;
            z3 = z4;
        } else {
            he0Var.R();
            p01Var2 = p01Var;
            z3 = z2;
            jw1Var2 = jw1Var;
            tkVar2 = tkVar;
            ac1Var2 = ac1Var;
        }
        el1 el1VarR = he0Var.r();
        if (el1VarR != null) {
            el1VarR.d = new od0(p01Var2, z3, jw1Var2, tkVar2, ac1Var2, uqVar, i2) { // from class: yk
                public final /* synthetic */ p01 g;
                public final /* synthetic */ boolean h;
                public final /* synthetic */ jw1 i;
                public final /* synthetic */ tk j;
                public final /* synthetic */ ac1 k;
                public final /* synthetic */ uq l;

                @Override // defpackage.od0
                public final Object g(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iV = ib1.v(805306369);
                    yi.e(this.f, this.g, this.h, this.i, this.j, this.k, this.l, (he0) obj, iV);
                    return nc2.a;
                }
            };
        }
    }

    public static float f(EdgeEffect edgeEffect, float f2, float f3, yz yzVar) {
        float f4 = p40.a;
        double dB = yzVar.b() * 386.0878f * 160.0f * 0.84f;
        double dAbs = Math.abs(f2) * 0.35f;
        double d2 = ((double) p40.a) * dB;
        float fExp = (float) (Math.exp((p40.b / p40.c) * Math.log(dAbs / d2)) * d2);
        int i2 = Build.VERSION.SDK_INT;
        if (fExp > (i2 >= 31 ? u5.d(edgeEffect) : 0.0f) * f3) {
            return 0.0f;
        }
        int iP = vy0.P(f2);
        if (i2 >= 31) {
            edgeEffect.onAbsorb(iP);
            return f2;
        }
        if (edgeEffect.isFinished()) {
            edgeEffect.onAbsorb(iP);
        }
        return f2;
    }

    public static final dh g(uq uqVar, he0 he0Var, int i2) {
        byte b2 = 4;
        boolean z2 = (((i2 & 14) ^ 6) > 4 && he0Var.f(uqVar)) || (i2 & 6) == 4;
        Object objL = he0Var.L();
        Object obj = fs.a;
        if (z2 || objL == obj) {
            objL = new dh(uqVar);
            he0Var.g0(objL);
        }
        dh dhVar = (dh) objL;
        boolean zF = he0Var.f(dhVar);
        Object objL2 = he0Var.L();
        if (zF || objL2 == obj) {
            objL2 = new q(dhVar, b2);
            he0Var.g0(objL2);
        }
        qk.c(dhVar, (kd0) objL2, he0Var);
        return dhVar;
    }

    public static final p01 h(p01 p01Var, oj ojVar) {
        return p01Var.c(new mj(ojVar));
    }

    public static void i(int i2) {
        if (2 > i2 || i2 >= 37) {
            StringBuilder sbQ = hz1.q(i2, "radix ", " was not in valid range ");
            sbQ.append(new am0(2, 36, 1));
            throw new IllegalArgumentException(sbQ.toString());
        }
    }

    public static final d31 j(f21 f21Var, he0 he0Var, int i2) {
        Object objL = he0Var.L();
        wg wgVar = fs.a;
        if (objL == wgVar) {
            objL = u71.m(Boolean.FALSE);
            he0Var.g0(objL);
        }
        d31 d31Var = (d31) objL;
        boolean z2 = (((i2 & 14) ^ 6) > 4 && he0Var.f(f21Var)) || (i2 & 6) == 4;
        Object objL2 = he0Var.L();
        if (z2 || objL2 == wgVar) {
            objL2 = new i(f21Var, d31Var, null, (byte) 12);
            he0Var.g0(objL2);
        }
        qk.e((od0) objL2, he0Var, f21Var);
        return d31Var;
    }

    public static byte[] k(k00[] k00VarArr, byte[] bArr) throws IOException {
        int i2 = 0;
        int length = 0;
        for (k00 k00Var : k00VarArr) {
            length += ((((k00Var.g * 2) + 7) & (-8)) / 8) + (k00Var.e * 2) + s(k00Var.a, k00Var.b, bArr).getBytes(StandardCharsets.UTF_8).length + 16 + k00Var.f;
        }
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream(length);
        if (Arrays.equals(bArr, qk.r)) {
            int length2 = k00VarArr.length;
            while (i2 < length2) {
                k00 k00Var2 = k00VarArr[i2];
                V(byteArrayOutputStream, k00Var2, s(k00Var2.a, k00Var2.b, bArr));
                U(byteArrayOutputStream, k00Var2);
                i2++;
            }
        } else {
            for (k00 k00Var3 : k00VarArr) {
                V(byteArrayOutputStream, k00Var3, s(k00Var3.a, k00Var3.b, bArr));
            }
            int length3 = k00VarArr.length;
            while (i2 < length3) {
                U(byteArrayOutputStream, k00VarArr[i2]);
                i2++;
            }
        }
        if (byteArrayOutputStream.size() == length) {
            return byteArrayOutputStream.toByteArray();
        }
        throw new IllegalStateException("The bytes saved do not match expectation. actual=" + byteArrayOutputStream.size() + " expected=" + length);
    }

    public static final p01 l(p01 p01Var, kd0 kd0Var) {
        return p01Var.c(new r30(kd0Var));
    }

    public static final p01 m(p01 p01Var, kd0 kd0Var) {
        return p01Var.c(new z30(kd0Var));
    }

    public static final p01 n(p01 p01Var, kd0 kd0Var) {
        return p01Var.c(new a40(kd0Var));
    }

    public static final boolean o(tu1 tu1Var) {
        return !tu1Var.k().f.c(xu1.j);
    }

    public static final boolean p(char c2, char c3, boolean z2) {
        if (c2 == c3) {
            return true;
        }
        if (!z2) {
            return false;
        }
        char upperCase = Character.toUpperCase(c2);
        char upperCase2 = Character.toUpperCase(c3);
        return upperCase == upperCase2 || Character.toLowerCase(upperCase) == Character.toLowerCase(upperCase2);
    }

    public static long q(int i2, int i3, int i4, int i5) {
        int i6 = 262142;
        int iMin = Math.min(i4, 262142);
        int iMin2 = i5 == Integer.MAX_VALUE ? Integer.MAX_VALUE : Math.min(i5, 262142);
        int i7 = iMin2 == Integer.MAX_VALUE ? iMin : iMin2;
        if (i7 >= 8191) {
            if (i7 < 32767) {
                i6 = 65534;
            } else if (i7 < 65535) {
                i6 = 32766;
            } else {
                if (i7 >= 262143) {
                    eu.l(i7);
                    dk.d();
                    return 0L;
                }
                i6 = 8190;
            }
        }
        return eu.a(Math.min(i6, i2), i3 != Integer.MAX_VALUE ? Math.min(i6, i3) : Integer.MAX_VALUE, iMin, iMin2);
    }

    public static long r(int i2, int i3, int i4, int i5) {
        int i6 = 262142;
        int iMin = Math.min(i2, 262142);
        int iMin2 = i3 == Integer.MAX_VALUE ? Integer.MAX_VALUE : Math.min(i3, 262142);
        int i7 = iMin2 == Integer.MAX_VALUE ? iMin : iMin2;
        if (i7 >= 8191) {
            if (i7 < 32767) {
                i6 = 65534;
            } else if (i7 < 65535) {
                i6 = 32766;
            } else {
                if (i7 >= 262143) {
                    eu.l(i7);
                    dk.d();
                    return 0L;
                }
                i6 = 8190;
            }
        }
        return eu.a(iMin, iMin2, Math.min(i6, i4), i5 != Integer.MAX_VALUE ? Math.min(i6, i5) : Integer.MAX_VALUE);
    }

    public static String s(String str, String str2, byte[] bArr) {
        byte[] bArr2 = qk.s;
        byte[] bArr3 = qk.t;
        Object obj = (Arrays.equals(bArr, bArr3) || Arrays.equals(bArr, bArr2)) ? ":" : "!";
        if (str.length() <= 0) {
            if ("!".equals(obj)) {
                return str2.replace(":", "!");
            }
            if (":".equals(obj)) {
                return str2.replace("!", ":");
            }
        } else {
            if (str2.equals("classes.dex")) {
                return str;
            }
            if (str2.contains("!") || str2.contains(":")) {
                if ("!".equals(obj)) {
                    return str2.replace(":", "!");
                }
                if (":".equals(obj)) {
                    return str2.replace("!", ":");
                }
            } else if (!str2.endsWith(".apk")) {
                return hz1.p(new StringBuilder(str), (Arrays.equals(bArr, bArr3) || Arrays.equals(bArr, bArr2)) ? ":" : "!", str2);
            }
        }
        return str2;
    }

    public static String t(g50 g50Var, int i2) {
        g50Var.getClass();
        if (i2 <= 16777215) {
            return String.valueOf(i2);
        }
        try {
            Context context = g50Var.a;
            context.getClass();
            String resourceName = context.getResources().getResourceName(i2);
            resourceName.getClass();
            return resourceName;
        } catch (Resources.NotFoundException unused) {
            return String.valueOf(i2);
        }
    }

    public static final float u(Layout layout, int i2, Paint paint) {
        float fAbs;
        float width;
        float lineLeft = layout.getLineLeft(i2);
        ThreadLocal threadLocal = y62.a;
        if (layout.getEllipsisCount(i2) <= 0 || layout.getParagraphDirection(i2) != 1 || lineLeft >= 0.0f) {
            return 0.0f;
        }
        float fMeasureText = paint.measureText("…") + (layout.getPrimaryHorizontal(layout.getEllipsisStart(i2) + layout.getLineStart(i2)) - lineLeft);
        Layout.Alignment paragraphAlignment = layout.getParagraphAlignment(i2);
        if ((paragraphAlignment == null ? -1 : dj0.a[paragraphAlignment.ordinal()]) == 1) {
            fAbs = Math.abs(lineLeft);
            width = (layout.getWidth() - fMeasureText) / 2.0f;
        } else {
            fAbs = Math.abs(lineLeft);
            width = layout.getWidth() - fMeasureText;
        }
        return width + fAbs;
    }

    public static final float v(Layout layout, int i2, Paint paint) {
        float width;
        float width2;
        ThreadLocal threadLocal = y62.a;
        if (layout.getEllipsisCount(i2) <= 0) {
            return 0.0f;
        }
        if (layout.getParagraphDirection(i2) != -1 || layout.getWidth() >= layout.getLineRight(i2)) {
            return 0.0f;
        }
        float fMeasureText = paint.measureText("…") + (layout.getLineRight(i2) - layout.getPrimaryHorizontal(layout.getEllipsisStart(i2) + layout.getLineStart(i2)));
        Layout.Alignment paragraphAlignment = layout.getParagraphAlignment(i2);
        if ((paragraphAlignment != null ? dj0.a[paragraphAlignment.ordinal()] : -1) == 1) {
            width = layout.getWidth() - layout.getLineRight(i2);
            width2 = (layout.getWidth() - fMeasureText) / 2.0f;
        } else {
            width = layout.getWidth() - layout.getLineRight(i2);
            width2 = layout.getWidth() - fMeasureText;
        }
        return width - width2;
    }

    public static nv1 w(k41 k41Var) {
        k41Var.getClass();
        return pv1.u(k41Var, new au0((byte) 12));
    }

    public static final boolean x(tu1 tu1Var) {
        Object objG = tu1Var.d.f.g(xu1.K);
        if (objG == null) {
            objG = null;
        }
        l82 l82Var = (l82) objG;
        x21 x21Var = tu1Var.d.f;
        Object objG2 = x21Var.g(xu1.z);
        if (objG2 == null) {
            objG2 = null;
        }
        boolean z2 = l82Var != null;
        Object objG3 = x21Var.g(xu1.J);
        if (((Boolean) (objG3 != null ? objG3 : null)) != null) {
            return true;
        }
        return z2;
    }

    public static final String y(tu1 tu1Var, Resources resources) {
        int iOrdinal;
        pu1 pu1Var = tu1Var.d;
        pu1 pu1Var2 = tu1Var.d;
        Object objG = pu1Var.f.g(xu1.b);
        String string = null;
        if (objG == null) {
            objG = null;
        }
        x21 x21Var = pu1Var2.f;
        Object objG2 = x21Var.g(xu1.K);
        if (objG2 == null) {
            objG2 = null;
        }
        l82 l82Var = (l82) objG2;
        Object objG3 = x21Var.g(xu1.z);
        if (objG3 == null) {
            objG3 = null;
        }
        if (l82Var != null && (iOrdinal = l82Var.ordinal()) != 0 && iOrdinal != 1) {
            if (iOrdinal != 2) {
                dk.n();
                return null;
            }
            if (objG == null) {
                objG = resources.getString(R.string.indeterminate);
            }
        }
        Object objG4 = x21Var.g(xu1.J);
        if (objG4 == null) {
            objG4 = null;
        }
        Boolean bool = (Boolean) objG4;
        if (bool != null) {
            boolean zBooleanValue = bool.booleanValue();
            if (objG == null) {
                objG = zBooleanValue ? resources.getString(R.string.selected) : resources.getString(R.string.not_selected);
            }
        }
        Object objG5 = x21Var.g(xu1.c);
        if (objG5 == null) {
            objG5 = null;
        }
        uj1 uj1Var = (uj1) objG5;
        if (uj1Var != null) {
            if (uj1Var != uj1.b) {
                if (objG == null) {
                    objG = resources.getString(R.string.template_percent, 0);
                }
            } else if (objG == null) {
                objG = resources.getString(R.string.in_progress);
            }
        }
        av1 av1Var = xu1.G;
        if (x21Var.c(av1Var)) {
            x21 x21Var2 = new tu1(tu1Var.a, true, tu1Var.c, pu1Var2).k().f;
            Object objG6 = x21Var2.g(xu1.a);
            if (objG6 == null) {
                objG6 = null;
            }
            Collection collection = (Collection) objG6;
            if (collection == null || collection.isEmpty()) {
                Object objG7 = x21Var2.g(xu1.C);
                if (objG7 == null) {
                    objG7 = null;
                }
                Collection collection2 = (Collection) objG7;
                if (collection2 == null || collection2.isEmpty()) {
                    Object objG8 = x21Var2.g(av1Var);
                    if (objG8 == null) {
                        objG8 = null;
                    }
                    CharSequence charSequence = (CharSequence) objG8;
                    if (charSequence == null || charSequence.length() == 0) {
                        string = resources.getString(R.string.state_empty);
                    }
                }
            }
            objG = string;
        }
        return (String) objG;
    }

    public static final xb z(tu1 tu1Var) {
        Object objG = tu1Var.d.f.g(xu1.G);
        if (objG == null) {
            objG = null;
        }
        xb xbVar = (xb) objG;
        Object objG2 = tu1Var.d.f.g(xu1.C);
        if (objG2 == null) {
            objG2 = null;
        }
        List list = (List) objG2;
        return xbVar == null ? list != null ? (xb) oo.h0(list) : null : xbVar;
    }
}
