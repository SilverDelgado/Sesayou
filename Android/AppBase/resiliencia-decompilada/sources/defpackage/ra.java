package defpackage;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class ra extends fq0 implements pd0 {
    public final /* synthetic */ py1 g;
    public final /* synthetic */ Object h;
    public final /* synthetic */ db i;
    public final /* synthetic */ uq j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ra(py1 py1Var, Object obj, db dbVar, uq uqVar) {
        super(3);
        this.g = py1Var;
        this.h = obj;
        this.i = dbVar;
        this.j = uqVar;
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
    @Override // defpackage.pd0
    public final Object d(Object obj, Object obj2, Object obj3) {
        hb hbVar = (hb) obj;
        he0 he0Var = (he0) obj2;
        int iIntValue = ((Number) obj3).intValue();
        if ((iIntValue & 6) == 0) {
            iIntValue |= (iIntValue & 8) == 0 ? he0Var.f(hbVar) : he0Var.h(hbVar) ? 4 : 2;
        }
        if (he0Var.O(iIntValue & 1, (iIntValue & 19) != 18)) {
            py1 py1Var = this.g;
            boolean zF = he0Var.f(py1Var);
            Object obj4 = this.h;
            boolean zH = zF | he0Var.h(obj4);
            db dbVar = this.i;
            boolean zH2 = zH | he0Var.h(dbVar);
            Object objL = he0Var.L();
            wg wgVar = fs.a;
            if (zH2 || objL == wgVar) {
                objL = new qa(py1Var, obj4, dbVar, (byte) 0);
                he0Var.g0(objL);
            }
            qk.c(hbVar, (kd0) objL, he0Var);
            x21 x21Var = dbVar.d;
            hbVar.getClass();
            x21Var.n(obj4, ((ib) hbVar).a);
            Object objL2 = he0Var.L();
            if (objL2 == wgVar) {
                objL2 = new xa();
                he0Var.g0(objL2);
            }
            this.j.o((xa) objL2, obj4, he0Var, 0);
        } else {
            he0Var.R();
        }
        return nc2.a;
    }
}
