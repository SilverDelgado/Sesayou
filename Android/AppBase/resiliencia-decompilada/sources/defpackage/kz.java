package defpackage;

import java.util.List;
import javax.net.ssl.SSLSocket;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class kz implements sy1 {
    public final jz a;
    public sy1 b;

    public kz(jz jzVar) {
        this.a = jzVar;
    }

    @Override // defpackage.sy1
    public final String a(SSLSocket sSLSocket) {
        sy1 sy1VarE = e(sSLSocket);
        if (sy1VarE != null) {
            return sy1VarE.a(sSLSocket);
        }
        return null;
    }

    @Override // defpackage.sy1
    public final boolean b() {
        return true;
    }

    @Override // defpackage.sy1
    public final boolean c(SSLSocket sSLSocket) {
        return this.a.c(sSLSocket);
    }

    @Override // defpackage.sy1
    public final void d(SSLSocket sSLSocket, String str, List list) {
        sy1 sy1VarE = e(sSLSocket);
        if (sy1VarE != null) {
            sy1VarE.d(sSLSocket, str, list);
        }
    }

    public final synchronized sy1 e(SSLSocket sSLSocket) {
        try {
            if (this.b == null && this.a.c(sSLSocket)) {
                this.b = this.a.e(sSLSocket);
            }
        } catch (Throwable th) {
            throw th;
        }
        return this.b;
    }
}
