package defpackage;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class ug0 implements jw1 {
    public static final ug0 b = new ug0(0);
    public static final ug0 c = new ug0(1);
    public final /* synthetic */ byte a;

    public /* synthetic */ ug0(byte b2) {
        this.a = b2;
    }

    @Override // defpackage.jw1
    public final za1 a(long j, mq0 mq0Var, yz yzVar) {
        switch (this.a) {
            case 0:
                float fP = yzVar.P(30.0f);
                return new xa1(new rl1(0.0f, -fP, Float.intBitsToFloat((int) (j >> 32)), Float.intBitsToFloat((int) (j & 4294967295L)) + fP));
            case 1:
                float fP2 = yzVar.P(30.0f);
                return new xa1(new rl1(-fP2, 0.0f, Float.intBitsToFloat((int) (j >> 32)) + fP2, Float.intBitsToFloat((int) (j & 4294967295L))));
            default:
                return new xa1(u71.d(0L, j));
        }
    }

    public String toString() {
        switch (this.a) {
            case 2:
                return "RectangleShape";
            default:
                return super.toString();
        }
    }
}
