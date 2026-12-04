package defpackage;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class xe1 extends ye1 implements vs {
    public static final xe1 i = new xe1(ea2.e, 0);

    public final xe1 b(ak1 ak1Var, kd2 kd2Var) {
        gs gsVarU = this.f.u(ak1Var.hashCode(), 0, ak1Var, kd2Var);
        return gsVarU == null ? this : new xe1((ea2) gsVarU.b, this.g + (gsVarU.a ? 1 : 0));
    }

    @Override // defpackage.ye1, java.util.Map
    public final /* bridge */ boolean containsKey(Object obj) {
        if (obj instanceof ak1) {
            return super.containsKey((ak1) obj);
        }
        return false;
    }

    @Override // defpackage.ye1, java.util.Map
    public final /* bridge */ boolean containsValue(Object obj) {
        if (obj instanceof kd2) {
            return super.containsValue((kd2) obj);
        }
        return false;
    }

    @Override // defpackage.ye1, java.util.Map
    public final /* bridge */ Object get(Object obj) {
        if (obj instanceof ak1) {
            return (kd2) super.get((ak1) obj);
        }
        return null;
    }

    @Override // java.util.Map
    public final /* bridge */ Object getOrDefault(Object obj, Object obj2) {
        return !(obj instanceof ak1) ? obj2 : (kd2) super.getOrDefault((ak1) obj, (kd2) obj2);
    }
}
