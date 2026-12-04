package defpackage;

import android.os.Handler;
import android.os.Looper;
import android.view.ActionMode;
import android.view.View;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class i9 implements kd0 {
    public final /* synthetic */ byte f;
    public final /* synthetic */ q9 g;

    public /* synthetic */ i9(q9 q9Var, byte b) {
        this.f = b;
        this.g = q9Var;
    }

    @Override // defpackage.kd0
    public final Object k(Object obj) {
        byte b = this.f;
        byte b2 = 2;
        nc2 nc2Var = nc2.a;
        q9 q9Var = this.g;
        switch (b) {
            case 0:
                zc0 zc0Var = (zc0) obj;
                View view = q9Var.a;
                Handler handler = view.getHandler();
                if ((handler != null ? handler.getLooper() : null) == Looper.myLooper()) {
                    zc0Var.a();
                } else {
                    Handler handler2 = view.getHandler();
                    if (handler2 != null) {
                        handler2.post(new l4(zc0Var, (byte) 2));
                    }
                }
                return nc2Var;
            case 1:
                ActionMode actionMode = q9Var.h;
                if (actionMode != null) {
                    actionMode.invalidate();
                }
                return nc2Var;
            case 2:
                ActionMode actionMode2 = q9Var.h;
                if (actionMode2 != null) {
                    actionMode2.invalidateContentRect();
                }
                return nc2Var;
            default:
                q9Var.e.d();
                return new g6(q9Var, b2);
        }
    }
}
