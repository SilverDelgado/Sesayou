package defpackage;

import android.content.Context;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.os.Build;
import android.os.Bundle;
import android.os.Trace;
import android.util.Log;
import android.view.MotionEvent;
import android.view.View;
import es.uma.seguridad.appbase.R;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public abstract class na1 {
    public static long a;
    public static Method b;

    public static final void a(p01 p01Var, uq uqVar, he0 he0Var, int i) {
        int i2;
        p01 p01Var2;
        uq uqVar2;
        he0Var.X(790527681);
        byte b2 = 4;
        if ((i & 6) == 0) {
            i2 = (he0Var.f(p01Var) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= he0Var.h(uqVar) ? 32 : 16;
        }
        if (he0Var.O(i2 & 1, (i2 & 19) != 18)) {
            Object objL = he0Var.L();
            wg wgVar = fs.a;
            if (objL == wgVar) {
                jd1 jd1Var = new jd1(null, v01.i);
                he0Var.g0(jd1Var);
                objL = jd1Var;
            }
            d31 d31Var = (d31) objL;
            Object objL2 = he0Var.L();
            if (objL2 == wgVar) {
                objL2 = new s9(d31Var, (byte) 5);
                he0Var.g0(objL2);
            }
            zc0 zc0Var = (zc0) objL2;
            hi1 hi1Var = gz.a;
            dh dhVarG = yi.g(wi2.k, he0Var, 6);
            p01Var2 = p01Var;
            uqVar2 = uqVar;
            wi2.d(new sc[]{l42.b.a(wi2.B(zc0Var, he0Var, 2)), l42.a.a(dhVarG)}, tm0.R(1070596993, new mm(p01Var2, d31Var, uqVar2, dhVarG, zc0Var), he0Var), he0Var, 56);
        } else {
            p01Var2 = p01Var;
            uqVar2 = uqVar;
            he0Var.R();
        }
        el1 el1VarR = he0Var.r();
        if (el1VarR != null) {
            el1VarR.d = new r9(p01Var2, uqVar2, i, b2);
        }
    }

    public static final void b(p01 p01Var, uq uqVar, he0 he0Var, int i) {
        int i2;
        he0Var.X(155925518);
        if ((i & 6) == 0) {
            i2 = (he0Var.f(p01Var) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= he0Var.h(uqVar) ? 32 : 16;
        }
        byte b2 = 3;
        if (he0Var.O(i2 & 1, (i2 & 19) != 18)) {
            boolean z = he0Var.j(l42.a) != null;
            boolean z2 = he0Var.j(l42.b) != null;
            if (z && z2) {
                he0Var.W(-1977187922);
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
                uqVar.g(he0Var, Integer.valueOf((i2 >> 3) & 14));
                he0Var.p(true);
                he0Var.p(false);
            } else if (z) {
                he0Var.W(-1976997706);
                wi2.h(p01Var, uqVar, he0Var, i2 & 126);
                he0Var.p(false);
            } else if (z2) {
                he0Var.W(-1976846922);
                gz.d(p01Var, uqVar, he0Var, i2 & 126);
                he0Var.p(false);
            } else {
                he0Var.W(-1976716505);
                a(p01Var, uqVar, he0Var, i2 & 126);
                he0Var.p(false);
            }
        } else {
            he0Var.R();
        }
        el1 el1VarR = he0Var.r();
        if (el1VarR != null) {
            el1VarR.d = new r9(p01Var, uqVar, i, b2);
        }
    }

    public static final void c(y32 y32Var, Context context, final boolean z, final String str, final long j) {
        if (d72.c(j) || str.length() == 0) {
            return;
        }
        PackageManager packageManager = context.getPackageManager();
        final Context context2 = context;
        List list = (List) wi2.n.k(context2);
        if (list.isEmpty()) {
            return;
        }
        q21 q21Var = y32Var.a;
        q21 q21Var2 = y32Var.a;
        m42 m42Var = m42.b;
        q21Var.a(m42Var);
        int size = list.size();
        int i = 0;
        while (i < size) {
            final ResolveInfo resolveInfo = (ResolveInfo) list.get(i);
            q21Var2.a(new i42(new lj1(i), resolveInfo.loadLabel(packageManager).toString(), 0, new kd0() { // from class: mj1
                @Override // defpackage.kd0
                public final Object k(Object obj) {
                    wi2.o.l(context2, resolveInfo, Boolean.valueOf(z), str, new d72(j));
                    ((n42) obj).close();
                    return nc2.a;
                }
            }));
            i++;
            context2 = context;
        }
        q21Var2.a(m42Var);
    }

    public static void d(String str) {
        if (str.length() > 127) {
            str = str.substring(0, 127);
        }
        Trace.beginSection(str);
    }

    public static final String e(Object obj) {
        return obj + " cannot be saved using the current SaveableStateRegistry. The default implementation only supports types which can be stored inside the Bundle. Please consider implementing a custom Saver for this class and pass it to rememberSaveable().";
    }

    public static final pu0 f(View view) {
        view.getClass();
        while (view != null) {
            Object tag = view.getTag(R.id.view_tree_lifecycle_owner);
            pu0 pu0Var = tag instanceof pu0 ? (pu0) tag : null;
            if (pu0Var != null) {
                return pu0Var;
            }
            Object objO = dw1.o(view);
            view = objO instanceof View ? (View) objO : null;
        }
        return null;
    }

    public static final ArrayList g(String str, Bundle bundle) {
        Class cls = bm1.a(Bundle.class).a;
        cls.getClass();
        ArrayList arrayListC = Build.VERSION.SDK_INT >= 34 ? k1.c(bundle, str, cls) : bundle.getParcelableArrayList(str);
        if (arrayListC != null) {
            return arrayListC;
        }
        oa1.p(str);
        throw null;
    }

    public static final xb h(i62 i62Var) {
        xb xbVar = i62Var.a;
        long j = i62Var.b;
        xbVar.getClass();
        return xbVar.subSequence(d72.f(j), d72.e(j));
    }

    public static final xb i(i62 i62Var, int i) {
        xb xbVar = i62Var.a;
        xb xbVar2 = i62Var.a;
        long j = i62Var.b;
        int iE = d72.e(j);
        int iE2 = d72.e(j);
        int length = iE2 + i;
        if (((i ^ length) & (iE2 ^ length)) < 0) {
            length = xbVar2.g.length();
        }
        return xbVar.subSequence(iE, Math.min(length, xbVar2.g.length()));
    }

    public static final xb j(i62 i62Var, int i) {
        xb xbVar = i62Var.a;
        long j = i62Var.b;
        int iF = d72.f(j);
        int i2 = iF - i;
        if (((iF ^ i2) & (i ^ iF)) < 0) {
            i2 = 0;
        }
        return xbVar.subSequence(Math.max(0, i2), d72.f(j));
    }

    public static final int k(int i, int i2) {
        return (i >> i2) & 31;
    }

    public static boolean l() {
        if (Build.VERSION.SDK_INT >= 29) {
            return z82.a();
        }
        try {
            Method method = b;
            if (method == null) {
                a = Trace.class.getField("TRACE_TAG_APP").getLong(null);
                method = Trace.class.getMethod("isTagEnabled", Long.TYPE);
                b = method;
            }
            return ((Boolean) method.invoke(null, Long.valueOf(a))).booleanValue();
        } catch (Exception e) {
            if (!(e instanceof InvocationTargetException)) {
                Log.v("Trace", "Unable to call isTagEnabled via reflection", e);
                return false;
            }
            Throwable cause = e.getCause();
            if (cause instanceof RuntimeException) {
                throw ((RuntimeException) cause);
            }
            throw new RuntimeException(cause);
        }
    }

    public static final boolean m(xg1 xg1Var) {
        MotionEvent motionEventA;
        List list = xg1Var.a;
        int size = list.size();
        for (int i = 0; i < size; i++) {
            if (((eh1) list.get(i)).i != 2) {
                MotionEvent motionEventA2 = xg1Var.a();
                if ((motionEventA2 == null || !motionEventA2.isFromSource(8194)) && ((motionEventA = xg1Var.a()) == null || !motionEventA.isFromSource(1048584))) {
                    return false;
                }
            }
        }
        return true;
    }

    public static final gw1 n(gw1 gw1Var, gw1 gw1Var2, float f) {
        long jG = to1.G(f, gw1Var.a, gw1Var2.a);
        long j = gw1Var.b;
        long j2 = gw1Var2.b;
        float fK = p5.K(Float.intBitsToFloat((int) (j >> 32)), Float.intBitsToFloat((int) (j2 >> 32)), f);
        float fK2 = p5.K(Float.intBitsToFloat((int) (j & 4294967295L)), Float.intBitsToFloat((int) (j2 & 4294967295L)), f);
        return new gw1(p5.K(gw1Var.c, gw1Var2.c, f), jG, (Float.floatToRawIntBits(fK) << 32) | (Float.floatToRawIntBits(fK2) & 4294967295L));
    }

    public static final void o(sx1 sx1Var, ne neVar, int i) {
        while (true) {
            int i2 = sx1Var.v;
            if (i > i2 && i < sx1Var.u) {
                return;
            }
            if (i2 == 0 && i == 0) {
                return;
            }
            sx1Var.L();
            if (sx1Var.x(sx1Var.v)) {
                neVar.s();
            }
            sx1Var.i();
        }
    }

    public static final Object p(Object[] objArr, rq1 rq1Var, zc0 zc0Var, he0 he0Var, int i) {
        Object[] objArr2;
        rq1 rq1Var2;
        final Object obj;
        Object objE;
        long j = he0Var.T;
        yi.i(36);
        final String string = Long.toString(j, 36);
        string.getClass();
        rq1Var.getClass();
        final aq1 aq1Var = (aq1) he0Var.j(cq1.a);
        Object objL = he0Var.L();
        Object obj2 = fs.a;
        if (objL == obj2) {
            Object objD = (aq1Var == null || (objE = aq1Var.e(string)) == null) ? null : rq1Var.d(objE);
            if (objD == null) {
                objD = zc0Var.a();
            }
            objArr2 = objArr;
            rq1Var2 = rq1Var;
            Object xp1Var = new xp1(rq1Var2, aq1Var, string, objD, objArr2);
            he0Var.g0(xp1Var);
            objL = xp1Var;
        } else {
            objArr2 = objArr;
            rq1Var2 = rq1Var;
        }
        final xp1 xp1Var2 = (xp1) objL;
        Object objA = Arrays.equals(objArr2, xp1Var2.j) ? xp1Var2.i : null;
        if (objA == null) {
            objA = zc0Var.a();
        }
        boolean zH = he0Var.h(xp1Var2) | ((((i & 112) ^ 48) > 32 && he0Var.h(rq1Var2)) || (i & 48) == 32) | he0Var.h(aq1Var) | he0Var.f(string) | he0Var.h(objA) | he0Var.h(objArr2);
        Object objL2 = he0Var.L();
        if (zH || objL2 == obj2) {
            final Object[] objArr3 = objArr2;
            obj = objA;
            final rq1 rq1Var3 = rq1Var2;
            Object obj3 = new zc0() { // from class: km1
                @Override // defpackage.zc0
                public final Object a() {
                    boolean z;
                    xp1 xp1Var3 = xp1Var2;
                    aq1 aq1Var2 = xp1Var3.g;
                    aq1 aq1Var3 = aq1Var;
                    boolean z2 = true;
                    if (aq1Var2 != aq1Var3) {
                        xp1Var3.g = aq1Var3;
                        z = true;
                    } else {
                        z = false;
                    }
                    String str = xp1Var3.h;
                    String str2 = string;
                    if (sm.d(str, str2)) {
                        z2 = z;
                    } else {
                        xp1Var3.h = str2;
                    }
                    xp1Var3.f = rq1Var3;
                    xp1Var3.i = obj;
                    xp1Var3.j = objArr3;
                    ke keVar = xp1Var3.k;
                    if (keVar != null && z2) {
                        keVar.F();
                        xp1Var3.k = null;
                        xp1Var3.b();
                    }
                    return nc2.a;
                }
            };
            he0Var.g0(obj3);
            objL2 = obj3;
        } else {
            obj = objA;
        }
        qk.j((zc0) objL2, he0Var);
        return obj;
    }

    public static final Object q(Object[] objArr, rq1 rq1Var, zc0 zc0Var, he0 he0Var, int i) {
        return p(Arrays.copyOf(objArr, objArr.length), rq1Var, zc0Var, he0Var, ((i << 3) & 7168) | 384);
    }

    public static final long r(String str, long j, long j2, long j3) {
        String property;
        int i = x22.a;
        try {
            property = System.getProperty(str);
        } catch (SecurityException unused) {
            property = null;
        }
        if (property == null) {
            return j;
        }
        Long lH = w02.H(property);
        if (lH == null) {
            throw new IllegalStateException(("System property '" + str + "' has unrecognized value '" + property + '\'').toString());
        }
        long jLongValue = lH.longValue();
        if (j2 <= jLongValue && jLongValue <= j3) {
            return jLongValue;
        }
        throw new IllegalStateException(("System property '" + str + "' should be in range " + j2 + ".." + j3 + ", but is '" + jLongValue + '\'').toString());
    }

    public static int s(int i, int i2, String str) {
        return (int) r(str, i, 1L, (i2 & 8) != 0 ? Integer.MAX_VALUE : 2097150);
    }
}
