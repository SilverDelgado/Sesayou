package defpackage;

import android.os.Build;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class e62 implements kd0 {
    public final /* synthetic */ byte f;
    public final /* synthetic */ yz g;
    public final /* synthetic */ d31 h;

    public /* synthetic */ e62(yz yzVar, d31 d31Var, byte b) {
        this.f = b;
        this.g = yzVar;
        this.h = d31Var;
    }

    @Override // defpackage.kd0
    public final Object k(Object obj) {
        byte b = this.f;
        d31 d31Var = this.h;
        yz yzVar = this.g;
        switch (b) {
            case 0:
                jc jcVar = new jc((zc0) obj, (byte) 1);
                e62 e62Var = new e62(yzVar, d31Var, (byte) 1);
                if (ay0.a()) {
                    return ay0.a() ? new wx0(jcVar, e62Var, Build.VERSION.SDK_INT == 28 ? bg1.a : dg1.a) : m01.a;
                }
                throw new UnsupportedOperationException("Magnifier is only supported on API level 28 and higher.");
            default:
                k20 k20Var = (k20) obj;
                d31Var.setValue(new fm0((((long) yzVar.P(Float.intBitsToFloat((int) (k20Var.a & 4294967295L)))) & 4294967295L) | (((long) yzVar.P(Float.intBitsToFloat((int) (k20Var.a >> 32)))) << 32)));
                return nc2.a;
        }
    }
}
