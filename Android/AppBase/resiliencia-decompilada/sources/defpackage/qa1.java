package defpackage;

import android.os.Bundle;
import android.view.View;
import es.uma.seguridad.appbase.R;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import kotlinx.serialization.descriptors.SerialDescriptor;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public abstract class qa1 {
    public static final void a(p01 p01Var, uq uqVar, he0 he0Var, int i) {
        he0Var.X(-1854833411);
        int i2 = (he0Var.f(p01Var) ? 4 : 2) | i;
        if (he0Var.O(i2 & 1, (i2 & 19) != 18)) {
            Object objL = he0Var.L();
            if (objL == fs.a) {
                objL = l6.g;
                he0Var.g0(objL);
            }
            cz0 cz0Var = (cz0) objL;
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
            dw1.z(yr.e, he0Var, cz0Var);
            dw1.z(yr.d, he0Var, xe1VarL);
            dw1.p(he0Var, Integer.valueOf(iHashCode), yr.f);
            dw1.w(he0Var, yr.g);
            dw1.z(yr.c, he0Var, p01VarI);
            uqVar.g(he0Var, 6);
            he0Var.p(true);
        } else {
            he0Var.R();
        }
        el1 el1VarR = he0Var.r();
        if (el1VarR != null) {
            el1VarR.d = new jm((byte) 17, i, p01Var, uqVar);
        }
    }

    public static final void b(he0 he0Var, p01 p01Var) {
        l6 l6Var = l6.h;
        int iHashCode = Long.hashCode(he0Var.T);
        p01 p01VarI = to1.I(he0Var, p01Var);
        xe1 xe1VarL = he0Var.l();
        zr.d.getClass();
        ws wsVar = yr.b;
        he0Var.Z();
        if (he0Var.S) {
            he0Var.k(wsVar);
        } else {
            he0Var.j0();
        }
        dw1.z(yr.e, he0Var, l6Var);
        dw1.z(yr.d, he0Var, xe1VarL);
        dw1.w(he0Var, yr.g);
        dw1.z(yr.c, he0Var, p01VarI);
        dw1.p(he0Var, Integer.valueOf(iHashCode), yr.f);
        he0Var.p(true);
    }

    public static final long c(int i, int i2) {
        if (i < 0 || i2 < 0) {
            lk0.a("start and end cannot be negative. [start: " + i + ", end: " + i2 + ']');
        }
        long j = (((long) i2) & 4294967295L) | (((long) i) << 32);
        int i3 = d72.c;
        return j;
    }

    public static float d(float[] fArr) {
        if (fArr.length < 6) {
            return 0.0f;
        }
        float f = fArr[0];
        float f2 = fArr[1];
        float f3 = fArr[2];
        float f4 = fArr[3];
        float f5 = fArr[4];
        float f6 = fArr[5];
        float f7 = (((((f3 * f6) + ((f2 * f5) + (f * f4))) - (f4 * f5)) - (f2 * f3)) - (f * f6)) * 0.5f;
        return f7 < 0.0f ? -f7 : f7;
    }

    public static final long e(int i, long j) {
        int i2 = d72.c;
        int i3 = (int) (j >> 32);
        int i4 = i3 < 0 ? 0 : i3;
        if (i4 > i) {
            i4 = i;
        }
        int i5 = (int) (4294967295L & j);
        int i6 = i5 >= 0 ? i5 : 0;
        if (i6 <= i) {
            i = i6;
        }
        return (i4 == i3 && i == i5) ? j : c(i4, i);
    }

    public static final boolean f(Bundle bundle, Bundle bundle2) {
        if (bundle == bundle2) {
            return true;
        }
        if (bundle.size() != bundle2.size()) {
            return false;
        }
        for (String str : bundle.keySet()) {
            Object obj = bundle.get(str);
            Object obj2 = bundle2.get(str);
            if (obj != obj2 && !sm.d(obj, obj2)) {
                if (obj != null && obj2 != null) {
                    if ((obj instanceof Bundle) && (obj2 instanceof Bundle)) {
                        if (!f((Bundle) obj, (Bundle) obj2)) {
                            return false;
                        }
                    } else if ((obj instanceof Object[]) && (obj2 instanceof Object[])) {
                        if (!kf.Y((Object[]) obj, (Object[]) obj2)) {
                            return false;
                        }
                    } else if ((obj instanceof byte[]) && (obj2 instanceof byte[])) {
                        if (!Arrays.equals((byte[]) obj, (byte[]) obj2)) {
                            return false;
                        }
                    } else if ((obj instanceof short[]) && (obj2 instanceof short[])) {
                        if (!Arrays.equals((short[]) obj, (short[]) obj2)) {
                            return false;
                        }
                    } else if ((obj instanceof int[]) && (obj2 instanceof int[])) {
                        if (!Arrays.equals((int[]) obj, (int[]) obj2)) {
                            return false;
                        }
                    } else if ((obj instanceof long[]) && (obj2 instanceof long[])) {
                        if (!Arrays.equals((long[]) obj, (long[]) obj2)) {
                            return false;
                        }
                    } else if ((obj instanceof float[]) && (obj2 instanceof float[])) {
                        if (!Arrays.equals((float[]) obj, (float[]) obj2)) {
                            return false;
                        }
                    } else if ((obj instanceof double[]) && (obj2 instanceof double[])) {
                        if (!Arrays.equals((double[]) obj, (double[]) obj2)) {
                            return false;
                        }
                    } else if ((obj instanceof char[]) && (obj2 instanceof char[])) {
                        if (!Arrays.equals((char[]) obj, (char[]) obj2)) {
                            return false;
                        }
                    } else if ((obj instanceof boolean[]) && (obj2 instanceof boolean[])) {
                        if (!Arrays.equals((boolean[]) obj, (boolean[]) obj2)) {
                            return false;
                        }
                    } else if (!obj.equals(obj2)) {
                    }
                }
                return false;
            }
        }
        return true;
    }

    public static final int g(Bundle bundle) {
        int iHashCode;
        Iterator<String> it = bundle.keySet().iterator();
        int i = 1;
        while (it.hasNext()) {
            Object obj = bundle.get(it.next());
            if (obj instanceof Bundle) {
                iHashCode = g((Bundle) obj);
            } else if (obj instanceof Object[]) {
                iHashCode = Arrays.deepHashCode((Object[]) obj);
            } else if (obj instanceof byte[]) {
                iHashCode = Arrays.hashCode((byte[]) obj);
            } else if (obj instanceof short[]) {
                iHashCode = Arrays.hashCode((short[]) obj);
            } else if (obj instanceof int[]) {
                iHashCode = Arrays.hashCode((int[]) obj);
            } else if (obj instanceof long[]) {
                iHashCode = Arrays.hashCode((long[]) obj);
            } else if (obj instanceof float[]) {
                iHashCode = Arrays.hashCode((float[]) obj);
            } else if (obj instanceof double[]) {
                iHashCode = Arrays.hashCode((double[]) obj);
            } else if (obj instanceof char[]) {
                iHashCode = Arrays.hashCode((char[]) obj);
            } else if (obj instanceof boolean[]) {
                iHashCode = Arrays.hashCode((boolean[]) obj);
            } else {
                iHashCode = obj != null ? obj.hashCode() : 0;
            }
            i = (i * 31) + iHashCode;
        }
        return i;
    }

    public static final boolean h(long j, long j2) {
        return j == j2;
    }

    public static zj1 i(String str) throws IOException {
        if (str.equals("http/1.0")) {
            return zj1.g;
        }
        if (str.equals("http/1.1")) {
            return zj1.h;
        }
        if (str.equals("h2_prior_knowledge")) {
            return zj1.k;
        }
        if (str.equals("h2")) {
            return zj1.j;
        }
        if (str.equals("spdy/3.1")) {
            return zj1.i;
        }
        if (str.equals("quic")) {
            return zj1.l;
        }
        dk.v("Unexpected protocol: ".concat(str));
        return null;
    }

    public static final lf2 j(View view) {
        view.getClass();
        while (view != null) {
            Object tag = view.getTag(R.id.view_tree_view_model_store_owner);
            lf2 lf2Var = tag instanceof lf2 ? (lf2) tag : null;
            if (lf2Var != null) {
                return lf2Var;
            }
            Object objO = dw1.o(view);
            view = objO instanceof View ? (View) objO : null;
        }
        return null;
    }

    public static final void k(int i, int i2, SerialDescriptor serialDescriptor) {
        serialDescriptor.getClass();
        ArrayList arrayList = new ArrayList();
        int i3 = (~i) & i2;
        for (int i4 = 0; i4 < 32; i4++) {
            if ((i3 & 1) != 0) {
                arrayList.add(serialDescriptor.e(i4));
            }
            i3 >>>= 1;
        }
        String strB = serialDescriptor.b();
        strB.getClass();
        throw new l01(arrayList.size() == 1 ? "Field '" + ((String) arrayList.get(0)) + "' is required for type with serial name '" + strB + "', but it was missing" : "Fields " + arrayList + " are required for type with serial name '" + strB + "', but they were missing", null, arrayList, strB);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r11v0, types: [kd0] */
    /* JADX WARN: Type inference failed for: r1v12 */
    /* JADX WARN: Type inference failed for: r1v13, types: [o01] */
    /* JADX WARN: Type inference failed for: r1v14, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r1v15 */
    /* JADX WARN: Type inference failed for: r1v16 */
    /* JADX WARN: Type inference failed for: r1v17 */
    /* JADX WARN: Type inference failed for: r1v18 */
    /* JADX WARN: Type inference failed for: r1v19 */
    /* JADX WARN: Type inference failed for: r1v20 */
    /* JADX WARN: Type inference failed for: r1v7 */
    /* JADX WARN: Type inference failed for: r1v8, types: [o01] */
    /* JADX WARN: Type inference failed for: r4v0 */
    /* JADX WARN: Type inference failed for: r4v1 */
    /* JADX WARN: Type inference failed for: r4v10 */
    /* JADX WARN: Type inference failed for: r4v11 */
    /* JADX WARN: Type inference failed for: r4v2 */
    /* JADX WARN: Type inference failed for: r4v3, types: [f31] */
    /* JADX WARN: Type inference failed for: r4v4 */
    /* JADX WARN: Type inference failed for: r4v5 */
    /* JADX WARN: Type inference failed for: r4v6, types: [f31] */
    /* JADX WARN: Type inference failed for: r4v8 */
    /* JADX WARN: Type inference failed for: r4v9 */
    /* JADX WARN: Type inference failed for: r5v6 */
    public static final void l(nz nzVar, Object obj, kd0 kd0Var) {
        o61 o61Var;
        if (!((o01) nzVar).f.s) {
            kk0.b("visitAncestors called on an unattached node");
        }
        o01 o01Var = ((o01) nzVar).f.j;
        dr0 dr0VarQ = to1.Q(nzVar);
        while (dr0VarQ != null) {
            if ((((o01) dr0VarQ.J.g).i & 262144) != 0) {
                while (o01Var != null) {
                    if ((o01Var.h & 262144) != 0) {
                        ?? M = o01Var;
                        ?? f31Var = 0;
                        while (M != 0) {
                            if (M instanceof aa2) {
                                aa2 aa2Var = (aa2) M;
                                if (!(obj.equals(aa2Var.p()) ? ((Boolean) kd0Var.k(aa2Var)).booleanValue() : true)) {
                                    return;
                                }
                            } else if ((M.h & 262144) != 0 && (M instanceof oz)) {
                                o01 o01Var2 = ((oz) M).u;
                                int i = 0;
                                while (o01Var2 != null) {
                                    if ((o01Var2.h & 262144) != 0) {
                                        i++;
                                        if (i == 1) {
                                            M = M;
                                            f31Var = f31Var;
                                            f31Var = f31Var;
                                            M = o01Var2;
                                        } else {
                                            if (f31Var == 0) {
                                                f31Var = new f31(new o01[16]);
                                            }
                                            if (M != 0) {
                                                f31Var.b(M);
                                                M = 0;
                                            }
                                            f31Var.b(o01Var2);
                                        }
                                    } else {
                                        M = M;
                                        f31Var = f31Var;
                                    }
                                    o01Var2 = o01Var2.k;
                                    M = M;
                                    f31Var = f31Var;
                                }
                                if (i == 1) {
                                    M = M;
                                    f31Var = f31Var;
                                } else {
                                    M = M;
                                    f31Var = f31Var;
                                }
                            }
                            M = to1.M(f31Var);
                        }
                    }
                    o01Var = o01Var.j;
                }
            }
            dr0VarQ = dr0VarQ.u();
            o01Var = (dr0VarQ == null || (o61Var = dr0VarQ.J) == null) ? null : (d32) o61Var.f;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v0, types: [aa2, java.lang.Object, nz] */
    /* JADX WARN: Type inference failed for: r11v0, types: [kd0] */
    /* JADX WARN: Type inference failed for: r2v12 */
    /* JADX WARN: Type inference failed for: r2v13, types: [o01] */
    /* JADX WARN: Type inference failed for: r2v14, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r2v15 */
    /* JADX WARN: Type inference failed for: r2v16 */
    /* JADX WARN: Type inference failed for: r2v17 */
    /* JADX WARN: Type inference failed for: r2v18 */
    /* JADX WARN: Type inference failed for: r2v19 */
    /* JADX WARN: Type inference failed for: r2v20 */
    /* JADX WARN: Type inference failed for: r2v7 */
    /* JADX WARN: Type inference failed for: r2v8, types: [o01] */
    /* JADX WARN: Type inference failed for: r5v0 */
    /* JADX WARN: Type inference failed for: r5v1 */
    /* JADX WARN: Type inference failed for: r5v10 */
    /* JADX WARN: Type inference failed for: r5v11 */
    /* JADX WARN: Type inference failed for: r5v2 */
    /* JADX WARN: Type inference failed for: r5v3, types: [f31] */
    /* JADX WARN: Type inference failed for: r5v4 */
    /* JADX WARN: Type inference failed for: r5v5 */
    /* JADX WARN: Type inference failed for: r5v6, types: [f31] */
    /* JADX WARN: Type inference failed for: r5v8 */
    /* JADX WARN: Type inference failed for: r5v9 */
    /* JADX WARN: Type inference failed for: r6v7 */
    public static final void m(aa2 aa2Var, kd0 kd0Var) {
        o61 o61Var;
        o01 o01Var = (o01) aa2Var;
        if (!o01Var.f.s) {
            kk0.b("visitAncestors called on an unattached node");
        }
        o01 o01Var2 = o01Var.f.j;
        dr0 dr0VarQ = to1.Q(aa2Var);
        while (dr0VarQ != null) {
            if ((((o01) dr0VarQ.J.g).i & 262144) != 0) {
                while (o01Var2 != null) {
                    if ((o01Var2.h & 262144) != 0) {
                        ?? M = o01Var2;
                        ?? f31Var = 0;
                        while (M != 0) {
                            boolean zBooleanValue = true;
                            if (M instanceof aa2) {
                                aa2 aa2Var2 = (aa2) M;
                                if (sm.d(aa2Var.p(), aa2Var2.p()) && aa2Var.getClass() == aa2Var2.getClass()) {
                                    zBooleanValue = ((Boolean) kd0Var.k(aa2Var2)).booleanValue();
                                }
                                if (!zBooleanValue) {
                                    return;
                                }
                            } else if ((M.h & 262144) != 0 && (M instanceof oz)) {
                                o01 o01Var3 = ((oz) M).u;
                                int i = 0;
                                while (o01Var3 != null) {
                                    if ((o01Var3.h & 262144) != 0) {
                                        i++;
                                        if (i == 1) {
                                            M = M;
                                            f31Var = f31Var;
                                            f31Var = f31Var;
                                            M = o01Var3;
                                        } else {
                                            if (f31Var == 0) {
                                                f31Var = new f31(new o01[16]);
                                            }
                                            if (M != 0) {
                                                f31Var.b(M);
                                                M = 0;
                                            }
                                            f31Var.b(o01Var3);
                                        }
                                    } else {
                                        M = M;
                                        f31Var = f31Var;
                                    }
                                    o01Var3 = o01Var3.k;
                                    M = M;
                                    f31Var = f31Var;
                                }
                                if (i == 1) {
                                    M = M;
                                    f31Var = f31Var;
                                } else {
                                    M = M;
                                    f31Var = f31Var;
                                }
                            }
                            M = to1.M(f31Var);
                        }
                    }
                    o01Var2 = o01Var2.j;
                }
            }
            dr0VarQ = dr0VarQ.u();
            o01Var2 = (dr0VarQ == null || (o61Var = dr0VarQ.J) == null) ? null : (d32) o61Var.f;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r13v0, types: [kd0] */
    /* JADX WARN: Type inference failed for: r5v0 */
    /* JADX WARN: Type inference failed for: r5v1, types: [o01] */
    /* JADX WARN: Type inference failed for: r5v10 */
    /* JADX WARN: Type inference failed for: r5v11 */
    /* JADX WARN: Type inference failed for: r5v12 */
    /* JADX WARN: Type inference failed for: r5v13 */
    /* JADX WARN: Type inference failed for: r5v14 */
    /* JADX WARN: Type inference failed for: r5v15 */
    /* JADX WARN: Type inference failed for: r5v7 */
    /* JADX WARN: Type inference failed for: r5v8, types: [o01] */
    /* JADX WARN: Type inference failed for: r5v9, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r6v0 */
    /* JADX WARN: Type inference failed for: r6v1 */
    /* JADX WARN: Type inference failed for: r6v10 */
    /* JADX WARN: Type inference failed for: r6v11 */
    /* JADX WARN: Type inference failed for: r6v2 */
    /* JADX WARN: Type inference failed for: r6v3, types: [f31] */
    /* JADX WARN: Type inference failed for: r6v4 */
    /* JADX WARN: Type inference failed for: r6v5 */
    /* JADX WARN: Type inference failed for: r6v6, types: [f31] */
    /* JADX WARN: Type inference failed for: r6v8 */
    /* JADX WARN: Type inference failed for: r6v9 */
    /* JADX WARN: Type inference failed for: r7v8 */
    public static final void n(o01 o01Var, String str, kd0 kd0Var) {
        if (!o01Var.f.s) {
            kk0.b("visitSubtreeIf called on an unattached node");
        }
        f31 f31Var = new f31(new o01[16]);
        o01 o01Var2 = o01Var.f;
        o01 o01Var3 = o01Var2.k;
        if (o01Var3 == null) {
            to1.i(f31Var, o01Var2);
        } else {
            f31Var.b(o01Var3);
        }
        while (true) {
            int i = f31Var.h;
            if (i == 0) {
                return;
            }
            o01 o01Var4 = (o01) f31Var.k(i - 1);
            if ((o01Var4.i & 262144) != 0) {
                o01 o01Var5 = o01Var4;
                while (true) {
                    if (o01Var5 != null && o01Var5.s) {
                        if ((o01Var5.h & 262144) != 0) {
                            ?? M = o01Var5;
                            ?? f31Var2 = 0;
                            while (M != 0) {
                                if (M instanceof aa2) {
                                    aa2 aa2Var = (aa2) M;
                                    z92 z92Var = str.equals(aa2Var.p()) ? (z92) kd0Var.k(aa2Var) : z92.f;
                                    if (z92Var != z92.h) {
                                        if (z92Var == z92.g) {
                                            break;
                                        }
                                    } else {
                                        return;
                                    }
                                } else if ((M.h & 262144) != 0 && (M instanceof oz)) {
                                    o01 o01Var6 = ((oz) M).u;
                                    int i2 = 0;
                                    M = M;
                                    f31Var2 = f31Var2;
                                    while (o01Var6 != null) {
                                        if ((o01Var6.h & 262144) != 0) {
                                            i2++;
                                            if (i2 == 1) {
                                                f31Var2 = f31Var2;
                                                M = o01Var6;
                                            } else {
                                                if (f31Var2 == 0) {
                                                    f31Var2 = new f31(new o01[16]);
                                                }
                                                if (M != 0) {
                                                    f31Var2.b(M);
                                                    M = 0;
                                                }
                                                f31Var2.b(o01Var6);
                                            }
                                        }
                                        o01Var6 = o01Var6.k;
                                        M = M;
                                        f31Var2 = f31Var2;
                                    }
                                    if (i2 == 1) {
                                    }
                                }
                                M = to1.M(f31Var2);
                            }
                        }
                        o01Var5 = o01Var5.k;
                    }
                }
            }
            to1.i(f31Var, o01Var4);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r12v0, types: [aa2, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r13v0, types: [kd0] */
    /* JADX WARN: Type inference failed for: r6v0 */
    /* JADX WARN: Type inference failed for: r6v1, types: [o01] */
    /* JADX WARN: Type inference failed for: r6v10 */
    /* JADX WARN: Type inference failed for: r6v11 */
    /* JADX WARN: Type inference failed for: r6v12 */
    /* JADX WARN: Type inference failed for: r6v13 */
    /* JADX WARN: Type inference failed for: r6v14 */
    /* JADX WARN: Type inference failed for: r6v15 */
    /* JADX WARN: Type inference failed for: r6v7 */
    /* JADX WARN: Type inference failed for: r6v8, types: [o01] */
    /* JADX WARN: Type inference failed for: r6v9, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r7v0 */
    /* JADX WARN: Type inference failed for: r7v1 */
    /* JADX WARN: Type inference failed for: r7v10 */
    /* JADX WARN: Type inference failed for: r7v11 */
    /* JADX WARN: Type inference failed for: r7v2 */
    /* JADX WARN: Type inference failed for: r7v3, types: [f31] */
    /* JADX WARN: Type inference failed for: r7v4 */
    /* JADX WARN: Type inference failed for: r7v5 */
    /* JADX WARN: Type inference failed for: r7v6, types: [f31] */
    /* JADX WARN: Type inference failed for: r7v8 */
    /* JADX WARN: Type inference failed for: r7v9 */
    /* JADX WARN: Type inference failed for: r8v9 */
    public static final void o(aa2 aa2Var, kd0 kd0Var) {
        o01 o01Var = (o01) aa2Var;
        if (!o01Var.f.s) {
            kk0.b("visitSubtreeIf called on an unattached node");
        }
        f31 f31Var = new f31(new o01[16]);
        o01 o01Var2 = o01Var.f;
        o01 o01Var3 = o01Var2.k;
        if (o01Var3 == null) {
            to1.i(f31Var, o01Var2);
        } else {
            f31Var.b(o01Var3);
        }
        while (true) {
            int i = f31Var.h;
            if (i == 0) {
                return;
            }
            o01 o01Var4 = (o01) f31Var.k(i - 1);
            if ((o01Var4.i & 262144) != 0) {
                o01 o01Var5 = o01Var4;
                while (true) {
                    if (o01Var5 != null && o01Var5.s) {
                        if ((o01Var5.h & 262144) != 0) {
                            ?? M = o01Var5;
                            ?? f31Var2 = 0;
                            while (M != 0) {
                                if (M instanceof aa2) {
                                    aa2 aa2Var2 = (aa2) M;
                                    z92 z92Var = (sm.d(aa2Var.p(), aa2Var2.p()) && aa2Var.getClass() == aa2Var2.getClass()) ? (z92) kd0Var.k(aa2Var2) : z92.f;
                                    if (z92Var != z92.h) {
                                        if (z92Var == z92.g) {
                                            break;
                                        }
                                    } else {
                                        return;
                                    }
                                } else if ((M.h & 262144) != 0 && (M instanceof oz)) {
                                    o01 o01Var6 = ((oz) M).u;
                                    int i2 = 0;
                                    M = M;
                                    f31Var2 = f31Var2;
                                    while (o01Var6 != null) {
                                        if ((o01Var6.h & 262144) != 0) {
                                            i2++;
                                            if (i2 == 1) {
                                                f31Var2 = f31Var2;
                                                M = o01Var6;
                                            } else {
                                                if (f31Var2 == 0) {
                                                    f31Var2 = new f31(new o01[16]);
                                                }
                                                if (M != 0) {
                                                    f31Var2.b(M);
                                                    M = 0;
                                                }
                                                f31Var2.b(o01Var6);
                                            }
                                        }
                                        o01Var6 = o01Var6.k;
                                        M = M;
                                        f31Var2 = f31Var2;
                                    }
                                    if (i2 == 1) {
                                    }
                                }
                                M = to1.M(f31Var2);
                            }
                        }
                        o01Var5 = o01Var5.k;
                    }
                }
            }
            to1.i(f31Var, o01Var4);
        }
    }

    public static final rl1 p(lq0 lq0Var) {
        rl1 rl1VarM = qk.m(lq0Var, true);
        long jH = lq0Var.h(rl1VarM.d());
        float f = rl1VarM.c;
        float f2 = rl1VarM.d;
        long jH2 = lq0Var.h((((long) Float.floatToRawIntBits(f)) << 32) | (((long) Float.floatToRawIntBits(f2)) & 4294967295L));
        return new rl1(Float.intBitsToFloat((int) (jH >> 32)), Float.intBitsToFloat((int) (jH & 4294967295L)), Float.intBitsToFloat((int) (jH2 >> 32)), Float.intBitsToFloat((int) (jH2 & 4294967295L)));
    }
}
