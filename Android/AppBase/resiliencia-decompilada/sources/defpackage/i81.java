package defpackage;

import java.net.ProxySelector;
import java.security.KeyStoreException;
import java.security.NoSuchAlgorithmException;
import java.util.Iterator;
import java.util.List;
import javax.net.SocketFactory;
import javax.net.ssl.SSLSocketFactory;
import javax.net.ssl.X509TrustManager;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class i81 implements Cloneable {
    public static final List q = cd2.j(zj1.j, zj1.h);
    public static final List r = cd2.j(ot.e, ot.f);
    public final a4 f;
    public final p1 g;
    public final List h;
    public final List i;
    public final ProxySelector j;
    public final SocketFactory k;
    public final SSLSocketFactory l;
    public final List m;
    public final List n;
    public final rm o;
    public final gh1 p;

    public i81(es0 es0Var) throws NoSuchAlgorithmException, KeyStoreException {
        X509TrustManager x509TrustManagerM;
        SSLSocketFactory sSLSocketFactoryL;
        to1 to1VarB;
        this.f = (a4) es0Var.c;
        this.g = (p1) es0Var.d;
        this.h = cd2.s(es0Var.a);
        this.i = cd2.s(es0Var.b);
        ProxySelector proxySelector = ProxySelector.getDefault();
        this.j = proxySelector == null ? h71.a : proxySelector;
        this.k = (SocketFactory) es0Var.f;
        List list = es0Var.g;
        this.m = list;
        this.n = es0Var.h;
        this.p = new gh1((byte) 3);
        if (list != null && list.isEmpty()) {
            this.l = null;
            this.o = rm.c;
            x509TrustManagerM = null;
            sSLSocketFactoryL = null;
            to1VarB = null;
            break;
        }
        Iterator it = list.iterator();
        while (true) {
            if (!it.hasNext()) {
                this.l = null;
                this.o = rm.c;
                x509TrustManagerM = null;
                sSLSocketFactoryL = null;
                to1VarB = null;
                break;
            }
            if (((ot) it.next()).a) {
                uf1 uf1Var = uf1.a;
                x509TrustManagerM = uf1.a.m();
                sSLSocketFactoryL = uf1.a.l(x509TrustManagerM);
                this.l = sSLSocketFactoryL;
                to1VarB = uf1.a.b(x509TrustManagerM);
                rm rmVar = (rm) es0Var.i;
                this.o = sm.d(rmVar.b, to1VarB) ? rmVar : new rm(rmVar.a, to1VarB);
                break;
            }
        }
        List list2 = this.i;
        List list3 = this.h;
        list3.getClass();
        if (list3.contains(null)) {
            h81.g(list3, "Null interceptor: ");
            throw null;
        }
        list2.getClass();
        if (list2.contains(null)) {
            h81.g(list2, "Null network interceptor: ");
            throw null;
        }
        List list4 = this.m;
        if (list4 == null || !list4.isEmpty()) {
            Iterator it2 = list4.iterator();
            while (it2.hasNext()) {
                if (((ot) it2.next()).a) {
                    if (sSLSocketFactoryL == null) {
                        dk.t("sslSocketFactory == null");
                        throw null;
                    }
                    if (to1VarB == null) {
                        dk.t("certificateChainCleaner == null");
                        throw null;
                    }
                    if (x509TrustManagerM != null) {
                        return;
                    }
                    dk.t("x509TrustManager == null");
                    throw null;
                }
            }
        }
        if (sSLSocketFactoryL != null) {
            dk.t("Check failed.");
            throw null;
        }
        if (to1VarB != null) {
            dk.t("Check failed.");
            throw null;
        }
        if (x509TrustManagerM != null) {
            dk.t("Check failed.");
            throw null;
        }
        if (sm.d(this.o, rm.c)) {
            return;
        }
        dk.t("Check failed.");
        throw null;
    }

    public final Object clone() {
        return super.clone();
    }
}
