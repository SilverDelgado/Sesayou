package defpackage;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class bt0 {
    public final mt0 a;
    public final zs0 b;
    public final vr0 c;
    public final e7 d;

    public bt0(mt0 mt0Var, zs0 zs0Var, vr0 vr0Var, e7 e7Var) {
        this.a = mt0Var;
        this.b = zs0Var;
        this.c = vr0Var;
        this.d = e7Var;
    }

    public final void a(final int i, Object obj, he0 he0Var, int i2) {
        int i3;
        Object obj2;
        he0 he0Var2;
        he0Var.X(-462424778);
        int i4 = (he0Var.d(i) ? 4 : 2) | i2 | (he0Var.h(obj) ? 32 : 16) | (he0Var.f(this) ? 256 : 128);
        if (he0Var.O(i4 & 1, (i4 & 147) != 146)) {
            i3 = i;
            obj2 = obj;
            he0Var2 = he0Var;
            yi.c(obj2, i3, this.a.r, tm0.R(-824725566, new od0() { // from class: at0
                @Override // defpackage.od0
                public final Object g(Object obj3, Object obj4) {
                    he0 he0Var3 = (he0) obj3;
                    int iIntValue = ((Integer) obj4).intValue();
                    if (he0Var3.O(iIntValue & 1, (iIntValue & 3) != 2)) {
                        bt0 bt0Var = this.f;
                        e7 e7Var = bt0Var.b.a;
                        int i5 = i;
                        mm0 mm0VarA = e7Var.a(i5);
                        ((uq) mm0VarA.c.h).o(bt0Var.c, Integer.valueOf(i5 - mm0VarA.a), he0Var3, 0);
                    } else {
                        he0Var3.R();
                    }
                    return nc2.a;
                }
            }, he0Var), he0Var2, ((i4 >> 3) & 14) | 3072 | ((i4 << 3) & 112));
        } else {
            i3 = i;
            obj2 = obj;
            he0Var2 = he0Var;
            he0Var2.R();
        }
        el1 el1VarR = he0Var2.r();
        if (el1VarR != null) {
            el1VarR.d = new hs0(this, i3, obj2, i2);
        }
    }

    public final Object b(int i) {
        zs0 zs0Var = this.b;
        zs0Var.getClass();
        mm0 mm0VarA = zs0Var.a.a(i);
        ((zj) mm0VarA.c.g).k(Integer.valueOf(i - mm0VarA.a));
        return null;
    }

    public final int c() {
        zs0 zs0Var = this.b;
        zs0Var.getClass();
        return zs0Var.a.b;
    }

    public final Object d(int i) {
        e7 e7Var = this.d;
        Object[] objArr = (Object[]) e7Var.d;
        int i2 = i - e7Var.b;
        Object obj = (i2 < 0 || i2 >= objArr.length) ? null : objArr[i2];
        if (obj != null) {
            return obj;
        }
        zs0 zs0Var = this.b;
        zs0Var.getClass();
        int i3 = zs0Var.a.a(i).a;
        return new py(i);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof bt0)) {
            return false;
        }
        return sm.d(this.b, ((bt0) obj).b);
    }

    public final int hashCode() {
        return this.b.hashCode();
    }
}
