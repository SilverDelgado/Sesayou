package defpackage;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class c12 extends t01 {
    public final l20 a;

    public c12(l20 l20Var) {
        this.a = l20Var;
    }

    @Override // defpackage.t01
    public final o01 d() {
        return new d12(tm0.w, this.a);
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
        if (!(obj instanceof c12)) {
            return false;
        }
        c12 c12Var = (c12) obj;
        j8 j8Var = tm0.w;
        return j8Var.equals(j8Var) && sm.d(this.a, c12Var.a);
    }

    @Override // defpackage.t01
    public final void f(o01 o01Var) {
        d12 d12Var = (d12) o01Var;
        j8 j8Var = tm0.w;
        if (!sm.d(d12Var.u, j8Var)) {
            d12Var.u = j8Var;
            if (d12Var.v) {
                d12Var.G0();
            }
        }
        d12Var.t = this.a;
    }

    public final int hashCode() {
        int iG = hz1.g(1022 * 31, 31, false);
        l20 l20Var = this.a;
        return iG + (l20Var != null ? l20Var.hashCode() : 0);
    }

    public final String toString() {
        return "StylusHoverIconModifierElement(icon=" + tm0.w + ", overrideDescendants=false, touchBoundsExpansion=" + this.a + ')';
    }
}
