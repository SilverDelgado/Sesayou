package defpackage;

import android.os.Handler;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class bn1 implements Runnable {
    public final /* synthetic */ byte f = 0;
    public Object g;
    public Object h;
    public Object i;

    public bn1(zl zlVar, so1 so1Var, i iVar) {
        this.g = zlVar;
        this.h = so1Var;
        this.i = iVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Object objCall;
        switch (this.f) {
            case 0:
                try {
                    objCall = ((la0) this.g).call();
                } catch (Exception unused) {
                    objCall = null;
                }
                ((Handler) this.i).post(new i2((ma0) this.h, objCall, (byte) 10, false));
                break;
            default:
                zl zlVar = (zl) this.g;
                try {
                    wa2.C(zlVar.j.F(o3.F), new m7((so1) this.h, zlVar, (i) this.i, null, (byte) 5));
                } catch (Throwable th) {
                    zlVar.m(th);
                }
                break;
        }
    }

    public /* synthetic */ bn1() {
    }
}
