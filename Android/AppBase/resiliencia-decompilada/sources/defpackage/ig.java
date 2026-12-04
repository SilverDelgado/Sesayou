package defpackage;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class ig extends o01 {
    public b82 t;
    public final /* synthetic */ jg u;

    public ig(jg jgVar) {
        this.u = jgVar;
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public final void E0() {
        h hVar = new h((Object) this, (Object) this.u, (byte) 1);
        dr0 dr0VarQ = to1.Q(this);
        int i = dr0VarQ.g;
        tl1 rectManager = ((b5) gr0.a(dr0VarQ)).getRectManager();
        c82 c82Var = rectManager.c;
        c82Var.getClass();
        d21 d21Var = c82Var.a;
        b82 b82Var = new b82(c82Var, i, this, hVar);
        Object objB = d21Var.b(i);
        if (objB == null) {
            d21Var.h(i, b82Var);
            objB = b82Var;
        }
        b82 b82Var2 = (b82) objB;
        if (b82Var2 != b82Var) {
            while (true) {
                b82 b82Var3 = b82Var2.d;
                if (b82Var3 == null) {
                    break;
                } else {
                    b82Var2 = b82Var3;
                }
            }
            b82Var2.d = b82Var;
        }
        if (to1.Q(this.f).l) {
            rectManager.b.e(i, true);
        }
        rectManager.e = true;
        rectManager.i();
        this.t = b82Var;
    }

    @Override // defpackage.o01
    public final void w0() {
        jg jgVar = this.u;
        jgVar.a = this;
        if (jgVar.b != null) {
            E0();
        }
    }

    @Override // defpackage.o01
    public final void x0() {
        jg jgVar = this.u;
        if (jgVar.a == this) {
            jgVar.a = null;
        }
        b82 b82Var = this.t;
        if (b82Var != null) {
            b82Var.b();
        }
        this.t = null;
    }
}
