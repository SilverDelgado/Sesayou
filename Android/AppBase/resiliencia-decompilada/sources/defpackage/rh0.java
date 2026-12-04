package defpackage;

import java.io.IOException;
import java.net.Socket;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class rh0 extends o32 {
    public final /* synthetic */ byte e;
    public final /* synthetic */ Object f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ rh0(String str, Object obj, byte b) {
        super(str, true);
        this.e = b;
        this.f = obj;
    }

    @Override // defpackage.o32
    public final long a() {
        int i = 0;
        switch (this.e) {
            case 0:
                th0 th0Var = (th0) this.f;
                th0Var.getClass();
                try {
                    th0Var.B.u(2, 0, false);
                    break;
                } catch (IOException e) {
                    th0Var.b(2, 2, e);
                }
                return -1L;
            case 1:
                al1 al1Var = (al1) this.f;
                long jNanoTime = System.nanoTime();
                long j = Long.MIN_VALUE;
                zk1 zk1Var = null;
                int i2 = 0;
                for (zk1 zk1Var2 : al1Var.d) {
                    zk1Var2.getClass();
                    synchronized (zk1Var2) {
                        if (al1Var.b(zk1Var2, jNanoTime) > 0) {
                            i2++;
                        } else {
                            i++;
                            long j2 = jNanoTime - zk1Var2.q;
                            if (j2 > j) {
                                zk1Var = zk1Var2;
                                j = j2;
                            }
                        }
                    }
                }
                long j3 = al1Var.a;
                if (j < j3 && i <= 5) {
                    if (i > 0) {
                        return j3 - j;
                    }
                    if (i2 > 0) {
                        return j3;
                    }
                    return -1L;
                }
                zk1Var.getClass();
                synchronized (zk1Var) {
                    if (!zk1Var.p.isEmpty()) {
                        return 0L;
                    }
                    if (zk1Var.q + j != jNanoTime) {
                        return 0L;
                    }
                    zk1Var.j = true;
                    al1Var.d.remove(zk1Var);
                    Socket socket = zk1Var.d;
                    socket.getClass();
                    cd2.d(socket);
                    if (!al1Var.d.isEmpty()) {
                        return 0L;
                    }
                    al1Var.b.a();
                    return 0L;
                }
            default:
                ((zc0) this.f).a();
                return -1L;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public rh0(al1 al1Var, String str) {
        super(str, true);
        this.e = (byte) 1;
        this.f = al1Var;
    }
}
