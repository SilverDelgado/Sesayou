package defpackage;

import android.database.SQLException;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class rd1 implements e92, nk1 {
    public final od0 a;
    public final kp1 b;
    public final AtomicInteger c;
    public d92 d;

    public rd1(od0 od0Var, kp1 kp1Var) {
        kp1Var.getClass();
        this.a = od0Var;
        this.b = kp1Var;
        this.c = new AtomicInteger(0);
    }

    @Override // defpackage.e92
    public final Object a(d92 d92Var, od0 od0Var, m22 m22Var) {
        return this.a.g(new lt1(this, d92Var, od0Var, null, (byte) 2), m22Var);
    }

    @Override // defpackage.nk1
    public final kp1 b() {
        return this.b;
    }

    @Override // defpackage.e92
    public final Boolean c(gv gvVar) {
        return Boolean.valueOf(this.d != null || this.b.t());
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // defpackage.sh1
    public final Object d(String str, kd0 kd0Var, hv hvVar) {
        pd1 pd1Var;
        if (hvVar instanceof pd1) {
            pd1Var = (pd1) hvVar;
            int i = pd1Var.m;
            if ((i & Integer.MIN_VALUE) != 0) {
                pd1Var.m = i - Integer.MIN_VALUE;
            } else {
                pd1Var = new pd1(this, hvVar);
            }
        } else {
            pd1Var = new pd1(this, hvVar);
        }
        Object objC = pd1Var.k;
        int i2 = pd1Var.m;
        Object obj = sw.f;
        if (i2 == 0) {
            oa1.s(objC);
            pd1Var.i = str;
            pd1Var.j = kd0Var;
            pd1Var.m = 1;
            objC = c(pd1Var);
            if (objC != obj) {
            }
        }
        if (i2 != 1) {
            if (i2 == 2) {
                oa1.s(objC);
                return objC;
            }
            dk.t("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        kd0Var = pd1Var.j;
        str = pd1Var.i;
        oa1.s(objC);
        if (((Boolean) objC).booleanValue()) {
            qd1 qd1Var = new qd1(this, str, kd0Var, null);
            pd1Var.i = null;
            pd1Var.j = null;
            pd1Var.m = 2;
            Object objG = this.a.g(qd1Var, pd1Var);
            return objG == obj ? obj : objG;
        }
        mp1 mp1VarU = this.b.U(str);
        try {
            Object objK = kd0Var.k(mp1VarU);
            wi2.l(mp1VarU, null);
            return objK;
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                wi2.l(mp1VarU, th);
                throw th2;
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object e(d92 d92Var, od0 od0Var, hv hvVar) {
        od1 od1Var;
        if (hvVar instanceof od1) {
            od1Var = (od1) hvVar;
            int i = od1Var.l;
            if ((i & Integer.MIN_VALUE) != 0) {
                od1Var.l = i - Integer.MIN_VALUE;
            } else {
                od1Var = new od1(this, hvVar);
            }
        } else {
            od1Var = new od1(this, hvVar);
        }
        Object objG = od1Var.j;
        int i2 = od1Var.l;
        AtomicInteger atomicInteger = this.c;
        boolean z = true;
        kp1 kp1Var = this.b;
        try {
            if (i2 == 0) {
                oa1.s(objG);
                int iOrdinal = d92Var.ordinal();
                if (iOrdinal == 0) {
                    rc1.g(kp1Var, "BEGIN DEFERRED TRANSACTION");
                } else if (iOrdinal == 1) {
                    rc1.g(kp1Var, "BEGIN IMMEDIATE TRANSACTION");
                } else {
                    if (iOrdinal != 2) {
                        dk.n();
                        return null;
                    }
                    rc1.g(kp1Var, "BEGIN EXCLUSIVE TRANSACTION");
                }
                if (atomicInteger.incrementAndGet() > 0) {
                    this.d = d92Var;
                }
                Object nd1Var = new nd1(this, (byte) 0);
                od1Var.i = true;
                od1Var.l = 1;
                objG = od0Var.g(nd1Var, od1Var);
                Object obj = sw.f;
                if (objG == obj) {
                    return obj;
                }
            } else {
                if (i2 != 1) {
                    dk.t("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                z = od1Var.i;
                oa1.s(objG);
            }
            if (atomicInteger.decrementAndGet() == 0) {
                this.d = null;
            }
            if (z) {
                rc1.g(kp1Var, "END TRANSACTION");
                return objG;
            }
            rc1.g(kp1Var, "ROLLBACK TRANSACTION");
            return objG;
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                try {
                    if (atomicInteger.decrementAndGet() == 0) {
                        this.d = null;
                    }
                    rc1.g(kp1Var, "ROLLBACK TRANSACTION");
                } catch (SQLException e) {
                    d91.i(th, e);
                }
                throw th2;
            }
        }
    }
}
