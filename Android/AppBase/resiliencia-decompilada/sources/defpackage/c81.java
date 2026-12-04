package defpackage;

import android.os.Bundle;
import android.view.WindowInsetsAnimation;
import java.lang.ref.Reference;
import java.lang.ref.ReferenceQueue;
import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class c81 implements am, ma1, rq1, ut1 {
    public final /* synthetic */ byte f;
    public Object g;
    public Object h;

    public c81(byte b) {
        this.f = b;
        switch (b) {
            case 5:
                this.g = new LinkedHashMap();
                this.h = new LinkedHashMap();
                break;
            case 10:
                break;
            case 11:
                this.g = new v22((byte) 1);
                this.h = new vx0(16);
                break;
            case 13:
                this.g = new f31(new Reference[16]);
                this.h = new ReferenceQueue();
                break;
            default:
                this.g = new f31(new dr0[16]);
                break;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v0 */
    /* JADX WARN: Type inference failed for: r4v1, types: [o01] */
    /* JADX WARN: Type inference failed for: r4v10 */
    /* JADX WARN: Type inference failed for: r4v11 */
    /* JADX WARN: Type inference failed for: r4v3 */
    /* JADX WARN: Type inference failed for: r4v4, types: [o01] */
    /* JADX WARN: Type inference failed for: r4v5, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r4v6 */
    /* JADX WARN: Type inference failed for: r4v7 */
    /* JADX WARN: Type inference failed for: r4v8 */
    /* JADX WARN: Type inference failed for: r4v9 */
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
    /* JADX WARN: Type inference failed for: r6v5 */
    public static void l(dr0 dr0Var) {
        if (dr0Var.R > 0) {
            if (dr0Var.K.d == zq0.j && !dr0Var.p() && !dr0Var.q() && !dr0Var.S && dr0Var.I()) {
                o01 o01Var = (o01) dr0Var.J.g;
                if ((o01Var.i & 256) != 0) {
                    while (o01Var != null) {
                        if ((o01Var.h & 256) != 0) {
                            ?? M = o01Var;
                            ?? f31Var = 0;
                            while (M != 0) {
                                if (M instanceof qe0) {
                                    qe0 qe0Var = (qe0) M;
                                    qe0Var.u(to1.O(qe0Var, 256));
                                } else if ((M.h & 256) != 0 && (M instanceof oz)) {
                                    o01 o01Var2 = ((oz) M).u;
                                    int i = 0;
                                    M = M;
                                    f31Var = f31Var;
                                    while (o01Var2 != null) {
                                        if ((o01Var2.h & 256) != 0) {
                                            i++;
                                            if (i == 1) {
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
                                        }
                                        o01Var2 = o01Var2.k;
                                        M = M;
                                        f31Var = f31Var;
                                    }
                                    if (i == 1) {
                                    }
                                }
                                M = to1.M(f31Var);
                            }
                        }
                        if ((o01Var.i & 256) == 0) {
                            break;
                        } else {
                            o01Var = o01Var.k;
                        }
                    }
                }
            }
            dr0Var.Q = false;
            f31 f31VarY = dr0Var.y();
            Object[] objArr = f31VarY.f;
            int i2 = f31VarY.h;
            for (int i3 = 0; i3 < i2; i3++) {
                l((dr0) objArr[i3]);
            }
        }
    }

    @Override // defpackage.ma1
    public List a(Integer num) {
        List listA = ((ma1) this.g).a(null);
        sx1 sx1Var = (sx1) this.h;
        int i = sx1Var.v;
        return i < 0 ? listA : oo.q0(np0.i(sx1Var, num, i, Integer.valueOf(sx1Var.D(sx1Var.b, i))), listA);
    }

    @Override // defpackage.ut1
    public int b(int i) {
        do {
            i = ((ae) this.h).l(i);
            if (i == -1) {
                return -1;
            }
        } while (Character.isWhitespace(((CharSequence) this.g).charAt(i)));
        return i;
    }

    @Override // defpackage.ut1
    public int c(int i) {
        do {
            i = ((ae) this.h).j(i);
            if (i == -1) {
                return -1;
            }
        } while (Character.isWhitespace(((CharSequence) this.g).charAt(i - 1)));
        return i;
    }

    @Override // defpackage.am
    public void cancel() {
        if (((rf) this.h).compareAndSet(1, 1)) {
            return;
        }
        ((kg) this.g).a();
    }

    @Override // defpackage.rq1
    public Object d(Object obj) {
        return ((kd0) this.h).k(obj);
    }

    @Override // defpackage.ma1
    public boolean e() {
        return ((ma1) this.g).e();
    }

    @Override // defpackage.ut1
    public int f(int i) {
        CharSequence charSequence = (CharSequence) this.g;
        do {
            i = ((ae) this.h).j(i);
            if (i == -1 || i == charSequence.length()) {
                return -1;
            }
        } while (Character.isWhitespace(charSequence.charAt(i)));
        return i;
    }

    @Override // defpackage.ut1
    public int g(int i) {
        do {
            i = ((ae) this.h).l(i);
            if (i == -1 || i == 0) {
                return -1;
            }
        } while (Character.isWhitespace(((CharSequence) this.g).charAt(i - 1)));
        return i;
    }

    @Override // defpackage.rq1
    public Object h(xp1 xp1Var, Object obj) {
        return ((od0) this.g).g(xp1Var, obj);
    }

    public void i(Throwable th) {
        try {
            ((rl) this.g).e((g81) this.h, th);
        } catch (Throwable th2) {
            vy0.S(th2);
            th2.printStackTrace();
        }
    }

    public Bundle j(String str) {
        Bundle bundle;
        mq1 mq1Var = (mq1) this.g;
        if (!mq1Var.g) {
            dk.t("You can 'consumeRestoredStateForKey' only after the corresponding component has moved to the 'CREATED' state");
            return null;
        }
        Bundle bundle2 = mq1Var.f;
        if (bundle2 == null) {
            return null;
        }
        if (bundle2.containsKey(str)) {
            bundle = bundle2.getBundle(str);
            if (bundle == null) {
                oa1.p(str);
                throw null;
            }
        } else {
            bundle = null;
        }
        bundle2.remove(str);
        if (bundle2.isEmpty()) {
            mq1Var.f = null;
        }
        return bundle;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void k() {
        Object[] objArr;
        f31 f31Var = (f31) this.g;
        Arrays.sort(f31Var.f, 0, f31Var.h, u90.d);
        int i = f31Var.h;
        dr0[] dr0VarArr = (dr0[]) this.h;
        if (dr0VarArr == null || dr0VarArr.length < i) {
            objArr = dr0VarArr;
            objArr = new dr0[Math.max(16, i)];
        }
        objArr = dr0VarArr;
        this.h = null;
        for (int i2 = 0; i2 < i; i2++) {
            objArr[i2] = f31Var.f[i2];
        }
        f31Var.g();
        while (true) {
            i--;
            if (-1 >= i) {
                this.h = objArr;
                return;
            }
            dr0 dr0Var = objArr[i];
            dr0Var.getClass();
            if (dr0Var.Q) {
                l(dr0Var);
            }
            objArr[i] = 0;
        }
    }

    public lq1 m(String str) {
        lq1 lq1Var;
        mq1 mq1Var = (mq1) this.g;
        synchronized (mq1Var.c) {
            lq1Var = (lq1) mq1Var.d.g(str);
        }
        return lq1Var;
    }

    public void n(nn1 nn1Var) {
        g81 g81Var = (g81) this.h;
        try {
            try {
                ((rl) this.g).b(g81Var, g81Var.e(nn1Var));
            } catch (Throwable th) {
                vy0.S(th);
                th.printStackTrace();
            }
        } catch (Throwable th2) {
            vy0.S(th2);
            i(th2);
        }
    }

    public void o() {
        ((mq1) this.g).a();
    }

    public void p(Bundle bundle) {
        mq1 mq1Var = (mq1) this.g;
        nq1 nq1Var = mq1Var.a;
        if (!mq1Var.e) {
            mq1Var.a();
        }
        if (nq1Var.g().h.compareTo(iu0.i) >= 0) {
            h81.g(nq1Var.g().h, "performRestore cannot be called when owner is ");
            return;
        }
        if (mq1Var.g) {
            dk.t("SavedStateRegistry was already restored.");
            return;
        }
        Bundle bundle2 = null;
        if (bundle != null && bundle.containsKey("androidx.lifecycle.BundlableSavedStateRegistry.key")) {
            Bundle bundle3 = bundle.getBundle("androidx.lifecycle.BundlableSavedStateRegistry.key");
            if (bundle3 == null) {
                oa1.p("androidx.lifecycle.BundlableSavedStateRegistry.key");
                throw null;
            }
            bundle2 = bundle3;
        }
        mq1Var.f = bundle2;
        mq1Var.g = true;
    }

    /* JADX WARN: Code duplicated, block: B:22:0x0071 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:23:0x0073 A[LOOP:0: B:10:0x002b->B:23:0x0073, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:34:0x0076 A[EDGE_INSN: B:34:0x0076->B:24:0x0076 BREAK  A[LOOP:0: B:10:0x002b->B:23:0x0073], SYNTHETIC] */
    public void q(Bundle bundle) {
        mq1 mq1Var = (mq1) this.g;
        Bundle bundleM = p5.m((ic1[]) Arrays.copyOf(new ic1[0], 0));
        Bundle bundle2 = mq1Var.f;
        if (bundle2 != null) {
            bundleM.putAll(bundle2);
        }
        synchronized (mq1Var.c) {
            x21 x21Var = mq1Var.d;
            Object[] objArr = x21Var.b;
            Object[] objArr2 = x21Var.c;
            long[] jArr = x21Var.a;
            int length = jArr.length - 2;
            if (length >= 0) {
                int i = 0;
                while (true) {
                    long j = jArr[i];
                    if ((((~j) << 7) & j & (-9187201950435737472L)) == -9187201950435737472L) {
                        if (i != length) {
                            break;
                            break;
                        }
                        i++;
                    } else {
                        int i2 = 8 - ((~(i - length)) >>> 31);
                        for (int i3 = 0; i3 < i2; i3++) {
                            if ((255 & j) < 128) {
                                int i4 = (i << 3) + i3;
                                String str = (String) objArr[i4];
                                Bundle bundleA = ((lq1) objArr2[i4]).a();
                                str.getClass();
                                bundleA.getClass();
                                bundleM.putBundle(str, bundleA);
                            }
                            j >>= 8;
                        }
                        if (i2 != 8) {
                            break;
                        } else if (i != length) {
                            break;
                        } else {
                            i++;
                        }
                    }
                }
            }
        }
        if (bundleM.isEmpty()) {
            return;
        }
        bundle.putBundle("androidx.lifecycle.BundlableSavedStateRegistry.key", bundleM);
    }

    public void r(String str, lq1 lq1Var) {
        mq1 mq1Var = (mq1) this.g;
        synchronized (mq1Var.c) {
            if (mq1Var.d.b(str)) {
                throw new IllegalArgumentException("SavedStateProvider with the given key is already registered");
            }
            mq1Var.d.n(str, lq1Var);
        }
    }

    public void s() {
        if (!((mq1) this.g).h) {
            dk.t("Can not perform this action after onSaveInstanceState");
            return;
        }
        pl1 pl1Var = (pl1) this.h;
        if (pl1Var == null) {
            pl1Var = new pl1(this);
        }
        this.h = pl1Var;
        try {
            zt0.class.getDeclaredConstructor(null);
            pl1 pl1Var2 = (pl1) this.h;
            if (pl1Var2 != null) {
                pl1Var2.a.add(zt0.class.getName());
            }
        } catch (NoSuchMethodException e) {
            throw new IllegalArgumentException("Class " + zt0.class.getSimpleName() + " must have default constructor in order to be automatically recreated", e);
        }
    }

    public String toString() {
        switch (this.f) {
            case 14:
                return "Bounds{lower=" + ((zk0) this.g) + " upper=" + ((zk0) this.h) + "}";
            default:
                return super.toString();
        }
    }

    public c81(mq1 mq1Var, byte b) {
        this.f = b;
        switch (b) {
            case 7:
                this.g = mq1Var;
                this.h = new c81(mq1Var, (byte) 6);
                break;
            default:
                this.g = mq1Var;
                break;
        }
    }

    public /* synthetic */ c81(Object obj, Object obj2, byte b) {
        this.f = b;
        this.g = obj;
        this.h = obj2;
    }

    public c81(kg kgVar) {
        this.f = (byte) 2;
        this.g = kgVar;
        this.h = new rf(0);
    }

    public c81(g81 g81Var, rl rlVar) {
        this.f = (byte) 0;
        this.h = g81Var;
        this.g = rlVar;
    }

    public c81(WindowInsetsAnimation.Bounds bounds) {
        this.f = (byte) 14;
        this.g = zk0.c(bounds.getLowerBound());
        this.h = zk0.c(bounds.getUpperBound());
    }
}
