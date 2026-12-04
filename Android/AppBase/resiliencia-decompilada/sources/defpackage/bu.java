package defpackage;

import java.util.List;
import javax.net.ssl.SSLSocket;
import org.conscrypt.Conscrypt;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class bu implements sy1 {
    public static final au a = new au();

    @Override // defpackage.sy1
    public final String a(SSLSocket sSLSocket) {
        if (c(sSLSocket)) {
            return Conscrypt.getApplicationProtocol(sSLSocket);
        }
        return null;
    }

    @Override // defpackage.sy1
    public final boolean b() {
        boolean z = zt.d;
        return zt.d;
    }

    @Override // defpackage.sy1
    public final boolean c(SSLSocket sSLSocket) {
        return Conscrypt.isConscrypt(sSLSocket);
    }

    @Override // defpackage.sy1
    public final void d(SSLSocket sSLSocket, String str, List list) {
        if (c(sSLSocket)) {
            Conscrypt.setUseSessionTickets(sSLSocket, true);
            uf1 uf1Var = uf1.a;
            Conscrypt.setApplicationProtocols(sSLSocket, (String[]) sw0.i(list).toArray(new String[0]));
        }
    }
}
