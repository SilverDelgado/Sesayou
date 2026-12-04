package defpackage;

import android.os.Looper;
import android.view.Choreographer;
import java.util.Random;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class y9 extends ThreadLocal {
    public final /* synthetic */ byte a;

    public /* synthetic */ y9(byte b) {
        this.a = b;
    }

    @Override // java.lang.ThreadLocal
    public final Object initialValue() {
        switch (this.a) {
            case 0:
                Choreographer choreographer = Choreographer.getInstance();
                Looper looperMyLooper = Looper.myLooper();
                if (looperMyLooper != null) {
                    aa aaVar = new aa(choreographer, qk.x(looperMyLooper));
                    return d91.M(aaVar, aaVar.q);
                }
                dk.t("no Looper on this thread");
                return null;
            default:
                return new Random();
        }
    }
}
