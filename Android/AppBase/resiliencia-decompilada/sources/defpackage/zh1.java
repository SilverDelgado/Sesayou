package defpackage;

import android.database.SQLException;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class zh1 implements e92, nk1 {
    public final wg a;
    public final st b;
    public final boolean c;
    public final ze d;
    public volatile boolean e;

    public zh1(wg wgVar, st stVar, boolean z) {
        wgVar.getClass();
        this.a = wgVar;
        this.b = stVar;
        this.c = z;
        this.d = new ze();
    }

    @Override // defpackage.e92
    public final Object a(d92 d92Var, od0 od0Var, m22 m22Var) {
        if (this.e) {
            rc1.o("Connection is recycled", 21);
            throw null;
        }
        iw iwVar = m22Var.g;
        iwVar.getClass();
        ft ftVar = (ft) iwVar.u(this.a);
        if (ftVar != null && ftVar.g == this) {
            return g(d92Var, od0Var, m22Var);
        }
        rc1.o("Attempted to use connection on a different coroutine", 21);
        throw null;
    }

    @Override // defpackage.nk1
    public final kp1 b() {
        return this.b;
    }

    @Override // defpackage.e92
    public final Boolean c(gv gvVar) {
        if (this.e) {
            rc1.o("Connection is recycled", 21);
            throw null;
        }
        iw iwVar = ((hv) gvVar).g;
        iwVar.getClass();
        ft ftVar = (ft) iwVar.u(this.a);
        if (ftVar != null && ftVar.g == this) {
            return Boolean.valueOf(!this.d.isEmpty() || this.b.f.t());
        }
        rc1.o("Attempted to use connection on a different coroutine", 21);
        throw null;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // defpackage.sh1
    public final Object d(String str, kd0 kd0Var, hv hvVar) {
        yh1 yh1Var;
        st stVar;
        if (hvVar instanceof yh1) {
            yh1Var = (yh1) hvVar;
            int i = yh1Var.n;
            if ((i & Integer.MIN_VALUE) != 0) {
                yh1Var.n = i - Integer.MIN_VALUE;
            } else {
                yh1Var = new yh1(this, hvVar);
            }
        } else {
            yh1Var = new yh1(this, hvVar);
        }
        Object obj = yh1Var.l;
        sw swVar = sw.f;
        int i2 = yh1Var.n;
        if (i2 == 0) {
            oa1.s(obj);
            if (this.e) {
                rc1.o("Connection is recycled", 21);
                throw null;
            }
            iw iwVar = yh1Var.g;
            iwVar.getClass();
            ft ftVar = (ft) iwVar.u(this.a);
            if (ftVar == null || ftVar.g != this) {
                rc1.o("Attempted to use connection on a different coroutine", 21);
                throw null;
            }
            stVar = this.b;
            yh1Var.i = str;
            yh1Var.j = kd0Var;
            yh1Var.k = stVar;
            yh1Var.n = 1;
            if (stVar.g.d(yh1Var) == swVar) {
                return swVar;
            }
        } else {
            if (i2 != 1) {
                dk.t("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            st stVar2 = yh1Var.k;
            kd0Var = yh1Var.j;
            String str2 = yh1Var.i;
            oa1.s(obj);
            stVar = stVar2;
            str = str2;
        }
        try {
            th1 th1Var = new th1(this, this.b.U(str));
            try {
                Object objK = kd0Var.k(th1Var);
                wi2.l(th1Var, null);
                stVar.b(null);
                return objK;
            } catch (Throwable th) {
                try {
                    throw th;
                } catch (Throwable th2) {
                    wi2.l(th1Var, th);
                    throw th2;
                }
            }
        } catch (Throwable th3) {
            stVar.b(null);
            throw th3;
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    public final Object e(d92 d92Var, hv hvVar) {
        vh1 vh1Var;
        st stVar;
        ze zeVar = this.d;
        if (hvVar instanceof vh1) {
            vh1Var = (vh1) hvVar;
            int i = vh1Var.m;
            if ((i & Integer.MIN_VALUE) != 0) {
                vh1Var.m = i - Integer.MIN_VALUE;
            } else {
                vh1Var = new vh1(this, hvVar);
            }
        } else {
            vh1Var = new vh1(this, hvVar);
        }
        Object obj = vh1Var.k;
        int i2 = vh1Var.m;
        st stVar2 = this.b;
        if (i2 == 0) {
            oa1.s(obj);
            vh1Var.i = d92Var;
            vh1Var.j = stVar2;
            vh1Var.m = 1;
            Object objD = stVar2.g.d(vh1Var);
            sw swVar = sw.f;
            if (objD == swVar) {
                return swVar;
            }
            stVar = stVar2;
        } else {
            if (i2 != 1) {
                dk.t("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            st stVar3 = vh1Var.j;
            d92 d92Var2 = vh1Var.i;
            oa1.s(obj);
            stVar = stVar3;
            d92Var = d92Var2;
        }
        try {
            int i3 = zeVar.h;
            if (zeVar.isEmpty()) {
                int iOrdinal = d92Var.ordinal();
                if (iOrdinal == 0) {
                    rc1.g(stVar2, "BEGIN DEFERRED TRANSACTION");
                } else if (iOrdinal == 1) {
                    rc1.g(stVar2, "BEGIN IMMEDIATE TRANSACTION");
                } else {
                    if (iOrdinal != 2) {
                        throw new aq();
                    }
                    rc1.g(stVar2, "BEGIN EXCLUSIVE TRANSACTION");
                }
            } else {
                rc1.g(stVar2, "SAVEPOINT '" + i3 + '\'');
            }
            zeVar.addLast(new uh1(i3));
            nc2 nc2Var = nc2.a;
            stVar.b(null);
            return nc2Var;
        } catch (Throwable th) {
            stVar.b(null);
            throw th;
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0019  */
    public final Object f(boolean z, hv hvVar) {
        wh1 wh1Var;
        st stVar;
        ze zeVar = this.d;
        if (hvVar instanceof wh1) {
            wh1Var = (wh1) hvVar;
            int i = wh1Var.m;
            if ((i & Integer.MIN_VALUE) != 0) {
                wh1Var.m = i - Integer.MIN_VALUE;
            } else {
                wh1Var = new wh1(this, hvVar);
            }
        } else {
            wh1Var = new wh1(this, hvVar);
        }
        Object obj = wh1Var.k;
        int i2 = wh1Var.m;
        st stVar2 = this.b;
        if (i2 == 0) {
            oa1.s(obj);
            wh1Var.j = stVar2;
            wh1Var.i = z;
            wh1Var.m = 1;
            Object objD = stVar2.g.d(wh1Var);
            sw swVar = sw.f;
            if (objD == swVar) {
                return swVar;
            }
            stVar = stVar2;
        } else {
            if (i2 != 1) {
                dk.t("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            z = wh1Var.i;
            stVar = wh1Var.j;
            oa1.s(obj);
        }
        try {
            if (zeVar.isEmpty()) {
                throw new IllegalStateException("Not in a transaction");
            }
            uh1 uh1Var = (uh1) to.b0(zeVar);
            if (z) {
                uh1Var.getClass();
                if (zeVar.isEmpty()) {
                    rc1.g(stVar2, "END TRANSACTION");
                } else {
                    rc1.g(stVar2, "RELEASE SAVEPOINT '" + uh1Var.a + '\'');
                }
            } else if (zeVar.isEmpty()) {
                rc1.g(stVar2, "ROLLBACK TRANSACTION");
            } else {
                rc1.g(stVar2, "ROLLBACK TRANSACTION TO SAVEPOINT '" + uh1Var.a + '\'');
            }
            nc2 nc2Var = nc2.a;
            stVar.b(null);
            return nc2Var;
        } catch (Throwable th) {
            stVar.b(null);
            throw th;
        }
    }

    /* JADX WARN: Code duplicated, block: B:43:0x0089 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:53:0x00a2  */
    /* JADX WARN: Code duplicated, block: B:55:0x00a6  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r9v7, types: [java.lang.Object] */
    public final Object g(d92 d92Var, od0 od0Var, hv hvVar) throws Throwable {
        xh1 xh1Var;
        SQLException e;
        Throwable th;
        if (hvVar instanceof xh1) {
            xh1Var = (xh1) hvVar;
            int i = xh1Var.n;
            if ((i & Integer.MIN_VALUE) != 0) {
                xh1Var.n = i - Integer.MIN_VALUE;
            } else {
                xh1Var = new xh1(this, hvVar);
            }
        } else {
            xh1Var = new xh1(this, hvVar);
        }
        Object objG = xh1Var.l;
        int i2 = xh1Var.n;
        boolean z = true;
        sw swVar = sw.f;
        try {
            if (i2 == 0) {
                oa1.s(objG);
                if (d92Var == null) {
                    d92Var = d92.f;
                }
                xh1Var.i = od0Var;
                xh1Var.n = 1;
                if (e(d92Var, xh1Var) != swVar) {
                }
                return swVar;
            }
            if (i2 == 1) {
                od0Var = (od0) xh1Var.i;
                oa1.s(objG);
            } else {
                if (i2 != 2) {
                    if (i2 == 3 || i2 == 4) {
                        Object obj = xh1Var.i;
                        oa1.s(objG);
                        return obj;
                    }
                    if (i2 != 5) {
                        dk.t("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    th = xh1Var.j;
                    th = (Throwable) xh1Var.i;
                    try {
                        oa1.s(objG);
                        throw th;
                    } catch (SQLException e2) {
                        e = e2;
                        if (th != null) {
                            throw e;
                        }
                        d91.i(th, e);
                        throw th;
                    }
                }
                z = xh1Var.k;
                oa1.s(objG);
            }
            xh1Var.i = objG;
            xh1Var.n = 3;
            this = f(z, xh1Var);
            if (this != swVar) {
                return swVar;
            }
            return objG;
            nd1 nd1Var = new nd1(this, (byte) 1);
            xh1Var.i = null;
            xh1Var.k = true;
            xh1Var.n = 2;
            objG = od0Var.g(nd1Var, xh1Var);
            if (objG != swVar) {
                xh1Var.i = objG;
                xh1Var.n = 3;
                this = f(z, xh1Var);
                if (this != swVar) {
                    return objG;
                }
            }
            return swVar;
        } catch (Throwable th2) {
            th = th2;
            try {
                throw th;
            } catch (Throwable th3) {
                try {
                    xh1Var.i = th;
                    xh1Var.j = th3;
                    xh1Var.n = 5;
                    if (this.f(false, xh1Var) != swVar) {
                        throw th3;
                    }
                } catch (SQLException e3) {
                    e = e3;
                    th = th3;
                    if (th != null) {
                        throw e;
                    }
                    d91.i(th, e);
                    throw th;
                }
            }
        }
    }
}
