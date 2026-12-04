package defpackage;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
final class gc1 extends t01 {
    public final fc1 a;
    public final ii b;

    public gc1(fc1 fc1Var, ii iiVar) {
        this.a = fc1Var;
        this.b = iiVar;
    }

    @Override // defpackage.t01
    public final o01 d() {
        ph phVar = o3.k;
        hc1 hc1Var = new hc1();
        hc1Var.t = this.a;
        hc1Var.u = true;
        hc1Var.v = phVar;
        hc1Var.w = qu.a;
        hc1Var.x = 1.0f;
        hc1Var.y = this.b;
        return hc1Var;
    }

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
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof gc1)) {
            return false;
        }
        gc1 gc1Var = (gc1) obj;
        if (!sm.d(this.a, gc1Var.a)) {
            return false;
        }
        ph phVar = o3.k;
        return phVar.equals(phVar) && Float.compare(1.0f, 1.0f) == 0 && sm.d(this.b, gc1Var.b);
    }

    @Override // defpackage.t01
    public final void f(o01 o01Var) {
        hc1 hc1Var = (hc1) o01Var;
        boolean z = hc1Var.u;
        fc1 fc1Var = this.a;
        boolean z2 = (z && hx1.a(hc1Var.t.d(), fc1Var.d())) ? false : true;
        hc1Var.t = fc1Var;
        hc1Var.u = true;
        hc1Var.v = o3.k;
        hc1Var.w = qu.a;
        hc1Var.x = 1.0f;
        hc1Var.y = this.b;
        if (z2) {
            tm0.D(hc1Var);
        }
        d91.B(hc1Var);
    }

    public final int hashCode() {
        int iB = hz1.b(1.0f, (qu.a.hashCode() + ((Float.hashCode(0.0f) + (Float.hashCode(0.0f) * 31) + hz1.g(this.a.hashCode() * 31, 31, true)) * 31)) * 31, 31);
        ii iiVar = this.b;
        return iB + (iiVar == null ? 0 : iiVar.hashCode());
    }

    public final String toString() {
        return "PainterElement(painter=" + this.a + ", sizeToIntrinsics=true, alignment=" + o3.k + ", contentScale=" + qu.a + ", alpha=1.0, colorFilter=" + this.b + ')';
    }
}
