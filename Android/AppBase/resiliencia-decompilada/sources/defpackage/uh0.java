package defpackage;

import java.io.IOException;
import java.io.InterruptedIOException;
import java.net.ProtocolException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Locale;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class uh0 implements x60 {
    public static final List f = cd2.j("connection", "host", "keep-alive", "proxy-connection", "te", "transfer-encoding", "encoding", "upgrade", ":method", ":path", ":scheme", ":authority");
    public static final List g = cd2.j("connection", "host", "keep-alive", "proxy-connection", "te", "transfer-encoding", "encoding", "upgrade");
    public final zk1 a;
    public final th0 b;
    public volatile ai0 c;
    public final zj1 d;
    public volatile boolean e;

    public uh0(i81 i81Var, zk1 zk1Var, bl1 bl1Var, th0 th0Var) {
        th0Var.getClass();
        this.a = zk1Var;
        this.b = th0Var;
        List list = i81Var.n;
        zj1 zj1Var = zj1.k;
        this.d = list.contains(zj1Var) ? zj1Var : zj1.j;
    }

    @Override // defpackage.x60
    public final void a(ed edVar) throws IOException {
        int i;
        ai0 ai0Var;
        boolean z;
        if (this.c != null) {
            return;
        }
        boolean z2 = ((xm1) edVar.e) != null;
        gg0 gg0Var = (gg0) edVar.d;
        ArrayList arrayList = new ArrayList(gg0Var.size() + 4);
        arrayList.add(new dg0(dg0.f, (String) edVar.c));
        el elVar = dg0.g;
        ii0 ii0Var = (ii0) edVar.b;
        ii0Var.getClass();
        String strB = ii0Var.b();
        String strD = ii0Var.d();
        if (strD != null) {
            strB = strB + '?' + strD;
        }
        arrayList.add(new dg0(elVar, strB));
        String strA = gg0Var.a("Host");
        if (strA != null) {
            arrayList.add(new dg0(dg0.i, strA));
        }
        arrayList.add(new dg0(dg0.h, ii0Var.a));
        int size = gg0Var.size();
        for (int i2 = 0; i2 < size; i2++) {
            String strB2 = gg0Var.b(i2);
            Locale locale = Locale.US;
            locale.getClass();
            String lowerCase = strB2.toLowerCase(locale);
            lowerCase.getClass();
            if (!f.contains(lowerCase) || (lowerCase.equals("te") && sm.d(gg0Var.d(i2), "trailers"))) {
                arrayList.add(new dg0(lowerCase, gg0Var.d(i2)));
            }
        }
        th0 th0Var = this.b;
        th0Var.getClass();
        boolean z3 = !z2;
        synchronized (th0Var.B) {
            synchronized (th0Var) {
                try {
                    if (th0Var.j > 1073741823) {
                        th0Var.p(8);
                    }
                    if (th0Var.k) {
                        throw new mt();
                    }
                    i = th0Var.j;
                    th0Var.j = i + 2;
                    ai0Var = new ai0(i, th0Var, z3, false, null);
                    z = !z2 || th0Var.y >= th0Var.z || ai0Var.e >= ai0Var.f;
                    if (ai0Var.h()) {
                        th0Var.g.put(Integer.valueOf(i), ai0Var);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            th0Var.B.q(z3, i, arrayList);
        }
        if (z) {
            th0Var.B.flush();
        }
        this.c = ai0Var;
        boolean z4 = this.e;
        ai0 ai0Var2 = this.c;
        if (z4) {
            ai0Var2.getClass();
            ai0Var2.e(9);
            dk.v("Canceled");
        } else {
            ai0Var2.getClass();
            ai0Var2.k.g(10000L);
            ai0 ai0Var3 = this.c;
            ai0Var3.getClass();
            ai0Var3.l.g(10000L);
        }
    }

    @Override // defpackage.x60
    public final zy1 b(nn1 nn1Var) {
        ai0 ai0Var = this.c;
        ai0Var.getClass();
        return ai0Var.i;
    }

    @Override // defpackage.x60
    public final void c() {
        ai0 ai0Var = this.c;
        ai0Var.getClass();
        ai0Var.f().close();
    }

    @Override // defpackage.x60
    public final void cancel() {
        this.e = true;
        ai0 ai0Var = this.c;
        if (ai0Var != null) {
            ai0Var.e(9);
        }
    }

    @Override // defpackage.x60
    public final void d() {
        this.b.flush();
    }

    @Override // defpackage.x60
    public final long e(nn1 nn1Var) {
        if (di0.a(nn1Var)) {
            return cd2.i(nn1Var);
        }
        return 0L;
    }

    @Override // defpackage.x60
    public final gx1 f(ed edVar, long j) {
        ai0 ai0Var = this.c;
        ai0Var.getClass();
        return ai0Var.f();
    }

    @Override // defpackage.x60
    public final ln1 g(boolean z) throws IOException {
        gg0 gg0Var;
        ai0 ai0Var = this.c;
        if (ai0Var == null) {
            dk.v("stream wasn't created");
            return null;
        }
        synchronized (ai0Var) {
            ai0Var.k.h();
            while (ai0Var.g.isEmpty() && ai0Var.m == 0) {
                try {
                    try {
                        ai0Var.wait();
                    } catch (InterruptedException unused) {
                        Thread.currentThread().interrupt();
                        throw new InterruptedIOException();
                    }
                } catch (Throwable th) {
                    ai0Var.k.k();
                    throw th;
                }
            }
            ai0Var.k.k();
            if (ai0Var.g.isEmpty()) {
                IOException iOException = ai0Var.n;
                if (iOException != null) {
                    throw iOException;
                }
                int i = ai0Var.m;
                if (i != 0) {
                    throw new h02(i);
                }
                throw null;
            }
            Object objRemoveFirst = ai0Var.g.removeFirst();
            objRemoveFirst.getClass();
            gg0Var = (gg0) objRemoveFirst;
        }
        zj1 zj1Var = this.d;
        ArrayList arrayList = new ArrayList(20);
        int size = gg0Var.size();
        e7 e7VarP = null;
        for (int i2 = 0; i2 < size; i2++) {
            String strB = gg0Var.b(i2);
            String strD = gg0Var.d(i2);
            if (sm.d(strB, ":status")) {
                e7VarP = ib1.p("HTTP/1.1 " + strD);
            } else if (!g.contains(strB)) {
                strB.getClass();
                strD.getClass();
                arrayList.add(strB);
                arrayList.add(p02.W(strD).toString());
            }
        }
        if (e7VarP == null) {
            throw new ProtocolException("Expected ':status' header not present");
        }
        ln1 ln1Var = new ln1();
        ln1Var.b = zj1Var;
        ln1Var.c = e7VarP.b;
        ln1Var.d = (String) e7VarP.d;
        String[] strArr = (String[]) arrayList.toArray(new String[0]);
        p1 p1Var = new p1((byte) 18);
        ArrayList arrayList2 = (ArrayList) p1Var.g;
        strArr.getClass();
        List listAsList = Arrays.asList(strArr);
        listAsList.getClass();
        arrayList2.addAll(listAsList);
        ln1Var.f = p1Var;
        if (z && ln1Var.c == 100) {
            return null;
        }
        return ln1Var;
    }

    @Override // defpackage.x60
    public final zk1 h() {
        return this.a;
    }
}
