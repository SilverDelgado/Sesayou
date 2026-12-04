package defpackage;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class mt0 implements ns1 {
    public static final c81 x;
    public final qy a;
    public boolean b;
    public gt0 c;
    public boolean d;
    public final nn e;
    public final jd1 f;
    public final f21 g;
    public float h;
    public final wy i;
    public final boolean j;
    public dr0 k;
    public final jt0 l;
    public final jg m;
    public final es0 n;
    public final lj o;
    public final qs0 p;
    public final p1 q;
    public final ns0 r;
    public final d31 s;
    public final jd1 t;
    public final jd1 u;
    public final d31 v;
    public final sk0 w;

    static {
        re reVar = new re((byte) 12);
        q2 q2Var = new q2((byte) 28);
        u7 u7Var = new u7(reVar, (byte) 9);
        wa2.f(1, q2Var);
        x = new c81(u7Var, q2Var, (byte) 8);
    }

    public mt0(int i, int i2) {
        qy qyVar = new qy();
        qyVar.a = -1;
        qyVar.d = -1;
        this.a = qyVar;
        nn nnVar = new nn();
        nnVar.b = new gd1(i);
        nnVar.c = new gd1(i2);
        nnVar.e = new ks0(i);
        this.e = nnVar;
        gt0 gt0Var = ot0.a;
        v01 v01Var = v01.i;
        this.f = new jd1(gt0Var, v01Var);
        this.g = new f21();
        this.i = new wy(new q(this, (byte) 14));
        this.j = true;
        this.l = new jt0(this);
        this.m = new jg();
        this.n = new es0((byte) 0);
        this.o = new lj((byte) 1);
        this.p = new qs0(new it0(this, i));
        this.q = new p1((Object) this, (byte) 20);
        this.r = new ns0();
        nc2 nc2Var = nc2.a;
        this.s = new jd1(nc2Var, v01Var);
        Boolean bool = Boolean.FALSE;
        this.t = u71.m(bool);
        this.u = u71.m(bool);
        this.v = new jd1(nc2Var, v01Var);
        sk0 sk0Var = new sk0((byte) 24, false);
        va2 va2Var = d91.s;
        Float fValueOf = Float.valueOf(0.0f);
        sk0Var.h = new nb(va2Var, fValueOf, (sb) va2Var.a.k(fValueOf), Long.MIN_VALUE, Long.MIN_VALUE, false);
        this.w = sk0Var;
    }

    @Override // defpackage.ns1
    public final boolean a() {
        return ((Boolean) this.u.getValue()).booleanValue();
    }

    @Override // defpackage.ns1
    public final boolean b() {
        return this.i.b();
    }

    @Override // defpackage.ns1
    public final boolean c() {
        return ((Boolean) this.t.getValue()).booleanValue();
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // defpackage.ns1
    public final Object d(i31 i31Var, od0 od0Var, hv hvVar) throws Throwable {
        kt0 kt0Var;
        Object objQ;
        if (hvVar instanceof kt0) {
            kt0Var = (kt0) hvVar;
            int i = kt0Var.m;
            if ((i & Integer.MIN_VALUE) != 0) {
                kt0Var.m = i - Integer.MIN_VALUE;
            } else {
                kt0Var = new kt0(this, hvVar);
            }
        } else {
            kt0Var = new kt0(this, hvVar);
        }
        Object obj = kt0Var.k;
        int i2 = kt0Var.m;
        Object obj2 = nc2.a;
        byte b = 2;
        Object obj3 = sw.f;
        if (i2 == 0) {
            oa1.s(obj);
            if (this.f.getValue() == ot0.a) {
                kt0Var.i = i31Var;
                kt0Var.j = (m22) od0Var;
                kt0Var.m = 1;
                jg jgVar = this.m;
                sp spVar = jgVar.b;
                if (spVar == null) {
                    spVar = new sp(true);
                    spVar.O(null);
                    jgVar.b = spVar;
                    ig igVar = jgVar.a;
                    if (igVar != null && igVar.s) {
                        igVar.E0();
                    }
                }
                while (true) {
                    Object objL = spVar.L();
                    if (!(objL instanceof aj0)) {
                        if (!(objL instanceof zp)) {
                            objQ = np0.Q(objL);
                            break;
                        }
                        throw ((zp) objL).a;
                    }
                    if (spVar.b0(objL) >= 0) {
                        qn0 qn0Var = new qn0(p5.E(kt0Var), spVar);
                        qn0Var.v();
                        qn0Var.y(new ul(qk.G(spVar, true, new tn1(qn0Var)), b));
                        objQ = qn0Var.u();
                        break;
                    }
                }
                if (objQ != obj3) {
                    objQ = obj2;
                }
                if (objQ != obj3) {
                }
            }
        }
        if (i2 != 1) {
            if (i2 == 2) {
                oa1.s(obj);
                return obj2;
            }
            dk.t("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        od0Var = (od0) kt0Var.j;
        i31Var = kt0Var.i;
        oa1.s(obj);
        kt0Var.i = null;
        kt0Var.j = null;
        kt0Var.m = 2;
        return this.i.d(i31Var, od0Var, kt0Var) == obj3 ? obj3 : obj2;
    }

    @Override // defpackage.ns1
    public final float e(float f) {
        return this.i.e(f);
    }

    public final void f(gt0 gt0Var, boolean z, boolean z2) {
        va2 va2Var = d91.s;
        List list = gt0Var.k;
        int i = gt0Var.n;
        int i2 = gt0Var.b;
        ht0 ht0Var = gt0Var.a;
        this.p.e = list.size();
        sk0 sk0Var = this.w;
        nn nnVar = this.e;
        gv gvVar = null;
        if (!z && this.b) {
            this.c = gt0Var;
            ux1 ux1VarJ = ib1.j();
            kd0 kd0VarE = ux1VarJ != null ? ux1VarJ.e() : null;
            ux1 ux1VarL = ib1.l(ux1VarJ);
            try {
                if (((Number) ((nb) sk0Var.h).g.getValue()).floatValue() != 0.0f && ht0Var != null && ht0Var.a == ((gd1) nnVar.b).g() && i2 == ((gd1) nnVar.c).g()) {
                    pz1 pz1Var = (pz1) sk0Var.g;
                    if (pz1Var != null) {
                        pz1Var.d(null);
                    }
                    sk0Var.h = new nb(va2Var, Float.valueOf(0.0f), null, 60);
                }
                return;
            } finally {
                ib1.s(ux1VarJ, ux1VarL, kd0VarE);
            }
        }
        if (z) {
            this.b = true;
        }
        this.u.setValue(Boolean.valueOf(((ht0Var != null ? ht0Var.a : 0) == 0 && i2 == 0) ? false : true));
        this.t.setValue(Boolean.valueOf(gt0Var.c));
        this.h -= gt0Var.d;
        this.f.setValue(gt0Var);
        if (z2) {
            nnVar.getClass();
            if (i2 < 0.0f) {
                nk0.c("scrollOffset should be non-negative");
            }
            ((gd1) nnVar.c).h(i2);
        } else {
            ht0 ht0Var2 = (ht0) oo.h0(list);
            ht0 ht0Var3 = (ht0) oo.n0(list);
            yi.S("firstVisibleItem:index", ht0Var2 != null ? ht0Var2.a : -1L);
            yi.S("lastVisibleItem:index", ht0Var3 != null ? ht0Var3.a : -1L);
            nnVar.getClass();
            nnVar.d = ht0Var != null ? ht0Var.g : null;
            if (nnVar.a || i > 0) {
                nnVar.a = true;
                if (i2 < 0.0f) {
                    nk0.c("scrollOffset should be non-negative");
                }
                nnVar.g(ht0Var != null ? ht0Var.a : 0, i2);
            }
            if (this.j) {
                qy qyVar = this.a;
                int i3 = qyVar.a;
                boolean z3 = qyVar.c;
                if (i3 != -1 && !list.isEmpty() && i3 != qy.a(gt0Var, z3)) {
                    qyVar.a = -1;
                    ps0 ps0Var = qyVar.b;
                    if (ps0Var != null) {
                        ps0Var.cancel();
                    }
                    qyVar.b = null;
                }
                int i4 = qyVar.d;
                if (i4 != -1 && qyVar.e != 0.0f && i4 != i && !list.isEmpty()) {
                    int iA = qy.a(gt0Var, qyVar.e < 0.0f);
                    if (iA >= 0 && iA < i) {
                        qyVar.a = iA;
                        qyVar.b = p1.A(this.q, iA);
                    }
                }
                qyVar.d = i;
            }
        }
        if (z) {
            float f = gt0Var.f;
            yz yzVar = gt0Var.i;
            rw rwVar = gt0Var.h;
            sk0Var.getClass();
            if (f <= yzVar.y(1.0f)) {
                return;
            }
            ux1 ux1VarJ2 = ib1.j();
            kd0 kd0VarE2 = ux1VarJ2 != null ? ux1VarJ2.e() : null;
            ux1 ux1VarL2 = ib1.l(ux1VarJ2);
            try {
                float fFloatValue = ((Number) ((nb) sk0Var.h).g.getValue()).floatValue();
                pz1 pz1Var2 = (pz1) sk0Var.g;
                if (pz1Var2 != null) {
                    pz1Var2.d(null);
                }
                nb nbVar = (nb) sk0Var.h;
                if (nbVar.k) {
                    sk0Var.h = tx.Q(nbVar, fFloatValue - f);
                } else {
                    sk0Var.h = new nb(va2Var, Float.valueOf(-f), null, 60);
                }
                sk0Var.g = wi2.v(rwVar, null, new cy((Object) sk0Var, gvVar, (byte) 2), 3);
            } finally {
                ib1.s(ux1VarJ2, ux1VarL2, kd0VarE2);
            }
        }
    }

    public final gt0 g() {
        return (gt0) this.f.getValue();
    }

    public final void h(float f, gt0 gt0Var) {
        ps0 ps0Var;
        ps0 ps0Var2;
        if (this.j) {
            boolean zIsEmpty = gt0Var.k.isEmpty();
            qy qyVar = this.a;
            if (!zIsEmpty) {
                boolean z = f < 0.0f;
                int iA = qy.a(gt0Var, z);
                if (iA >= 0 && iA < gt0Var.n) {
                    if (iA != qyVar.a) {
                        if (qyVar.c != z) {
                            qyVar.a = -1;
                            ps0 ps0Var3 = qyVar.b;
                            if (ps0Var3 != null) {
                                ps0Var3.cancel();
                            }
                            qyVar.b = null;
                        }
                        qyVar.c = z;
                        qyVar.a = iA;
                        qyVar.b = p1.A(this.q, iA);
                    }
                    List list = gt0Var.k;
                    if (z) {
                        ht0 ht0Var = (ht0) oo.m0(list);
                        if (((ht0Var.j + ht0Var.k) + gt0Var.q) - gt0Var.m < (-f) && (ps0Var2 = qyVar.b) != null) {
                            ps0Var2.a();
                        }
                    } else if (gt0Var.l - ((ht0) oo.g0(list)).j < f && (ps0Var = qyVar.b) != null) {
                        ps0Var.a();
                    }
                }
            }
            qyVar.e = f;
        }
    }
}
