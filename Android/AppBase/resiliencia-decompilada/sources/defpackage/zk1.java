package defpackage;

import java.io.IOException;
import java.io.InputStream;
import java.io.InterruptedIOException;
import java.io.OutputStream;
import java.net.ConnectException;
import java.net.ProtocolException;
import java.net.Proxy;
import java.net.Socket;
import java.net.SocketException;
import java.net.SocketTimeoutException;
import java.net.UnknownServiceException;
import java.security.cert.CertificateException;
import java.security.cert.X509Certificate;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.SSLException;
import javax.net.ssl.SSLHandshakeException;
import javax.net.ssl.SSLPeerUnverifiedException;
import javax.net.ssl.SSLSession;
import javax.net.ssl.SSLSocket;
import javax.net.ssl.SSLSocketFactory;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class zk1 extends lh0 {
    public final cp1 b;
    public Socket c;
    public Socket d;
    public xf0 e;
    public zj1 f;
    public th0 g;
    public sk1 h;
    public rk1 i;
    public boolean j;
    public boolean k;
    public int l;
    public int m;
    public int n;
    public int o;
    public final ArrayList p;
    public long q;

    public zk1(al1 al1Var, cp1 cp1Var) {
        cp1Var.getClass();
        this.b = cp1Var;
        this.o = 1;
        this.p = new ArrayList();
        this.q = Long.MAX_VALUE;
    }

    public static void d(i81 i81Var, cp1 cp1Var, IOException iOException) {
        cp1Var.getClass();
        iOException.getClass();
        if (cp1Var.b.type() != Proxy.Type.DIRECT) {
            g3 g3Var = cp1Var.a;
            g3Var.e.connectFailed(g3Var.f.g(), cp1Var.b.address(), iOException);
        }
        gh1 gh1Var = i81Var.p;
        synchronized (gh1Var) {
            ((LinkedHashSet) gh1Var.g).add(cp1Var);
        }
    }

    @Override // defpackage.lh0
    public final synchronized void a(th0 th0Var, ew1 ew1Var) {
        ew1Var.getClass();
        this.o = (ew1Var.a & 16) != 0 ? ew1Var.b[4] : Integer.MAX_VALUE;
    }

    @Override // defpackage.lh0
    public final void b(ai0 ai0Var) {
        ai0Var.c(8, null);
    }

    public final void c(wk1 wk1Var) throws Throwable {
        if (this.f != null) {
            dk.t("already connected");
            return;
        }
        g3 g3Var = this.b.a;
        List list = g3Var.h;
        pt ptVar = new pt(list);
        if (g3Var.b == null) {
            if (!list.contains(ot.f)) {
                throw new dp1(new UnknownServiceException("CLEARTEXT communication not enabled for client"));
            }
            String str = this.b.a.f.d;
            uf1 uf1Var = uf1.a;
            if (!uf1.a.h(str)) {
                throw new dp1(new UnknownServiceException(hz1.m("CLEARTEXT communication to ", str, " not permitted by network security policy")));
            }
        } else if (g3Var.g.contains(zj1.k)) {
            throw new dp1(new UnknownServiceException("H2_PRIOR_KNOWLEDGE cannot be used with HTTPS"));
        }
        dp1 dp1Var = null;
        while (true) {
            try {
                cp1 cp1Var = this.b;
                if (cp1Var.a.b != null && cp1Var.b.type() == Proxy.Type.HTTP) {
                    f(wk1Var);
                    if (this.c != null) {
                        break;
                    } else {
                        break;
                    }
                }
                e(wk1Var);
                g(ptVar, wk1Var);
                this.b.c.getClass();
                break;
            } catch (IOException e) {
                Socket socket = this.d;
                if (socket != null) {
                    cd2.d(socket);
                }
                Socket socket2 = this.c;
                if (socket2 != null) {
                    cd2.d(socket2);
                }
                this.d = null;
                this.c = null;
                this.h = null;
                this.i = null;
                this.e = null;
                this.f = null;
                this.g = null;
                this.o = 1;
                this.b.c.getClass();
                if (dp1Var == null) {
                    dp1Var = new dp1(e);
                } else {
                    d91.i(dp1Var.f, e);
                    dp1Var.g = e;
                }
                ptVar.d = true;
                if (!ptVar.c) {
                    throw dp1Var;
                }
                if (e instanceof ProtocolException) {
                    throw dp1Var;
                }
                if (e instanceof InterruptedIOException) {
                    throw dp1Var;
                }
                if ((e instanceof SSLHandshakeException) && (e.getCause() instanceof CertificateException)) {
                    throw dp1Var;
                }
                if (e instanceof SSLPeerUnverifiedException) {
                    throw dp1Var;
                }
                if (!(e instanceof SSLException)) {
                    throw dp1Var;
                }
            }
        }
        cp1 cp1Var2 = this.b;
        if (cp1Var2.a.b != null && cp1Var2.b.type() == Proxy.Type.HTTP && this.c == null) {
            throw new dp1(new ProtocolException("Too many tunnel connections attempted: 21"));
        }
        this.q = System.nanoTime();
    }

    public final void e(wk1 wk1Var) throws IOException {
        Socket socketCreateSocket;
        cp1 cp1Var = this.b;
        Proxy proxy = cp1Var.b;
        g3 g3Var = cp1Var.a;
        Proxy.Type type = proxy.type();
        int i = type == null ? -1 : xk1.a[type.ordinal()];
        byte b = 1;
        if (i == 1 || i == 2) {
            socketCreateSocket = g3Var.a.createSocket();
            socketCreateSocket.getClass();
        } else {
            socketCreateSocket = new Socket(proxy);
        }
        this.c = socketCreateSocket;
        this.b.c.getClass();
        socketCreateSocket.setSoTimeout(10000);
        try {
            uf1 uf1Var = uf1.a;
            uf1.a.e(socketCreateSocket, this.b.c);
            try {
                Logger logger = j81.a;
                ty1 ty1Var = new ty1(socketCreateSocket);
                InputStream inputStream = socketCreateSocket.getInputStream();
                inputStream.getClass();
                this.h = new sk1(new of(ty1Var, new of(inputStream, ty1Var, b), (byte) 0));
                ty1 ty1Var2 = new ty1(socketCreateSocket);
                OutputStream outputStream = socketCreateSocket.getOutputStream();
                outputStream.getClass();
                this.i = new rk1(new nf(ty1Var2, new nf(outputStream, ty1Var2)));
            } catch (NullPointerException e) {
                if (sm.d(e.getMessage(), "throw with null exception")) {
                    throw new IOException(e);
                }
            }
        } catch (ConnectException e2) {
            ConnectException connectException = new ConnectException("Failed to connect to " + this.b.c);
            connectException.initCause(e2);
            throw connectException;
        }
    }

    public final void f(wk1 wk1Var) throws IOException {
        mg mgVar = new mg((byte) 3);
        cp1 cp1Var = this.b;
        mgVar.a = cp1Var.a.f;
        mgVar.s("CONNECT", null);
        mgVar.q("Host", cd2.r(cp1Var.a.f, true));
        mgVar.q("Proxy-Connection", "Keep-Alive");
        mgVar.q("User-Agent", "okhttp/4.12.0");
        ed edVarF = mgVar.f();
        ArrayList arrayList = new ArrayList(20);
        np0.j("Proxy-Authenticate");
        np0.k("OkHttp-Preemptive", "Proxy-Authenticate");
        int i = 0;
        while (i < arrayList.size()) {
            if ("Proxy-Authenticate".equalsIgnoreCase((String) arrayList.get(i))) {
                arrayList.remove(i);
                arrayList.remove(i);
                i -= 2;
            }
            i += 2;
        }
        arrayList.add("Proxy-Authenticate");
        arrayList.add(p02.W("OkHttp-Preemptive").toString());
        ii0 ii0Var = (ii0) edVarF.b;
        e(wk1Var);
        String str = "CONNECT " + cd2.r(ii0Var, true) + " HTTP/1.1";
        sk1 sk1Var = this.h;
        sk1Var.getClass();
        rk1 rk1Var = this.i;
        rk1Var.getClass();
        ih0 ih0Var = new ih0(null, this, sk1Var, rk1Var);
        sk1Var.f.a().g(10000L);
        rk1Var.f.a().g(10000L);
        ih0Var.j((gg0) edVarF.d, str);
        ih0Var.c();
        ln1 ln1VarG = ih0Var.g(false);
        ln1VarG.getClass();
        ln1VarG.a = edVarF;
        nn1 nn1VarA = ln1VarG.a();
        int i2 = nn1VarA.i;
        long jI = cd2.i(nn1VarA);
        if (jI != -1) {
            fh0 fh0VarI = ih0Var.i(jI);
            cd2.p(fh0VarI, Integer.MAX_VALUE);
            fh0VarI.close();
        }
        if (i2 != 200) {
            if (i2 == 407) {
                dk.v("Failed to authenticate with proxy");
                return;
            } else {
                dk.v(hz1.k("Unexpected response code for CONNECT: ", i2));
                return;
            }
        }
        if (sk1Var.g.v() && rk1Var.g.v()) {
            return;
        }
        dk.v("TLS tunnel buffered too many bytes!");
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public final void g(pt ptVar, wk1 wk1Var) throws Throwable {
        zj1 zj1VarI = zj1.h;
        g3 g3Var = this.b.a;
        SSLSocketFactory sSLSocketFactory = g3Var.b;
        if (sSLSocketFactory == null) {
            List list = g3Var.g;
            zj1 zj1Var = zj1.k;
            boolean zContains = list.contains(zj1Var);
            Socket socket = this.c;
            if (!zContains) {
                this.d = socket;
                this.f = zj1VarI;
                return;
            } else {
                this.d = socket;
                this.f = zj1Var;
                l();
                return;
            }
        }
        SSLSocket sSLSocket = null;
        String strF = null;
        try {
            sSLSocketFactory.getClass();
            Socket socket2 = this.c;
            ii0 ii0Var = g3Var.f;
            byte b = 1;
            Socket socketCreateSocket = sSLSocketFactory.createSocket(socket2, ii0Var.d, ii0Var.e, true);
            socketCreateSocket.getClass();
            SSLSocket sSLSocket2 = (SSLSocket) socketCreateSocket;
            try {
                ot otVarA = ptVar.a(sSLSocket2);
                if (otVarA.b) {
                    uf1 uf1Var = uf1.a;
                    uf1.a.d(sSLSocket2, g3Var.f.d, g3Var.g);
                }
                sSLSocket2.startHandshake();
                SSLSession session = sSLSocket2.getSession();
                session.getClass();
                xf0 xf0VarW = tx.W(session);
                HostnameVerifier hostnameVerifier = g3Var.c;
                hostnameVerifier.getClass();
                boolean zVerify = hostnameVerifier.verify(g3Var.f.d, session);
                byte b2 = 0;
                if (!zVerify) {
                    List listA = xf0VarW.a();
                    if (listA.isEmpty()) {
                        throw new SSLPeerUnverifiedException("Hostname " + g3Var.f.d + " not verified (no certificates)");
                    }
                    Object obj = listA.get(0);
                    obj.getClass();
                    X509Certificate x509Certificate = (X509Certificate) obj;
                    StringBuilder sb = new StringBuilder("\n              |Hostname ");
                    sb.append(g3Var.f.d);
                    sb.append(" not verified:\n              |    certificate: ");
                    rm rmVar = rm.c;
                    sb.append(wa2.z(x509Certificate));
                    sb.append("\n              |    DN: ");
                    sb.append(x509Certificate.getSubjectDN().getName());
                    sb.append("\n              |    subjectAltNames: ");
                    sb.append(oo.q0(b81.a(x509Certificate, 7), b81.a(x509Certificate, 2)));
                    sb.append("\n              ");
                    throw new SSLPeerUnverifiedException(q02.y(sb.toString()));
                }
                rm rmVar2 = g3Var.d;
                rmVar2.getClass();
                this.e = new xf0(xf0VarW.a, xf0VarW.b, xf0VarW.c, new yk1(rmVar2, xf0VarW, g3Var, b2));
                g3Var.f.d.getClass();
                Iterator it = rmVar2.a.iterator();
                if (it.hasNext()) {
                    hz1.x(it.next());
                    throw null;
                }
                if (otVarA.b) {
                    uf1 uf1Var2 = uf1.a;
                    strF = uf1.a.f(sSLSocket2);
                }
                this.d = sSLSocket2;
                Logger logger = j81.a;
                ty1 ty1Var = new ty1(sSLSocket2);
                InputStream inputStream = sSLSocket2.getInputStream();
                inputStream.getClass();
                this.h = new sk1(new of(ty1Var, new of(inputStream, ty1Var, b), b2));
                ty1 ty1Var2 = new ty1(sSLSocket2);
                OutputStream outputStream = sSLSocket2.getOutputStream();
                outputStream.getClass();
                this.i = new rk1(new nf(ty1Var2, new nf(outputStream, ty1Var2)));
                if (strF != null) {
                    zj1VarI = qa1.i(strF);
                }
                this.f = zj1VarI;
                uf1 uf1Var3 = uf1.a;
                uf1.a.a(sSLSocket2);
                if (this.f == zj1.j) {
                    l();
                }
            } catch (Throwable th) {
                th = th;
                sSLSocket = sSLSocket2;
                if (sSLSocket != null) {
                    uf1 uf1Var4 = uf1.a;
                    uf1.a.a(sSLSocket);
                }
                if (sSLSocket != null) {
                    cd2.d(sSLSocket);
                }
                throw th;
            }
        } catch (Throwable th2) {
            th = th2;
        }
    }

    public final boolean h(g3 g3Var, List list) {
        xf0 xf0Var;
        ii0 ii0Var = g3Var.f;
        String str = ii0Var.d;
        byte[] bArr = cd2.a;
        if (this.p.size() < this.o && !this.j) {
            cp1 cp1Var = this.b;
            g3 g3Var2 = cp1Var.a;
            g3 g3Var3 = cp1Var.a;
            if (g3Var2.a(g3Var)) {
                if (!sm.d(str, g3Var3.f.d)) {
                    if (this.g != null && list != null && !list.isEmpty()) {
                        Iterator it = list.iterator();
                        while (it.hasNext()) {
                            cp1 cp1Var2 = (cp1) it.next();
                            Proxy.Type type = cp1Var2.b.type();
                            Proxy.Type type2 = Proxy.Type.DIRECT;
                            if (type == type2 && cp1Var.b.type() == type2 && sm.d(cp1Var.c, cp1Var2.c)) {
                                if (g3Var.c != b81.a) {
                                    break;
                                }
                                byte[] bArr2 = cd2.a;
                                ii0 ii0Var2 = g3Var3.f;
                                if (ii0Var.e != ii0Var2.e) {
                                    break;
                                }
                                if (!sm.d(str, ii0Var2.d)) {
                                    if (!this.k && (xf0Var = this.e) != null) {
                                        List listA = xf0Var.a();
                                        if (!listA.isEmpty()) {
                                            Object obj = listA.get(0);
                                            obj.getClass();
                                            if (!b81.c(str, (X509Certificate) obj)) {
                                                break;
                                            }
                                        } else {
                                            break;
                                        }
                                    } else {
                                        break;
                                        break;
                                    }
                                }
                                try {
                                    rm rmVar = g3Var.d;
                                    rmVar.getClass();
                                    xf0 xf0Var2 = this.e;
                                    xf0Var2.getClass();
                                    List listA2 = xf0Var2.a();
                                    str.getClass();
                                    listA2.getClass();
                                    Iterator it2 = rmVar.a.iterator();
                                    if (!it2.hasNext()) {
                                        return true;
                                    }
                                    hz1.x(it2.next());
                                    throw null;
                                } catch (SSLPeerUnverifiedException unused) {
                                    break;
                                }
                            }
                        }
                    }
                } else {
                    return true;
                }
            }
        }
        return false;
    }

    public final boolean i(boolean z) {
        long j;
        byte[] bArr = cd2.a;
        long jNanoTime = System.nanoTime();
        Socket socket = this.c;
        socket.getClass();
        Socket socket2 = this.d;
        socket2.getClass();
        sk1 sk1Var = this.h;
        sk1Var.getClass();
        if (socket.isClosed() || socket2.isClosed() || socket2.isInputShutdown() || socket2.isOutputShutdown()) {
            return false;
        }
        th0 th0Var = this.g;
        if (th0Var != null) {
            synchronized (th0Var) {
                if (th0Var.k) {
                    return false;
                }
                return th0Var.s >= th0Var.r || jNanoTime < th0Var.t;
            }
        }
        synchronized (this) {
            j = jNanoTime - this.q;
        }
        if (j < 10000000000L || !z) {
            return true;
        }
        try {
            int soTimeout = socket2.getSoTimeout();
            try {
                socket2.setSoTimeout(1);
                return !sk1Var.b();
            } finally {
                socket2.setSoTimeout(soTimeout);
            }
        } catch (SocketTimeoutException unused) {
            return true;
        } catch (IOException unused2) {
            return false;
        }
    }

    public final x60 j(i81 i81Var, bl1 bl1Var) {
        Socket socket = this.d;
        socket.getClass();
        sk1 sk1Var = this.h;
        sk1Var.getClass();
        rk1 rk1Var = this.i;
        rk1Var.getClass();
        th0 th0Var = this.g;
        if (th0Var != null) {
            return new uh0(i81Var, this, bl1Var, th0Var);
        }
        socket.setSoTimeout(10000);
        sk1Var.f.a().g(10000L);
        rk1Var.f.a().g(10000L);
        return new ih0(i81Var, this, sk1Var, rk1Var);
    }

    public final synchronized void k() {
        this.j = true;
    }

    public final void l() throws SocketException {
        int i;
        Socket socket = this.d;
        socket.getClass();
        sk1 sk1Var = this.h;
        sk1Var.getClass();
        rk1 rk1Var = this.i;
        rk1Var.getClass();
        socket.setSoTimeout(0);
        s32 s32Var = s32.h;
        ed edVar = new ed(s32Var);
        String str = this.b.a.f.d;
        str.getClass();
        edVar.c = socket;
        edVar.d = cd2.f + ' ' + str;
        edVar.e = sk1Var;
        edVar.f = rk1Var;
        edVar.g = this;
        th0 th0Var = new th0(edVar);
        this.g = th0Var;
        ew1 ew1Var = th0.E;
        this.o = (ew1Var.a & 16) != 0 ? ew1Var.b[4] : Integer.MAX_VALUE;
        bi0 bi0Var = th0Var.B;
        synchronized (bi0Var) {
            try {
                if (bi0Var.i) {
                    throw new IOException("closed");
                }
                Logger logger = bi0.k;
                if (logger.isLoggable(Level.FINE)) {
                    logger.fine(cd2.g(">> CONNECTION " + jh0.a.b(), new Object[0]));
                }
                bi0Var.f.P(jh0.a);
                bi0Var.f.flush();
            } catch (Throwable th) {
                throw th;
            }
        }
        bi0 bi0Var2 = th0Var.B;
        ew1 ew1Var2 = th0Var.u;
        synchronized (bi0Var2) {
            try {
                ew1Var2.getClass();
                if (bi0Var2.i) {
                    throw new IOException("closed");
                }
                bi0Var2.k(0, Integer.bitCount(ew1Var2.a) * 6, 4, 0);
                int i2 = 0;
                while (i2 < 10) {
                    boolean z = true;
                    if (((1 << i2) & ew1Var2.a) == 0) {
                        z = false;
                    }
                    if (z) {
                        if (i2 != 4) {
                            i = i2 != 7 ? i2 : 4;
                        } else {
                            i = 3;
                        }
                        bi0Var2.f.writeShort(i);
                        bi0Var2.f.writeInt(ew1Var2.b[i2]);
                    }
                    i2++;
                }
                bi0Var2.f.flush();
            } catch (Throwable th2) {
                throw th2;
            }
        }
        int iA = th0Var.u.a();
        if (iA != 65535) {
            th0Var.B.w(0, iA - 65535);
        }
        s32Var.d().c(new rh0(th0Var.h, th0Var.C, (byte) 2), 0L);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Connection{");
        cp1 cp1Var = this.b;
        sb.append(cp1Var.a.f.d);
        sb.append(':');
        sb.append(cp1Var.a.f.e);
        sb.append(", proxy=");
        sb.append(cp1Var.b);
        sb.append(" hostAddress=");
        sb.append(cp1Var.c);
        sb.append(" cipherSuite=");
        xf0 xf0Var = this.e;
        sb.append(xf0Var != null ? xf0Var.b : "none");
        sb.append(" protocol=");
        sb.append(this.f);
        sb.append('}');
        return sb.toString();
    }
}
