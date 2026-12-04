package defpackage;

import java.util.concurrent.ThreadPoolExecutor;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class f50 extends tm0 {
    public final /* synthetic */ tm0 x;
    public final /* synthetic */ ThreadPoolExecutor y;

    public f50(tm0 tm0Var, ThreadPoolExecutor threadPoolExecutor) {
        this.x = tm0Var;
        this.y = threadPoolExecutor;
    }

    @Override // defpackage.tm0
    public final void J(Throwable th) {
        ThreadPoolExecutor threadPoolExecutor = this.y;
        try {
            this.x.J(th);
        } finally {
            threadPoolExecutor.shutdown();
        }
    }

    @Override // defpackage.tm0
    public final void K(a4 a4Var) {
        ThreadPoolExecutor threadPoolExecutor = this.y;
        try {
            this.x.K(a4Var);
        } finally {
            threadPoolExecutor.shutdown();
        }
    }
}
