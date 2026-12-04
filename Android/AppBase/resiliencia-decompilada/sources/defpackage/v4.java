package defpackage;

import android.os.Handler;
import android.os.Looper;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class v4 extends fq0 implements kd0 {
    public final /* synthetic */ byte g;
    public final /* synthetic */ b5 h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ v4(b5 b5Var, byte b) {
        super(1);
        this.g = b;
        this.h = b5Var;
    }

    @Override // defpackage.kd0
    public final Object k(Object obj) {
        byte b = this.g;
        nc2 nc2Var = nc2.a;
        b5 b5Var = this.h;
        switch (b) {
            case 0:
                ((m90) b5Var.getFocusOwner()).g(((c90) obj).a, false);
                return nc2Var;
            case 1:
                zc0 zc0Var = (zc0) obj;
                b5Var.getUncaughtExceptionHandler$ui();
                Handler handler = b5Var.getHandler();
                if ((handler != null ? handler.getLooper() : null) == Looper.myLooper()) {
                    zc0Var.a();
                } else {
                    Handler handler2 = b5Var.getHandler();
                    if (handler2 != null) {
                        handler2.post(new l4(zc0Var, (byte) 1));
                    }
                }
                return nc2Var;
            default:
                return new i8(b5Var, b5Var.getTextInputService(), (rw) obj);
        }
    }
}
