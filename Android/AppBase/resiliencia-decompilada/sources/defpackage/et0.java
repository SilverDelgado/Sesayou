package defpackage;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class et0 {
    public final d21 a;
    public final bt0 b;
    public final js0 c;
    public final long d;
    public final /* synthetic */ js0 e;
    public final /* synthetic */ int f;
    public final /* synthetic */ int g;
    public final /* synthetic */ nh h;
    public final /* synthetic */ int i;
    public final /* synthetic */ int j;
    public final /* synthetic */ long k;
    public final /* synthetic */ mt0 l;

    public et0(long j, bt0 bt0Var, js0 js0Var, int i, int i2, nh nhVar, int i3, int i4, long j2, mt0 mt0Var) {
        this.e = js0Var;
        this.f = i;
        this.g = i2;
        this.h = nhVar;
        this.i = i3;
        this.j = i4;
        this.k = j2;
        this.l = mt0Var;
        d21 d21Var = wl0.a;
        this.a = new d21();
        this.b = bt0Var;
        this.c = js0Var;
        this.d = eu.b(du.h(j), Integer.MAX_VALUE, 5);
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
    public final ht0 a(int i, long j) {
        List list;
        bt0 bt0Var = this.b;
        Object objD = bt0Var.d(i);
        bt0Var.b(i);
        d21 d21Var = this.a;
        List list2 = (List) d21Var.b(i);
        if (list2 != null) {
            list = list2;
        } else {
            js0 js0Var = this.c;
            bt0 bt0Var2 = js0Var.h;
            d21 d21Var2 = js0Var.i;
            List listG = (List) d21Var2.b(i);
            if (listG == null) {
                Object objD2 = bt0Var2.d(i);
                bt0Var2.b(i);
                listG = js0Var.g.G(js0Var.f.a(i, objD2, null), objD2);
                d21Var2.h(i, listG);
            }
            int size = listG.size();
            ArrayList arrayList = new ArrayList(size);
            for (int i2 = 0; i2 < size; i2++) {
                arrayList.add(((xy0) listG.get(i2)).e(j));
            }
            d21Var.h(i, arrayList);
            list = arrayList;
        }
        return new ht0(i, list, this.h, this.e.g.getLayoutDirection(), this.i, this.j, i != this.f + (-1) ? this.g : 0, this.k, objD, null, this.l.n, j);
    }
}
