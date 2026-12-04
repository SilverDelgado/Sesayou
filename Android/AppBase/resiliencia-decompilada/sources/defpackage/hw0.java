package defpackage;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public class hw0 extends ef2 {
    public static final iz c = new iz((byte) 2);
    public final ez1 b = new ez1(0);

    @Override // defpackage.ef2
    public final void d() {
        ez1 ez1Var = this.b;
        if (ez1Var.f() > 0) {
            ez1Var.g(0).getClass();
            h81.m();
            return;
        }
        int i = ez1Var.i;
        Object[] objArr = ez1Var.h;
        for (int i2 = 0; i2 < i; i2++) {
            objArr[i2] = null;
        }
        ez1Var.i = 0;
        ez1Var.f = false;
    }
}
