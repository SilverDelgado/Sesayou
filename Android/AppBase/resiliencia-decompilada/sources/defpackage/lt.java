package defpackage;

import java.lang.reflect.InvocationTargetException;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class lt implements gt {
    public final rh1 f;
    public final rh1 g;
    public final wg h;
    public final ThreadLocal i;
    public volatile boolean j;
    public final long k;

    public lt(final sk0 sk0Var, final String str, int i) {
        long jV;
        str.getClass();
        this.h = new wg((byte) 8);
        this.i = new ThreadLocal();
        wg wgVar = f40.g;
        j40 j40Var = j40.SECONDS;
        if (j40Var.compareTo(j40Var) <= 0) {
            int i2 = h40.a;
            jV = 60000000000L;
        } else {
            jV = to1.V(30L, j40Var);
        }
        this.k = jV;
        if (i <= 0) {
            dk.i("Maximum number of readers must be greater than 0");
            throw null;
        }
        final byte b = 0;
        this.f = new rh1(i, new zc0() { // from class: ht
            @Override // defpackage.zc0
            public final Object a() {
                byte b2 = b;
                String str2 = str;
                sk0 sk0Var2 = sk0Var;
                switch (b2) {
                    case 0:
                        kp1 kp1VarD = sk0Var2.d(str2);
                        rc1.g(kp1VarD, "PRAGMA query_only = 1");
                        return kp1VarD;
                    default:
                        return sk0Var2.d(str2);
                }
            }
        });
        final byte b2 = 1;
        this.g = new rh1(1, new zc0() { // from class: ht
            @Override // defpackage.zc0
            public final Object a() {
                byte b3 = b2;
                String str2 = str;
                sk0 sk0Var2 = sk0Var;
                switch (b3) {
                    case 0:
                        kp1 kp1VarD = sk0Var2.d(str2);
                        rc1.g(kp1VarD, "PRAGMA query_only = 1");
                        return kp1VarD;
                    default:
                        return sk0Var2.d(str2);
                }
            }
        });
    }

    @Override // java.lang.AutoCloseable
    public final void close() {
        if (this.j) {
            return;
        }
        this.j = true;
        this.f.c();
        this.g.c();
    }

    /* JADX WARN: Code duplicated, block: B:68:0x013c  */
    /* JADX WARN: Code duplicated, block: B:71:0x0148 A[Catch: all -> 0x01a0, TRY_LEAVE, TryCatch #0 {all -> 0x01a0, blocks: (B:64:0x0121, B:69:0x013d, B:71:0x0148, B:86:0x01a4, B:87:0x01ab), top: B:107:0x0121 }] */
    /* JADX WARN: Code duplicated, block: B:74:0x0178  */
    /* JADX WARN: Code duplicated, block: B:77:0x0180  */
    /* JADX WARN: Code duplicated, block: B:79:0x0184  */
    /* JADX WARN: Code duplicated, block: B:7:0x001b  */
    /* JADX WARN: Code duplicated, block: B:81:0x0191  */
    /* JADX WARN: Code duplicated, block: B:86:0x01a4 A[Catch: all -> 0x01a0, TRY_ENTER, TryCatch #0 {all -> 0x01a0, blocks: (B:64:0x0121, B:69:0x013d, B:71:0x0148, B:86:0x01a4, B:87:0x01ab), top: B:107:0x0121 }] */
    @Override // defpackage.gt
    public final Object s(boolean z, od0 od0Var, hv hvVar) throws IllegalAccessException, InvocationTargetException {
        kt ktVar;
        yl1 yl1Var;
        Throwable th;
        rh1 rh1Var;
        iw iwVar;
        od0 od0Var2;
        wg wgVar;
        rh1 rh1Var2;
        yl1 yl1Var2;
        boolean z2;
        Object obj;
        yl1 yl1Var3;
        zh1 zh1Var;
        boolean z3 = z;
        if (hvVar instanceof kt) {
            ktVar = (kt) hvVar;
            int i = ktVar.r;
            if ((i & Integer.MIN_VALUE) != 0) {
                ktVar.r = i - Integer.MIN_VALUE;
            } else {
                ktVar = new kt(this, hvVar);
            }
        } else {
            ktVar = new kt(this, hvVar);
        }
        Object objG = ktVar.p;
        sw swVar = sw.f;
        int i2 = ktVar.r;
        gv gvVar = null;
        if (i2 != 0) {
            if (i2 == 1) {
                oa1.s(objG);
                return objG;
            }
            if (i2 == 2) {
                oa1.s(objG);
                return objG;
            }
            if (i2 == 3) {
                z3 = ktVar.i;
                wgVar = ktVar.o;
                yl1 yl1Var4 = ktVar.n;
                iw iwVar2 = ktVar.m;
                yl1 yl1Var5 = ktVar.l;
                rh1Var2 = (rh1) ktVar.k;
                od0Var2 = (od0) ktVar.j;
                try {
                    oa1.s(objG);
                    yl1Var2 = yl1Var4;
                    yl1Var = yl1Var5;
                    iwVar = iwVar2;
                    try {
                        st stVar = (st) objG;
                        stVar.getClass();
                        iwVar.getClass();
                        stVar.h = iwVar;
                        stVar.i = new Throwable();
                        if (this.f == this.g && z3) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        yl1Var2.f = new zh1(wgVar, stVar, z2);
                        obj = yl1Var.f;
                        if (obj != null) {
                            throw new IllegalArgumentException("Required value was null.");
                        }
                        zh1 zh1Var2 = (zh1) obj;
                        iw iwVarM = d91.M(new ft(this.h, zh1Var2), new u72(zh1Var2, this.i));
                        i iVar = new i(od0Var2, yl1Var, gvVar, (byte) 10);
                        ktVar.j = rh1Var2;
                        ktVar.k = yl1Var;
                        ktVar.l = null;
                        ktVar.m = null;
                        ktVar.n = null;
                        ktVar.o = null;
                        ktVar.r = 4;
                        objG = wi2.G(iwVarM, iVar, ktVar);
                        if (objG != swVar) {
                            yl1Var3 = yl1Var;
                            rh1Var = rh1Var2;
                        }
                        return swVar;
                    } catch (Throwable th2) {
                        th = th2;
                        rh1Var = rh1Var2;
                        throw th;
                    }
                } catch (Throwable th3) {
                    th = th3;
                    yl1Var = yl1Var5;
                    rh1Var = rh1Var2;
                    throw th;
                }
            }
            if (i2 != 4) {
                dk.t("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            yl1Var3 = (yl1) ktVar.k;
            rh1Var = (rh1) ktVar.j;
            try {
                oa1.s(objG);
            } catch (Throwable th4) {
                yl1Var = yl1Var3;
                th = th4;
            }
            zh1Var = (zh1) yl1Var3.f;
            if (zh1Var != null) {
                if (!zh1Var.e) {
                    zh1Var.e = true;
                    if (zh1Var.b.f.t()) {
                        rc1.g(zh1Var.b, "ROLLBACK TRANSACTION");
                    }
                }
                st stVar2 = zh1Var.b;
                stVar2.h = null;
                stVar2.i = null;
                rh1Var.e(stVar2);
            }
            return objG;
        }
        oa1.s(objG);
        if (this.j) {
            rc1.o("Connection pool is closed", 21);
            throw null;
        }
        zh1 zh1Var3 = (zh1) this.i.get();
        if (zh1Var3 == null) {
            iw iwVar3 = ktVar.g;
            iwVar3.getClass();
            ft ftVar = (ft) iwVar3.u(this.h);
            zh1Var3 = ftVar != null ? ftVar.g : null;
        }
        if (zh1Var3 == null) {
            rh1 rh1Var3 = z3 ? this.f : this.g;
            yl1Var = new yl1();
            try {
                iwVar = ktVar.g;
                iwVar.getClass();
                wg wgVar2 = this.h;
                long j = this.k;
                jt jtVar = new jt(this, z3);
                ktVar.j = od0Var;
                ktVar.k = rh1Var3;
                ktVar.l = yl1Var;
                ktVar.m = iwVar;
                ktVar.n = yl1Var;
                ktVar.o = wgVar2;
                ktVar.i = z3;
                ktVar.r = 3;
                Object objB = rh1Var3.b(j, jtVar, ktVar);
                if (objB != swVar) {
                    od0Var2 = od0Var;
                    wgVar = wgVar2;
                    rh1Var2 = rh1Var3;
                    objG = objB;
                    yl1Var2 = yl1Var;
                    st stVar3 = (st) objG;
                    stVar3.getClass();
                    iwVar.getClass();
                    stVar3.h = iwVar;
                    stVar3.i = new Throwable();
                    if (this.f == this.g) {
                        z2 = false;
                    } else {
                        z2 = false;
                    }
                    yl1Var2.f = new zh1(wgVar, stVar3, z2);
                    obj = yl1Var.f;
                    if (obj != null) {
                        throw new IllegalArgumentException("Required value was null.");
                    }
                    zh1 zh1Var4 = (zh1) obj;
                    iw iwVarM2 = d91.M(new ft(this.h, zh1Var4), new u72(zh1Var4, this.i));
                    i iVar2 = new i(od0Var2, yl1Var, gvVar, (byte) 10);
                    ktVar.j = rh1Var2;
                    ktVar.k = yl1Var;
                    ktVar.l = null;
                    ktVar.m = null;
                    ktVar.n = null;
                    ktVar.o = null;
                    ktVar.r = 4;
                    objG = wi2.G(iwVarM2, iVar2, ktVar);
                    if (objG != swVar) {
                        yl1Var3 = yl1Var;
                        rh1Var = rh1Var2;
                        zh1Var = (zh1) yl1Var3.f;
                        if (zh1Var != null) {
                            if (!zh1Var.e) {
                                zh1Var.e = true;
                                if (zh1Var.b.f.t()) {
                                    rc1.g(zh1Var.b, "ROLLBACK TRANSACTION");
                                }
                            }
                            st stVar4 = zh1Var.b;
                            stVar4.h = null;
                            stVar4.i = null;
                            rh1Var.e(stVar4);
                        }
                        return objG;
                    }
                }
            } catch (Throwable th5) {
                th = th5;
                rh1Var = rh1Var3;
            }
        } else {
            if (!z3 && zh1Var3.c) {
                rc1.o("Cannot upgrade connection from reader to writer", 1);
                throw null;
            }
            iw iwVar4 = ktVar.g;
            iwVar4.getClass();
            if (iwVar4.u(this.h) == null) {
                iw iwVarM3 = d91.M(new ft(this.h, zh1Var3), new u72(zh1Var3, this.i));
                i iVar3 = new i(od0Var, zh1Var3, gvVar, (byte) 9);
                ktVar.r = 1;
                Object objG2 = wi2.G(iwVarM3, iVar3, ktVar);
                if (objG2 != swVar) {
                    return objG2;
                }
            } else {
                ktVar.r = 2;
                Object objG3 = od0Var.g(zh1Var3, ktVar);
                if (objG3 != swVar) {
                    return objG3;
                }
            }
        }
        return swVar;
        try {
            throw th;
        } catch (Throwable th6) {
            try {
                zh1 zh1Var5 = (zh1) yl1Var.f;
                if (zh1Var5 == null) {
                    throw th6;
                }
                if (!zh1Var5.e) {
                    zh1Var5.e = true;
                    if (zh1Var5.b.f.t()) {
                        rc1.g(zh1Var5.b, "ROLLBACK TRANSACTION");
                    }
                }
                st stVar5 = zh1Var5.b;
                stVar5.h = null;
                stVar5.i = null;
                rh1Var.e(stVar5);
                throw th6;
            } catch (Throwable th7) {
                d91.i(th, th7);
                throw th6;
            }
        }
    }

    public lt(sk0 sk0Var) {
        long jV;
        this.h = new wg((byte) 8);
        this.i = new ThreadLocal();
        wg wgVar = f40.g;
        j40 j40Var = j40.SECONDS;
        if (j40Var.compareTo(j40Var) <= 0) {
            int i = h40.a;
            jV = 60000000000L;
        } else {
            jV = to1.V(30L, j40Var);
        }
        this.k = jV;
        rh1 rh1Var = new rh1(1, new v8((Object) sk0Var, (byte) 6));
        this.f = rh1Var;
        this.g = rh1Var;
    }
}
