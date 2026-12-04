package defpackage;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class fi0 extends gi0 {
    public final ol d;
    public final boolean e;

    public fi0(dn1 dn1Var, i81 i81Var, jv jvVar, ol olVar, boolean z) {
        super(dn1Var, i81Var, jvVar);
        this.d = olVar;
        this.e = z;
    }

    @Override // defpackage.gi0
    public final Object a(g81 g81Var, Object[] objArr) {
        ml mlVar = (ml) this.d.i(g81Var);
        gv gvVar = (gv) objArr[objArr.length - 1];
        try {
            try {
                if (!this.e) {
                    return p5.j(mlVar, gvVar);
                }
                try {
                    mlVar.getClass();
                    return p5.k(mlVar, gvVar);
                } catch (LinkageError e) {
                    throw e;
                } catch (ThreadDeath e2) {
                    throw e2;
                }
            } catch (LinkageError | ThreadDeath | VirtualMachineError e3) {
                throw e3;
            }
        } catch (Throwable th) {
            p5.Z(th, gvVar);
            return sw.f;
        }
    }
}
