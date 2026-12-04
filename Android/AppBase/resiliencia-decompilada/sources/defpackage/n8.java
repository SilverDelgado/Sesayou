package defpackage;

import android.os.Handler;
import android.os.Looper;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class n8 extends fq0 implements kd0 {
    public final /* synthetic */ byte g;
    public final /* synthetic */ di1 h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ n8(di1 di1Var, byte b) {
        super(1);
        this.g = b;
        this.h = di1Var;
    }

    @Override // defpackage.kd0
    public final Object k(Object obj) {
        byte b = this.g;
        nc2 nc2Var = nc2.a;
        di1 di1Var = this.h;
        switch (b) {
            case 0:
                lq0 lq0VarK = ((lq0) obj).k();
                lq0VarK.getClass();
                di1Var.q(lq0VarK);
                break;
            case 1:
                fm0 fm0Var = (fm0) obj;
                long j = fm0Var.a;
                di1Var.m10setPopupContentSizefhxjrPA(fm0Var);
                di1Var.r();
                break;
            default:
                zc0 zc0Var = (zc0) obj;
                Handler handler = di1Var.getHandler();
                if ((handler != null ? handler.getLooper() : null) != Looper.myLooper()) {
                    Handler handler2 = di1Var.getHandler();
                    if (handler2 != null) {
                        handler2.post(new l4(zc0Var, (byte) 3));
                    }
                } else {
                    zc0Var.a();
                }
                break;
        }
        return nc2Var;
    }
}
