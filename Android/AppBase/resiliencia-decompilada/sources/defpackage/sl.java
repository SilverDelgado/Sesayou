package defpackage;

import android.os.Trace;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class sl implements Runnable {
    public final /* synthetic */ byte f = 1;

    public /* synthetic */ sl() {
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f) {
            case 0:
                return;
            default:
                try {
                    int i = a92.a;
                    Trace.beginSection("EmojiCompat.EmojiCompatInitializer.run");
                    if (d50.d()) {
                        d50.a().e();
                        break;
                    }
                    return;
                } finally {
                    int i2 = a92.a;
                    Trace.endSection();
                }
        }
    }

    public sl(gh1 gh1Var, int i) {
    }

    private final void a() {
    }
}
