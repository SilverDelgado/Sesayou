package defpackage;

import java.util.List;
import javax.net.ssl.SSLSocket;
import org.bouncycastle.jsse.BCSSLParameters;
import org.bouncycastle.jsse.BCSSLSocket;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class bj implements sy1 {
    public static final aj a = new aj();

    @Override // defpackage.sy1
    public final String a(SSLSocket sSLSocket) {
        String applicationProtocol = ((BCSSLSocket) sSLSocket).getApplicationProtocol();
        if (applicationProtocol == null ? true : applicationProtocol.equals("")) {
            return null;
        }
        return applicationProtocol;
    }

    @Override // defpackage.sy1
    public final boolean b() {
        boolean z = zi.d;
        return zi.d;
    }

    @Override // defpackage.sy1
    public final boolean c(SSLSocket sSLSocket) {
        return false;
    }

    @Override // defpackage.sy1
    public final void d(SSLSocket sSLSocket, String str, List list) {
        if (c(sSLSocket)) {
            BCSSLSocket bCSSLSocket = (BCSSLSocket) sSLSocket;
            BCSSLParameters parameters = bCSSLSocket.getParameters();
            uf1 uf1Var = uf1.a;
            parameters.setApplicationProtocols((String[]) sw0.i(list).toArray(new String[0]));
            bCSSLSocket.setParameters(parameters);
        }
    }
}
