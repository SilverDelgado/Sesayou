package defpackage;

import java.util.concurrent.Executor;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class pe implements Executor {
    public final /* synthetic */ byte f;

    public /* synthetic */ pe(byte b) {
        this.f = b;
    }

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        switch (this.f) {
            case 0:
                qe.q().a.b.execute(runnable);
                break;
            default:
                runnable.run();
                break;
        }
    }
}
