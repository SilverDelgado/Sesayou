package defpackage;

import javax.net.ssl.SSLSocket;
import org.conscrypt.Conscrypt;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class au implements jz {
    @Override // defpackage.jz
    public final boolean c(SSLSocket sSLSocket) {
        return zt.d && Conscrypt.isConscrypt(sSLSocket);
    }

    @Override // defpackage.jz
    public final sy1 e(SSLSocket sSLSocket) {
        return new bu();
    }
}
