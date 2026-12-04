package defpackage;

import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class uq implements od0, pd0, qd0, rd0, sd0, td0, ud0, vd0, ad0, bd0, dd0, ed0, fd0, gd0, hd0, id0, jd0, ld0, md0 {
    public final int f;
    public final boolean g;
    public Object h;
    public el1 i;
    public ArrayList j;

    public uq(int i, boolean z, Object obj) {
        this.f = i;
        this.g = z;
        this.h = obj;
    }

    @Override // defpackage.ud0
    public final /* bridge */ /* synthetic */ Object b(Object obj, Boolean bool, Object obj2, Object obj3, Object obj4, he0 he0Var, Integer num) {
        return i(obj, bool, obj2, obj3, obj4, he0Var, num.intValue());
    }

    @Override // defpackage.pd0
    public final /* bridge */ /* synthetic */ Object d(Object obj, Object obj2, Object obj3) {
        return h(obj, (he0) obj2, ((Number) obj3).intValue());
    }

    public final Object e(ch chVar, Object obj, Object obj2, he0 he0Var, int i) {
        he0Var.X(this.f);
        m(he0Var);
        int iJ = he0Var.f(this) ? tm0.j(2, 3) : tm0.j(1, 3);
        Object obj3 = this.h;
        obj3.getClass();
        wa2.f(5, obj3);
        Object objL = ((rd0) obj3).l(chVar, obj, obj2, he0Var, Integer.valueOf(iJ | i));
        el1 el1VarR = he0Var.r();
        if (el1VarR != null) {
            el1VarR.d = new qq(this, chVar, obj, obj2, i);
        }
        return objL;
    }

    public final Object f(he0 he0Var, int i) {
        he0Var.X(this.f);
        m(he0Var);
        int iJ = i | (he0Var.f(this) ? tm0.j(2, 0) : tm0.j(1, 0));
        Object obj = this.h;
        obj.getClass();
        wa2.f(2, obj);
        Object objG = ((od0) obj).g(he0Var, Integer.valueOf(iJ));
        el1 el1VarR = he0Var.r();
        if (el1VarR != null) {
            el1VarR.d = new tq(2, this, uq.class, "invoke", "invoke(Landroidx/compose/runtime/Composer;I)Ljava/lang/Object;", 8, (byte) 0);
        }
        return objG;
    }

    @Override // defpackage.od0
    public final /* bridge */ /* synthetic */ Object g(Object obj, Object obj2) {
        return f((he0) obj, ((Number) obj2).intValue());
    }

    public final Object h(Object obj, he0 he0Var, int i) {
        he0Var.X(this.f);
        m(he0Var);
        int iJ = he0Var.f(this) ? tm0.j(2, 1) : tm0.j(1, 1);
        Object obj2 = this.h;
        obj2.getClass();
        wa2.f(3, obj2);
        Object objD = ((pd0) obj2).d(obj, he0Var, Integer.valueOf(iJ | i));
        el1 el1VarR = he0Var.r();
        if (el1VarR != null) {
            el1VarR.d = new sq((byte) 0, i, this, obj);
        }
        return objD;
    }

    public final Object i(final Object obj, final Boolean bool, final Object obj2, final Object obj3, final Object obj4, he0 he0Var, final int i) {
        he0Var.X(this.f);
        m(he0Var);
        int iJ = he0Var.f(this) ? tm0.j(2, 6) : tm0.j(1, 6);
        Object obj5 = this.h;
        obj5.getClass();
        wa2.f(8, obj5);
        Object objB = ((ud0) obj5).b(obj, bool, obj2, obj3, obj4, he0Var, Integer.valueOf(i | iJ));
        el1 el1VarR = he0Var.r();
        if (el1VarR != null) {
            el1VarR.d = new od0() { // from class: rq
                @Override // defpackage.od0
                public final Object g(Object obj6, Object obj7) {
                    ((Integer) obj7).getClass();
                    this.f.i(obj, bool, obj2, obj3, obj4, (he0) obj6, ib1.v(i) | 1);
                    return nc2.a;
                }
            };
        }
        return objB;
    }

    public final Object j(Object obj, Object obj2, he0 he0Var, int i) {
        he0Var.X(this.f);
        m(he0Var);
        int iJ = he0Var.f(this) ? tm0.j(2, 2) : tm0.j(1, 2);
        Object obj3 = this.h;
        obj3.getClass();
        wa2.f(4, obj3);
        Object objO = ((qd0) obj3).o(obj, obj2, he0Var, Integer.valueOf(iJ | i));
        el1 el1VarR = he0Var.r();
        if (el1VarR != null) {
            el1VarR.d = new x8(this, obj, obj2, i);
        }
        return objO;
    }

    @Override // defpackage.rd0
    public final /* bridge */ /* synthetic */ Object l(Object obj, Object obj2, Object obj3, Object obj4, Object obj5) {
        return e((ch) obj, obj2, obj3, (he0) obj4, ((Number) obj5).intValue());
    }

    public final void m(he0 he0Var) {
        el1 el1VarX;
        if (!this.g || (el1VarX = he0Var.x()) == null) {
            return;
        }
        el1VarX.b |= 1;
        el1 el1Var = this.i;
        if (el1Var == null || !el1Var.a() || el1Var == el1VarX || sm.d(el1Var.c, el1VarX.c)) {
            this.i = el1VarX;
            return;
        }
        ArrayList arrayList = this.j;
        if (arrayList == null) {
            ArrayList arrayList2 = new ArrayList();
            this.j = arrayList2;
            arrayList2.add(el1VarX);
            return;
        }
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            el1 el1Var2 = (el1) arrayList.get(i);
            if (el1Var2 == null || !el1Var2.a() || el1Var2 == el1VarX || sm.d(el1Var2.c, el1VarX.c)) {
                arrayList.set(i, el1VarX);
                return;
            }
        }
        arrayList.add(el1VarX);
    }

    @Override // defpackage.qd0
    public final /* bridge */ /* synthetic */ Object o(Object obj, Object obj2, Object obj3, Object obj4) {
        return j(obj, obj2, (he0) obj3, ((Number) obj4).intValue());
    }
}
