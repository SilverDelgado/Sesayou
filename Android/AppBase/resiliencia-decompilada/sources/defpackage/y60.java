package defpackage;

import java.io.IOException;
import java.net.InetAddress;
import java.net.InetSocketAddress;
import java.net.Proxy;
import java.net.Socket;
import java.net.SocketAddress;
import java.net.SocketException;
import java.net.UnknownHostException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class y60 {
    public final al1 a;
    public final g3 b;
    public final wk1 c;
    public tj0 d;
    public oc e;
    public int f;
    public int g;
    public int h;
    public cp1 i;

    public y60(al1 al1Var, g3 g3Var, wk1 wk1Var) {
        this.a = al1Var;
        this.b = g3Var;
        this.c = wk1Var;
    }

    /* JADX WARN: Code duplicated, block: B:119:0x0248  */
    /* JADX WARN: Code duplicated, block: B:122:0x0265  */
    /* JADX WARN: Code duplicated, block: B:124:0x0271  */
    /* JADX WARN: Code duplicated, block: B:125:0x0279  */
    /* JADX WARN: Code duplicated, block: B:127:0x027f  */
    /* JADX WARN: Code duplicated, block: B:136:0x02ba  */
    /* JADX WARN: Code duplicated, block: B:137:0x02cc  */
    /* JADX WARN: Code duplicated, block: B:175:0x02cd A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:179:0x02a6 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:190:0x0328 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:191:0x0220 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:196:0x0322 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:197:0x031e A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:35:0x0069  */
    /* JADX WARN: Code duplicated, block: B:36:0x0072  */
    /* JADX WARN: Code duplicated, block: B:38:0x0076  */
    /* JADX WARN: Code duplicated, block: B:40:0x007b  */
    /* JADX WARN: Code duplicated, block: B:51:0x00a7  */
    /* JADX WARN: Code duplicated, block: B:54:0x00bc  */
    /* JADX WARN: Code duplicated, block: B:57:0x00cd  */
    /* JADX WARN: Code duplicated, block: B:59:0x00df  */
    /* JADX WARN: Code duplicated, block: B:73:0x0135  */
    public final zk1 a(boolean z) throws IOException {
        cp1 cp1Var;
        tj0 tj0Var;
        oc ocVar;
        ArrayList arrayList;
        tj0 tj0Var2;
        g3 g3Var;
        Proxy proxy;
        String hostAddress;
        int port;
        List listC;
        boolean zContains;
        zk1 zk1Var;
        gh1 gh1Var;
        Socket socketI;
        while (!this.c.r) {
            wk1 wk1Var = this.c;
            zk1 zk1Var2 = wk1Var.m;
            if (zk1Var2 != null) {
                synchronized (zk1Var2) {
                    try {
                        if (!zk1Var2.j) {
                            ii0 ii0Var = zk1Var2.b.a.f;
                            ii0 ii0Var2 = this.b.f;
                            socketI = !(ii0Var.e == ii0Var2.e && sm.d(ii0Var.d, ii0Var2.d)) ? this.c.i() : null;
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                if (this.c.m == null) {
                    if (socketI != null) {
                        cd2.d(socketI);
                    }
                    wk1Var = this.c;
                    this.f = 0;
                    this.g = 0;
                    this.h = 0;
                    if (this.a.a(this.b, wk1Var, null, false)) {
                        zk1Var2 = this.c.m;
                        zk1Var2.getClass();
                    } else {
                        cp1Var = this.i;
                        try {
                            if (cp1Var != null) {
                                this.i = null;
                            } else {
                                tj0Var = this.d;
                                if (tj0Var == null && tj0Var.a()) {
                                    tj0 tj0Var3 = this.d;
                                    tj0Var3.getClass();
                                    if (!tj0Var3.a()) {
                                        h81.b();
                                        return null;
                                    }
                                    ArrayList arrayList2 = tj0Var3.b;
                                    int i = tj0Var3.a;
                                    tj0Var3.a = i + 1;
                                    cp1Var = (cp1) arrayList2.get(i);
                                } else {
                                    ocVar = this.e;
                                    if (ocVar == null) {
                                        g3 g3Var2 = this.b;
                                        wk1 wk1Var2 = this.c;
                                        ocVar = new oc(g3Var2, wk1Var2.f.p, wk1Var2);
                                        this.e = ocVar;
                                    }
                                    if (ocVar.q()) {
                                        h81.b();
                                        return null;
                                    }
                                    arrayList = new ArrayList();
                                    while (ocVar.b < ((List) ocVar.e).size()) {
                                        g3Var = (g3) ocVar.c;
                                        if (ocVar.b < ((List) ocVar.e).size()) {
                                            throw new SocketException("No route to " + g3Var.f.d + "; exhausted proxy configurations: " + ((List) ocVar.e));
                                        }
                                        List list = (List) ocVar.e;
                                        int i2 = ocVar.b;
                                        ocVar.b = i2 + 1;
                                        proxy = (Proxy) list.get(i2);
                                        ArrayList arrayList3 = new ArrayList();
                                        ocVar.f = arrayList3;
                                        if (proxy.type() != Proxy.Type.DIRECT || proxy.type() == Proxy.Type.SOCKS) {
                                            ii0 ii0Var3 = g3Var.f;
                                            hostAddress = ii0Var3.d;
                                            port = ii0Var3.e;
                                        } else {
                                            SocketAddress socketAddressAddress = proxy.address();
                                            if (!(socketAddressAddress instanceof InetSocketAddress)) {
                                                h81.p(socketAddressAddress.getClass(), "Proxy.address() is not an InetSocketAddress: ");
                                                return null;
                                            }
                                            InetSocketAddress inetSocketAddress = (InetSocketAddress) socketAddressAddress;
                                            InetAddress address = inetSocketAddress.getAddress();
                                            if (address == null) {
                                                hostAddress = inetSocketAddress.getHostName();
                                                hostAddress.getClass();
                                            } else {
                                                hostAddress = address.getHostAddress();
                                                hostAddress.getClass();
                                            }
                                            port = inetSocketAddress.getPort();
                                        }
                                        if (1 <= port || port >= 65536) {
                                            throw new SocketException("No route to " + hostAddress + ':' + port + "; port is out of range");
                                        }
                                        if (proxy.type() == Proxy.Type.SOCKS) {
                                            arrayList3.add(InetSocketAddress.createUnresolved(hostAddress, port));
                                        } else {
                                            byte[] bArr = cd2.a;
                                            hostAddress.getClass();
                                            if (cd2.e.b(hostAddress)) {
                                                listC = d91.C(InetAddress.getByName(hostAddress));
                                            } else {
                                                o3 o3Var = o3.J;
                                                try {
                                                    InetAddress[] allByName = InetAddress.getAllByName(hostAddress);
                                                    allByName.getClass();
                                                    List listO0 = kf.o0(allByName);
                                                    if (listO0.isEmpty()) {
                                                        throw new UnknownHostException(o3Var + " returned no addresses for " + hostAddress);
                                                    }
                                                    listC = listO0;
                                                } catch (NullPointerException e) {
                                                    UnknownHostException unknownHostException = new UnknownHostException("Broken system behaviour for dns lookup of ".concat(hostAddress));
                                                    unknownHostException.initCause(e);
                                                    throw unknownHostException;
                                                }
                                            }
                                            Iterator it = listC.iterator();
                                            while (it.hasNext()) {
                                                arrayList3.add(new InetSocketAddress((InetAddress) it.next(), port));
                                            }
                                        }
                                        Iterator it2 = ((List) ocVar.f).iterator();
                                        while (it2.hasNext()) {
                                            cp1 cp1Var2 = new cp1((g3) ocVar.c, proxy, (InetSocketAddress) it2.next());
                                            gh1 gh1Var2 = (gh1) ocVar.d;
                                            synchronized (gh1Var2) {
                                                zContains = ((LinkedHashSet) gh1Var2.g).contains(cp1Var2);
                                            }
                                            if (zContains) {
                                                ((ArrayList) ocVar.g).add(cp1Var2);
                                            } else {
                                                arrayList.add(cp1Var2);
                                            }
                                        }
                                        if (!arrayList.isEmpty()) {
                                            break;
                                        }
                                    }
                                    if (arrayList.isEmpty()) {
                                        to.Z((ArrayList) ocVar.g, arrayList);
                                        ((ArrayList) ocVar.g).clear();
                                    }
                                    tj0Var2 = new tj0();
                                    tj0Var2.b = arrayList;
                                    this.d = tj0Var2;
                                    if (!this.c.r) {
                                        dk.v("Canceled");
                                        return null;
                                    }
                                    if (this.a.a(this.b, this.c, arrayList, false)) {
                                        zk1Var2 = this.c.m;
                                        zk1Var2.getClass();
                                    } else {
                                        if (tj0Var2.a()) {
                                            h81.b();
                                            return null;
                                        }
                                        int i3 = tj0Var2.a;
                                        tj0Var2.a = i3 + 1;
                                        cp1Var = (cp1) arrayList.get(i3);
                                        zk1Var = new zk1(this.a, cp1Var);
                                        this.c.t = zk1Var;
                                        zk1Var.c(this.c);
                                        this.c.t = null;
                                        gh1Var = this.c.f.p;
                                        synchronized (gh1Var) {
                                            ((LinkedHashSet) gh1Var.g).remove(cp1Var);
                                        }
                                        if (this.a.a(this.b, this.c, arrayList, true)) {
                                            zk1Var2 = this.c.m;
                                            zk1Var2.getClass();
                                            this.i = cp1Var;
                                            Socket socket = zk1Var.d;
                                            socket.getClass();
                                            cd2.d(socket);
                                        } else {
                                            synchronized (zk1Var) {
                                                al1 al1Var = this.a;
                                                byte[] bArr2 = cd2.a;
                                                al1Var.d.add(zk1Var);
                                                al1Var.b.c(al1Var.c, 0L);
                                                this.c.a(zk1Var);
                                            }
                                            zk1Var2 = zk1Var;
                                        }
                                    }
                                }
                            }
                            zk1Var.c(this.c);
                            this.c.t = null;
                            gh1Var = this.c.f.p;
                            synchronized (gh1Var) {
                                ((LinkedHashSet) gh1Var.g).remove(cp1Var);
                                if (this.a.a(this.b, this.c, arrayList, true)) {
                                    zk1Var2 = this.c.m;
                                    zk1Var2.getClass();
                                    this.i = cp1Var;
                                    Socket socket2 = zk1Var.d;
                                    socket2.getClass();
                                    cd2.d(socket2);
                                } else {
                                    synchronized (zk1Var) {
                                        al1 al1Var2 = this.a;
                                        byte[] bArr3 = cd2.a;
                                        al1Var2.d.add(zk1Var);
                                        al1Var2.b.c(al1Var2.c, 0L);
                                        this.c.a(zk1Var);
                                        zk1Var2 = zk1Var;
                                    }
                                }
                            }
                        } catch (Throwable th2) {
                            this.c.t = null;
                            throw th2;
                        }
                        arrayList = null;
                        zk1Var = new zk1(this.a, cp1Var);
                        this.c.t = zk1Var;
                    }
                } else if (socketI != null) {
                    dk.t("Check failed.");
                    return null;
                }
            } else {
                this.f = 0;
                this.g = 0;
                this.h = 0;
                if (this.a.a(this.b, wk1Var, null, false)) {
                    zk1Var2 = this.c.m;
                    zk1Var2.getClass();
                } else {
                    cp1Var = this.i;
                    if (cp1Var != null) {
                        this.i = null;
                    } else {
                        tj0Var = this.d;
                        if (tj0Var == null) {
                        }
                        ocVar = this.e;
                        if (ocVar == null) {
                            g3 g3Var3 = this.b;
                            wk1 wk1Var3 = this.c;
                            ocVar = new oc(g3Var3, wk1Var3.f.p, wk1Var3);
                            this.e = ocVar;
                        }
                        if (ocVar.q()) {
                            h81.b();
                            return null;
                        }
                        arrayList = new ArrayList();
                        while (ocVar.b < ((List) ocVar.e).size()) {
                            g3Var = (g3) ocVar.c;
                            if (ocVar.b < ((List) ocVar.e).size()) {
                                throw new SocketException("No route to " + g3Var.f.d + "; exhausted proxy configurations: " + ((List) ocVar.e));
                            }
                            List list2 = (List) ocVar.e;
                            int i4 = ocVar.b;
                            ocVar.b = i4 + 1;
                            proxy = (Proxy) list2.get(i4);
                            ArrayList arrayList4 = new ArrayList();
                            ocVar.f = arrayList4;
                            if (proxy.type() != Proxy.Type.DIRECT) {
                                ii0 ii0Var4 = g3Var.f;
                                hostAddress = ii0Var4.d;
                                port = ii0Var4.e;
                            } else {
                                ii0 ii0Var5 = g3Var.f;
                                hostAddress = ii0Var5.d;
                                port = ii0Var5.e;
                            }
                            if (1 <= port) {
                            }
                            throw new SocketException("No route to " + hostAddress + ':' + port + "; port is out of range");
                        }
                        if (arrayList.isEmpty()) {
                            to.Z((ArrayList) ocVar.g, arrayList);
                            ((ArrayList) ocVar.g).clear();
                        }
                        tj0Var2 = new tj0();
                        tj0Var2.b = arrayList;
                        this.d = tj0Var2;
                        if (!this.c.r) {
                            dk.v("Canceled");
                            return null;
                        }
                        if (this.a.a(this.b, this.c, arrayList, false)) {
                            zk1Var2 = this.c.m;
                            zk1Var2.getClass();
                        } else {
                            if (tj0Var2.a()) {
                                h81.b();
                                return null;
                            }
                            int i5 = tj0Var2.a;
                            tj0Var2.a = i5 + 1;
                            cp1Var = (cp1) arrayList.get(i5);
                            zk1Var = new zk1(this.a, cp1Var);
                            this.c.t = zk1Var;
                            zk1Var.c(this.c);
                            this.c.t = null;
                            gh1Var = this.c.f.p;
                            synchronized (gh1Var) {
                                ((LinkedHashSet) gh1Var.g).remove(cp1Var);
                                if (this.a.a(this.b, this.c, arrayList, true)) {
                                    zk1Var2 = this.c.m;
                                    zk1Var2.getClass();
                                    this.i = cp1Var;
                                    Socket socket3 = zk1Var.d;
                                    socket3.getClass();
                                    cd2.d(socket3);
                                } else {
                                    synchronized (zk1Var) {
                                        al1 al1Var3 = this.a;
                                        byte[] bArr4 = cd2.a;
                                        al1Var3.d.add(zk1Var);
                                        al1Var3.b.c(al1Var3.c, 0L);
                                        this.c.a(zk1Var);
                                        zk1Var2 = zk1Var;
                                    }
                                }
                            }
                        }
                    }
                    arrayList = null;
                    zk1Var = new zk1(this.a, cp1Var);
                    this.c.t = zk1Var;
                    zk1Var.c(this.c);
                    this.c.t = null;
                    gh1Var = this.c.f.p;
                    synchronized (gh1Var) {
                        ((LinkedHashSet) gh1Var.g).remove(cp1Var);
                        if (this.a.a(this.b, this.c, arrayList, true)) {
                            zk1Var2 = this.c.m;
                            zk1Var2.getClass();
                            this.i = cp1Var;
                            Socket socket4 = zk1Var.d;
                            socket4.getClass();
                            cd2.d(socket4);
                        } else {
                            synchronized (zk1Var) {
                                al1 al1Var4 = this.a;
                                byte[] bArr5 = cd2.a;
                                al1Var4.d.add(zk1Var);
                                al1Var4.b.c(al1Var4.c, 0L);
                                this.c.a(zk1Var);
                                zk1Var2 = zk1Var;
                            }
                        }
                    }
                }
            }
            if (zk1Var2.i(z)) {
                return zk1Var2;
            }
            zk1Var2.k();
            if (this.i == null) {
                tj0 tj0Var4 = this.d;
                if (tj0Var4 != null ? tj0Var4.a() : true) {
                    continue;
                } else {
                    oc ocVar2 = this.e;
                    if (!(ocVar2 != null ? ocVar2.q() : true)) {
                        dk.v("exhausted all routes");
                        return null;
                    }
                }
            }
        }
        dk.v("Canceled");
        return null;
    }

    public final void b(IOException iOException) {
        iOException.getClass();
        this.i = null;
        if ((iOException instanceof h02) && ((h02) iOException).f == 8) {
            this.f++;
        } else if (iOException instanceof mt) {
            this.g++;
        } else {
            this.h++;
        }
    }
}
