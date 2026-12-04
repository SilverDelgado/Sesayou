package defpackage;

import java.net.ProxySelector;
import java.util.List;
import java.util.Objects;
import javax.net.SocketFactory;
import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.SSLSocketFactory;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class g3 {
    public final SocketFactory a;
    public final SSLSocketFactory b;
    public final HostnameVerifier c;
    public final rm d;
    public final ProxySelector e;
    public final ii0 f;
    public final List g;
    public final List h;

    public g3(String str, int i, SocketFactory socketFactory, SSLSocketFactory sSLSocketFactory, HostnameVerifier hostnameVerifier, rm rmVar, List list, List list2, ProxySelector proxySelector) {
        str.getClass();
        list.getClass();
        list2.getClass();
        proxySelector.getClass();
        this.a = socketFactory;
        this.b = sSLSocketFactory;
        this.c = hostnameVerifier;
        this.d = rmVar;
        this.e = proxySelector;
        hi0 hi0Var = new hi0();
        String str2 = sSLSocketFactory != null ? "https" : "http";
        if (str2.equalsIgnoreCase("http")) {
            hi0Var.a = "http";
        } else {
            if (!str2.equalsIgnoreCase("https")) {
                dk.i("unexpected scheme: ".concat(str2));
                throw null;
            }
            hi0Var.a = "https";
        }
        String strU = to1.U(wg.l(str, 0, 0, 7));
        if (strU == null) {
            dk.i("unexpected host: ".concat(str));
            throw null;
        }
        hi0Var.d = strU;
        if (1 > i || i >= 65536) {
            dk.e(hz1.k("unexpected port: ", i));
            throw null;
        }
        hi0Var.e = i;
        this.f = hi0Var.a();
        this.g = cd2.s(list);
        this.h = cd2.s(list2);
    }

    public final boolean a(g3 g3Var) {
        o3 o3Var = o3.t;
        return this.g.equals(g3Var.g) && this.h.equals(g3Var.h) && sm.d(this.e, g3Var.e) && sm.d(this.b, g3Var.b) && sm.d(this.c, g3Var.c) && sm.d(this.d, g3Var.d) && this.f.e == g3Var.f.e;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof g3)) {
            return false;
        }
        g3 g3Var = (g3) obj;
        return this.f.equals(g3Var.f) && a(g3Var);
    }

    public final int hashCode() {
        return Objects.hashCode(this.d) + ((Objects.hashCode(this.c) + ((Objects.hashCode(this.b) + ((this.e.hashCode() + ((this.h.hashCode() + ((this.g.hashCode() + ((o3.t.hashCode() + ((o3.J.hashCode() + hz1.f(527, 31, this.f.i)) * 31)) * 31)) * 31)) * 31)) * 961)) * 31)) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Address{");
        ii0 ii0Var = this.f;
        sb.append(ii0Var.d);
        sb.append(':');
        sb.append(ii0Var.e);
        sb.append(", ");
        sb.append("proxySelector=" + this.e);
        sb.append('}');
        return sb.toString();
    }
}
