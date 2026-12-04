package defpackage;

import android.net.http.X509TrustManagerExtensions;
import android.os.Build;
import android.security.NetworkSecurityPolicy;
import java.io.IOException;
import java.lang.reflect.Method;
import java.net.InetSocketAddress;
import java.net.Socket;
import java.security.cert.X509Certificate;
import java.util.ArrayList;
import java.util.List;
import javax.net.ssl.SSLSocket;
import javax.net.ssl.X509TrustManager;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class e8 extends uf1 {
    public static final boolean e;
    public final ArrayList c;
    public final go d;

    static {
        boolean z = false;
        if (sw0.t() && Build.VERSION.SDK_INT < 30) {
            z = true;
        }
        e = z;
    }

    public e8() throws NoSuchMethodException {
        qz1 qz1Var;
        Method method;
        Method method2;
        Method method3 = null;
        try {
            Class<?> cls = Class.forName("com.android.org.conscrypt.OpenSSLSocketImpl");
            Class.forName("com.android.org.conscrypt.OpenSSLSocketFactoryImpl");
            Class.forName("com.android.org.conscrypt.SSLParametersImpl");
            qz1Var = new qz1(cls);
        } catch (Exception e2) {
            uf1.a.getClass();
            uf1.i("unable to load android socket classes", 5, e2);
            qz1Var = null;
        }
        int i = 0;
        ArrayList arrayListJ0 = kf.j0(new sy1[]{qz1Var, new kz(h9.f), new kz(bu.a), new kz(bj.a)});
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
        try {
            Class<?> cls2 = Class.forName("dalvik.system.CloseGuard");
            Method method4 = cls2.getMethod("get", null);
            method2 = cls2.getMethod("open", String.class);
            method = cls2.getMethod("warnIfOpen", null);
            method3 = method4;
        } catch (Exception unused) {
            method = null;
            method2 = null;
        }
        this.d = new go(method3, method2, method);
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
    public final ra2 c(X509TrustManager x509TrustManager) {
        try {
            Method declaredMethod = x509TrustManager.getClass().getDeclaredMethod("findTrustAnchorByIssuerAndSignature", X509Certificate.class);
            declaredMethod.setAccessible(true);
            return new d8(x509TrustManager, declaredMethod);
        } catch (NoSuchMethodException unused) {
            return super.c(x509TrustManager);
        }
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
    public final void e(Socket socket, InetSocketAddress inetSocketAddress) throws IOException {
        inetSocketAddress.getClass();
        try {
            socket.connect(inetSocketAddress, 10000);
        } catch (ClassCastException e2) {
            if (Build.VERSION.SDK_INT != 26) {
                throw e2;
            }
            throw new IOException("Exception in connect", e2);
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
    public final Object g() {
        go goVar = this.d;
        goVar.getClass();
        Method method = goVar.a;
        if (method != null) {
            try {
                Object objInvoke = method.invoke(null, null);
                Method method2 = goVar.b;
                method2.getClass();
                method2.invoke(objInvoke, "response.body().close()");
                return objInvoke;
            } catch (Exception unused) {
            }
        }
        return null;
    }

    @Override // defpackage.uf1
    public final boolean h(String str) {
        str.getClass();
        return NetworkSecurityPolicy.getInstance().isCleartextTrafficPermitted(str);
    }

    @Override // defpackage.uf1
    public final void j(Object obj, String str) {
        go goVar = this.d;
        goVar.getClass();
        if (obj != null) {
            try {
                Method method = goVar.c;
                method.getClass();
                method.invoke(obj, null);
                return;
            } catch (Exception unused) {
            }
        }
        uf1.i(str, 5, null);
    }
}
