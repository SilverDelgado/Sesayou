package defpackage;

import android.view.View;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class l7 extends m22 implements od0 {
    public final /* synthetic */ byte j;
    public boolean k;
    public /* synthetic */ Object l;
    public Object m;
    public final /* synthetic */ Object n;
    public final /* synthetic */ Object o;
    public final /* synthetic */ Object p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ l7(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, gv gvVar, byte b) {
        super(2, gvVar);
        this.j = b;
        this.l = obj;
        this.m = obj2;
        this.n = obj3;
        this.o = obj4;
        this.p = obj5;
    }

    @Override // defpackage.od0
    public final Object g(Object obj, Object obj2) throws Throwable {
        byte b = this.j;
        nc2 nc2Var = nc2.a;
        rw rwVar = (rw) obj;
        gv gvVar = (gv) obj2;
        switch (b) {
            case 0:
                ((l7) p(gvVar, rwVar)).s(nc2Var);
                return sw.f;
            case 1:
                return ((l7) p(gvVar, rwVar)).s(nc2Var);
            case 2:
                return ((l7) p(gvVar, rwVar)).s(nc2Var);
            case 3:
                return ((l7) p(gvVar, rwVar)).s(nc2Var);
            default:
                return ((l7) p(gvVar, rwVar)).s(nc2Var);
        }
    }

    @Override // defpackage.vg
    public final gv p(gv gvVar, Object obj) {
        byte b = this.j;
        Object obj2 = this.p;
        Object obj3 = this.n;
        Object obj4 = this.o;
        switch (b) {
            case 0:
                l7 l7Var = new l7((i8) this.m, (kd0) obj3, (n7) obj4, (vt0) obj2, gvVar);
                l7Var.l = obj;
                return l7Var;
            case 1:
                return new l7((bu0) this.l, (d31) this.m, (n62) obj3, (a62) obj4, (wi0) obj2, gvVar, (byte) 1);
            case 2:
                return new l7((oj) this.l, (i62) this.m, (bu0) obj3, (x62) obj4, (z71) obj2, gvVar, (byte) 2);
            case 3:
                l7 l7Var2 = new l7((ll1) obj3, (kl1) obj4, (ca) obj2, gvVar);
                l7Var2.l = obj;
                return l7Var2;
            default:
                l7 l7Var3 = new l7((jh1) this.m, (pd0) obj4, (kd0) obj3, (wi1) obj2, gvVar);
                l7Var3.l = obj;
                return l7Var3;
        }
    }

    /* JADX WARN: Code duplicated, block: B:100:0x01cb A[Catch: all -> 0x01ce, TryCatch #7 {all -> 0x01ce, blocks: (B:98:0x01c7, B:100:0x01cb, B:103:0x01d1, B:105:0x01d7), top: B:188:0x01c7 }] */
    /* JADX WARN: Code duplicated, block: B:105:0x01d7 A[Catch: all -> 0x01ce, TRY_LEAVE, TryCatch #7 {all -> 0x01ce, blocks: (B:98:0x01c7, B:100:0x01cb, B:103:0x01d1, B:105:0x01d7), top: B:188:0x01c7 }] */
    /* JADX WARN: Code duplicated, block: B:182:0x0132 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:186:0x0194 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:188:0x01c7 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:59:0x013e A[Catch: all -> 0x0169, TryCatch #2 {all -> 0x0169, blocks: (B:53:0x012b, B:54:0x0131, B:56:0x0136, B:57:0x0137, B:59:0x013e, B:61:0x014c, B:63:0x0152, B:66:0x0158, B:68:0x015c, B:69:0x015f, B:70:0x0162, B:74:0x016b, B:94:0x01bb, B:95:0x01bc, B:55:0x0132), top: B:180:0x012b, inners: #4 }] */
    /* JADX WARN: Code duplicated, block: B:61:0x014c A[Catch: all -> 0x0169, TryCatch #2 {all -> 0x0169, blocks: (B:53:0x012b, B:54:0x0131, B:56:0x0136, B:57:0x0137, B:59:0x013e, B:61:0x014c, B:63:0x0152, B:66:0x0158, B:68:0x015c, B:69:0x015f, B:70:0x0162, B:74:0x016b, B:94:0x01bb, B:95:0x01bc, B:55:0x0132), top: B:180:0x012b, inners: #4 }] */
    /* JADX WARN: Code duplicated, block: B:63:0x0152 A[Catch: all -> 0x0169, TryCatch #2 {all -> 0x0169, blocks: (B:53:0x012b, B:54:0x0131, B:56:0x0136, B:57:0x0137, B:59:0x013e, B:61:0x014c, B:63:0x0152, B:66:0x0158, B:68:0x015c, B:69:0x015f, B:70:0x0162, B:74:0x016b, B:94:0x01bb, B:95:0x01bc, B:55:0x0132), top: B:180:0x012b, inners: #4 }] */
    /* JADX WARN: Code duplicated, block: B:64:0x0155  */
    /* JADX WARN: Code duplicated, block: B:76:0x0186  */
    /* JADX WARN: Code duplicated, block: B:77:0x0188  */
    /* JADX WARN: Code duplicated, block: B:82:0x0198 A[Catch: all -> 0x019b, TryCatch #6 {all -> 0x019b, blocks: (B:80:0x0194, B:82:0x0198, B:85:0x019e, B:87:0x01a4), top: B:186:0x0194 }] */
    /* JADX WARN: Code duplicated, block: B:87:0x01a4 A[Catch: all -> 0x019b, TRY_LEAVE, TryCatch #6 {all -> 0x019b, blocks: (B:80:0x0194, B:82:0x0198, B:85:0x019e, B:87:0x01a4), top: B:186:0x0194 }] */
    /* JADX WARN: Instruction removed from duplicated block: B:59:0x013e, please report this as an issue */
    @Override // defpackage.vg
    public final Object s(Object obj) throws Throwable {
        zz1 zz1Var;
        gf1 gf1Var;
        gf1 gf1Var2;
        mn0 mn0Var;
        Throwable th;
        r81 r81Var;
        ll1 ll1Var;
        List listD;
        int size;
        int i;
        k kVar;
        int i2;
        el1 el1Var;
        ss ssVar;
        ll1 ll1Var2;
        ll1 ll1Var3;
        byte b = 0;
        gv gvVar = null;
        switch (this.j) {
            case 0:
                n7 n7Var = (n7) this.o;
                i8 i8Var = (i8) this.m;
                sw swVar = sw.f;
                boolean z = this.k;
                try {
                    if (z) {
                        if (!z) {
                            dk.t("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        oa1.s(obj);
                        throw new aq();
                    }
                    oa1.s(obj);
                    rw rwVar = (rw) this.l;
                    xt0 xt0Var = yt0.a;
                    View view = i8Var.f;
                    xt0Var.getClass();
                    sk0 sk0Var = new sk0(view);
                    cu0 cu0Var = new cu0(i8Var.f, new k7((vt0) this.p), sk0Var);
                    if (b12.a) {
                        wi2.v(rwVar, null, new j7(n7Var, sk0Var, gvVar, b), 3);
                    }
                    kd0 kd0Var = (kd0) this.n;
                    if (kd0Var != null) {
                        kd0Var.k(cu0Var);
                    }
                    n7Var.c = cu0Var;
                    this.k = true;
                    i8Var.a(cu0Var, this);
                    return swVar;
                } catch (Throwable th2) {
                    n7Var.c = null;
                    throw th2;
                }
            case 1:
                bu0 bu0Var = (bu0) this.l;
                sw swVar2 = sw.f;
                boolean z2 = this.k;
                try {
                    if (!z2) {
                        oa1.s(obj);
                        gh1 gh1Var = new gh1(new kt1(new s9((d31) this.m, (byte) 2), null), (byte) 4);
                        xm xmVar = new xm(bu0Var, (n62) this.n, (a62) this.o, (wi0) this.p, (byte) 1);
                        this.k = true;
                        if (gh1Var.c(xmVar, this) == swVar2) {
                            return swVar2;
                        }
                    } else {
                        if (!z2) {
                            dk.t("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        oa1.s(obj);
                    }
                    np0.p(bu0Var);
                    return nc2.a;
                } catch (Throwable th3) {
                    np0.p(bu0Var);
                    throw th3;
                }
            case 2:
                nc2 nc2Var = nc2.a;
                sw swVar3 = sw.f;
                boolean z3 = this.k;
                if (!z3) {
                    oa1.s(obj);
                    oj ojVar = (oj) this.l;
                    i62 i62Var = (i62) this.m;
                    t42 t42Var = ((bu0) this.n).a;
                    w62 w62Var = ((x62) this.o).a;
                    z71 z71Var = (z71) this.p;
                    this.k = true;
                    int iR = z71Var.r(d72.e(i62Var.b));
                    Object objA = ojVar.a(iR < w62Var.a.a.g.length() ? w62Var.b(iR) : iR != 0 ? w62Var.b(iR - 1) : new rl1(0.0f, 0.0f, 1.0f, (int) (y42.a(t42Var.b, t42Var.g, t42Var.h, y42.a, 1) & 4294967295L)), this);
                    if (objA != swVar3) {
                        objA = nc2Var;
                    }
                    if (objA == swVar3) {
                        return swVar3;
                    }
                } else {
                    if (!z3) {
                        dk.t("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    oa1.s(obj);
                }
                return nc2Var;
            case 3:
                sw swVar4 = sw.f;
                boolean z4 = this.k;
                if (z4) {
                    if (!z4) {
                        dk.t("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    r81Var = (r81) this.m;
                    mn0Var = (mn0) this.l;
                    try {
                        oa1.s(obj);
                        r81Var.a();
                        ll1Var3 = (ll1) this.n;
                        synchronized (ll1Var3.c) {
                            try {
                                if (ll1Var3.d == mn0Var) {
                                    ll1Var3.d = null;
                                }
                                if (ll1Var3.y() != null) {
                                    ks.a("called outside of runRecomposeAndApplyChanges");
                                }
                            } catch (Throwable th4) {
                                throw th4;
                            }
                            break;
                        }
                        zz1 zz1Var2 = ll1.z;
                        ec1.r(((ll1) this.n).y);
                        return nc2.a;
                    } catch (Throwable th5) {
                        th = th5;
                        r81Var.a();
                        ll1Var2 = (ll1) this.n;
                        synchronized (ll1Var2.c) {
                            try {
                                if (ll1Var2.d == mn0Var) {
                                    ll1Var2.d = null;
                                }
                                if (ll1Var2.y() != null) {
                                    ks.a("called outside of runRecomposeAndApplyChanges");
                                    break;
                                }
                                zz1 zz1Var3 = ll1.z;
                                ec1.r(((ll1) this.n).y);
                                throw th;
                            } catch (Throwable th6) {
                                throw th6;
                            }
                        }
                    }
                }
                oa1.s(obj);
                mn0 mn0VarC = qk.C(((rw) this.l).k());
                ll1 ll1Var4 = (ll1) this.n;
                zz1 zz1Var4 = ll1.z;
                synchronized (ll1Var4.c) {
                    Throwable th7 = ll1Var4.e;
                    if (th7 != null) {
                        throw th7;
                    }
                    if (((hl1) ll1Var4.u.getValue()).compareTo(hl1.g) <= 0) {
                        throw new IllegalStateException("Recomposer shut down");
                    }
                    if (ll1Var4.d != null) {
                        throw new IllegalStateException("Recomposer already running");
                    }
                    ll1Var4.d = mn0VarC;
                    if (ll1Var4.y() != null) {
                        ks.a("called outside of runRecomposeAndApplyChanges");
                    }
                }
                u7 u7Var = new u7((ll1) this.n, (byte) 13);
                dy1.b(dy1.a);
                synchronized (dy1.c) {
                    dy1.h = oo.p0(dy1.h, u7Var);
                }
                r81 r81Var2 = new r81(u7Var);
                sw0 sw0Var = ((ll1) this.n).y;
                try {
                    do {
                        zz1Var = ll1.z;
                        gf1Var = (gf1) zz1Var.getValue();
                        o3 o3Var = o3.Q;
                        ye1 ye1Var = gf1Var.h;
                        if (ye1Var.containsKey(sw0Var)) {
                            gf1Var2 = gf1Var;
                        } else if (gf1Var.isEmpty()) {
                            gf1Var2 = new gf1(sw0Var, sw0Var, ye1Var.a(sw0Var, new qv0(o3Var, o3Var)));
                        } else {
                            Object obj2 = gf1Var.g;
                            Object obj3 = ye1Var.get(obj2);
                            obj3.getClass();
                            gf1Var2 = new gf1(gf1Var.f, sw0Var, ye1Var.a(obj2, new qv0(((qv0) obj3).a, sw0Var)).a(sw0Var, new qv0(obj2, o3Var)));
                        }
                        if (gf1Var != gf1Var2) {
                        }
                        ll1Var = (ll1) this.n;
                        synchronized (ll1Var.c) {
                            listD = ll1Var.D();
                        }
                        size = listD.size();
                        for (i = 0; i < size; i++) {
                            for (Object obj4 : ((ss) listD.get(i)).k.h) {
                                if (obj4 instanceof el1) {
                                    el1Var = (el1) obj4;
                                } else {
                                    el1Var = null;
                                }
                                if (el1Var == null && (ssVar = el1Var.a) != null) {
                                    ssVar.s(el1Var, null);
                                }
                            }
                        }
                        kVar = new k((kl1) this.o, (ca) this.p, gvVar, (byte) 9);
                        this.l = mn0VarC;
                        this.m = r81Var2;
                        this.k = true;
                        if (p5.r(kVar, this) == swVar4) {
                            return swVar4;
                        }
                        mn0Var = mn0VarC;
                        r81Var = r81Var2;
                        r81Var.a();
                        ll1Var3 = (ll1) this.n;
                        synchronized (ll1Var3.c) {
                            if (ll1Var3.d == mn0Var) {
                                ll1Var3.d = null;
                            }
                            if (ll1Var3.y() != null) {
                                ks.a("called outside of runRecomposeAndApplyChanges");
                                break;
                            }
                            zz1 zz1Var5 = ll1.z;
                            ec1.r(((ll1) this.n).y);
                            return nc2.a;
                        }
                    } while (!zz1Var.h(gf1Var, gf1Var2));
                    ll1Var = (ll1) this.n;
                    synchronized (ll1Var.c) {
                        listD = ll1Var.D();
                        size = listD.size();
                        while (i < size) {
                            while (i2 < r9) {
                                if (obj4 instanceof el1) {
                                    el1Var = (el1) obj4;
                                } else {
                                    el1Var = null;
                                }
                                if (el1Var == null) {
                                }
                            }
                        }
                        kVar = new k((kl1) this.o, (ca) this.p, gvVar, (byte) 9);
                        this.l = mn0VarC;
                        this.m = r81Var2;
                        this.k = true;
                        if (p5.r(kVar, this) == swVar4) {
                            return swVar4;
                        }
                        mn0Var = mn0VarC;
                        r81Var = r81Var2;
                        r81Var.a();
                        ll1Var3 = (ll1) this.n;
                        synchronized (ll1Var3.c) {
                            if (ll1Var3.d == mn0Var) {
                                ll1Var3.d = null;
                            }
                            if (ll1Var3.y() != null) {
                                ks.a("called outside of runRecomposeAndApplyChanges");
                                break;
                            }
                            zz1 zz1Var6 = ll1.z;
                            ec1.r(((ll1) this.n).y);
                            return nc2.a;
                        }
                    }
                } catch (Throwable th8) {
                    mn0Var = mn0VarC;
                    th = th8;
                    r81Var = r81Var2;
                    r81Var.a();
                    ll1Var2 = (ll1) this.n;
                    synchronized (ll1Var2.c) {
                        if (ll1Var2.d == mn0Var) {
                            ll1Var2.d = null;
                        }
                        if (ll1Var2.y() != null) {
                            ks.a("called outside of runRecomposeAndApplyChanges");
                        }
                        break;
                    }
                    zz1 zz1Var7 = ll1.z;
                    ec1.r(((ll1) this.n).y);
                    throw th;
                }
            default:
                sw swVar5 = sw.f;
                boolean z5 = this.k;
                if (!z5) {
                    oa1.s(obj);
                    rw rwVar2 = (rw) this.l;
                    jh1 jh1Var = (jh1) this.m;
                    j32 j32Var = new j32(rwVar2, (pd0) this.o, (kd0) this.n, (wi1) this.p, null);
                    this.k = true;
                    if (vy0.d(jh1Var, j32Var, this) == swVar5) {
                        return swVar5;
                    }
                } else {
                    if (!z5) {
                        dk.t("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    oa1.s(obj);
                }
                return nc2.a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l7(jh1 jh1Var, pd0 pd0Var, kd0 kd0Var, wi1 wi1Var, gv gvVar) {
        super(2, gvVar);
        this.j = (byte) 4;
        this.m = jh1Var;
        this.o = pd0Var;
        this.n = kd0Var;
        this.p = wi1Var;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l7(ll1 ll1Var, kl1 kl1Var, ca caVar, gv gvVar) {
        super(2, gvVar);
        this.j = (byte) 3;
        this.n = ll1Var;
        this.o = kl1Var;
        this.p = caVar;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l7(i8 i8Var, kd0 kd0Var, n7 n7Var, vt0 vt0Var, gv gvVar) {
        super(2, gvVar);
        this.j = (byte) 0;
        this.m = i8Var;
        this.n = kd0Var;
        this.o = n7Var;
        this.p = vt0Var;
    }
}
