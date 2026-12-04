package defpackage;

import android.content.Context;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class rj1 implements Runnable {
    public final /* synthetic */ byte f;
    public final /* synthetic */ Context g;

    public /* synthetic */ rj1(Context context, byte b) {
        this.f = b;
        this.g = context;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.f;
        byte b2 = 1;
        Context context = this.g;
        switch (b) {
            case 0:
                new ThreadPoolExecutor(0, 1, 0L, TimeUnit.MILLISECONDS, new LinkedBlockingQueue()).execute(new rj1(context, b2));
                break;
            default:
                p5.d0(context, new pe(b2), p5.e, false);
                break;
        }
    }
}
