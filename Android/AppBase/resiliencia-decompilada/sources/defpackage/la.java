package defpackage;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class la {
    public final va2 a;
    public final Object b;
    public final nb c;
    public final jd1 d;
    public final jd1 e;
    public final p31 f;
    public final sb g;
    public final sb h;
    public final sb i;
    public final sb j;

    public la(Object obj, va2 va2Var, Object obj2) {
        this.a = va2Var;
        this.b = obj2;
        nb nbVar = new nb(va2Var, obj, null, 60);
        this.c = nbVar;
        this.d = u71.m(Boolean.FALSE);
        this.e = u71.m(obj);
        this.f = new p31();
        new lz1(obj2);
        sb sbVar = nbVar.h;
        boolean z = sbVar instanceof ob;
        sb sbVar2 = z ? tm0.e : sbVar instanceof pb ? tm0.f : sbVar instanceof qb ? tm0.g : tm0.h;
        this.g = sbVar2;
        sb sbVar3 = z ? tm0.a : sbVar instanceof pb ? tm0.b : sbVar instanceof qb ? tm0.c : tm0.d;
        this.h = sbVar3;
        this.i = sbVar2;
        this.j = sbVar3;
    }

    public static Object a(la laVar, Object obj, mb mbVar, m22 m22Var) {
        Object objK = laVar.a.b.k(laVar.c.h);
        Object objD = laVar.d();
        va2 va2Var = laVar.a;
        return p31.a(laVar.f, new ja(laVar, objK, new n32(mbVar, va2Var, objD, obj, (sb) va2Var.a.k(objK)), laVar.c.i, null), m22Var);
    }

    public final Object b(Object obj) {
        sb sbVar = this.g;
        sb sbVar2 = this.i;
        boolean zD = sm.d(sbVar2, sbVar);
        sb sbVar3 = this.j;
        if (!zD || !sm.d(sbVar3, this.h)) {
            va2 va2Var = this.a;
            sb sbVar4 = (sb) va2Var.a.k(obj);
            int iB = sbVar4.b();
            boolean z = false;
            for (int i = 0; i < iB; i++) {
                if (sbVar4.a(i) < sbVar2.a(i) || sbVar4.a(i) > sbVar3.a(i)) {
                    sbVar4.e(i, za1.l(sbVar4.a(i), sbVar2.a(i), sbVar3.a(i)));
                    z = true;
                }
            }
            if (z) {
                return va2Var.b.k(sbVar4);
            }
        }
        return obj;
    }

    public final void c() {
        nb nbVar = this.c;
        nbVar.h.d();
        nbVar.i = Long.MIN_VALUE;
        this.d.setValue(Boolean.FALSE);
    }

    public final Object d() {
        return this.c.g.getValue();
    }

    public final Object e(gv gvVar, Object obj) {
        Object objA = p31.a(this.f, new ka(this, obj, null), gvVar);
        return objA == sw.f ? objA : nc2.a;
    }

    public /* synthetic */ la(Object obj, va2 va2Var, Object obj2, int i) {
        this(obj, va2Var, (i & 4) != 0 ? null : obj2);
    }
}
