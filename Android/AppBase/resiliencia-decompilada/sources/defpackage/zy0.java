package defpackage;

import android.os.Trace;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.Set;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class zy0 {
    public boolean a;
    public boolean b;
    public final Object c;
    public final Object d;
    public final Object e;
    public final Object f;
    public final Object g;
    public Object h;

    public zy0(qx qxVar, uo1 uo1Var, w90 w90Var) {
        int i;
        Object ltVar;
        ro1 ro1Var = qxVar.f;
        wg wgVar = qxVar.c;
        lp1 lp1Var = qxVar.o;
        String str = qxVar.b;
        this.c = qxVar;
        this.d = uo1Var;
        Object obj = qxVar.e;
        this.e = obj == null ? t50.f : obj;
        vc0 vc0Var = null;
        if (lp1Var != null) {
            this.g = null;
            if (lp1Var.m()) {
                ltVar = new td1(new sk0(this, lp1Var), str == null ? ":memory:" : str, w90Var);
            } else if (str == null) {
                ltVar = new lt(new sk0(this, lp1Var));
            } else {
                sk0 sk0Var = new sk0(this, lp1Var);
                int iOrdinal = ro1Var.ordinal();
                if (iOrdinal == 1) {
                    i = 1;
                } else {
                    if (iOrdinal != 2) {
                        throw new IllegalStateException(("Can't get max number of reader for journal mode '" + ro1Var + '\'').toString());
                    }
                    i = 4;
                }
                int iOrdinal2 = ro1Var.ordinal();
                if (iOrdinal2 != 1 && iOrdinal2 != 2) {
                    throw new IllegalStateException(("Can't get max number of writers for journal mode '" + ro1Var + '\'').toString());
                }
                ltVar = new lt(sk0Var, str, i);
            }
            this.f = ltVar;
        } else {
            if (wgVar == null) {
                dk.i("SQLiteManager was constructed with both null driver and open helper factory!");
                throw null;
            }
            vc0Var = new vc0(qxVar.a, str, new m3(this, uo1Var.a));
            this.g = vc0Var;
            this.f = new td1(new gh1(vc0Var), str == null ? ":memory:" : str, w90Var);
        }
        boolean z = ro1Var == ro1.g;
        if (vc0Var != null) {
            vc0Var.setWriteAheadLoggingEnabled(z);
        }
    }

    public static void a(kp1 kp1Var) {
        mp1 mp1VarU = kp1Var.U("PRAGMA busy_timeout");
        try {
            mp1VarU.K();
            long j = mp1VarU.getLong(0);
            wi2.l(mp1VarU, null);
            if (j < 3000) {
                rc1.g(kp1Var, "PRAGMA busy_timeout = 3000");
            }
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                wi2.l(mp1VarU, th);
                throw th2;
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0018  */
    public static boolean d(dr0 dr0Var, du duVar) {
        boolean zY0;
        dr0 dr0Var2 = dr0Var.m;
        hr0 hr0Var = dr0Var.K;
        if (dr0Var2 == null) {
            return false;
        }
        if (duVar == null) {
            ux0 ux0Var = hr0Var.q;
            du duVar2 = ux0Var != null ? ux0Var.s : null;
            if (duVar2 == null || dr0Var2 == null) {
                zY0 = false;
            } else {
                ux0Var.getClass();
                zY0 = ux0Var.y0(duVar2.a);
            }
        } else if (dr0Var2 != null) {
            ux0 ux0Var2 = hr0Var.q;
            ux0Var2.getClass();
            zY0 = ux0Var2.y0(duVar.a);
        } else {
            zY0 = false;
        }
        dr0 dr0VarU = dr0Var.u();
        if (zY0 && dr0VarU != null) {
            if (dr0VarU.m == null) {
                dr0.V(dr0VarU, false, 3);
                return zY0;
            }
            if (dr0Var.s() == br0.f) {
                dr0.T(dr0VarU, false, 3);
                return zY0;
            }
            if (dr0Var.s() == br0.g) {
                dr0VarU.S(false);
            }
        }
        return zY0;
    }

    public static boolean e(dr0 dr0Var, du duVar) {
        boolean zX0;
        br0 br0Var = br0.h;
        if (duVar != null) {
            if (dr0Var.G == br0Var) {
                dr0Var.e();
            }
            zX0 = dr0Var.K.p.x0(duVar.a);
        } else {
            bz0 bz0Var = dr0Var.K.p;
            du duVar2 = bz0Var.o ? new du(bz0Var.i) : null;
            if (duVar2 != null) {
                if (dr0Var.G == br0Var) {
                    dr0Var.e();
                }
                zX0 = dr0Var.K.p.x0(duVar2.a);
            } else {
                dr0Var.getClass();
                zX0 = false;
            }
        }
        dr0 dr0VarU = dr0Var.u();
        if (zX0 && dr0VarU != null) {
            if (dr0Var.r() == br0.f) {
                dr0.V(dr0VarU, false, 3);
                return zX0;
            }
            if (dr0Var.r() == br0.g) {
                dr0VarU.U(false);
            }
        }
        return zX0;
    }

    public static boolean j(dr0 dr0Var) {
        ux0 ux0Var;
        er0 er0Var;
        if (dr0Var.K.e) {
            return (dr0Var.s() == br0.h && ((ux0Var = dr0Var.K.q) == null || (er0Var = ux0Var.w) == null || !er0Var.e())) ? false : true;
        }
        return false;
    }

    public static boolean k(dr0 dr0Var) {
        if (!dr0Var.q()) {
            return false;
        }
        do {
            if (dr0Var.r() == br0.h && !dr0Var.K.p.C.e()) {
                dr0 dr0VarU = dr0Var.u();
                if ((dr0VarU != null ? dr0VarU.K.d : null) != zq0.f) {
                    return false;
                }
            }
            dr0Var = dr0Var.u();
            if (dr0Var == null) {
                return false;
            }
        } while (!dr0Var.I());
        return true;
    }

    public static boolean l(dr0 dr0Var) {
        ux0 ux0Var;
        er0 er0Var;
        hr0 hr0Var = dr0Var.K;
        return dr0Var.I() || hr0Var.p.y || k(dr0Var) || sm.d(dr0Var.J(), Boolean.TRUE) || j(dr0Var) || hr0Var.p.C.e() || !((ux0Var = hr0Var.q) == null || (er0Var = ux0Var.w) == null || !er0Var.e());
    }

    public void b(kp1 kp1Var) throws Throwable {
        Object rn1Var;
        uo1 uo1Var = (uo1) this.d;
        a(kp1Var);
        qx qxVar = (qx) this.c;
        ro1 ro1Var = qxVar.f;
        ro1 ro1Var2 = ro1.g;
        if (ro1Var == ro1Var2) {
            rc1.g(kp1Var, "PRAGMA journal_mode = WAL");
        } else {
            rc1.g(kp1Var, "PRAGMA journal_mode = TRUNCATE");
        }
        if (qxVar.f == ro1Var2) {
            rc1.g(kp1Var, "PRAGMA synchronous = NORMAL");
        } else {
            rc1.g(kp1Var, "PRAGMA synchronous = FULL");
        }
        mp1 mp1VarU = kp1Var.U("PRAGMA user_version");
        try {
            mp1VarU.K();
            int i = (int) mp1VarU.getLong(0);
            wi2.l(mp1VarU, null);
            int i2 = uo1Var.a;
            int i3 = uo1Var.a;
            if (i != i2) {
                rc1.g(kp1Var, "BEGIN EXCLUSIVE TRANSACTION");
                try {
                    if (i == 0) {
                        p(kp1Var);
                    } else {
                        q(kp1Var, i, i3);
                    }
                    rc1.g(kp1Var, "PRAGMA user_version = " + i3);
                    rn1Var = nc2.a;
                } catch (Throwable th) {
                    rn1Var = new rn1(th);
                }
                if (!(rn1Var instanceof rn1)) {
                    rc1.g(kp1Var, "END TRANSACTION");
                }
                Throwable thA = sn1.a(rn1Var);
                if (thA != null) {
                    rc1.g(kp1Var, "ROLLBACK TRANSACTION");
                    throw thA;
                }
            }
            r(kp1Var);
        } catch (Throwable th2) {
            try {
                throw th2;
            } catch (Throwable th3) {
                wi2.l(mp1VarU, th2);
                throw th3;
            }
        }
    }

    public void c(boolean z) {
        c81 c81Var = (c81) this.e;
        f31 f31Var = (f31) c81Var.g;
        if (z) {
            dr0 dr0Var = (dr0) this.c;
            if (dr0Var.R > 0) {
                f31Var.g();
                f31Var.b(dr0Var);
                dr0Var.Q = true;
            }
        }
        if (f31Var.h != 0) {
            Trace.beginSection("Compose:onPositionedCallbacks");
            try {
                c81Var.k();
            } finally {
                Trace.endSection();
            }
        }
    }

    public void f() {
        f31 f31Var = (f31) this.g;
        int i = f31Var.h;
        if (i != 0) {
            Object[] objArr = f31Var.f;
            for (int i2 = 0; i2 < i; i2++) {
                yy0 yy0Var = (yy0) objArr[i2];
                if (yy0Var.a.H()) {
                    boolean z = yy0Var.b;
                    dr0 dr0Var = yy0Var.a;
                    boolean z2 = yy0Var.c;
                    if (z) {
                        dr0.T(dr0Var, z2, 2);
                    } else {
                        dr0.V(dr0Var, z2, 2);
                    }
                }
            }
            f31Var.g();
        }
    }

    public void g(dr0 dr0Var) {
        f31 f31VarY = dr0Var.y();
        Object[] objArr = f31VarY.f;
        int i = f31VarY.h;
        for (int i2 = 0; i2 < i; i2++) {
            dr0 dr0Var2 = (dr0) objArr[i2];
            if (sm.d(dr0Var2.J(), Boolean.TRUE) && !dr0Var2.S) {
                if (((ke) this.d).c(dr0Var2)) {
                    dr0Var2.K();
                }
                g(dr0Var2);
            }
        }
    }

    public void h(dr0 dr0Var, boolean z) {
        if (!this.a) {
            kk0.b("forceMeasureTheSubtree should be executed during the measureAndLayout pass");
        }
        if (z ? dr0Var.K.e : dr0Var.q()) {
            kk0.a("node not yet measured");
        }
        i(dr0Var, z);
    }

    public void i(dr0 dr0Var, boolean z) {
        ux0 ux0Var;
        er0 er0Var;
        f31 f31VarY = dr0Var.y();
        Object[] objArr = f31VarY.f;
        int i = f31VarY.h;
        for (int i2 = 0; i2 < i; i2++) {
            dr0 dr0Var2 = (dr0) objArr[i2];
            br0 br0Var = br0.f;
            if ((!z && (dr0Var2.r() == br0Var || dr0Var2.K.p.C.e())) || (z && (dr0Var2.s() == br0Var || ((ux0Var = dr0Var2.K.q) != null && (er0Var = ux0Var.w) != null && er0Var.e())))) {
                boolean zW = sm.w(dr0Var2);
                hr0 hr0Var = dr0Var2.K;
                if (zW && !z) {
                    if (hr0Var.e && ((ke) this.d).c(dr0Var2)) {
                        t(dr0Var2, true);
                    } else {
                        h(dr0Var2, true);
                    }
                }
                if (z ? hr0Var.e : dr0Var2.q()) {
                    t(dr0Var2, z);
                }
                if (!(z ? hr0Var.e : dr0Var2.q())) {
                    i(dr0Var2, z);
                }
            }
        }
        if (z ? dr0Var.K.e : dr0Var.q()) {
            t(dr0Var, z);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r12v1 */
    /* JADX WARN: Type inference failed for: r12v11 */
    /* JADX WARN: Type inference failed for: r12v12 */
    /* JADX WARN: Type inference failed for: r12v13 */
    /* JADX WARN: Type inference failed for: r12v2, types: [o01] */
    /* JADX WARN: Type inference failed for: r12v3, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r12v4 */
    /* JADX WARN: Type inference failed for: r12v5 */
    /* JADX WARN: Type inference failed for: r12v6 */
    /* JADX WARN: Type inference failed for: r12v7 */
    /* JADX WARN: Type inference failed for: r12v8 */
    /* JADX WARN: Type inference failed for: r12v9, types: [o01] */
    /* JADX WARN: Type inference failed for: r13v0 */
    /* JADX WARN: Type inference failed for: r13v1 */
    /* JADX WARN: Type inference failed for: r13v10 */
    /* JADX WARN: Type inference failed for: r13v11 */
    /* JADX WARN: Type inference failed for: r13v12 */
    /* JADX WARN: Type inference failed for: r13v2 */
    /* JADX WARN: Type inference failed for: r13v3 */
    /* JADX WARN: Type inference failed for: r13v4, types: [f31] */
    /* JADX WARN: Type inference failed for: r13v6 */
    /* JADX WARN: Type inference failed for: r13v7, types: [f31] */
    /* JADX WARN: Type inference failed for: r13v8 */
    /* JADX WARN: Type inference failed for: r13v9 */
    /* JADX WARN: Type inference failed for: r14v4 */
    public boolean m(r4 r4Var) {
        boolean z;
        ?? M;
        boolean z2;
        dr0 dr0Var;
        boolean z3;
        boolean zT;
        ke keVar = (ke) this.d;
        p1 p1Var = (p1) keVar.g;
        dr0 dr0Var2 = (dr0) this.c;
        if (!dr0Var2.H()) {
            kk0.a("performMeasureAndLayout called with unattached root");
        }
        if (!dr0Var2.I()) {
            kk0.a("performMeasureAndLayout called with unplaced root");
        }
        if (this.a) {
            kk0.a("performMeasureAndLayout called during measure layout");
        }
        int i = 0;
        if (((du) this.h) != null) {
            this.a = true;
            this.b = true;
            try {
                if (keVar.s()) {
                    z = false;
                    while (true) {
                        p1 p1Var2 = (p1) keVar.i;
                        yy1 yy1Var = (yy1) p1Var2.g;
                        p1 p1Var3 = (p1) keVar.h;
                        yy1 yy1Var2 = (yy1) p1Var3.g;
                        if (!((yy1) p1Var.g).isEmpty()) {
                            dr0Var = (dr0) ((yy1) p1Var.g).first();
                            p1Var.w(dr0Var);
                            z3 = dr0Var.m != null;
                            z2 = false;
                        } else if (!yy1Var2.isEmpty()) {
                            dr0Var = (dr0) yy1Var2.first();
                            p1Var3.w(dr0Var);
                            z3 = dr0Var.m != null;
                            z2 = true;
                        } else {
                            if (yy1Var.isEmpty()) {
                                break;
                            }
                            dr0 dr0Var3 = (dr0) yy1Var.first();
                            p1Var2.w(dr0Var3);
                            z2 = true;
                            dr0Var = dr0Var3;
                            z3 = false;
                        }
                        if (z2) {
                            zT = s(dr0Var, z3);
                        } else {
                            zT = t(dr0Var, z3);
                            if (dr0Var.K.f) {
                                keVar.a(dr0Var, an0.g);
                            }
                            if (dr0Var.p()) {
                                keVar.a(dr0Var, an0.i);
                            }
                        }
                        if (dr0Var == dr0Var2 && zT) {
                            z = true;
                        }
                    }
                    if (r4Var != null) {
                        r4Var.a();
                    }
                } else {
                    z = false;
                }
                this.a = false;
                this.b = false;
            } catch (Throwable th) {
                try {
                    throw th;
                } catch (Throwable th2) {
                    this.a = false;
                    this.b = false;
                    throw th2;
                }
            }
        } else {
            z = false;
        }
        f31 f31Var = (f31) this.f;
        Object[] objArr = f31Var.f;
        int i2 = f31Var.h;
        int i3 = 0;
        while (i3 < i2) {
            o61 o61Var = ((dr0) objArr[i3]).J;
            qk0 qk0Var = (qk0) o61Var.d;
            boolean zG = u61.g(4194304);
            o01 o01Var = qk0Var.W;
            if (zG || (o01Var = o01Var.j) != null) {
                yn1 yn1Var = s61.R;
                o01 o01VarT0 = qk0Var.T0(zG);
                while (o01VarT0 != null && (o01VarT0.i & 4194304) != 0) {
                    if ((o01VarT0.h & 4194304) != 0) {
                        ?? r12 = o01VarT0;
                        ?? f31Var2 = 0;
                        while (r12 != 0) {
                            if (r12 instanceof jq0) {
                                ((jq0) r12).o((qk0) o61Var.d);
                            } else {
                                if ((r12.h & 4194304) != 0 && (r12 instanceof oz)) {
                                    o01 o01Var2 = ((oz) r12).u;
                                    int i4 = i;
                                    while (o01Var2 != null) {
                                        if ((o01Var2.h & 4194304) != 0) {
                                            i4++;
                                            if (i4 == 1) {
                                                M = r12;
                                                f31Var2 = f31Var2;
                                                f31Var2 = f31Var2;
                                                M = o01Var2;
                                            } else {
                                                if (f31Var2 == 0) {
                                                    f31Var2 = new f31(new o01[16]);
                                                }
                                                if (M != 0) {
                                                    f31Var2.b(M);
                                                    M = 0;
                                                }
                                                f31Var2.b(o01Var2);
                                            }
                                        } else {
                                            M = r12;
                                            f31Var2 = f31Var2;
                                        }
                                        o01Var2 = o01Var2.k;
                                        M = M;
                                        f31Var2 = f31Var2;
                                    }
                                    if (i4 == 1) {
                                        M = r12;
                                        f31Var2 = f31Var2;
                                    }
                                }
                                i = 0;
                                r12 = M;
                                f31Var2 = f31Var2;
                            }
                            M = r12;
                            f31Var2 = f31Var2;
                            M = to1.M(f31Var2);
                            i = 0;
                            r12 = M;
                            f31Var2 = f31Var2;
                        }
                    }
                    if (o01VarT0 == o01Var) {
                        break;
                    }
                    o01VarT0 = o01VarT0.k;
                    i = 0;
                }
            }
            i3++;
            i = 0;
        }
        f31Var.g();
        return z;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r7v1 */
    /* JADX WARN: Type inference failed for: r7v10 */
    /* JADX WARN: Type inference failed for: r7v11 */
    /* JADX WARN: Type inference failed for: r7v12 */
    /* JADX WARN: Type inference failed for: r7v2, types: [o01] */
    /* JADX WARN: Type inference failed for: r7v4 */
    /* JADX WARN: Type inference failed for: r7v5, types: [o01] */
    /* JADX WARN: Type inference failed for: r7v6, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r7v7 */
    /* JADX WARN: Type inference failed for: r7v8 */
    /* JADX WARN: Type inference failed for: r7v9 */
    /* JADX WARN: Type inference failed for: r8v0 */
    /* JADX WARN: Type inference failed for: r8v1 */
    /* JADX WARN: Type inference failed for: r8v10 */
    /* JADX WARN: Type inference failed for: r8v11 */
    /* JADX WARN: Type inference failed for: r8v2 */
    /* JADX WARN: Type inference failed for: r8v3, types: [f31] */
    /* JADX WARN: Type inference failed for: r8v4 */
    /* JADX WARN: Type inference failed for: r8v5 */
    /* JADX WARN: Type inference failed for: r8v6, types: [f31] */
    /* JADX WARN: Type inference failed for: r8v8 */
    /* JADX WARN: Type inference failed for: r8v9 */
    /* JADX WARN: Type inference failed for: r9v6 */
    public void n(dr0 dr0Var, long j) {
        dr0 dr0Var2 = (dr0) this.c;
        boolean z = dr0Var.S;
        hr0 hr0Var = dr0Var.K;
        if (z) {
            return;
        }
        if (dr0Var == dr0Var2) {
            kk0.a("measureAndLayout called on root");
        }
        if (!dr0Var2.H()) {
            kk0.a("performMeasureAndLayout called with unattached root");
        }
        if (!dr0Var2.I()) {
            kk0.a("performMeasureAndLayout called with unplaced root");
        }
        if (this.a) {
            kk0.a("performMeasureAndLayout called during measure layout");
        }
        if (((du) this.h) != null) {
            this.a = true;
            this.b = false;
            try {
                ke keVar = (ke) this.d;
                ((p1) keVar.g).w(dr0Var);
                ((p1) keVar.h).w(dr0Var);
                ((p1) keVar.i).w(dr0Var);
                if (d(dr0Var, new du(j)) || hr0Var.f) {
                    if (sm.d(dr0Var.J(), Boolean.TRUE)) {
                        dr0Var.K();
                    }
                }
                g(dr0Var);
                if (dr0Var.G == br0.h) {
                    dr0Var.e();
                }
                boolean zX0 = hr0Var.p.x0(j);
                dr0 dr0VarU = dr0Var.u();
                if (zX0 && dr0VarU != null) {
                    if (dr0Var.r() == br0.f) {
                        dr0.V(dr0VarU, false, 3);
                    } else if (dr0Var.r() == br0.g) {
                        dr0VarU.U(false);
                    }
                }
                if (dr0Var.p() && dr0Var.I()) {
                    dr0Var.R();
                    c81 c81Var = (c81) this.e;
                    if (dr0Var.R > 0) {
                        ((f31) c81Var.g).b(dr0Var);
                        dr0Var.Q = true;
                    }
                }
                f();
                this.a = false;
                this.b = false;
            } catch (Throwable th) {
                try {
                    throw th;
                } catch (Throwable th2) {
                    this.a = false;
                    this.b = false;
                    throw th2;
                }
            }
        }
        f31 f31Var = (f31) this.f;
        Object[] objArr = f31Var.f;
        int i = f31Var.h;
        for (int i2 = 0; i2 < i; i2++) {
            o61 o61Var = ((dr0) objArr[i2]).J;
            qk0 qk0Var = (qk0) o61Var.d;
            boolean zG = u61.g(4194304);
            o01 o01Var = qk0Var.W;
            if (zG || (o01Var = o01Var.j) != null) {
                yn1 yn1Var = s61.R;
                for (o01 o01VarT0 = qk0Var.T0(zG); o01VarT0 != null && (o01VarT0.i & 4194304) != 0; o01VarT0 = o01VarT0.k) {
                    if ((o01VarT0.h & 4194304) != 0) {
                        ?? M = o01VarT0;
                        ?? f31Var2 = 0;
                        while (M != 0) {
                            if (M instanceof jq0) {
                                ((jq0) M).o((qk0) o61Var.d);
                            } else if ((M.h & 4194304) != 0 && (M instanceof oz)) {
                                o01 o01Var2 = ((oz) M).u;
                                int i3 = 0;
                                while (o01Var2 != null) {
                                    if ((o01Var2.h & 4194304) != 0) {
                                        i3++;
                                        if (i3 == 1) {
                                            M = M;
                                            f31Var2 = f31Var2;
                                            f31Var2 = f31Var2;
                                            M = o01Var2;
                                        } else {
                                            if (f31Var2 == 0) {
                                                f31Var2 = new f31(new o01[16]);
                                            }
                                            if (M != 0) {
                                                f31Var2.b(M);
                                                M = 0;
                                            }
                                            f31Var2.b(o01Var2);
                                        }
                                    } else {
                                        M = M;
                                        f31Var2 = f31Var2;
                                    }
                                    o01Var2 = o01Var2.k;
                                    M = M;
                                    f31Var2 = f31Var2;
                                }
                                if (i3 == 1) {
                                    M = M;
                                    f31Var2 = f31Var2;
                                } else {
                                    M = M;
                                    f31Var2 = f31Var2;
                                }
                            }
                            M = to1.M(f31Var2);
                        }
                    }
                    if (o01VarT0 == o01Var) {
                        break;
                    }
                }
            }
        }
        f31Var.g();
    }

    public void o() {
        dr0 dr0Var = (dr0) this.c;
        ke keVar = (ke) this.d;
        if (keVar.s()) {
            if (!dr0Var.H()) {
                kk0.a("performMeasureAndLayout called with unattached root");
            }
            if (!dr0Var.I()) {
                kk0.a("performMeasureAndLayout called with unplaced root");
            }
            if (this.a) {
                kk0.a("performMeasureAndLayout called during measure layout");
            }
            if (((du) this.h) != null) {
                this.a = true;
                this.b = false;
                try {
                    if ((((yy1) ((p1) keVar.i).g).isEmpty() || ((yy1) ((p1) keVar.g).g).isEmpty()) ? false : true) {
                        if (dr0Var.m != null) {
                            v(dr0Var, true);
                        } else {
                            u(dr0Var);
                        }
                    }
                    v(dr0Var, false);
                    this.a = false;
                    this.b = false;
                } catch (Throwable th) {
                    try {
                        throw th;
                    } catch (Throwable th2) {
                        this.a = false;
                        this.b = false;
                        throw th2;
                    }
                }
            }
        }
    }

    public void p(kp1 kp1Var) {
        uo1 uo1Var = (uo1) this.d;
        kp1Var.getClass();
        mp1 mp1VarU = kp1Var.U("SELECT count(*) FROM sqlite_master WHERE name != 'android_metadata'");
        try {
            boolean z = false;
            if (mp1VarU.K() && mp1VarU.getLong(0) == 0) {
                z = true;
            }
            wi2.l(mp1VarU, null);
            uo1Var.a(kp1Var);
            if (!z) {
                gs gsVarG = uo1Var.g(kp1Var);
                if (!gsVarG.a) {
                    h81.n((String) gsVarG.b, "Pre-packaged database has an invalid schema: ");
                    return;
                }
            }
            x(kp1Var);
            uo1Var.c(kp1Var);
            Iterator it = ((List) this.e).iterator();
            while (it.hasNext()) {
                ((qo1) it.next()).getClass();
                if (kp1Var instanceof y12) {
                    ((y12) kp1Var).f.getClass();
                }
            }
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                wi2.l(mp1VarU, th);
                throw th2;
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:18:0x004f  */
    public void q(kp1 kp1Var, int i, int i2) {
        boolean z;
        uo1 uo1Var = (uo1) this.d;
        kp1Var.getClass();
        qx qxVar = (qx) this.c;
        List listS = tm0.s(qxVar.d, i, i2);
        if (listS != null) {
            uo1Var.f(kp1Var);
            Iterator it = listS.iterator();
            if (it.hasNext()) {
                it.next().getClass();
                h81.m();
                return;
            }
            gs gsVarG = uo1Var.g(kp1Var);
            if (!gsVarG.a) {
                h81.n((String) gsVarG.b, "Migration didn't properly handle: ");
                return;
            } else {
                uo1Var.e(kp1Var);
                x(kp1Var);
                return;
            }
        }
        qxVar.getClass();
        if (i <= i2 || !qxVar.j) {
            Set set = qxVar.k;
            if (!qxVar.i || (set != null && set.contains(Integer.valueOf(i)))) {
                z = false;
            } else {
                z = true;
            }
        } else {
            z = false;
        }
        if (z) {
            throw new IllegalStateException(("A migration from " + i + " to " + i2 + " was required but not found. Please provide the necessary Migration path via RoomDatabase.Builder.addMigration(...) or allow for destructive migrations via one of the RoomDatabase.Builder.fallbackToDestructiveMigration* functions.").toString());
        }
        if (qxVar.n) {
            mp1 mp1VarU = kp1Var.U("SELECT name, type FROM sqlite_master WHERE type = 'table' OR type = 'view'");
            try {
                sv0 sv0VarQ = d91.q();
                while (mp1VarU.K()) {
                    String strH = mp1VarU.h(0);
                    if (!w02.F(strH, "sqlite_") && !strH.equals("android_metadata")) {
                        sv0VarQ.add(new ic1(strH, Boolean.valueOf(sm.d(mp1VarU.h(1), "view"))));
                    }
                }
                sv0 sv0VarM = d91.m(sv0VarQ);
                wi2.l(mp1VarU, null);
                ListIterator listIterator = sv0VarM.listIterator(0);
                while (true) {
                    mg0 mg0Var = (mg0) listIterator;
                    if (!mg0Var.hasNext()) {
                        break;
                    }
                    ic1 ic1Var = (ic1) mg0Var.next();
                    String str = (String) ic1Var.f;
                    if (((Boolean) ic1Var.g).booleanValue()) {
                        rc1.g(kp1Var, "DROP VIEW IF EXISTS `" + str + '`');
                    } else {
                        rc1.g(kp1Var, "DROP TABLE IF EXISTS `" + str + '`');
                    }
                }
            } catch (Throwable th) {
                try {
                    throw th;
                } catch (Throwable th2) {
                    wi2.l(mp1VarU, th);
                    throw th2;
                }
            }
        } else {
            uo1Var.b(kp1Var);
        }
        Iterator it2 = ((List) this.e).iterator();
        while (it2.hasNext()) {
            ((qo1) it2.next()).getClass();
            if (kp1Var instanceof y12) {
                ((y12) kp1Var).f.getClass();
            }
        }
        uo1Var.a(kp1Var);
    }

    public void r(kp1 kp1Var) throws Throwable {
        Object rn1Var;
        kp1Var.getClass();
        uo1 uo1Var = (uo1) this.d;
        mp1 mp1VarU = kp1Var.U("SELECT 1 FROM sqlite_master WHERE type = 'table' AND name = 'room_master_table'");
        try {
            boolean z = mp1VarU.K() && mp1VarU.getLong(0) != 0;
            wi2.l(mp1VarU, null);
            if (z) {
                mp1 mp1VarU2 = kp1Var.U("SELECT identity_hash FROM room_master_table WHERE id = 42 LIMIT 1");
                try {
                    String strH = mp1VarU2.K() ? mp1VarU2.h(0) : null;
                    wi2.l(mp1VarU2, null);
                    if (!uo1Var.b.equals(strH) && !uo1Var.c.equals(strH)) {
                        throw new IllegalStateException(("Room cannot verify the data integrity. Looks like you've changed schema but forgot to update the version number. You can simply fix this by increasing the version number. Expected identity hash: " + uo1Var.b + ", found: " + strH).toString());
                    }
                } catch (Throwable th) {
                    try {
                        throw th;
                    } catch (Throwable th2) {
                        wi2.l(mp1VarU2, th);
                        throw th2;
                    }
                }
            } else {
                rc1.g(kp1Var, "BEGIN EXCLUSIVE TRANSACTION");
                try {
                    gs gsVarG = uo1Var.g(kp1Var);
                    if (!gsVarG.a) {
                        throw new IllegalStateException(("Pre-packaged database has an invalid schema: " + ((String) gsVarG.b)).toString());
                    }
                    uo1Var.e(kp1Var);
                    x(kp1Var);
                    rn1Var = nc2.a;
                    if (!(rn1Var instanceof rn1)) {
                        rc1.g(kp1Var, "END TRANSACTION");
                    }
                    Throwable thA = sn1.a(rn1Var);
                    if (thA != null) {
                        rc1.g(kp1Var, "ROLLBACK TRANSACTION");
                        throw thA;
                    }
                } catch (Throwable th3) {
                    rn1Var = new rn1(th3);
                }
            }
            uo1Var.d(kp1Var);
            for (qo1 qo1Var : (List) this.e) {
                qo1Var.getClass();
                if (kp1Var instanceof y12) {
                    qc0 qc0Var = ((y12) kp1Var).f;
                    qc0Var.getClass();
                    qo1Var.a.k(qc0Var);
                }
            }
            this.a = true;
        } catch (Throwable th4) {
            try {
                throw th4;
            } catch (Throwable th5) {
                wi2.l(mp1VarU, th4);
                throw th5;
            }
        }
    }

    public boolean s(dr0 dr0Var, boolean z) {
        du duVar;
        dr0 dr0VarU;
        dr0 dr0Var2 = (dr0) this.c;
        boolean z2 = dr0Var.S;
        hr0 hr0Var = dr0Var.K;
        boolean zD = false;
        if (!z2 && l(dr0Var)) {
            if (dr0Var == dr0Var2) {
                duVar = (du) this.h;
                duVar.getClass();
            } else {
                duVar = null;
            }
            if (z) {
                zD = hr0Var.e ? d(dr0Var, duVar) : false;
                if ((zD || hr0Var.f) && sm.d(dr0Var.J(), Boolean.TRUE)) {
                    dr0Var.K();
                }
            } else {
                boolean zE = dr0Var.q() ? e(dr0Var, duVar) : false;
                if (dr0Var.p() && (dr0Var == dr0Var2 || ((dr0VarU = dr0Var.u()) != null && dr0VarU.I() && hr0Var.p.y))) {
                    if (dr0Var == dr0Var2) {
                        if (dr0Var.G == br0.h) {
                            dr0Var.f();
                        }
                        dr0 dr0VarU2 = dr0Var.u();
                        of1.j(dr0VarU2 != null ? ((qk0) dr0VarU2.J.d).q : ((b5) gr0.a(dr0Var)).getPlacementScope(), hr0Var.p, 0, 0);
                    } else {
                        dr0Var.R();
                    }
                    c81 c81Var = (c81) this.e;
                    if (dr0Var.R > 0) {
                        ((f31) c81Var.g).b(dr0Var);
                        dr0Var.Q = true;
                    }
                }
                zD = zE;
            }
            f();
        }
        return zD;
    }

    public boolean t(dr0 dr0Var, boolean z) {
        du duVar;
        boolean zE = false;
        if (!dr0Var.S && l(dr0Var)) {
            if (dr0Var == ((dr0) this.c)) {
                duVar = (du) this.h;
                duVar.getClass();
            } else {
                duVar = null;
            }
            if (z) {
                if (dr0Var.K.e) {
                    zE = d(dr0Var, duVar);
                }
            } else if (dr0Var.q()) {
                zE = e(dr0Var, duVar);
            }
            f();
        }
        return zE;
    }

    public void u(dr0 dr0Var) {
        f31 f31VarY = dr0Var.y();
        Object[] objArr = f31VarY.f;
        int i = f31VarY.h;
        for (int i2 = 0; i2 < i; i2++) {
            dr0 dr0Var2 = (dr0) objArr[i2];
            if (dr0Var2.r() == br0.f || dr0Var2.K.p.C.e()) {
                if (sm.w(dr0Var2)) {
                    v(dr0Var2, true);
                } else {
                    u(dr0Var2);
                }
            }
        }
    }

    public void v(dr0 dr0Var, boolean z) {
        du duVar;
        if (dr0Var.S) {
            return;
        }
        if (dr0Var == ((dr0) this.c)) {
            duVar = (du) this.h;
            duVar.getClass();
        } else {
            duVar = null;
        }
        if (z) {
            d(dr0Var, duVar);
        } else {
            e(dr0Var, duVar);
        }
    }

    public boolean w(dr0 dr0Var, boolean z) {
        int iOrdinal = dr0Var.K.d.ordinal();
        if (iOrdinal != 0 && iOrdinal != 1) {
            if (iOrdinal == 2 || iOrdinal == 3) {
                ((f31) this.g).b(new yy0(dr0Var, false, z));
            } else {
                if (iOrdinal != 4) {
                    dk.n();
                    return false;
                }
                if (!dr0Var.q() || z) {
                    dr0Var.K.p.z = true;
                    if (!dr0Var.S && (dr0Var.I() || k(dr0Var))) {
                        dr0 dr0VarU = dr0Var.u();
                        if (dr0VarU == null || !dr0VarU.q()) {
                            ((ke) this.d).a(dr0Var, an0.h);
                        }
                        if (!this.b) {
                            return true;
                        }
                    }
                }
            }
        }
        return false;
    }

    public void x(kp1 kp1Var) {
        rc1.g(kp1Var, "CREATE TABLE IF NOT EXISTS room_master_table (id INTEGER PRIMARY KEY,identity_hash TEXT)");
        rc1.g(kp1Var, "INSERT OR REPLACE INTO room_master_table (id,identity_hash) VALUES(42, '" + ((uo1) this.d).b + "')");
    }

    public void y(long j) {
        dr0 dr0Var = (dr0) this.c;
        du duVar = (du) this.h;
        if (duVar == null ? false : du.b(duVar.a, j)) {
            return;
        }
        if (this.a) {
            kk0.a("updateRootConstraints called while measuring");
        }
        this.h = new du(j);
        dr0 dr0Var2 = dr0Var.m;
        hr0 hr0Var = dr0Var.K;
        if (dr0Var2 != null) {
            hr0Var.e = true;
        }
        hr0Var.p.z = true;
        ((ke) this.d).a(dr0Var, dr0Var2 != null ? an0.f : an0.h);
    }

    public zy0(qx qxVar, au0 au0Var, w90 w90Var) {
        this.c = qxVar;
        this.d = new po1(-1, "", "");
        List list = qxVar.e;
        t50 t50Var = t50.f;
        this.e = list == null ? t50Var : list;
        oo.p0(list == null ? t50Var : list, new qo1(new q(this, (byte) 25)));
        Executor executor = qxVar.g;
        Executor executor2 = qxVar.h;
        executor.getClass();
        executor2.getClass();
        throw new d71(0);
    }

    public zy0(dr0 dr0Var) {
        this.c = dr0Var;
        this.d = new ke((byte) 5);
        this.e = new c81((byte) 1);
        this.f = new f31(new dr0[16]);
        this.g = new f31(new yy0[16]);
    }
}
