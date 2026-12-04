package defpackage;

import es.uma.seguridad.appbase.modelo.EstadoUi;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class k32 extends qn1 implements od0 {
    public Object h;
    public Object i;
    public byte j;
    public /* synthetic */ Object k;
    public final /* synthetic */ rw l;
    public final /* synthetic */ pd0 m;
    public final /* synthetic */ lv n;
    public final /* synthetic */ wi1 o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k32(rw rwVar, pd0 pd0Var, lv lvVar, wi1 wi1Var, gv gvVar) {
        super(2, gvVar);
        this.l = rwVar;
        this.m = pd0Var;
        this.n = lvVar;
        this.o = wi1Var;
    }

    @Override // defpackage.od0
    public final Object g(Object obj, Object obj2) {
        return ((k32) p((gv) obj2, (s22) obj)).s(nc2.a);
    }

    @Override // defpackage.vg
    public final gv p(gv gvVar, Object obj) {
        k32 k32Var = new k32(this.l, this.m, this.n, this.o, gvVar);
        k32Var.k = obj;
        return k32Var;
    }

    /* JADX WARN: Code duplicated, block: B:33:0x00bc  */
    /* JADX WARN: Code duplicated, block: B:35:0x00ca  */
    /* JADX WARN: Code duplicated, block: B:58:0x0152  */
    /* JADX WARN: Code duplicated, block: B:62:0x0168  */
    /* JADX WARN: Code duplicated, block: B:65:0x016e  */
    /* JADX WARN: Code duplicated, block: B:66:0x0177  */
    /* JADX WARN: Code duplicated, block: B:68:0x0185  */
    @Override // defpackage.vg
    public final Object s(Object obj) {
        sw swVar;
        s22 s22Var;
        Object objA;
        eh1 eh1Var;
        pz1 pz1VarV;
        Object objE;
        mn0 mn0Var;
        Object objE2;
        mn0 mn0Var2;
        eh1 eh1Var2;
        a62 a62Var = this.n.g;
        byte b = this.j;
        byte b2 = 3;
        eh1 eh1Var3 = null;
        yg1 yg1Var = yg1.g;
        rw rwVar = this.l;
        ex0 ex0Var = ex0.a;
        pd0 pd0Var = this.m;
        nc2 nc2Var = nc2.a;
        wi1 wi1Var = this.o;
        gv gvVar = null;
        sw swVar2 = sw.f;
        switch (b) {
            case 0:
                swVar = swVar2;
                oa1.s(obj);
                s22Var = (s22) this.k;
                this.k = s22Var;
                this.j = (byte) 1;
                objA = m32.a(s22Var, (3 & 1) != 0, yg1.g, this);
                if (objA != swVar) {
                    eh1Var = (eh1) objA;
                    eh1Var.a();
                    o30 o30Var = m32.a;
                    pz1VarV = wi2.v(rwVar, null, new i32(wi1Var, null, (byte) 1), 1);
                    if (pd0Var != m32.a) {
                        m32.d(rwVar, pz1VarV, new g32(pd0Var, wi1Var, eh1Var, null, (byte) 1));
                    }
                    this.k = s22Var;
                    this.h = pz1VarV;
                    this.j = (byte) 2;
                    objE = m32.e(s22Var, yg1Var, this);
                    if (objE != swVar) {
                        mn0Var = pz1VarV;
                        eh1Var3 = (eh1) objE;
                        if (eh1Var3 == null) {
                            m32.d(rwVar, mn0Var, new h32(wi1Var, null, (byte) 3));
                        } else {
                            eh1Var3.a();
                            m32.d(rwVar, mn0Var, new h32(wi1Var, null, (byte) 4));
                        }
                        if (eh1Var3 != null) {
                            a62Var.s();
                        }
                        return nc2Var;
                    }
                }
                return swVar;
            case 1:
                swVar = swVar2;
                s22Var = (s22) this.k;
                oa1.s(obj);
                objA = obj;
                eh1Var = (eh1) objA;
                eh1Var.a();
                o30 o30Var2 = m32.a;
                pz1VarV = wi2.v(rwVar, null, new i32(wi1Var, null, (byte) 1), 1);
                if (pd0Var != m32.a) {
                    m32.d(rwVar, pz1VarV, new g32(pd0Var, wi1Var, eh1Var, null, (byte) 1));
                }
                this.k = s22Var;
                this.h = pz1VarV;
                this.j = (byte) 2;
                objE = m32.e(s22Var, yg1Var, this);
                if (objE != swVar) {
                    mn0Var = pz1VarV;
                    eh1Var3 = (eh1) objE;
                    if (eh1Var3 == null) {
                        m32.d(rwVar, mn0Var, new h32(wi1Var, null, (byte) 3));
                    } else {
                        eh1Var3.a();
                        m32.d(rwVar, mn0Var, new h32(wi1Var, null, (byte) 4));
                    }
                    if (eh1Var3 != null) {
                        a62Var.s();
                    }
                    return nc2Var;
                }
                return swVar;
            case 2:
                mn0Var = (mn0) this.h;
                oa1.s(obj);
                objE = obj;
                eh1Var3 = (eh1) objE;
                if (eh1Var3 == null) {
                    m32.d(rwVar, mn0Var, new h32(wi1Var, null, (byte) 3));
                } else {
                    eh1Var3.a();
                    m32.d(rwVar, mn0Var, new h32(wi1Var, null, (byte) 4));
                }
                if (eh1Var3 != null) {
                    a62Var.s();
                }
                return nc2Var;
            case 3:
                mn0Var = (mn0) this.i;
                eh1 eh1Var4 = (eh1) this.h;
                oa1.s(obj);
                fx0 fx0Var = (fx0) obj;
                if (sm.d(fx0Var, ex0Var)) {
                    long j = eh1Var4.c;
                    throw null;
                }
                if (!(fx0Var instanceof dx0) && !(fx0Var instanceof cx0)) {
                    dk.n();
                    return null;
                }
                if (eh1Var3 == null) {
                    m32.d(rwVar, mn0Var, new h32(wi1Var, null, (byte) 3));
                } else {
                    eh1Var3.a();
                    m32.d(rwVar, mn0Var, new h32(wi1Var, null, (byte) 4));
                }
                if (eh1Var3 != null) {
                    a62Var.s();
                }
                return nc2Var;
            case 4:
                mn0 mn0Var3 = (mn0) this.k;
                oa1.s(obj);
                m32.d(rwVar, mn0Var3, new h32(wi1Var, null, (byte) 2));
                return nc2Var;
            case 5:
                mn0 mn0Var4 = (mn0) this.i;
                eh1 eh1Var5 = (eh1) this.h;
                s22 s22Var2 = (s22) this.k;
                oa1.s(obj);
                swVar = swVar2;
                eh1 eh1Var6 = (eh1) obj;
                if (eh1Var6 == null) {
                    long j2 = eh1Var5.c;
                    a62Var.s();
                    return nc2Var;
                }
                o30 o30Var3 = m32.a;
                pz1 pz1VarV2 = wi2.v(rwVar, null, new j7(mn0Var4, wi1Var, gvVar, b2), 1);
                if (pd0Var != m32.a) {
                    m32.d(rwVar, pz1VarV2, new g32(pd0Var, wi1Var, eh1Var6, null, (byte) 2));
                }
                this.k = pz1VarV2;
                this.h = eh1Var5;
                this.i = null;
                this.j = (byte) 6;
                objE2 = m32.e(s22Var2, yg1Var, this);
                if (objE2 != swVar) {
                    mn0Var2 = pz1VarV2;
                    eh1Var2 = eh1Var5;
                    eh1Var3 = (eh1) objE2;
                    if (eh1Var3 != null) {
                        eh1Var3.a();
                        m32.d(rwVar, mn0Var2, new h32(wi1Var, null, (byte) 5));
                        throw null;
                    }
                    m32.d(rwVar, mn0Var2, new h32(wi1Var, null, (byte) 6));
                    long j3 = eh1Var2.c;
                    a62Var.s();
                    return nc2Var;
                }
                return swVar;
            case 6:
                eh1Var2 = (eh1) this.h;
                mn0 mn0Var5 = (mn0) this.k;
                oa1.s(obj);
                mn0Var2 = mn0Var5;
                objE2 = obj;
                eh1Var3 = (eh1) objE2;
                if (eh1Var3 != null) {
                    eh1Var3.a();
                    m32.d(rwVar, mn0Var2, new h32(wi1Var, null, (byte) 5));
                    throw null;
                }
                m32.d(rwVar, mn0Var2, new h32(wi1Var, null, (byte) 6));
                long j4 = eh1Var2.c;
                a62Var.s();
                return nc2Var;
            case 7:
                eh1Var2 = (eh1) this.i;
                mn0Var2 = (mn0) this.h;
                oa1.s(obj);
                fx0 fx0Var2 = (fx0) obj;
                if (sm.d(fx0Var2, ex0Var)) {
                    throw null;
                }
                if (!(fx0Var2 instanceof dx0)) {
                    if (!(fx0Var2 instanceof cx0)) {
                        dk.n();
                        return null;
                    }
                    eh1Var3 = null;
                }
                if (eh1Var3 != null) {
                    eh1Var3.a();
                    m32.d(rwVar, mn0Var2, new h32(wi1Var, null, (byte) 5));
                    throw null;
                }
                m32.d(rwVar, mn0Var2, new h32(wi1Var, null, (byte) 6));
                long j5 = eh1Var2.c;
                a62Var.s();
                return nc2Var;
            case EstadoUi.Error.$stable /* 8 */:
                mn0 mn0Var6 = (mn0) this.k;
                oa1.s(obj);
                m32.d(rwVar, mn0Var6, new h32(wi1Var, null, (byte) 7));
                return nc2Var;
            default:
                dk.t("call to 'resume' before 'invoke' with coroutine");
                return null;
        }
    }
}
