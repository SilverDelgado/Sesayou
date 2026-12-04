package defpackage;

import java.io.EOFException;
import java.io.IOException;
import java.net.Proxy;
import java.net.Socket;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class ih0 implements x60 {
    public final i81 a;
    public final zk1 b;
    public final mk c;
    public final lk d;
    public byte e;
    public final hg0 f;
    public gg0 g;

    public ih0(i81 i81Var, zk1 zk1Var, sk1 sk1Var, rk1 rk1Var) {
        sk1Var.getClass();
        rk1Var.getClass();
        this.a = i81Var;
        this.b = zk1Var;
        this.c = sk1Var;
        this.d = rk1Var;
        hg0 hg0Var = new hg0();
        hg0Var.b = sk1Var;
        hg0Var.a = 262144L;
        this.f = hg0Var;
    }

    @Override // defpackage.x60
    public final void a(ed edVar) {
        Proxy.Type type = this.b.b.b.type();
        type.getClass();
        StringBuilder sb = new StringBuilder();
        sb.append((String) edVar.c);
        sb.append(' ');
        ii0 ii0Var = (ii0) edVar.b;
        if (ii0Var.j || type != Proxy.Type.HTTP) {
            String strB = ii0Var.b();
            String strD = ii0Var.d();
            if (strD != null) {
                strB = strB + '?' + strD;
            }
            sb.append(strB);
        } else {
            sb.append(ii0Var);
        }
        sb.append(" HTTP/1.1");
        j((gg0) edVar.d, sb.toString());
    }

    @Override // defpackage.x60
    public final zy1 b(nn1 nn1Var) {
        if (!di0.a(nn1Var)) {
            return i(0L);
        }
        if ("chunked".equalsIgnoreCase(nn1.b(nn1Var, "Transfer-Encoding"))) {
            ii0 ii0Var = (ii0) nn1Var.f.b;
            if (this.e == 4) {
                this.e = (byte) 5;
                return new eh0(this, ii0Var);
            }
            h81.i("state: ", this.e);
            return null;
        }
        long jI = cd2.i(nn1Var);
        if (jI != -1) {
            return i(jI);
        }
        if (this.e != 4) {
            h81.i("state: ", this.e);
            return null;
        }
        this.e = (byte) 5;
        this.b.k();
        return new hh0(this);
    }

    @Override // defpackage.x60
    public final void c() {
        this.d.flush();
    }

    @Override // defpackage.x60
    public final void cancel() {
        Socket socket = this.b.c;
        if (socket != null) {
            cd2.d(socket);
        }
    }

    @Override // defpackage.x60
    public final void d() {
        this.d.flush();
    }

    @Override // defpackage.x60
    public final long e(nn1 nn1Var) {
        if (!di0.a(nn1Var)) {
            return 0L;
        }
        if ("chunked".equalsIgnoreCase(nn1.b(nn1Var, "Transfer-Encoding"))) {
            return -1L;
        }
        return cd2.i(nn1Var);
    }

    @Override // defpackage.x60
    public final gx1 f(ed edVar, long j) {
        if ("chunked".equalsIgnoreCase(((gg0) edVar.d).a("Transfer-Encoding"))) {
            if (this.e == 1) {
                this.e = (byte) 2;
                return new dh0(this);
            }
            h81.i("state: ", this.e);
            return null;
        }
        if (j == -1) {
            dk.t("Cannot stream a request body without chunked encoding or a known content length!");
            return null;
        }
        if (this.e == 1) {
            this.e = (byte) 2;
            return new gh0(this);
        }
        h81.i("state: ", this.e);
        return null;
    }

    @Override // defpackage.x60
    public final ln1 g(boolean z) {
        hg0 hg0Var = this.f;
        byte b = this.e;
        if (b != 1 && b != 2 && b != 3) {
            h81.i("state: ", this.e);
            return null;
        }
        try {
            String strZ = ((mk) hg0Var.b).z(hg0Var.a);
            hg0Var.a -= (long) strZ.length();
            e7 e7VarP = ib1.p(strZ);
            int i = e7VarP.b;
            ln1 ln1Var = new ln1();
            ln1Var.b = (zj1) e7VarP.c;
            ln1Var.c = i;
            ln1Var.d = (String) e7VarP.d;
            ln1Var.f = hg0Var.c().c();
            if (z && i == 100) {
                return null;
            }
            if (i == 100) {
                this.e = (byte) 3;
                return ln1Var;
            }
            if (102 > i || i >= 200) {
                this.e = (byte) 4;
                return ln1Var;
            }
            this.e = (byte) 3;
            return ln1Var;
        } catch (EOFException e) {
            throw new IOException("unexpected end of stream on ".concat(this.b.b.a.f.f()), e);
        }
    }

    @Override // defpackage.x60
    public final zk1 h() {
        return this.b;
    }

    public final fh0 i(long j) {
        if (this.e == 4) {
            this.e = (byte) 5;
            return new fh0(this, j);
        }
        h81.i("state: ", this.e);
        return null;
    }

    public final void j(gg0 gg0Var, String str) {
        if (this.e != 0) {
            h81.i("state: ", this.e);
            return;
        }
        lk lkVar = this.d;
        lkVar.M(str).M("\r\n");
        int size = gg0Var.size();
        for (int i = 0; i < size; i++) {
            lkVar.M(gg0Var.b(i)).M(": ").M(gg0Var.d(i)).M("\r\n");
        }
        lkVar.M("\r\n");
        this.e = (byte) 1;
    }
}
