package defpackage;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class k21 extends ly0 {
    public final cf1 i;
    public Object j;

    public k21(cf1 cf1Var, Object obj, Object obj2) {
        super(obj, obj2, (byte) 0);
        this.i = cf1Var;
        this.j = obj2;
    }

    @Override // defpackage.ly0, java.util.Map.Entry
    public final Object getValue() {
        return this.j;
    }

    @Override // defpackage.ly0, java.util.Map.Entry
    public final Object setValue(Object obj) {
        Object obj2 = this.j;
        this.j = obj;
        af1 af1Var = (af1) this.i.g;
        we1 we1Var = af1Var.i;
        Object obj3 = this.g;
        if (!we1Var.containsKey(obj3)) {
            return obj2;
        }
        boolean z = af1Var.h;
        if (!z) {
            we1Var.put(obj3, obj);
        } else {
            if (!z) {
                h81.b();
                return null;
            }
            fa2 fa2Var = af1Var.f[af1Var.g];
            Object obj4 = fa2Var.f[fa2Var.h];
            we1Var.put(obj3, obj);
            af1Var.c(obj4 != null ? obj4.hashCode() : 0, we1Var.g, obj4, 0);
        }
        af1Var.l = we1Var.i;
        return obj2;
    }
}
