package defpackage;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class nd1 implements nk1, sh1 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ nd1(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // defpackage.nk1
    public final kp1 b() {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                return ((rd1) obj).b;
            default:
                return ((zh1) obj).b;
        }
    }

    @Override // defpackage.sh1
    public final Object d(String str, kd0 kd0Var, hv hvVar) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                return ((rd1) obj).d(str, kd0Var, hvVar);
            default:
                return ((zh1) obj).d(str, kd0Var, hvVar);
        }
    }
}
