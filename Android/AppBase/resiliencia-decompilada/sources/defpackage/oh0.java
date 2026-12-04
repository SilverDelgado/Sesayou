package defpackage;

import java.io.IOException;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class oh0 implements zc0 {
    public final wh0 f;
    public final /* synthetic */ th0 g;

    public oh0(th0 th0Var, wh0 wh0Var) {
        this.g = th0Var;
        this.f = wh0Var;
    }

    @Override // defpackage.zc0
    public final Object a() {
        th0 th0Var = this.g;
        wh0 wh0Var = this.f;
        try {
            if (!wh0Var.b(true, this)) {
                throw new IOException("Required SETTINGS preface not received");
            }
            while (wh0Var.b(false, this)) {
            }
            th0Var.b(1, 9, null);
            cd2.c(wh0Var);
            return nc2.a;
        } catch (IOException e) {
            th0Var.b(2, 2, e);
        } catch (Throwable th) {
            th0Var.b(3, 3, null);
            cd2.c(wh0Var);
            throw th;
        }
    }
}
