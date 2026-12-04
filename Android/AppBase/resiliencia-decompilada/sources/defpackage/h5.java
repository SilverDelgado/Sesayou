package defpackage;

import android.accessibilityservice.AccessibilityServiceInfo;
import android.content.res.Resources;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Region;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.Parcelable;
import android.os.SystemClock;
import android.os.Trace;
import android.util.Log;
import android.view.View;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityManager;
import android.view.accessibility.AccessibilityNodeInfo;
import es.uma.seguridad.appbase.R;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class h5 extends w0 implements View.OnAttachStateChangeListener, AccessibilityManager.AccessibilityStateChangeListener, AccessibilityManager.TouchExplorationStateChangeListener {
    public static final c21 S;
    public final jf A;
    public final ik B;
    public boolean C;
    public d5 D;
    public d21 E;
    public final e21 F;
    public final b21 G;
    public final b21 H;
    public final String I;
    public final String J;
    public final ke K;
    public final d21 L;
    public uu1 M;
    public boolean N;
    public final b21 O;
    public final t P;
    public final ArrayList Q;
    public final g5 R;
    public final b5 i;
    public int j = Integer.MIN_VALUE;
    public final g5 k = new g5(this, 0);
    public final AccessibilityManager l;
    public long m;
    public List n;
    public final c5 o;
    public int p;
    public int q;
    public n1 r;
    public n1 s;
    public boolean t;
    public final d21 u;
    public final d21 v;
    public final ez1 w;
    public final ez1 x;
    public int y;
    public Integer z;

    static {
        int[] iArr = {R.id.accessibility_custom_action_0, R.id.accessibility_custom_action_1, R.id.accessibility_custom_action_2, R.id.accessibility_custom_action_3, R.id.accessibility_custom_action_4, R.id.accessibility_custom_action_5, R.id.accessibility_custom_action_6, R.id.accessibility_custom_action_7, R.id.accessibility_custom_action_8, R.id.accessibility_custom_action_9, R.id.accessibility_custom_action_10, R.id.accessibility_custom_action_11, R.id.accessibility_custom_action_12, R.id.accessibility_custom_action_13, R.id.accessibility_custom_action_14, R.id.accessibility_custom_action_15, R.id.accessibility_custom_action_16, R.id.accessibility_custom_action_17, R.id.accessibility_custom_action_18, R.id.accessibility_custom_action_19, R.id.accessibility_custom_action_20, R.id.accessibility_custom_action_21, R.id.accessibility_custom_action_22, R.id.accessibility_custom_action_23, R.id.accessibility_custom_action_24, R.id.accessibility_custom_action_25, R.id.accessibility_custom_action_26, R.id.accessibility_custom_action_27, R.id.accessibility_custom_action_28, R.id.accessibility_custom_action_29, R.id.accessibility_custom_action_30, R.id.accessibility_custom_action_31};
        c21 c21Var = ul0.a;
        c21 c21Var2 = new c21(32);
        int i = c21Var2.b;
        if (i < 0) {
            dk.q("");
            return;
        }
        int i2 = i + 32;
        c21Var2.b(i2);
        int[] iArr2 = c21Var2.a;
        int i3 = c21Var2.b;
        if (i != i3) {
            kf.Z(i2, i, i3, iArr2, iArr2);
        }
        kf.d0(i, 0, 12, iArr, iArr2);
        c21Var2.b += 32;
        S = c21Var2;
    }

    public h5(b5 b5Var) {
        this.i = b5Var;
        Object systemService = b5Var.getContext().getSystemService("accessibility");
        systemService.getClass();
        this.l = (AccessibilityManager) systemService;
        this.m = 100L;
        new Handler(Looper.getMainLooper());
        this.o = new c5(this);
        this.p = Integer.MIN_VALUE;
        this.q = Integer.MIN_VALUE;
        this.u = new d21();
        this.v = new d21();
        this.w = new ez1(0);
        this.x = new ez1(0);
        this.y = -1;
        this.A = new jf(0);
        this.B = p5.a(1, 6, null);
        this.C = true;
        d21 d21Var = wl0.a;
        d21Var.getClass();
        this.E = d21Var;
        this.F = new e21();
        this.G = new b21();
        this.H = new b21();
        this.I = "android.view.accessibility.extra.EXTRA_DATA_TEST_TRAVERSALBEFORE_VAL";
        this.J = "android.view.accessibility.extra.EXTRA_DATA_TEST_TRAVERSALAFTER_VAL";
        this.K = new ke((byte) 23);
        this.L = new d21();
        this.M = new uu1(b5Var.getSemanticsOwner().a(), d21Var);
        int i = sl0.a;
        this.O = new b21();
        b5Var.addOnAttachStateChangeListener(this);
        this.P = new t(this, (byte) 2);
        this.Q = new ArrayList();
        this.R = new g5(this, (byte) 1);
    }

    public static Rect G(za1 za1Var, float f, float f2) {
        if (!(za1Var instanceof xa1) && !(za1Var instanceof ya1)) {
            return null;
        }
        rl1 rl1VarV = za1Var.v();
        return new Rect((int) (rl1VarV.a + f), (int) (rl1VarV.b + f2), (int) (rl1VarV.c + f), (int) (rl1VarV.d + f2));
    }

    public static float[] I(za1 za1Var) {
        if (!(za1Var instanceof ya1)) {
            return null;
        }
        yo1 yo1Var = ((ya1) za1Var).a;
        long j = yo1Var.h;
        long j2 = yo1Var.g;
        long j3 = yo1Var.f;
        long j4 = yo1Var.e;
        return new float[]{Float.intBitsToFloat((int) (j4 >> 32)), Float.intBitsToFloat((int) (j4 & 4294967295L)), Float.intBitsToFloat((int) (j3 >> 32)), Float.intBitsToFloat((int) (j3 & 4294967295L)), Float.intBitsToFloat((int) (j2 >> 32)), Float.intBitsToFloat((int) (j2 & 4294967295L)), Float.intBitsToFloat((int) (j >> 32)), Float.intBitsToFloat((int) (j & 4294967295L))};
    }

    public static Region J(za1 za1Var, float f, float f2) {
        if (!(za1Var instanceof wa1)) {
            return null;
        }
        wa1 wa1Var = (wa1) za1Var;
        rl1 rl1VarH = wa1Var.v().h(f, f2);
        Region region = new Region(new Rect((int) (rl1VarH.a + 0.0f), (int) (rl1VarH.b + 0.0f), (int) (rl1VarH.c + 0.0f), (int) (rl1VarH.d + 0.0f)));
        Region region2 = new Region();
        a8 a8Var = wa1Var.a;
        if (!(a8Var instanceof a8)) {
            throw new UnsupportedOperationException("Unable to obtain android.graphics.Path");
        }
        Path path = a8Var.a;
        path.offset(f, f2);
        region2.setPath(path, region);
        return region2;
    }

    public static CharSequence K(CharSequence charSequence) {
        if (charSequence.length() != 0) {
            int i = 100000;
            if (charSequence.length() > 100000) {
                if (Character.isHighSurrogate(charSequence.charAt(99999)) && Character.isLowSurrogate(charSequence.charAt(100000))) {
                    i = 99999;
                }
                CharSequence charSequenceSubSequence = charSequence.subSequence(0, i);
                charSequenceSubSequence.getClass();
                return charSequenceSubSequence;
            }
        }
        return charSequence;
    }

    public static String o(tu1 tu1Var) {
        xb xbVar;
        if (tu1Var != null) {
            pu1 pu1Var = tu1Var.d;
            x21 x21Var = pu1Var.f;
            av1 av1Var = xu1.a;
            if (x21Var.c(av1Var)) {
                return cw0.a((List) pu1Var.b(av1Var), ",", null, 62);
            }
            av1 av1Var2 = xu1.G;
            if (x21Var.c(av1Var2)) {
                Object objG = x21Var.g(av1Var2);
                if (objG == null) {
                    objG = null;
                }
                xb xbVar2 = (xb) objG;
                if (xbVar2 != null) {
                    return xbVar2.g;
                }
            } else {
                Object objG2 = x21Var.g(xu1.C);
                if (objG2 == null) {
                    objG2 = null;
                }
                List list = (List) objG2;
                if (list != null && (xbVar = (xb) oo.h0(list)) != null) {
                    return xbVar.g;
                }
            }
        }
        return null;
    }

    public static final boolean s(mr1 mr1Var, float f) {
        zc0 zc0Var = mr1Var.a;
        if (f >= 0.0f || ((Number) zc0Var.a()).floatValue() <= 0.0f) {
            return f > 0.0f && ((Number) zc0Var.a()).floatValue() < ((Number) mr1Var.b.a()).floatValue();
        }
        return true;
    }

    public static final boolean t(mr1 mr1Var) {
        zc0 zc0Var = mr1Var.a;
        if (((Number) zc0Var.a()).floatValue() > 0.0f) {
            return true;
        }
        ((Number) zc0Var.a()).floatValue();
        ((Number) mr1Var.b.a()).floatValue();
        return false;
    }

    public static final boolean u(mr1 mr1Var) {
        zc0 zc0Var = mr1Var.a;
        if (((Number) zc0Var.a()).floatValue() < ((Number) mr1Var.b.a()).floatValue()) {
            return true;
        }
        ((Number) zc0Var.a()).floatValue();
        return false;
    }

    public static /* synthetic */ void z(h5 h5Var, int i, int i2, Integer num, int i3) {
        if ((i3 & 4) != 0) {
            num = null;
        }
        h5Var.y(i, i2, num, null);
    }

    public final void A(int i, int i2, String str) {
        AccessibilityEvent accessibilityEventJ = j(v(i), 32);
        accessibilityEventJ.setContentChangeTypes(i2);
        if (str != null) {
            accessibilityEventJ.getText().add(str);
        }
        x(accessibilityEventJ);
    }

    public final void B(int i) {
        d5 d5Var = this.D;
        if (d5Var != null) {
            tu1 tu1Var = d5Var.a;
            if (i != tu1Var.f) {
                return;
            }
            if (SystemClock.uptimeMillis() - d5Var.f <= 1000) {
                AccessibilityEvent accessibilityEventJ = j(v(tu1Var.f), 131072);
                accessibilityEventJ.setFromIndex(d5Var.d);
                accessibilityEventJ.setToIndex(d5Var.e);
                accessibilityEventJ.setAction(d5Var.b);
                accessibilityEventJ.setMovementGranularity(d5Var.c);
                accessibilityEventJ.getText().add(o(tu1Var));
                x(accessibilityEventJ);
            }
        }
        this.D = null;
    }

    /* JADX WARN: Code duplicated, block: B:100:0x0251  */
    /* JADX WARN: Code duplicated, block: B:104:0x0259  */
    /* JADX WARN: Code duplicated, block: B:107:0x0266 A[LOOP:4: B:102:0x0255->B:107:0x0266, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:112:0x0274  */
    /* JADX WARN: Code duplicated, block: B:115:0x0288 A[LOOP:5: B:110:0x0270->B:115:0x0288, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:119:0x02a7 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:122:0x02ae  */
    /* JADX WARN: Code duplicated, block: B:124:0x02b2 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:127:0x02b9  */
    /* JADX WARN: Code duplicated, block: B:129:0x02bc A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:132:0x02e1  */
    /* JADX WARN: Code duplicated, block: B:135:0x02ff A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:138:0x0305  */
    /* JADX WARN: Code duplicated, block: B:140:0x032c  */
    /* JADX WARN: Code duplicated, block: B:141:0x0344  */
    /* JADX WARN: Code duplicated, block: B:143:0x0356  */
    /* JADX WARN: Code duplicated, block: B:145:0x035c  */
    /* JADX WARN: Code duplicated, block: B:148:0x0362  */
    /* JADX WARN: Code duplicated, block: B:154:0x03a5  */
    /* JADX WARN: Code duplicated, block: B:156:0x03af  */
    /* JADX WARN: Code duplicated, block: B:184:0x0443  */
    /* JADX WARN: Code duplicated, block: B:206:0x047d A[ADDED_TO_REGION, REMOVE] */
    /* JADX WARN: Code duplicated, block: B:209:0x048c  */
    /* JADX WARN: Code duplicated, block: B:212:0x049f A[LOOP:6: B:208:0x048a->B:212:0x049f, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:216:0x04ae  */
    /* JADX WARN: Code duplicated, block: B:219:0x04bc  */
    /* JADX WARN: Code duplicated, block: B:223:0x04cb  */
    /* JADX WARN: Code duplicated, block: B:248:0x0598  */
    /* JADX WARN: Code duplicated, block: B:269:0x026d A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:270:0x026f A[EDGE_INSN: B:270:0x026f->B:109:0x026f BREAK  A[LOOP:4: B:102:0x0255->B:107:0x0266], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:271:0x028d A[EDGE_INSN: B:271:0x028d->B:117:0x028d BREAK  A[LOOP:5: B:110:0x0270->B:115:0x0288], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:272:0x028b A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:273:0x04a3 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:274:0x0498 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:47:0x011f  */
    /* JADX WARN: Code duplicated, block: B:49:0x0125  */
    /* JADX WARN: Code duplicated, block: B:52:0x012d  */
    /* JADX WARN: Code duplicated, block: B:53:0x013c  */
    /* JADX WARN: Code duplicated, block: B:55:0x0144  */
    /* JADX WARN: Code duplicated, block: B:57:0x0151  */
    /* JADX WARN: Code duplicated, block: B:58:0x0155  */
    /* JADX WARN: Code duplicated, block: B:60:0x015f  */
    /* JADX WARN: Code duplicated, block: B:61:0x0170  */
    /* JADX WARN: Code duplicated, block: B:63:0x017a  */
    /* JADX WARN: Code duplicated, block: B:64:0x0191  */
    /* JADX WARN: Code duplicated, block: B:66:0x0199  */
    /* JADX WARN: Code duplicated, block: B:67:0x01a9  */
    /* JADX WARN: Code duplicated, block: B:69:0x01b1  */
    /* JADX WARN: Code duplicated, block: B:70:0x01c3  */
    /* JADX WARN: Code duplicated, block: B:72:0x01cb  */
    /* JADX WARN: Code duplicated, block: B:74:0x01d3  */
    /* JADX WARN: Code duplicated, block: B:76:0x01eb  */
    /* JADX WARN: Code duplicated, block: B:78:0x01f5  */
    /* JADX WARN: Code duplicated, block: B:79:0x0208  */
    /* JADX WARN: Code duplicated, block: B:81:0x0219  */
    /* JADX WARN: Code duplicated, block: B:83:0x0221  */
    /* JADX WARN: Code duplicated, block: B:85:0x0227  */
    /* JADX WARN: Code duplicated, block: B:89:0x022e  */
    /* JADX WARN: Code duplicated, block: B:92:0x0236  */
    /* JADX WARN: Code duplicated, block: B:96:0x023d  */
    /* JADX WARN: Code duplicated, block: B:99:0x024f  */
    public final void C(vl0 vl0Var) {
        Integer num;
        Integer num2;
        ArrayList arrayList;
        int[] iArr;
        long[] jArr;
        int i;
        Integer num3;
        ArrayList arrayList2;
        int[] iArr2;
        long[] jArr2;
        int i2;
        int i3;
        Integer num4;
        pu1 pu1Var;
        tu1 tu1Var;
        int i4;
        int i5;
        int i6;
        x21 x21Var;
        int i7;
        int i8;
        pu1 pu1Var2;
        Integer num5;
        ArrayList arrayList3;
        int i9;
        long j;
        int i10;
        Integer num6;
        int i11;
        int i12;
        vr1 vr1Var;
        byte b;
        av1 av1Var;
        int i13;
        av1 av1Var2;
        String str;
        Integer num7;
        av1 av1Var3;
        int i14;
        int size;
        int i15;
        vr1 vr1Var2;
        Object objG;
        Object objG2;
        wd0 wd0Var;
        int i16;
        Object objG3;
        xb xbVar;
        String str2;
        Integer num8;
        Object objG4;
        xb xbVar2;
        Object objG5;
        CharSequence charSequence;
        CharSequence charSequenceK;
        int length;
        int length2;
        Integer num9;
        int i17;
        int i18;
        int i19;
        int i20;
        int i21;
        boolean zC;
        byte b2;
        byte b3;
        Integer num10;
        AccessibilityEvent accessibilityEventK;
        Object objG6;
        String str3;
        boolean zC2;
        int i22;
        Object objG7;
        vl0 vl0Var2 = vl0Var;
        Integer num11 = 64;
        ArrayList arrayList4 = this.Q;
        ArrayList arrayList5 = new ArrayList(arrayList4);
        arrayList4.clear();
        int[] iArr3 = vl0Var2.b;
        long[] jArr3 = vl0Var2.a;
        int i23 = 2;
        int length3 = jArr3.length - 2;
        int i24 = 0;
        Integer num12 = 0;
        if (length3 < 0) {
            return;
        }
        int i25 = 0;
        while (true) {
            long j2 = jArr3[i25];
            int i26 = i23;
            int i27 = length3;
            if ((((~j2) << 7) & j2 & (-9187201950435737472L)) != -9187201950435737472L) {
                int i28 = 8;
                int i29 = 8 - ((~(i25 - i27)) >>> 31);
                long j3 = j2;
                int i30 = i24;
                while (i30 < i29) {
                    if ((j3 & 255) < 128) {
                        int i31 = iArr3[(i25 << 3) + i30];
                        uu1 uu1Var = (uu1) this.L.b(i31);
                        if (uu1Var == null) {
                            i = i30;
                            num3 = num11;
                            arrayList2 = arrayList5;
                            iArr2 = iArr3;
                            jArr2 = jArr3;
                            i2 = i28;
                            i3 = i29;
                            num4 = num12;
                        } else {
                            pu1 pu1Var3 = uu1Var.a;
                            x21 x21Var2 = pu1Var3.f;
                            vu1 vu1Var = (vu1) vl0Var2.b(i31);
                            tu1 tu1Var2 = vu1Var != null ? vu1Var.a : null;
                            if (tu1Var2 == null) {
                                throw hz1.h("no value for specified key");
                            }
                            int i32 = i28;
                            int i33 = tu1Var2.f;
                            pu1 pu1Var4 = tu1Var2.d;
                            iArr2 = iArr3;
                            x21 x21Var3 = pu1Var4.f;
                            jArr2 = jArr3;
                            Object[] objArr = x21Var3.b;
                            Object[] objArr2 = x21Var3.c;
                            long[] jArr4 = x21Var3.a;
                            i = i30;
                            int length4 = jArr4.length - 2;
                            if (length4 >= 0) {
                                i3 = i29;
                                tu1 tu1Var3 = tu1Var2;
                                int i34 = 0;
                                i5 = 0;
                                while (true) {
                                    byte b4 = 1;
                                    long j4 = jArr4[i34];
                                    int i35 = i34;
                                    int i36 = i33;
                                    if ((((~j4) << 7) & j4 & (-9187201950435737472L)) != -9187201950435737472L) {
                                        int i37 = 8 - ((~(i35 - length4)) >>> 31);
                                        int i38 = 0;
                                        while (i38 < i37) {
                                            if ((j4 & 255) < 128) {
                                                int i39 = (i35 << 3) + i38;
                                                Object obj = objArr[i39];
                                                int i40 = length4;
                                                Object obj2 = objArr2[i39];
                                                pu1Var2 = pu1Var3;
                                                av1 av1Var4 = (av1) obj;
                                                i9 = i38;
                                                av1 av1Var5 = xu1.v;
                                                if (sm.d(av1Var4, av1Var5)) {
                                                    j = j4;
                                                } else {
                                                    j = j4;
                                                    if (!sm.d(av1Var4, xu1.w)) {
                                                        b = 0;
                                                    }
                                                    if (b != 0) {
                                                        av1Var = xu1.d;
                                                        if (sm.d(av1Var4, av1Var)) {
                                                            obj2.getClass();
                                                            str3 = (String) obj2;
                                                            zC2 = x21Var2.c(av1Var);
                                                            i22 = i32;
                                                            if (zC2) {
                                                                A(i31, i22, str3);
                                                            }
                                                        } else {
                                                            i13 = i32;
                                                            if (sm.d(av1Var4, xu1.b)) {
                                                                z(this, v(i31), 2048, num11, i13);
                                                                z(this, v(i31), 2048, num12, i13);
                                                            } else if (sm.d(av1Var4, xu1.K)) {
                                                                z(this, v(i31), 2048, 8192, 8);
                                                                z(this, v(i31), 2048, num12, 8);
                                                            } else if (sm.d(av1Var4, xu1.M)) {
                                                                z(this, v(i31), 2048, 3072, 8);
                                                            } else if (sm.d(av1Var4, xu1.c)) {
                                                                z(this, v(i31), 2048, num11, 8);
                                                                z(this, v(i31), 2048, num12, 8);
                                                            } else if (sm.d(av1Var4, xu1.J)) {
                                                                objG6 = x21Var3.g(xu1.z);
                                                                if (objG6 == null) {
                                                                    objG6 = null;
                                                                }
                                                                z(this, v(i31), 2048, num11, 8);
                                                                z(this, v(i31), 2048, num12, 8);
                                                            } else if (sm.d(av1Var4, xu1.a)) {
                                                                int iV = v(i31);
                                                                obj2.getClass();
                                                                y(iV, 2048, 4, (List) obj2);
                                                            } else {
                                                                av1Var2 = xu1.G;
                                                                str = "";
                                                                if (sm.d(av1Var4, av1Var2)) {
                                                                    if (x21Var3.c(ou1.k)) {
                                                                        objG4 = x21Var2.g(av1Var2);
                                                                        if (objG4 == null) {
                                                                            objG4 = null;
                                                                        }
                                                                        xbVar2 = (xb) objG4;
                                                                        if (xbVar2 == null) {
                                                                            xbVar2 = "";
                                                                        }
                                                                        objG5 = x21Var3.g(av1Var2);
                                                                        if (objG5 == null) {
                                                                            objG5 = null;
                                                                        }
                                                                        charSequence = (xb) objG5;
                                                                        if (charSequence == null) {
                                                                            charSequence = "";
                                                                        }
                                                                        charSequenceK = K(charSequence);
                                                                        length = xbVar2.length();
                                                                        length2 = charSequence.length();
                                                                        num9 = num12;
                                                                        if (length > length2) {
                                                                            i17 = length2;
                                                                        } else {
                                                                            i17 = length;
                                                                        }
                                                                        num5 = num11;
                                                                        i18 = 0;
                                                                        while (true) {
                                                                            i19 = i17;
                                                                            if (i18 < i17) {
                                                                                arrayList3 = arrayList5;
                                                                                break;
                                                                            }
                                                                            arrayList3 = arrayList5;
                                                                            if (xbVar2.charAt(i18) != charSequence.charAt(i18)) {
                                                                                break;
                                                                            }
                                                                            i18++;
                                                                            i17 = i19;
                                                                            arrayList5 = arrayList3;
                                                                        }
                                                                        i20 = 0;
                                                                        while (true) {
                                                                            if (i20 < i19 - i18) {
                                                                                i21 = i20;
                                                                                break;
                                                                            }
                                                                            i21 = i20;
                                                                            if (xbVar2.charAt((length - 1) - i20) != charSequence.charAt((length2 - 1) - i21)) {
                                                                                break;
                                                                            } else {
                                                                                i20 = i21 + 1;
                                                                            }
                                                                        }
                                                                        int i41 = (length - i21) - i18;
                                                                        int i42 = (length2 - i21) - i18;
                                                                        av1 av1Var6 = xu1.L;
                                                                        boolean zC3 = x21Var2.c(av1Var6);
                                                                        boolean zC4 = x21Var3.c(av1Var6);
                                                                        zC = x21Var2.c(xu1.G);
                                                                        if (zC || zC3 || !zC4) {
                                                                            b2 = 0;
                                                                        } else {
                                                                            b2 = b4;
                                                                        }
                                                                        if (zC || !zC3 || zC4) {
                                                                            b3 = 0;
                                                                        } else {
                                                                            b3 = b4;
                                                                        }
                                                                        if (b2 == 0 || b3 != 0) {
                                                                            i11 = i31;
                                                                            num10 = num9;
                                                                            accessibilityEventK = k(v(i31), num10, num9, Integer.valueOf(length2), charSequenceK);
                                                                        } else {
                                                                            accessibilityEventK = j(v(i31), 16);
                                                                            accessibilityEventK.setFromIndex(i18);
                                                                            accessibilityEventK.setRemovedCount(i41);
                                                                            accessibilityEventK.setAddedCount(i42);
                                                                            accessibilityEventK.setBeforeText(xbVar2);
                                                                            accessibilityEventK.getText().add(charSequenceK);
                                                                            i11 = i31;
                                                                            num10 = num9;
                                                                        }
                                                                        accessibilityEventK.setClassName("android.widget.EditText");
                                                                        x(accessibilityEventK);
                                                                        if (b2 == 0 || b3 != 0) {
                                                                            num8 = num10;
                                                                            long j5 = ((d72) pu1Var4.b(xu1.H)).a;
                                                                            accessibilityEventK.setFromIndex((int) (j5 >> 32));
                                                                            accessibilityEventK.setToIndex((int) (j5 & 4294967295L));
                                                                            x(accessibilityEventK);
                                                                        } else {
                                                                            num8 = num10;
                                                                        }
                                                                    } else {
                                                                        num8 = num12;
                                                                        x21Var2 = x21Var2;
                                                                        num5 = num11;
                                                                        arrayList3 = arrayList5;
                                                                        i11 = i31;
                                                                        z(this, v(i11), 2048, Integer.valueOf(i26), 8);
                                                                    }
                                                                    tu1Var3 = tu1Var3;
                                                                    i12 = i36;
                                                                    i10 = i40;
                                                                    num6 = num8;
                                                                } else {
                                                                    num7 = num12;
                                                                    x21Var2 = x21Var2;
                                                                    num5 = num11;
                                                                    arrayList3 = arrayList5;
                                                                    i10 = i40;
                                                                    i11 = i31;
                                                                    av1Var3 = xu1.H;
                                                                    if (sm.d(av1Var4, av1Var3)) {
                                                                        objG3 = x21Var3.g(av1Var2);
                                                                        if (objG3 == null) {
                                                                            objG3 = null;
                                                                        }
                                                                        xbVar = (xb) objG3;
                                                                        if (xbVar != null && (str2 = xbVar.g) != null) {
                                                                            str = str2;
                                                                        }
                                                                        long j6 = ((d72) pu1Var4.b(av1Var3)).a;
                                                                        num6 = num7;
                                                                        x(k(v(i11), Integer.valueOf((int) (j6 >> 32)), Integer.valueOf((int) (j6 & 4294967295L)), Integer.valueOf(str.length()), K(str)));
                                                                        i12 = i36;
                                                                        B(i12);
                                                                    } else {
                                                                        i12 = i36;
                                                                        num6 = num7;
                                                                        if (!sm.d(av1Var4, av1Var5) || sm.d(av1Var4, xu1.w)) {
                                                                            i14 = 0;
                                                                            r(tu1Var3.c);
                                                                            size = arrayList4.size();
                                                                            i15 = i14;
                                                                            while (true) {
                                                                                if (i15 < size) {
                                                                                    vr1Var2 = null;
                                                                                    break;
                                                                                } else {
                                                                                    if (((vr1) arrayList4.get(i15)).f == i11) {
                                                                                        vr1Var2 = (vr1) arrayList4.get(i15);
                                                                                        break;
                                                                                    }
                                                                                    i15++;
                                                                                }
                                                                            }
                                                                            vr1Var2.getClass();
                                                                            objG = x21Var3.g(av1Var5);
                                                                            if (objG == null) {
                                                                                objG = null;
                                                                            }
                                                                            vr1Var2.j = (mr1) objG;
                                                                            objG2 = x21Var3.g(xu1.w);
                                                                            if (objG2 == null) {
                                                                                objG2 = null;
                                                                            }
                                                                            vr1Var2.k = (mr1) objG2;
                                                                            if (vr1Var2.g.contains(vr1Var2)) {
                                                                                this.i.getSnapshotObserver().a.c(vr1Var2, this.R, new s4(vr1Var2, this, b4));
                                                                            }
                                                                        } else if (sm.d(av1Var4, xu1.l)) {
                                                                            obj2.getClass();
                                                                            if (((Boolean) obj2).booleanValue()) {
                                                                                i16 = 8;
                                                                                x(j(v(i12), 8));
                                                                            } else {
                                                                                i16 = 8;
                                                                            }
                                                                            z(this, v(i12), 2048, num6, i16);
                                                                        } else {
                                                                            av1 av1Var7 = ou1.x;
                                                                            if (sm.d(av1Var4, av1Var7)) {
                                                                                List list = (List) pu1Var4.b(av1Var7);
                                                                                Object objG8 = x21Var2.g(av1Var7);
                                                                                if (objG8 == null) {
                                                                                    objG8 = null;
                                                                                }
                                                                                List list2 = (List) objG8;
                                                                                if (list2 != null) {
                                                                                    y21 y21Var = jr1.a;
                                                                                    y21 y21Var2 = new y21();
                                                                                    if (list.size() > 0) {
                                                                                        list.get(0).getClass();
                                                                                        h81.m();
                                                                                        return;
                                                                                    }
                                                                                    y21 y21Var3 = new y21();
                                                                                    if (list2.size() > 0) {
                                                                                        list2.get(0).getClass();
                                                                                        h81.m();
                                                                                        return;
                                                                                    }
                                                                                    i5 = !y21Var2.equals(y21Var3) ? 1 : 0;
                                                                                } else if (!list.isEmpty()) {
                                                                                    i5 = b4;
                                                                                }
                                                                            } else if (obj2 instanceof t0) {
                                                                                t0 t0Var = (t0) obj2;
                                                                                Object objG9 = x21Var2.g(av1Var4);
                                                                                if (objG9 == null) {
                                                                                    objG9 = null;
                                                                                }
                                                                                if (t0Var != objG9) {
                                                                                    if (objG9 instanceof t0) {
                                                                                        String str4 = t0Var.a;
                                                                                        t0 t0Var2 = (t0) objG9;
                                                                                        wd0 wd0Var2 = t0Var2.b;
                                                                                        if (sm.d(str4, t0Var2.a) && (((wd0Var = t0Var.b) != null || wd0Var2 == null) && (wd0Var == null || wd0Var2 != null))) {
                                                                                        }
                                                                                    }
                                                                                    i5 = b4;
                                                                                }
                                                                                i5 = 0;
                                                                            } else {
                                                                                i5 = b4;
                                                                            }
                                                                        }
                                                                    }
                                                                    tu1Var3 = tu1Var3;
                                                                }
                                                            }
                                                        }
                                                        num6 = num12;
                                                        x21Var2 = x21Var2;
                                                        num5 = num11;
                                                        arrayList3 = arrayList5;
                                                        tu1Var3 = tu1Var3;
                                                        i12 = i36;
                                                        i10 = i40;
                                                        i11 = i31;
                                                    } else {
                                                        objG7 = x21Var2.g(av1Var4);
                                                        if (objG7 == null) {
                                                            objG7 = null;
                                                        }
                                                        if (sm.d(obj2, objG7)) {
                                                            num6 = num12;
                                                            x21Var2 = x21Var2;
                                                            num5 = num11;
                                                            arrayList3 = arrayList5;
                                                            tu1Var3 = tu1Var3;
                                                            i12 = i36;
                                                            i10 = i40;
                                                            i11 = i31;
                                                        } else {
                                                            av1Var = xu1.d;
                                                            if (sm.d(av1Var4, av1Var)) {
                                                                obj2.getClass();
                                                                str3 = (String) obj2;
                                                                zC2 = x21Var2.c(av1Var);
                                                                i22 = i32;
                                                                if (zC2) {
                                                                    A(i31, i22, str3);
                                                                }
                                                            } else {
                                                                i13 = i32;
                                                                if (sm.d(av1Var4, xu1.b)) {
                                                                    z(this, v(i31), 2048, num11, i13);
                                                                    z(this, v(i31), 2048, num12, i13);
                                                                } else if (sm.d(av1Var4, xu1.K)) {
                                                                    z(this, v(i31), 2048, 8192, 8);
                                                                    z(this, v(i31), 2048, num12, 8);
                                                                } else if (sm.d(av1Var4, xu1.M)) {
                                                                    z(this, v(i31), 2048, 3072, 8);
                                                                } else if (sm.d(av1Var4, xu1.c)) {
                                                                    z(this, v(i31), 2048, num11, 8);
                                                                    z(this, v(i31), 2048, num12, 8);
                                                                } else if (sm.d(av1Var4, xu1.J)) {
                                                                    objG6 = x21Var3.g(xu1.z);
                                                                    if (objG6 == null) {
                                                                        objG6 = null;
                                                                    }
                                                                    z(this, v(i31), 2048, num11, 8);
                                                                    z(this, v(i31), 2048, num12, 8);
                                                                } else if (sm.d(av1Var4, xu1.a)) {
                                                                    int iV2 = v(i31);
                                                                    obj2.getClass();
                                                                    y(iV2, 2048, 4, (List) obj2);
                                                                } else {
                                                                    av1Var2 = xu1.G;
                                                                    str = "";
                                                                    if (sm.d(av1Var4, av1Var2)) {
                                                                        if (x21Var3.c(ou1.k)) {
                                                                            objG4 = x21Var2.g(av1Var2);
                                                                            if (objG4 == null) {
                                                                                objG4 = null;
                                                                            }
                                                                            xbVar2 = (xb) objG4;
                                                                            if (xbVar2 == null) {
                                                                                xbVar2 = "";
                                                                            }
                                                                            objG5 = x21Var3.g(av1Var2);
                                                                            if (objG5 == null) {
                                                                                objG5 = null;
                                                                            }
                                                                            charSequence = (xb) objG5;
                                                                            if (charSequence == null) {
                                                                                charSequence = "";
                                                                            }
                                                                            charSequenceK = K(charSequence);
                                                                            length = xbVar2.length();
                                                                            length2 = charSequence.length();
                                                                            num9 = num12;
                                                                            if (length > length2) {
                                                                                i17 = length2;
                                                                            } else {
                                                                                i17 = length;
                                                                            }
                                                                            num5 = num11;
                                                                            i18 = 0;
                                                                            while (true) {
                                                                                i19 = i17;
                                                                                if (i18 < i17) {
                                                                                    arrayList3 = arrayList5;
                                                                                    break;
                                                                                }
                                                                                arrayList3 = arrayList5;
                                                                                if (xbVar2.charAt(i18) != charSequence.charAt(i18)) {
                                                                                    break;
                                                                                    break;
                                                                                } else {
                                                                                    i18++;
                                                                                    i17 = i19;
                                                                                    arrayList5 = arrayList3;
                                                                                }
                                                                            }
                                                                            i20 = 0;
                                                                            while (true) {
                                                                                if (i20 < i19 - i18) {
                                                                                    i21 = i20;
                                                                                    break;
                                                                                }
                                                                                i21 = i20;
                                                                                if (xbVar2.charAt((length - 1) - i20) != charSequence.charAt((length2 - 1) - i21)) {
                                                                                    break;
                                                                                    break;
                                                                                }
                                                                                i20 = i21 + 1;
                                                                            }
                                                                            int i43 = (length - i21) - i18;
                                                                            int i44 = (length2 - i21) - i18;
                                                                            av1 av1Var8 = xu1.L;
                                                                            boolean zC5 = x21Var2.c(av1Var8);
                                                                            boolean zC6 = x21Var3.c(av1Var8);
                                                                            zC = x21Var2.c(xu1.G);
                                                                            if (zC) {
                                                                                b2 = 0;
                                                                            } else {
                                                                                b2 = 0;
                                                                            }
                                                                            if (zC) {
                                                                                b3 = 0;
                                                                            } else {
                                                                                b3 = 0;
                                                                            }
                                                                            if (b2 == 0) {
                                                                                i11 = i31;
                                                                                num10 = num9;
                                                                                accessibilityEventK = k(v(i31), num10, num9, Integer.valueOf(length2), charSequenceK);
                                                                            } else {
                                                                                i11 = i31;
                                                                                num10 = num9;
                                                                                accessibilityEventK = k(v(i31), num10, num9, Integer.valueOf(length2), charSequenceK);
                                                                            }
                                                                            accessibilityEventK.setClassName("android.widget.EditText");
                                                                            x(accessibilityEventK);
                                                                            if (b2 == 0) {
                                                                                num8 = num10;
                                                                                long j7 = ((d72) pu1Var4.b(xu1.H)).a;
                                                                                accessibilityEventK.setFromIndex((int) (j7 >> 32));
                                                                                accessibilityEventK.setToIndex((int) (j7 & 4294967295L));
                                                                                x(accessibilityEventK);
                                                                            } else {
                                                                                num8 = num10;
                                                                                long j8 = ((d72) pu1Var4.b(xu1.H)).a;
                                                                                accessibilityEventK.setFromIndex((int) (j8 >> 32));
                                                                                accessibilityEventK.setToIndex((int) (j8 & 4294967295L));
                                                                                x(accessibilityEventK);
                                                                            }
                                                                        } else {
                                                                            num8 = num12;
                                                                            x21Var2 = x21Var2;
                                                                            num5 = num11;
                                                                            arrayList3 = arrayList5;
                                                                            i11 = i31;
                                                                            z(this, v(i11), 2048, Integer.valueOf(i26), 8);
                                                                        }
                                                                        tu1Var3 = tu1Var3;
                                                                        i12 = i36;
                                                                        i10 = i40;
                                                                        num6 = num8;
                                                                    } else {
                                                                        num7 = num12;
                                                                        x21Var2 = x21Var2;
                                                                        num5 = num11;
                                                                        arrayList3 = arrayList5;
                                                                        i10 = i40;
                                                                        i11 = i31;
                                                                        av1Var3 = xu1.H;
                                                                        if (sm.d(av1Var4, av1Var3)) {
                                                                            objG3 = x21Var3.g(av1Var2);
                                                                            if (objG3 == null) {
                                                                                objG3 = null;
                                                                            }
                                                                            xbVar = (xb) objG3;
                                                                            if (xbVar != null) {
                                                                                str = str2;
                                                                            }
                                                                            long j9 = ((d72) pu1Var4.b(av1Var3)).a;
                                                                            num6 = num7;
                                                                            x(k(v(i11), Integer.valueOf((int) (j9 >> 32)), Integer.valueOf((int) (j9 & 4294967295L)), Integer.valueOf(str.length()), K(str)));
                                                                            i12 = i36;
                                                                            B(i12);
                                                                        } else {
                                                                            i12 = i36;
                                                                            num6 = num7;
                                                                            if (sm.d(av1Var4, av1Var5)) {
                                                                                i14 = 0;
                                                                            } else {
                                                                                i14 = 0;
                                                                            }
                                                                            r(tu1Var3.c);
                                                                            size = arrayList4.size();
                                                                            i15 = i14;
                                                                            while (true) {
                                                                                if (i15 < size) {
                                                                                    vr1Var2 = null;
                                                                                    break;
                                                                                } else {
                                                                                    if (((vr1) arrayList4.get(i15)).f == i11) {
                                                                                        vr1Var2 = (vr1) arrayList4.get(i15);
                                                                                        break;
                                                                                    }
                                                                                    i15++;
                                                                                }
                                                                            }
                                                                            vr1Var2.getClass();
                                                                            objG = x21Var3.g(av1Var5);
                                                                            if (objG == null) {
                                                                                objG = null;
                                                                            }
                                                                            vr1Var2.j = (mr1) objG;
                                                                            objG2 = x21Var3.g(xu1.w);
                                                                            if (objG2 == null) {
                                                                                objG2 = null;
                                                                            }
                                                                            vr1Var2.k = (mr1) objG2;
                                                                            if (vr1Var2.g.contains(vr1Var2)) {
                                                                                this.i.getSnapshotObserver().a.c(vr1Var2, this.R, new s4(vr1Var2, this, b4));
                                                                            }
                                                                        }
                                                                        tu1Var3 = tu1Var3;
                                                                    }
                                                                }
                                                            }
                                                            num6 = num12;
                                                            x21Var2 = x21Var2;
                                                            num5 = num11;
                                                            arrayList3 = arrayList5;
                                                            tu1Var3 = tu1Var3;
                                                            i12 = i36;
                                                            i10 = i40;
                                                            i11 = i31;
                                                        }
                                                    }
                                                }
                                                int size2 = arrayList5.size();
                                                int i45 = 0;
                                                while (true) {
                                                    if (i45 >= size2) {
                                                        vr1Var = null;
                                                        break;
                                                    }
                                                    int i46 = size2;
                                                    if (((vr1) arrayList5.get(i45)).f == i31) {
                                                        vr1Var = (vr1) arrayList5.get(i45);
                                                        break;
                                                    } else {
                                                        i45++;
                                                        size2 = i46;
                                                    }
                                                }
                                                if (vr1Var != null) {
                                                    b = 0;
                                                } else {
                                                    vr1Var = new vr1(i31, arrayList4);
                                                    b = b4;
                                                }
                                                arrayList4.add(vr1Var);
                                                if (b != 0) {
                                                    av1Var = xu1.d;
                                                    if (sm.d(av1Var4, av1Var)) {
                                                        obj2.getClass();
                                                        str3 = (String) obj2;
                                                        zC2 = x21Var2.c(av1Var);
                                                        i22 = i32;
                                                        if (zC2) {
                                                            A(i31, i22, str3);
                                                        }
                                                    } else {
                                                        i13 = i32;
                                                        if (sm.d(av1Var4, xu1.b)) {
                                                            z(this, v(i31), 2048, num11, i13);
                                                            z(this, v(i31), 2048, num12, i13);
                                                        } else if (sm.d(av1Var4, xu1.K)) {
                                                            z(this, v(i31), 2048, 8192, 8);
                                                            z(this, v(i31), 2048, num12, 8);
                                                        } else if (sm.d(av1Var4, xu1.M)) {
                                                            z(this, v(i31), 2048, 3072, 8);
                                                        } else if (sm.d(av1Var4, xu1.c)) {
                                                            z(this, v(i31), 2048, num11, 8);
                                                            z(this, v(i31), 2048, num12, 8);
                                                        } else if (sm.d(av1Var4, xu1.J)) {
                                                            objG6 = x21Var3.g(xu1.z);
                                                            if (objG6 == null) {
                                                                objG6 = null;
                                                            }
                                                            z(this, v(i31), 2048, num11, 8);
                                                            z(this, v(i31), 2048, num12, 8);
                                                        } else if (sm.d(av1Var4, xu1.a)) {
                                                            int iV3 = v(i31);
                                                            obj2.getClass();
                                                            y(iV3, 2048, 4, (List) obj2);
                                                        } else {
                                                            av1Var2 = xu1.G;
                                                            str = "";
                                                            if (sm.d(av1Var4, av1Var2)) {
                                                                if (x21Var3.c(ou1.k)) {
                                                                    objG4 = x21Var2.g(av1Var2);
                                                                    if (objG4 == null) {
                                                                        objG4 = null;
                                                                    }
                                                                    xbVar2 = (xb) objG4;
                                                                    if (xbVar2 == null) {
                                                                        xbVar2 = "";
                                                                    }
                                                                    objG5 = x21Var3.g(av1Var2);
                                                                    if (objG5 == null) {
                                                                        objG5 = null;
                                                                    }
                                                                    charSequence = (xb) objG5;
                                                                    if (charSequence == null) {
                                                                        charSequence = "";
                                                                    }
                                                                    charSequenceK = K(charSequence);
                                                                    length = xbVar2.length();
                                                                    length2 = charSequence.length();
                                                                    num9 = num12;
                                                                    if (length > length2) {
                                                                        i17 = length2;
                                                                    } else {
                                                                        i17 = length;
                                                                    }
                                                                    num5 = num11;
                                                                    i18 = 0;
                                                                    while (true) {
                                                                        i19 = i17;
                                                                        if (i18 < i17) {
                                                                            arrayList3 = arrayList5;
                                                                            break;
                                                                        }
                                                                        arrayList3 = arrayList5;
                                                                        if (xbVar2.charAt(i18) != charSequence.charAt(i18)) {
                                                                            break;
                                                                            break;
                                                                        } else {
                                                                            i18++;
                                                                            i17 = i19;
                                                                            arrayList5 = arrayList3;
                                                                        }
                                                                    }
                                                                    i20 = 0;
                                                                    while (true) {
                                                                        if (i20 < i19 - i18) {
                                                                            i21 = i20;
                                                                            break;
                                                                        }
                                                                        i21 = i20;
                                                                        if (xbVar2.charAt((length - 1) - i20) != charSequence.charAt((length2 - 1) - i21)) {
                                                                            break;
                                                                            break;
                                                                        }
                                                                        i20 = i21 + 1;
                                                                    }
                                                                    int i47 = (length - i21) - i18;
                                                                    int i48 = (length2 - i21) - i18;
                                                                    av1 av1Var9 = xu1.L;
                                                                    boolean zC7 = x21Var2.c(av1Var9);
                                                                    boolean zC8 = x21Var3.c(av1Var9);
                                                                    zC = x21Var2.c(xu1.G);
                                                                    if (zC) {
                                                                        b2 = 0;
                                                                    } else {
                                                                        b2 = 0;
                                                                    }
                                                                    if (zC) {
                                                                        b3 = 0;
                                                                    } else {
                                                                        b3 = 0;
                                                                    }
                                                                    if (b2 == 0) {
                                                                        i11 = i31;
                                                                        num10 = num9;
                                                                        accessibilityEventK = k(v(i31), num10, num9, Integer.valueOf(length2), charSequenceK);
                                                                    } else {
                                                                        i11 = i31;
                                                                        num10 = num9;
                                                                        accessibilityEventK = k(v(i31), num10, num9, Integer.valueOf(length2), charSequenceK);
                                                                    }
                                                                    accessibilityEventK.setClassName("android.widget.EditText");
                                                                    x(accessibilityEventK);
                                                                    if (b2 == 0) {
                                                                        num8 = num10;
                                                                        long j10 = ((d72) pu1Var4.b(xu1.H)).a;
                                                                        accessibilityEventK.setFromIndex((int) (j10 >> 32));
                                                                        accessibilityEventK.setToIndex((int) (j10 & 4294967295L));
                                                                        x(accessibilityEventK);
                                                                    } else {
                                                                        num8 = num10;
                                                                        long j11 = ((d72) pu1Var4.b(xu1.H)).a;
                                                                        accessibilityEventK.setFromIndex((int) (j11 >> 32));
                                                                        accessibilityEventK.setToIndex((int) (j11 & 4294967295L));
                                                                        x(accessibilityEventK);
                                                                    }
                                                                } else {
                                                                    num8 = num12;
                                                                    x21Var2 = x21Var2;
                                                                    num5 = num11;
                                                                    arrayList3 = arrayList5;
                                                                    i11 = i31;
                                                                    z(this, v(i11), 2048, Integer.valueOf(i26), 8);
                                                                }
                                                                tu1Var3 = tu1Var3;
                                                                i12 = i36;
                                                                i10 = i40;
                                                                num6 = num8;
                                                            } else {
                                                                num7 = num12;
                                                                x21Var2 = x21Var2;
                                                                num5 = num11;
                                                                arrayList3 = arrayList5;
                                                                i10 = i40;
                                                                i11 = i31;
                                                                av1Var3 = xu1.H;
                                                                if (sm.d(av1Var4, av1Var3)) {
                                                                    objG3 = x21Var3.g(av1Var2);
                                                                    if (objG3 == null) {
                                                                        objG3 = null;
                                                                    }
                                                                    xbVar = (xb) objG3;
                                                                    if (xbVar != null) {
                                                                        str = str2;
                                                                    }
                                                                    long j12 = ((d72) pu1Var4.b(av1Var3)).a;
                                                                    num6 = num7;
                                                                    x(k(v(i11), Integer.valueOf((int) (j12 >> 32)), Integer.valueOf((int) (j12 & 4294967295L)), Integer.valueOf(str.length()), K(str)));
                                                                    i12 = i36;
                                                                    B(i12);
                                                                } else {
                                                                    i12 = i36;
                                                                    num6 = num7;
                                                                    if (sm.d(av1Var4, av1Var5)) {
                                                                        i14 = 0;
                                                                    } else {
                                                                        i14 = 0;
                                                                    }
                                                                    r(tu1Var3.c);
                                                                    size = arrayList4.size();
                                                                    i15 = i14;
                                                                    while (true) {
                                                                        if (i15 < size) {
                                                                            vr1Var2 = null;
                                                                            break;
                                                                        } else {
                                                                            if (((vr1) arrayList4.get(i15)).f == i11) {
                                                                                vr1Var2 = (vr1) arrayList4.get(i15);
                                                                                break;
                                                                            }
                                                                            i15++;
                                                                        }
                                                                    }
                                                                    vr1Var2.getClass();
                                                                    objG = x21Var3.g(av1Var5);
                                                                    if (objG == null) {
                                                                        objG = null;
                                                                    }
                                                                    vr1Var2.j = (mr1) objG;
                                                                    objG2 = x21Var3.g(xu1.w);
                                                                    if (objG2 == null) {
                                                                        objG2 = null;
                                                                    }
                                                                    vr1Var2.k = (mr1) objG2;
                                                                    if (vr1Var2.g.contains(vr1Var2)) {
                                                                        this.i.getSnapshotObserver().a.c(vr1Var2, this.R, new s4(vr1Var2, this, b4));
                                                                    }
                                                                }
                                                                tu1Var3 = tu1Var3;
                                                            }
                                                        }
                                                    }
                                                    num6 = num12;
                                                    x21Var2 = x21Var2;
                                                    num5 = num11;
                                                    arrayList3 = arrayList5;
                                                    tu1Var3 = tu1Var3;
                                                    i12 = i36;
                                                    i10 = i40;
                                                    i11 = i31;
                                                } else {
                                                    objG7 = x21Var2.g(av1Var4);
                                                    if (objG7 == null) {
                                                        objG7 = null;
                                                    }
                                                    if (sm.d(obj2, objG7)) {
                                                        num6 = num12;
                                                        x21Var2 = x21Var2;
                                                        num5 = num11;
                                                        arrayList3 = arrayList5;
                                                        tu1Var3 = tu1Var3;
                                                        i12 = i36;
                                                        i10 = i40;
                                                        i11 = i31;
                                                    } else {
                                                        av1Var = xu1.d;
                                                        if (sm.d(av1Var4, av1Var)) {
                                                            obj2.getClass();
                                                            str3 = (String) obj2;
                                                            zC2 = x21Var2.c(av1Var);
                                                            i22 = i32;
                                                            if (zC2) {
                                                                A(i31, i22, str3);
                                                            }
                                                        } else {
                                                            i13 = i32;
                                                            if (sm.d(av1Var4, xu1.b)) {
                                                                z(this, v(i31), 2048, num11, i13);
                                                                z(this, v(i31), 2048, num12, i13);
                                                            } else if (sm.d(av1Var4, xu1.K)) {
                                                                z(this, v(i31), 2048, 8192, 8);
                                                                z(this, v(i31), 2048, num12, 8);
                                                            } else if (sm.d(av1Var4, xu1.M)) {
                                                                z(this, v(i31), 2048, 3072, 8);
                                                            } else if (sm.d(av1Var4, xu1.c)) {
                                                                z(this, v(i31), 2048, num11, 8);
                                                                z(this, v(i31), 2048, num12, 8);
                                                            } else if (sm.d(av1Var4, xu1.J)) {
                                                                objG6 = x21Var3.g(xu1.z);
                                                                if (objG6 == null) {
                                                                    objG6 = null;
                                                                }
                                                                z(this, v(i31), 2048, num11, 8);
                                                                z(this, v(i31), 2048, num12, 8);
                                                            } else if (sm.d(av1Var4, xu1.a)) {
                                                                int iV4 = v(i31);
                                                                obj2.getClass();
                                                                y(iV4, 2048, 4, (List) obj2);
                                                            } else {
                                                                av1Var2 = xu1.G;
                                                                str = "";
                                                                if (sm.d(av1Var4, av1Var2)) {
                                                                    if (x21Var3.c(ou1.k)) {
                                                                        objG4 = x21Var2.g(av1Var2);
                                                                        if (objG4 == null) {
                                                                            objG4 = null;
                                                                        }
                                                                        xbVar2 = (xb) objG4;
                                                                        if (xbVar2 == null) {
                                                                            xbVar2 = "";
                                                                        }
                                                                        objG5 = x21Var3.g(av1Var2);
                                                                        if (objG5 == null) {
                                                                            objG5 = null;
                                                                        }
                                                                        charSequence = (xb) objG5;
                                                                        if (charSequence == null) {
                                                                            charSequence = "";
                                                                        }
                                                                        charSequenceK = K(charSequence);
                                                                        length = xbVar2.length();
                                                                        length2 = charSequence.length();
                                                                        num9 = num12;
                                                                        if (length > length2) {
                                                                            i17 = length2;
                                                                        } else {
                                                                            i17 = length;
                                                                        }
                                                                        num5 = num11;
                                                                        i18 = 0;
                                                                        while (true) {
                                                                            i19 = i17;
                                                                            if (i18 < i17) {
                                                                                arrayList3 = arrayList5;
                                                                                break;
                                                                            }
                                                                            arrayList3 = arrayList5;
                                                                            if (xbVar2.charAt(i18) != charSequence.charAt(i18)) {
                                                                                break;
                                                                                break;
                                                                            } else {
                                                                                i18++;
                                                                                i17 = i19;
                                                                                arrayList5 = arrayList3;
                                                                            }
                                                                        }
                                                                        i20 = 0;
                                                                        while (true) {
                                                                            if (i20 < i19 - i18) {
                                                                                i21 = i20;
                                                                                break;
                                                                            }
                                                                            i21 = i20;
                                                                            if (xbVar2.charAt((length - 1) - i20) != charSequence.charAt((length2 - 1) - i21)) {
                                                                                break;
                                                                                break;
                                                                            }
                                                                            i20 = i21 + 1;
                                                                        }
                                                                        int i49 = (length - i21) - i18;
                                                                        int i410 = (length2 - i21) - i18;
                                                                        av1 av1Var10 = xu1.L;
                                                                        boolean zC9 = x21Var2.c(av1Var10);
                                                                        boolean zC10 = x21Var3.c(av1Var10);
                                                                        zC = x21Var2.c(xu1.G);
                                                                        if (zC) {
                                                                            b2 = 0;
                                                                        } else {
                                                                            b2 = 0;
                                                                        }
                                                                        if (zC) {
                                                                            b3 = 0;
                                                                        } else {
                                                                            b3 = 0;
                                                                        }
                                                                        if (b2 == 0) {
                                                                            i11 = i31;
                                                                            num10 = num9;
                                                                            accessibilityEventK = k(v(i31), num10, num9, Integer.valueOf(length2), charSequenceK);
                                                                        } else {
                                                                            i11 = i31;
                                                                            num10 = num9;
                                                                            accessibilityEventK = k(v(i31), num10, num9, Integer.valueOf(length2), charSequenceK);
                                                                        }
                                                                        accessibilityEventK.setClassName("android.widget.EditText");
                                                                        x(accessibilityEventK);
                                                                        if (b2 == 0) {
                                                                            num8 = num10;
                                                                            long j13 = ((d72) pu1Var4.b(xu1.H)).a;
                                                                            accessibilityEventK.setFromIndex((int) (j13 >> 32));
                                                                            accessibilityEventK.setToIndex((int) (j13 & 4294967295L));
                                                                            x(accessibilityEventK);
                                                                        } else {
                                                                            num8 = num10;
                                                                            long j14 = ((d72) pu1Var4.b(xu1.H)).a;
                                                                            accessibilityEventK.setFromIndex((int) (j14 >> 32));
                                                                            accessibilityEventK.setToIndex((int) (j14 & 4294967295L));
                                                                            x(accessibilityEventK);
                                                                        }
                                                                    } else {
                                                                        num8 = num12;
                                                                        x21Var2 = x21Var2;
                                                                        num5 = num11;
                                                                        arrayList3 = arrayList5;
                                                                        i11 = i31;
                                                                        z(this, v(i11), 2048, Integer.valueOf(i26), 8);
                                                                    }
                                                                    tu1Var3 = tu1Var3;
                                                                    i12 = i36;
                                                                    i10 = i40;
                                                                    num6 = num8;
                                                                } else {
                                                                    num7 = num12;
                                                                    x21Var2 = x21Var2;
                                                                    num5 = num11;
                                                                    arrayList3 = arrayList5;
                                                                    i10 = i40;
                                                                    i11 = i31;
                                                                    av1Var3 = xu1.H;
                                                                    if (sm.d(av1Var4, av1Var3)) {
                                                                        objG3 = x21Var3.g(av1Var2);
                                                                        if (objG3 == null) {
                                                                            objG3 = null;
                                                                        }
                                                                        xbVar = (xb) objG3;
                                                                        if (xbVar != null) {
                                                                            str = str2;
                                                                        }
                                                                        long j15 = ((d72) pu1Var4.b(av1Var3)).a;
                                                                        num6 = num7;
                                                                        x(k(v(i11), Integer.valueOf((int) (j15 >> 32)), Integer.valueOf((int) (j15 & 4294967295L)), Integer.valueOf(str.length()), K(str)));
                                                                        i12 = i36;
                                                                        B(i12);
                                                                    } else {
                                                                        i12 = i36;
                                                                        num6 = num7;
                                                                        if (sm.d(av1Var4, av1Var5)) {
                                                                            i14 = 0;
                                                                        } else {
                                                                            i14 = 0;
                                                                        }
                                                                        r(tu1Var3.c);
                                                                        size = arrayList4.size();
                                                                        i15 = i14;
                                                                        while (true) {
                                                                            if (i15 < size) {
                                                                                vr1Var2 = null;
                                                                                break;
                                                                            } else {
                                                                                if (((vr1) arrayList4.get(i15)).f == i11) {
                                                                                    vr1Var2 = (vr1) arrayList4.get(i15);
                                                                                    break;
                                                                                }
                                                                                i15++;
                                                                            }
                                                                        }
                                                                        vr1Var2.getClass();
                                                                        objG = x21Var3.g(av1Var5);
                                                                        if (objG == null) {
                                                                            objG = null;
                                                                        }
                                                                        vr1Var2.j = (mr1) objG;
                                                                        objG2 = x21Var3.g(xu1.w);
                                                                        if (objG2 == null) {
                                                                            objG2 = null;
                                                                        }
                                                                        vr1Var2.k = (mr1) objG2;
                                                                        if (vr1Var2.g.contains(vr1Var2)) {
                                                                            this.i.getSnapshotObserver().a.c(vr1Var2, this.R, new s4(vr1Var2, this, b4));
                                                                        }
                                                                    }
                                                                    tu1Var3 = tu1Var3;
                                                                }
                                                            }
                                                        }
                                                        num6 = num12;
                                                        x21Var2 = x21Var2;
                                                        num5 = num11;
                                                        arrayList3 = arrayList5;
                                                        tu1Var3 = tu1Var3;
                                                        i12 = i36;
                                                        i10 = i40;
                                                        i11 = i31;
                                                    }
                                                }
                                            } else {
                                                pu1Var2 = pu1Var3;
                                                num5 = num11;
                                                arrayList3 = arrayList5;
                                                i9 = i38;
                                                j = j4;
                                                i10 = length4;
                                                num6 = num12;
                                                i11 = i31;
                                                x21Var2 = x21Var2;
                                                tu1Var3 = tu1Var3;
                                                i12 = i36;
                                            }
                                            i38 = i9 + 1;
                                            tu1Var3 = tu1Var3;
                                            i36 = i12;
                                            i32 = 8;
                                            i31 = i11;
                                            length4 = i10;
                                            num12 = num6;
                                            num11 = num5;
                                            arrayList5 = arrayList3;
                                            b4 = 1;
                                            x21Var2 = x21Var2;
                                            j4 = j >> 8;
                                            pu1Var3 = pu1Var2;
                                        }
                                        num4 = num12;
                                        pu1Var = pu1Var3;
                                        x21Var = x21Var2;
                                        num3 = num11;
                                        arrayList2 = arrayList5;
                                        i7 = i36;
                                        i8 = length4;
                                        i4 = i31;
                                        tu1Var = tu1Var3;
                                        if (i37 != i32) {
                                            break;
                                        }
                                    } else {
                                        num4 = num12;
                                        pu1Var = pu1Var3;
                                        x21Var = x21Var2;
                                        num3 = num11;
                                        arrayList2 = arrayList5;
                                        i7 = i36;
                                        i8 = length4;
                                        i4 = i31;
                                        tu1Var = tu1Var3;
                                    }
                                    if (i35 == i8) {
                                        break;
                                    }
                                    i34 = i35 + 1;
                                    tu1Var3 = tu1Var;
                                    i33 = i7;
                                    i31 = i4;
                                    length4 = i8;
                                    num12 = num4;
                                    x21Var2 = x21Var;
                                    pu1Var3 = pu1Var;
                                    num11 = num3;
                                    arrayList5 = arrayList2;
                                    i32 = 8;
                                }
                            } else {
                                pu1Var = pu1Var3;
                                num3 = num11;
                                arrayList2 = arrayList5;
                                i3 = i29;
                                tu1Var = tu1Var2;
                                num4 = num12;
                                i4 = i31;
                                i5 = 0;
                            }
                            if (i5 == 0) {
                                Iterator it = pu1Var.iterator();
                                while (true) {
                                    if (!it.hasNext()) {
                                        i6 = 0;
                                        break;
                                    }
                                    if (!tu1Var.k().f.c((av1) ((Map.Entry) it.next()).getKey())) {
                                        i6 = 1;
                                        break;
                                    }
                                }
                                i5 = i6;
                            }
                            if (i5 != 0) {
                                i2 = 8;
                                z(this, v(i4), 2048, num4, 8);
                            } else {
                                i2 = 8;
                            }
                        }
                    } else {
                        i = i30;
                        num3 = num11;
                        arrayList2 = arrayList5;
                        iArr2 = iArr3;
                        jArr2 = jArr3;
                        i2 = i28;
                        i3 = i29;
                        num4 = num12;
                    }
                    j3 >>= i2;
                    i30 = i + 1;
                    vl0Var2 = vl0Var;
                    i28 = i2;
                    num12 = num4;
                    iArr3 = iArr2;
                    jArr3 = jArr2;
                    i29 = i3;
                    num11 = num3;
                    arrayList5 = arrayList2;
                }
                num2 = num11;
                arrayList = arrayList5;
                iArr = iArr3;
                jArr = jArr3;
                int i50 = i28;
                int i51 = i29;
                num = num12;
                if (i51 != i50) {
                    return;
                }
            } else {
                num = num12;
                num2 = num11;
                arrayList = arrayList5;
                iArr = iArr3;
                jArr = jArr3;
            }
            if (i25 == i27) {
                return;
            }
            i25++;
            vl0Var2 = vl0Var;
            num12 = num;
            i23 = i26;
            iArr3 = iArr;
            jArr3 = jArr;
            num11 = num2;
            arrayList5 = arrayList;
            i24 = 0;
            length3 = i27;
        }
    }

    public final void D(dr0 dr0Var, e21 e21Var) {
        pu1 pu1VarW;
        if (dr0Var.H() && !this.i.getAndroidViewsHandler$ui().getLayoutNodeToHolder().containsKey(dr0Var)) {
            dr0 dr0Var2 = null;
            if (!dr0Var.J.d(8)) {
                dr0Var = dr0Var.u();
                while (true) {
                    if (dr0Var == null) {
                        dr0Var = null;
                        break;
                    } else if (dr0Var.J.d(8)) {
                        break;
                    } else {
                        dr0Var = dr0Var.u();
                    }
                }
            }
            if (dr0Var == null || (pu1VarW = dr0Var.w()) == null) {
                return;
            }
            if (!pu1VarW.h) {
                for (dr0 dr0VarU = dr0Var.u(); dr0VarU != null; dr0VarU = dr0VarU.u()) {
                    pu1 pu1VarW2 = dr0VarU.w();
                    if (pu1VarW2 != null && pu1VarW2.h) {
                        dr0Var2 = dr0VarU;
                        break;
                    }
                }
                if (dr0Var2 != null) {
                    dr0Var = dr0Var2;
                }
            }
            int i = dr0Var.g;
            if (e21Var.a(i)) {
                z(this, v(i), 2048, 1, 8);
            }
        }
    }

    public final void E(dr0 dr0Var) {
        if (dr0Var.H() && !this.i.getAndroidViewsHandler$ui().getLayoutNodeToHolder().containsKey(dr0Var)) {
            int i = dr0Var.g;
            mr1 mr1Var = (mr1) this.u.b(i);
            mr1 mr1Var2 = (mr1) this.v.b(i);
            if (mr1Var == null && mr1Var2 == null) {
                return;
            }
            AccessibilityEvent accessibilityEventJ = j(i, 4096);
            if (mr1Var != null) {
                accessibilityEventJ.setScrollX((int) ((Number) mr1Var.a.a()).floatValue());
                accessibilityEventJ.setMaxScrollX((int) ((Number) mr1Var.b.a()).floatValue());
            }
            if (mr1Var2 != null) {
                accessibilityEventJ.setScrollY((int) ((Number) mr1Var2.a.a()).floatValue());
                accessibilityEventJ.setMaxScrollY((int) ((Number) mr1Var2.b.a()).floatValue());
            }
            x(accessibilityEventJ);
        }
    }

    public final boolean F(tu1 tu1Var, int i, int i2, boolean z) {
        String strO;
        pu1 pu1Var = tu1Var.d;
        int i3 = tu1Var.f;
        av1 av1Var = ou1.j;
        if (pu1Var.f.c(av1Var) && yi.o(tu1Var)) {
            pd0 pd0Var = (pd0) ((t0) tu1Var.d.b(av1Var)).b;
            if (pd0Var != null) {
                return ((Boolean) pd0Var.d(Integer.valueOf(i), Integer.valueOf(i2), Boolean.valueOf(z))).booleanValue();
            }
        } else if ((i != i2 || i2 != this.y) && (strO = o(tu1Var)) != null) {
            if (i < 0 || i != i2 || i2 > strO.length()) {
                i = -1;
            }
            this.y = i;
            boolean z2 = strO.length() > 0;
            x(k(v(i3), z2 ? Integer.valueOf(this.y) : null, z2 ? Integer.valueOf(this.y) : null, z2 ? Integer.valueOf(strO.length()) : null, strO));
            B(i3);
            return true;
        }
        return false;
    }

    public final Rect H(float f, float f2, float f3, float f4) {
        long jFloatToRawIntBits = Float.floatToRawIntBits(f);
        long jFloatToRawIntBits2 = ((long) Float.floatToRawIntBits(f2)) & 4294967295L;
        b5 b5Var = this.i;
        long jT = b5Var.t(jFloatToRawIntBits2 | (jFloatToRawIntBits << 32));
        long jT2 = b5Var.t((((long) Float.floatToRawIntBits(f4)) & 4294967295L) | (Float.floatToRawIntBits(f3) << 32));
        int i = (int) (jT >> 32);
        int i2 = (int) (jT2 >> 32);
        int i3 = (int) (jT & 4294967295L);
        int i4 = (int) (jT2 & 4294967295L);
        return new Rect((int) Math.floor(Math.min(Float.intBitsToFloat(i), Float.intBitsToFloat(i2))), (int) Math.floor(Math.min(Float.intBitsToFloat(i3), Float.intBitsToFloat(i4))), (int) Math.ceil(Math.max(Float.intBitsToFloat(i), Float.intBitsToFloat(i2))), (int) Math.ceil(Math.max(Float.intBitsToFloat(i3), Float.intBitsToFloat(i4))));
    }

    /* JADX WARN: Code duplicated, block: B:18:0x0064  */
    /* JADX WARN: Code duplicated, block: B:20:0x006f  */
    /* JADX WARN: Code duplicated, block: B:23:0x007c  */
    /* JADX WARN: Multi-variable type inference failed */
    public final void L() {
        long j;
        long j2;
        long j3;
        char c;
        long[] jArr;
        long[] jArr2;
        long j4;
        int i;
        int iNumberOfTrailingZeros;
        char c2;
        uu1 uu1Var;
        e21 e21Var = new e21();
        e21 e21Var2 = this.F;
        int[] iArr = e21Var2.b;
        long[] jArr3 = e21Var2.a;
        int length = jArr3.length - 2;
        d21 d21Var = this.L;
        int i2 = 8;
        if (length >= 0) {
            int i3 = 0;
            j = 128;
            j2 = 255;
            while (true) {
                long j5 = jArr3[i3];
                char c3 = 7;
                j3 = -9187201950435737472L;
                if ((((~j5) << 7) & j5 & (-9187201950435737472L)) != -9187201950435737472L) {
                    int i4 = 8 - ((~(i3 - length)) >>> 31);
                    int i5 = 0;
                    while (i5 < i4) {
                        if ((j5 & 255) < 128) {
                            int i6 = iArr[(i3 << 3) + i5];
                            c2 = c3;
                            vu1 vu1Var = (vu1) n().b(i6);
                            Object obj = null;
                            tu1 tu1Var = vu1Var != null ? vu1Var.a : null;
                            if (tu1Var != null) {
                                if (!tu1Var.d.f.c(xu1.d)) {
                                    e21Var.a(i6);
                                    uu1Var = (uu1) d21Var.b(i6);
                                    if (uu1Var != null) {
                                        Object objG = uu1Var.a.f.g(xu1.d);
                                        obj = (String) (objG != null ? objG : null);
                                    }
                                    A(i6, 32, obj);
                                }
                            } else {
                                e21Var.a(i6);
                                uu1Var = (uu1) d21Var.b(i6);
                                if (uu1Var != null) {
                                    Object objG2 = uu1Var.a.f.g(xu1.d);
                                    obj = (String) (objG2 != null ? objG2 : null);
                                }
                                A(i6, 32, obj);
                            }
                        } else {
                            c2 = c3;
                        }
                        j5 >>= 8;
                        i5++;
                        c3 = c2;
                    }
                    c = c3;
                    if (i4 != 8) {
                        break;
                    }
                } else {
                    c = 7;
                }
                if (i3 == length) {
                    break;
                } else {
                    i3++;
                }
            }
        } else {
            j = 128;
            j2 = 255;
            j3 = -9187201950435737472L;
            c = 7;
        }
        int[] iArr2 = e21Var.b;
        long[] jArr4 = e21Var.a;
        int length2 = jArr4.length - 2;
        if (length2 >= 0) {
            int i7 = 0;
            while (true) {
                long j6 = jArr4[i7];
                if ((((~j6) << c) & j6 & j3) != j3) {
                    int i8 = 8 - ((~(i7 - length2)) >>> 31);
                    int i9 = 0;
                    while (i9 < i8) {
                        if ((j6 & j2) < j) {
                            int i10 = iArr2[(i7 << 3) + i9];
                            int iHashCode = Integer.hashCode(i10) * (-862048943);
                            int i11 = iHashCode ^ (iHashCode << 16);
                            int i12 = i11 & 127;
                            int i13 = e21Var2.c;
                            int i14 = (i11 >>> 7) & i13;
                            i = i2;
                            int i15 = 0;
                            while (true) {
                                long[] jArr5 = e21Var2.a;
                                int i16 = i14 >> 3;
                                jArr2 = jArr4;
                                int i17 = (i14 & 7) << 3;
                                j4 = j6;
                                long j7 = (jArr5[i16] >>> i17) | ((jArr5[i16 + 1] << (64 - i17)) & ((-i17) >> 63));
                                int i18 = i13;
                                long j8 = (((long) i12) * 72340172838076673L) ^ j7;
                                long j9 = (j8 - 72340172838076673L) & (~j8) & j3;
                                while (j9 != 0) {
                                    iNumberOfTrailingZeros = (i14 + (Long.numberOfTrailingZeros(j9) >> 3)) & i18;
                                    int i19 = i18;
                                    if (e21Var2.b[iNumberOfTrailingZeros] == i10) {
                                        break;
                                    }
                                    j9 &= j9 - 1;
                                    i18 = i19;
                                }
                                int i20 = i18;
                                if ((j7 & ((~j7) << 6) & j3) != 0) {
                                    iNumberOfTrailingZeros = -1;
                                    break;
                                }
                                i15 += 8;
                                i14 = (i14 + i15) & i20;
                                jArr4 = jArr2;
                                i13 = i20;
                                j6 = j4;
                            }
                            int i21 = iNumberOfTrailingZeros;
                            if (i21 >= 0) {
                                e21Var2.f(i21);
                            }
                        } else {
                            jArr2 = jArr4;
                            j4 = j6;
                            i = i2;
                        }
                        j6 = j4 >> i;
                        i9++;
                        i2 = i;
                        jArr4 = jArr2;
                    }
                    jArr = jArr4;
                    if (i8 != i2) {
                        break;
                    }
                } else {
                    jArr = jArr4;
                }
                if (i7 == length2) {
                    break;
                }
                i7++;
                jArr4 = jArr;
                i2 = 8;
            }
        }
        d21Var.c();
        vl0 vl0VarN = n();
        int[] iArr3 = vl0VarN.b;
        Object[] objArr = vl0VarN.c;
        long[] jArr6 = vl0VarN.a;
        int length3 = jArr6.length - 2;
        if (length3 >= 0) {
            int i22 = 0;
            while (true) {
                long j10 = jArr6[i22];
                if ((((~j10) << c) & j10 & j3) != j3) {
                    int i23 = 8 - ((~(i22 - length3)) >>> 31);
                    for (int i24 = 0; i24 < i23; i24++) {
                        if ((j10 & j2) < j) {
                            int i25 = (i22 << 3) + i24;
                            int i26 = iArr3[i25];
                            tu1 tu1Var2 = ((vu1) objArr[i25]).a;
                            pu1 pu1Var = tu1Var2.d;
                            av1 av1Var = xu1.d;
                            if (pu1Var.f.c(av1Var) && e21Var2.a(i26)) {
                                A(i26, 16, (String) tu1Var2.d.b(av1Var));
                            }
                            d21Var.h(i26, new uu1(tu1Var2, n()));
                        }
                        j10 >>= 8;
                    }
                    if (i23 != 8) {
                        break;
                    }
                }
                if (i22 == length3) {
                    break;
                } else {
                    i22++;
                }
            }
        }
        this.M = new uu1(this.i.getSemanticsOwner().a(), n());
    }

    @Override // defpackage.w0
    public final p1 a(View view) {
        return this.o;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void e(int i, n1 n1Var, String str, Bundle bundle) {
        tu1 tu1Var;
        rl1 rl1Var;
        b5 b5Var;
        RectF rectF;
        rl1 rl1VarE;
        AccessibilityNodeInfo accessibilityNodeInfo = n1Var.a;
        vu1 vu1Var = (vu1) n().b(i);
        if (vu1Var == null || (tu1Var = vu1Var.a) == null) {
            return;
        }
        dr0 dr0Var = tu1Var.c;
        pu1 pu1Var = tu1Var.d;
        x21 x21Var = pu1Var.f;
        String strO = o(tu1Var);
        if (sm.d(str, this.I)) {
            int iD = this.G.d(i);
            if (iD != -1) {
                accessibilityNodeInfo.getExtras().putInt(str, iD);
                return;
            }
            return;
        }
        if (sm.d(str, this.J)) {
            int iD2 = this.H.d(i);
            if (iD2 != -1) {
                accessibilityNodeInfo.getExtras().putInt(str, iD2);
                return;
            }
            return;
        }
        boolean zC = x21Var.c(ou1.a);
        b5 b5Var2 = this.i;
        s61 s61Var = null;
        if (zC && bundle != null && sm.d(str, "android.view.accessibility.extra.DATA_TEXT_CHARACTER_LOCATION_KEY")) {
            int i2 = bundle.getInt("android.view.accessibility.extra.DATA_TEXT_CHARACTER_LOCATION_ARG_START_INDEX", -1);
            int i3 = bundle.getInt("android.view.accessibility.extra.DATA_TEXT_CHARACTER_LOCATION_ARG_LENGTH", -1);
            if (i3 > 0 && i2 >= 0) {
                if (i2 < (strO != null ? strO.length() : Integer.MAX_VALUE)) {
                    w62 w62VarK = ib1.k(pu1Var);
                    if (w62VarK == null) {
                        return;
                    }
                    ArrayList arrayList = new ArrayList();
                    int i4 = 0;
                    while (i4 < i3) {
                        int i5 = i2 + i4;
                        if (i5 >= w62VarK.a.a.g.length()) {
                            arrayList.add(s61Var);
                            i2 = i2;
                            i3 = i3;
                            b5Var = b5Var2;
                        } else {
                            rl1 rl1VarB = w62VarK.b(i5);
                            s61 s61VarD = tu1Var.d();
                            long jS = 0;
                            if (s61VarD != null) {
                                if (!s61VarD.R0().s) {
                                    s61VarD = s61Var;
                                }
                                if (s61VarD != null) {
                                    jS = s61VarD.S(0L);
                                }
                            }
                            rl1 rl1VarI = rl1VarB.i(jS);
                            rl1 rl1VarG = tu1Var.g();
                            if (rl1VarI.g(rl1VarG)) {
                                rl1VarE = rl1VarI.e(rl1VarG);
                            } else {
                                rl1Var = s61Var;
                            }
                            if (rl1Var != 0) {
                                rl1Var = rl1VarE;
                                long jT = b5Var2.t((((long) Float.floatToRawIntBits(rl1Var.b)) & 4294967295L) | (((long) Float.floatToRawIntBits(rl1Var.a)) << 32));
                                b5Var = b5Var2;
                                long jT2 = b5Var.t((((long) Float.floatToRawIntBits(rl1Var.d)) & 4294967295L) | (((long) Float.floatToRawIntBits(rl1Var.c)) << 32));
                                int i6 = (int) (jT >> 32);
                                int i7 = (int) (jT2 >> 32);
                                int i8 = (int) (jT & 4294967295L);
                                int i9 = (int) (jT2 & 4294967295L);
                                rectF = new RectF(Math.min(Float.intBitsToFloat(i6), Float.intBitsToFloat(i7)), Math.min(Float.intBitsToFloat(i8), Float.intBitsToFloat(i9)), Math.max(Float.intBitsToFloat(i6), Float.intBitsToFloat(i7)), Math.max(Float.intBitsToFloat(i8), Float.intBitsToFloat(i9)));
                            } else {
                                rl1Var = rl1VarE;
                                b5Var = b5Var2;
                                rectF = null;
                            }
                            arrayList.add(rectF);
                        }
                        i4++;
                        i3 = i3;
                        b5Var2 = b5Var;
                        i2 = i2;
                        s61Var = null;
                    }
                    accessibilityNodeInfo.getExtras().putParcelableArray(str, (Parcelable[]) arrayList.toArray(new RectF[0]));
                    return;
                }
            }
            Log.e("AccessibilityDelegate", "Invalid arguments for accessibility character locations");
            return;
        }
        av1 av1Var = xu1.A;
        if (x21Var.c(av1Var) && bundle != null && sm.d(str, "androidx.compose.ui.semantics.testTag")) {
            Object objG = x21Var.g(av1Var);
            String str2 = (String) (objG == null ? null : objG);
            if (str2 != null) {
                accessibilityNodeInfo.getExtras().putCharSequence(str, str2);
                return;
            }
            return;
        }
        if (sm.d(str, "androidx.compose.ui.semantics.id")) {
            accessibilityNodeInfo.getExtras().putInt(str, tu1Var.f);
            return;
        }
        if (sm.d(str, "androidx.compose.ui.semantics.shapeType")) {
            Object objG2 = x21Var.g(xu1.Q);
            jw1 jw1Var = (jw1) (objG2 == null ? null : objG2);
            if (jw1Var != null) {
                Rect rect = new Rect();
                accessibilityNodeInfo.getBoundsInScreen(rect);
                rl1 rl1VarP = p(tu1Var, rect, jw1Var);
                float f = rl1VarP.b;
                float f2 = rl1VarP.a;
                za1 za1VarA = jw1Var.a(rl1VarP.c(), dr0Var.D, b5Var2.getDensity());
                if (za1VarA instanceof xa1) {
                    accessibilityNodeInfo.getExtras().putInt("androidx.compose.ui.semantics.shapeType", 0);
                    accessibilityNodeInfo.getExtras().putParcelable("androidx.compose.ui.semantics.shapeRect", G(za1VarA, f2, f));
                    return;
                } else if (za1VarA instanceof ya1) {
                    accessibilityNodeInfo.getExtras().putInt("androidx.compose.ui.semantics.shapeType", 1);
                    accessibilityNodeInfo.getExtras().putParcelable("androidx.compose.ui.semantics.shapeRect", G(za1VarA, f2, f));
                    accessibilityNodeInfo.getExtras().putFloatArray("androidx.compose.ui.semantics.shapeCorners", I(za1VarA));
                    return;
                } else if (!(za1VarA instanceof wa1)) {
                    dk.n();
                    return;
                } else {
                    accessibilityNodeInfo.getExtras().putInt("androidx.compose.ui.semantics.shapeType", 2);
                    accessibilityNodeInfo.getExtras().putParcelable("androidx.compose.ui.semantics.shapeRegion", J(za1VarA, f2, f));
                    return;
                }
            }
            return;
        }
        if (sm.d(str, "androidx.compose.ui.semantics.shapeRect")) {
            Object objG3 = x21Var.g(xu1.Q);
            jw1 jw1Var2 = (jw1) (objG3 == null ? null : objG3);
            if (jw1Var2 != null) {
                Rect rect2 = new Rect();
                accessibilityNodeInfo.getBoundsInScreen(rect2);
                rl1 rl1VarP2 = p(tu1Var, rect2, jw1Var2);
                Rect rectG = G(jw1Var2.a(rl1VarP2.c(), dr0Var.D, b5Var2.getDensity()), rl1VarP2.a, rl1VarP2.b);
                if (rectG != null) {
                    accessibilityNodeInfo.getExtras().putParcelable("androidx.compose.ui.semantics.shapeRect", rectG);
                    return;
                }
                return;
            }
            return;
        }
        if (sm.d(str, "androidx.compose.ui.semantics.shapeCorners")) {
            Object objG4 = x21Var.g(xu1.Q);
            jw1 jw1Var3 = (jw1) (objG4 == null ? null : objG4);
            if (jw1Var3 != null) {
                Rect rect3 = new Rect();
                accessibilityNodeInfo.getBoundsInScreen(rect3);
                float[] fArrI = I(jw1Var3.a(p(tu1Var, rect3, jw1Var3).c(), dr0Var.D, b5Var2.getDensity()));
                if (fArrI != null) {
                    accessibilityNodeInfo.getExtras().putFloatArray("androidx.compose.ui.semantics.shapeCorners", fArrI);
                    return;
                }
                return;
            }
            return;
        }
        if (sm.d(str, "androidx.compose.ui.semantics.shapeRegion")) {
            Object objG5 = x21Var.g(xu1.Q);
            jw1 jw1Var4 = (jw1) (objG5 == null ? null : objG5);
            if (jw1Var4 != null) {
                Rect rect4 = new Rect();
                accessibilityNodeInfo.getBoundsInScreen(rect4);
                rl1 rl1VarP3 = p(tu1Var, rect4, jw1Var4);
                Region regionJ = J(jw1Var4.a(rl1VarP3.c(), dr0Var.D, b5Var2.getDensity()), rl1VarP3.a, rl1VarP3.b);
                if (regionJ != null) {
                    accessibilityNodeInfo.getExtras().putParcelable("androidx.compose.ui.semantics.shapeRegion", regionJ);
                }
            }
        }
    }

    public final Rect f(vu1 vu1Var) {
        bm0 bm0Var = vu1Var.b;
        return H(bm0Var.a, bm0Var.b, bm0Var.c, bm0Var.d);
    }

    /* JADX WARN: Code duplicated, block: B:26:0x0068  */
    /* JADX WARN: Code duplicated, block: B:27:0x006a  */
    /* JADX WARN: Code duplicated, block: B:30:0x0076 A[Catch: all -> 0x0037, TryCatch #0 {all -> 0x0037, blocks: (B:13:0x0030, B:24:0x005c, B:28:0x006e, B:30:0x0076, B:32:0x007f, B:34:0x0085, B:35:0x0094, B:37:0x009c, B:20:0x0046, B:23:0x004d), top: B:56:0x0026 }] */
    /* JADX WARN: Code duplicated, block: B:32:0x007f A[Catch: all -> 0x0037, TryCatch #0 {all -> 0x0037, blocks: (B:13:0x0030, B:24:0x005c, B:28:0x006e, B:30:0x0076, B:32:0x007f, B:34:0x0085, B:35:0x0094, B:37:0x009c, B:20:0x0046, B:23:0x004d), top: B:56:0x0026 }] */
    /* JADX WARN: Code duplicated, block: B:34:0x0085 A[Catch: all -> 0x0037, LOOP:0: B:33:0x0083->B:34:0x0085, LOOP_END, TryCatch #0 {all -> 0x0037, blocks: (B:13:0x0030, B:24:0x005c, B:28:0x006e, B:30:0x0076, B:32:0x007f, B:34:0x0085, B:35:0x0094, B:37:0x009c, B:20:0x0046, B:23:0x004d), top: B:56:0x0026 }] */
    /* JADX WARN: Code duplicated, block: B:37:0x009c A[Catch: all -> 0x0037, TRY_LEAVE, TryCatch #0 {all -> 0x0037, blocks: (B:13:0x0030, B:24:0x005c, B:28:0x006e, B:30:0x0076, B:32:0x007f, B:34:0x0085, B:35:0x0094, B:37:0x009c, B:20:0x0046, B:23:0x004d), top: B:56:0x0026 }] */
    /* JADX WARN: Code duplicated, block: B:40:0x00ba  */
    /* JADX WARN: Code duplicated, block: B:43:0x00d0 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:47:0x00dc  */
    /* JADX WARN: Code duplicated, block: B:52:0x0100  */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    /* JADX WARN: Code restructure failed: missing block: B:49:0x00f7, code lost:
    
        if (defpackage.d91.r(r4, r2) == r7) goto L50;
     */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:49:0x00f7 -> B:51:0x00fa). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object g(defpackage.hv r17) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 267
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.h5.g(hv):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:52:0x00f9  */
    public final boolean h(boolean z, int i, long j) {
        av1 av1Var;
        int i2;
        if (sm.d(Looper.getMainLooper().getThread(), Thread.currentThread())) {
            vl0 vl0VarN = n();
            if (!x71.b(j, 9205357640488583168L) && (((9223372034707292159L & j) + 36028792732385279L) & (-9223372034707292160L)) == 0) {
                if (z) {
                    av1Var = xu1.w;
                } else {
                    if (z) {
                        dk.n();
                        return false;
                    }
                    av1Var = xu1.v;
                }
                Object[] objArr = vl0VarN.c;
                long[] jArr = vl0VarN.a;
                int length = jArr.length - 2;
                if (length >= 0) {
                    int i3 = 0;
                    boolean z2 = false;
                    while (true) {
                        long j2 = jArr[i3];
                        if ((((~j2) << 7) & j2 & (-9187201950435737472L)) != -9187201950435737472L) {
                            int i4 = 8;
                            int i5 = 8 - ((~(i3 - length)) >>> 31);
                            int i6 = 0;
                            while (i6 < i5) {
                                if ((255 & j2) < 128) {
                                    vu1 vu1Var = (vu1) objArr[(i3 << 3) + i6];
                                    bm0 bm0Var = vu1Var.b;
                                    float f = bm0Var.a;
                                    i2 = i4;
                                    float f2 = bm0Var.b;
                                    float f3 = bm0Var.c;
                                    float f4 = bm0Var.d;
                                    float fIntBitsToFloat = Float.intBitsToFloat((int) (j >> 32));
                                    float fIntBitsToFloat2 = Float.intBitsToFloat((int) (j & 4294967295L));
                                    if ((fIntBitsToFloat2 < f4) & (fIntBitsToFloat >= f) & (fIntBitsToFloat < f3) & (fIntBitsToFloat2 >= f2)) {
                                        Object objG = vu1Var.a.d.f.g(av1Var);
                                        if (objG == null) {
                                            objG = null;
                                        }
                                        mr1 mr1Var = (mr1) objG;
                                        if (mr1Var != null) {
                                            zc0 zc0Var = mr1Var.a;
                                            if (i < 0) {
                                                if (((Number) zc0Var.a()).floatValue() > 0.0f) {
                                                    z2 = true;
                                                }
                                            } else if (((Number) zc0Var.a()).floatValue() < ((Number) mr1Var.b.a()).floatValue()) {
                                                z2 = true;
                                            }
                                        }
                                    }
                                } else {
                                    i2 = i4;
                                }
                                j2 >>= i2;
                                i6++;
                                i4 = i2;
                            }
                            if (i5 != i4) {
                                return z2;
                            }
                        }
                        if (i3 == length) {
                            return z2;
                        }
                        i3++;
                    }
                }
            }
        }
        return false;
    }

    public final void i() {
        Trace.beginSection("sendAccessibilitySemanticsStructureChangeEvents");
        try {
            if (q()) {
                w(this.i.getSemanticsOwner().a(), this.M);
            }
            Trace.endSection();
            Trace.beginSection("sendSemanticsPropertyChangeEvents");
            try {
                C(n());
                Trace.endSection();
                Trace.beginSection("updateSemanticsNodesCopyAndPanes");
                try {
                    L();
                } finally {
                    Trace.endSection();
                }
            } catch (Throwable th) {
                Trace.endSection();
                throw th;
            }
        } catch (Throwable th2) {
            Trace.endSection();
            throw th2;
        }
    }

    public final AccessibilityEvent j(int i, int i2) {
        vu1 vu1Var;
        AccessibilityEvent accessibilityEventObtain = AccessibilityEvent.obtain(i2);
        accessibilityEventObtain.setEnabled(true);
        accessibilityEventObtain.setClassName("android.view.View");
        b5 b5Var = this.i;
        accessibilityEventObtain.setPackageName(b5Var.getContext().getPackageName());
        accessibilityEventObtain.setSource(b5Var, i);
        if (q() && (vu1Var = (vu1) n().b(i)) != null) {
            tu1 tu1Var = vu1Var.a;
            accessibilityEventObtain.setPassword(tu1Var.d.f.c(xu1.L));
            Object objG = tu1Var.d.f.g(xu1.o);
            if (objG == null) {
                objG = null;
            }
            boolean zD = sm.d(objG, Boolean.TRUE);
            if (Build.VERSION.SDK_INT >= 34) {
                x0.j(accessibilityEventObtain, zD);
            }
        }
        return accessibilityEventObtain;
    }

    public final AccessibilityEvent k(int i, Integer num, Integer num2, Integer num3, CharSequence charSequence) {
        AccessibilityEvent accessibilityEventJ = j(i, 8192);
        if (num != null) {
            accessibilityEventJ.setFromIndex(num.intValue());
        }
        if (num2 != null) {
            accessibilityEventJ.setToIndex(num2.intValue());
        }
        if (num3 != null) {
            accessibilityEventJ.setItemCount(num3.intValue());
        }
        if (charSequence != null) {
            accessibilityEventJ.getText().add(charSequence);
        }
        return accessibilityEventJ;
    }

    public final int l(tu1 tu1Var) {
        pu1 pu1Var = tu1Var.d;
        if (!pu1Var.f.c(xu1.a)) {
            av1 av1Var = xu1.H;
            if (pu1Var.f.c(av1Var)) {
                return (int) (((d72) pu1Var.b(av1Var)).a & 4294967295L);
            }
        }
        return this.y;
    }

    public final int m(tu1 tu1Var) {
        pu1 pu1Var = tu1Var.d;
        if (!pu1Var.f.c(xu1.a)) {
            av1 av1Var = xu1.H;
            if (pu1Var.f.c(av1Var)) {
                return (int) (((d72) pu1Var.b(av1Var)).a >> 32);
            }
        }
        return this.y;
    }

    public final vl0 n() {
        if (this.C) {
            this.C = false;
            b5 b5Var = this.i;
            this.E = p5.z(b5Var.getSemanticsOwner(), u4.i);
            if (q()) {
                d21 d21Var = this.E;
                Resources resources = b5Var.getContext().getResources();
                b21 b21Var = this.G;
                b21Var.a();
                b21 b21Var2 = this.H;
                b21Var2.a();
                vu1 vu1Var = (vu1) d21Var.b(-1);
                tu1 tu1Var = vu1Var != null ? vu1Var.a : null;
                tu1Var.getClass();
                ArrayList arrayListB = ev1.b(tu1Var, new u3(d21Var, (byte) 3), new u3(resources, (byte) 4), d91.C(tu1Var));
                int i = 1;
                int size = arrayListB.size() - 1;
                if (1 <= size) {
                    while (true) {
                        int i2 = ((tu1) arrayListB.get(i - 1)).f;
                        int i3 = ((tu1) arrayListB.get(i)).f;
                        b21Var.f(i2, i3);
                        b21Var2.f(i3, i2);
                        if (i == size) {
                            break;
                        }
                        i++;
                    }
                }
            }
        }
        return this.E;
    }

    @Override // android.view.accessibility.AccessibilityManager.AccessibilityStateChangeListener
    public final void onAccessibilityStateChanged(boolean z) {
        this.n = null;
    }

    @Override // android.view.accessibility.AccessibilityManager.TouchExplorationStateChangeListener
    public final void onTouchExplorationStateChanged(boolean z) {
        this.n = null;
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewAttachedToWindow(View view) {
        AccessibilityManager accessibilityManager = this.l;
        if (accessibilityManager.isEnabled()) {
            this.n = null;
        }
        accessibilityManager.addAccessibilityStateChangeListener(this);
        accessibilityManager.addTouchExplorationStateChangeListener(this);
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewDetachedFromWindow(View view) {
        Handler handler = this.i.getHandler();
        handler.getClass();
        handler.removeCallbacks(this.P);
        AccessibilityManager accessibilityManager = this.l;
        accessibilityManager.removeAccessibilityStateChangeListener(this);
        accessibilityManager.removeTouchExplorationStateChangeListener(this);
    }

    /* JADX WARN: Code duplicated, block: B:36:0x0075 A[LOOP:0: B:4:0x0016->B:36:0x0075, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:47:0x0078 A[EDGE_INSN: B:47:0x0078->B:37:0x0078 BREAK  A[LOOP:0: B:4:0x0016->B:36:0x0075], SYNTHETIC] */
    public final rl1 p(tu1 tu1Var, Rect rect, jw1 jw1Var) {
        f5 f5Var = new f5(jw1Var);
        dr0 dr0Var = tu1Var.c;
        o01 o01Var = (o01) dr0Var.J.g;
        nz nzVar = null;
        if ((o01Var.i & 8) != 0) {
            loop0: while (o01Var != null) {
                if ((o01Var.h & 8) == 0) {
                    if ((o01Var.i & 8) != 0) {
                        break;
                        break;
                    }
                    o01Var = o01Var.k;
                } else {
                    o01 o01VarM = o01Var;
                    f31 f31Var = null;
                    while (o01VarM != null) {
                        if (o01VarM instanceof ru1) {
                            ((ru1) o01VarM).e0(f5Var);
                            if (f5Var.f) {
                                nzVar = o01VarM;
                                break loop0;
                            }
                        } else if ((o01VarM.h & 8) != 0 && (o01VarM instanceof oz)) {
                            int i = 0;
                            for (o01 o01Var2 = ((oz) o01VarM).u; o01Var2 != null; o01Var2 = o01Var2.k) {
                                if ((o01Var2.h & 8) != 0) {
                                    i++;
                                    if (i == 1) {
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
                            if (i == 1) {
                            }
                        }
                        o01VarM = to1.M(f31Var);
                    }
                    if ((o01Var.i & 8) != 0) {
                        break;
                    }
                    o01Var = o01Var.k;
                }
            }
        }
        nz nzVar2 = (ru1) nzVar;
        if (nzVar2 == null || !((o01) nzVar2).f.s) {
            return qk.m((s61) dr0Var.J.e, false);
        }
        s61 s61VarP = to1.P(nzVar2);
        rl1 rl1VarM = qk.A(s61VarP).M(s61VarP, false);
        Rect rectH = H(rl1VarM.a, rl1VarM.b, rl1VarM.c, rl1VarM.d);
        float f = rectH.left - rect.left;
        float f2 = rectH.top - rect.top;
        return new rl1(f, f2, rectH.width() + f, rectH.height() + f2);
    }

    public final boolean q() {
        AccessibilityManager accessibilityManager = this.l;
        if (!accessibilityManager.isEnabled()) {
            return false;
        }
        List<AccessibilityServiceInfo> enabledAccessibilityServiceList = this.n;
        if (enabledAccessibilityServiceList == null) {
            enabledAccessibilityServiceList = accessibilityManager.getEnabledAccessibilityServiceList(-1);
            this.n = enabledAccessibilityServiceList;
        }
        return !enabledAccessibilityServiceList.isEmpty();
    }

    public final void r(dr0 dr0Var) {
        if (this.A.add(dr0Var)) {
            this.B.c(nc2.a);
        }
    }

    public final int v(int i) {
        if (i == this.i.getSemanticsOwner().a().f) {
            return -1;
        }
        return i;
    }

    /* JADX WARN: Code duplicated, block: B:27:0x0086 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:28:0x0088 A[LOOP:1: B:15:0x004c->B:28:0x0088, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:44:0x008b A[EDGE_INSN: B:44:0x008b->B:29:0x008b BREAK  A[LOOP:1: B:15:0x004c->B:28:0x0088], SYNTHETIC] */
    public final void w(tu1 tu1Var, uu1 uu1Var) {
        int[] iArr = em0.a;
        e21 e21Var = new e21();
        List listJ = tu1.j(4, tu1Var);
        dr0 dr0Var = tu1Var.c;
        int size = listJ.size();
        for (int i = 0; i < size; i++) {
            tu1 tu1Var2 = (tu1) listJ.get(i);
            vl0 vl0VarN = n();
            int i2 = tu1Var2.f;
            if (vl0VarN.a(i2)) {
                if (!uu1Var.b.b(i2)) {
                    r(dr0Var);
                    return;
                }
                e21Var.a(i2);
            }
        }
        e21 e21Var2 = uu1Var.b;
        int[] iArr2 = e21Var2.b;
        long[] jArr = e21Var2.a;
        int length = jArr.length - 2;
        if (length >= 0) {
            int i3 = 0;
            while (true) {
                long j = jArr[i3];
                if ((((~j) << 7) & j & (-9187201950435737472L)) == -9187201950435737472L) {
                    if (i3 != length) {
                        break;
                        break;
                    }
                    i3++;
                } else {
                    int i4 = 8 - ((~(i3 - length)) >>> 31);
                    for (int i5 = 0; i5 < i4; i5++) {
                        if ((255 & j) < 128 && !e21Var.b(iArr2[(i3 << 3) + i5])) {
                            r(dr0Var);
                            return;
                        }
                        j >>= 8;
                    }
                    if (i4 != 8) {
                        break;
                    } else if (i3 != length) {
                        break;
                    } else {
                        i3++;
                    }
                }
            }
        }
        List listJ2 = tu1.j(4, tu1Var);
        int size2 = listJ2.size();
        for (int i6 = 0; i6 < size2; i6++) {
            tu1 tu1Var3 = (tu1) listJ2.get(i6);
            uu1 uu1Var2 = (uu1) this.L.b(tu1Var3.f);
            if (uu1Var2 != null && n().a(tu1Var3.f)) {
                w(tu1Var3, uu1Var2);
            }
        }
    }

    public final boolean x(AccessibilityEvent accessibilityEvent) {
        if (!q()) {
            return false;
        }
        if (accessibilityEvent.getEventType() == 2048 || accessibilityEvent.getEventType() == 32768) {
            this.t = true;
        }
        try {
            return ((Boolean) this.k.k(accessibilityEvent)).booleanValue();
        } finally {
            this.t = false;
        }
    }

    public final boolean y(int i, int i2, Integer num, List list) {
        if (i == Integer.MIN_VALUE || !q()) {
            return false;
        }
        AccessibilityEvent accessibilityEventJ = j(i, i2);
        if (num != null) {
            accessibilityEventJ.setContentChangeTypes(num.intValue());
        }
        if (list != null) {
            accessibilityEventJ.setContentDescription(cw0.a(list, ",", null, 62));
        }
        return x(accessibilityEventJ);
    }
}
