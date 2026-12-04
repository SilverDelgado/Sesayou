package defpackage;

import android.net.http.X509TrustManagerExtensions;
import android.os.Build;
import android.security.NetworkSecurityPolicy;
import java.util.ArrayList;
import java.util.List;
import javax.net.ssl.SSLSocket;
import javax.net.ssl.X509TrustManager;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class x3 extends uf1 {
    public static final boolean d;
    public final ArrayList c;

    static {
        d = sw0.t() && Build.VERSION.SDK_INT >= 29;
    }

    public x3() {
        int i = 0;
        ArrayList arrayListJ0 = kf.j0(new sy1[]{(!sw0.t() || Build.VERSION.SDK_INT < 29) ? null : new y3(), new kz(h9.f), new kz(bu.a), new kz(bj.a)});
        ArrayList arrayList = new ArrayList();
        int size = arrayListJ0.size();
        while (i < size) {
            Object obj = arrayListJ0.get(i);
            i++;
            if (((sy1) obj).b()) {
                arrayList.add(obj);
            }
        }
        this.c = arrayList;
    }

    @Override // defpackage.uf1
    public final to1 b(X509TrustManager x509TrustManager) {
        X509TrustManagerExtensions x509TrustManagerExtensions;
        try {
            x509TrustManagerExtensions = new X509TrustManagerExtensions(x509TrustManager);
        } catch (IllegalArgumentException unused) {
            x509TrustManagerExtensions = null;
        }
        h4 h4Var = x509TrustManagerExtensions != null ? new h4(x509TrustManager, x509TrustManagerExtensions) : null;
        return h4Var != null ? h4Var : new ah(c(x509TrustManager));
    }

    @Override // defpackage.uf1
    public final void d(SSLSocket sSLSocket, String str, List list) {
        Object obj;
        ArrayList arrayList = this.c;
        int size = arrayList.size();
        int i = 0;
        do {
            if (i >= size) {
                obj = null;
                break;
            } else {
                obj = arrayList.get(i);
                i++;
            }
        } while (!((sy1) obj).c(sSLSocket));
        sy1 sy1Var = (sy1) obj;
        if (sy1Var != null) {
            sy1Var.d(sSLSocket, str, list);
        }
    }

    @Override // defpackage.uf1
    public final String f(SSLSocket sSLSocket) {
        Object obj;
        ArrayList arrayList = this.c;
        int size = arrayList.size();
        int i = 0;
        do {
            if (i >= size) {
                obj = null;
                break;
            }
            obj = arrayList.get(i);
            i++;
        } while (!((sy1) obj).c(sSLSocket));
        sy1 sy1Var = (sy1) obj;
        if (sy1Var != null) {
            return sy1Var.a(sSLSocket);
        }
        return null;
    }

    @Override // defpackage.uf1
    public final boolean h(String str) {
        str.getClass();
        return NetworkSecurityPolicy.getInstance().isCleartextTrafficPermitted(str);
    }
}
