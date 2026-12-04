package defpackage;

import java.io.IOException;
import java.io.InterruptedIOException;
import java.lang.ref.Reference;
import java.net.Socket;
import java.util.ArrayList;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class wk1 implements Cloneable {
    public final i81 f;
    public final ed g;
    public final al1 h;
    public final vk1 i;
    public final AtomicBoolean j;
    public Object k;
    public y60 l;
    public zk1 m;
    public nn n;
    public boolean o;
    public boolean p;
    public boolean q;
    public volatile boolean r;
    public volatile nn s;
    public volatile zk1 t;

    public wk1(i81 i81Var, ed edVar) {
        this.f = i81Var;
        this.g = edVar;
        this.h = (al1) i81Var.g.g;
        vk1 vk1Var = new vk1(this);
        vk1Var.g(0L);
        this.i = vk1Var;
        this.j = new AtomicBoolean();
        this.q = true;
    }

    public final void a(zk1 zk1Var) {
        byte[] bArr = cd2.a;
        if (this.m != null) {
            dk.t("Check failed.");
        } else {
            this.m = zk1Var;
            zk1Var.p.add(new uk1(this, this.k));
        }
    }

    public final IOException c(IOException iOException) {
        IOException interruptedIOException;
        Socket socketI;
        byte[] bArr = cd2.a;
        zk1 zk1Var = this.m;
        if (zk1Var != null) {
            synchronized (zk1Var) {
                socketI = i();
            }
            if (this.m == null) {
                if (socketI != null) {
                    cd2.d(socketI);
                }
            } else if (socketI != null) {
                dk.t("Check failed.");
                return null;
            }
        }
        if (this.i.i()) {
            interruptedIOException = new InterruptedIOException("timeout");
            if (iOException != null) {
                interruptedIOException.initCause(iOException);
            }
        } else {
            interruptedIOException = iOException;
        }
        if (iOException != null) {
            interruptedIOException.getClass();
        }
        return interruptedIOException;
    }

    public final void cancel() {
        Socket socket;
        if (this.r) {
            return;
        }
        this.r = true;
        nn nnVar = this.s;
        if (nnVar != null) {
            ((x60) nnVar.d).cancel();
        }
        zk1 zk1Var = this.t;
        if (zk1Var == null || (socket = zk1Var.c) == null) {
            return;
        }
        cd2.d(socket);
    }

    public final Object clone() {
        return new wk1(this.f, this.g);
    }

    public final void e(boolean z) {
        nn nnVar;
        synchronized (this) {
            if (!this.q) {
                throw new IllegalStateException("released");
            }
        }
        if (z && (nnVar = this.s) != null) {
            ((x60) nnVar.d).cancel();
            ((wk1) nnVar.b).g(nnVar, true, true, null);
        }
        this.n = null;
    }

    /* JADX WARN: Code duplicated, block: B:16:0x006f  */
    public final nn1 f() throws Throwable {
        ArrayList arrayList = new ArrayList();
        to.Z(this.f.h, arrayList);
        arrayList.add(new et(this.f));
        byte b = 1;
        arrayList.add(new et(b));
        arrayList.add(new et((byte) 2));
        arrayList.add(et.b);
        to.Z(this.f.i, arrayList);
        arrayList.add(new et((byte) 3));
        ed edVar = this.g;
        try {
            nn1 nn1VarB = new bl1(this, arrayList, 0, null, edVar).b(edVar);
            if (this.r) {
                cd2.c(nn1VarB);
                throw new IOException("Canceled");
            }
            h(null);
            return nn1VarB;
        } catch (IOException e) {
            try {
                IOException iOExceptionH = h(e);
                iOExceptionH.getClass();
                throw iOExceptionH;
            } catch (Throwable th) {
                th = th;
                if (b == 0) {
                    h(null);
                }
                throw th;
            }
        } catch (Throwable th2) {
            th = th2;
            b = 0;
            if (b == 0) {
                h(null);
            }
            throw th;
        }
    }

    /* JADX WARN: Code duplicated, block: B:16:0x001e A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:17:0x0020 A[Catch: all -> 0x0016, TryCatch #1 {all -> 0x0016, blocks: (B:8:0x0011, B:17:0x0020, B:19:0x0024, B:20:0x0026, B:22:0x002a, B:27:0x0033, B:29:0x0037, B:14:0x001a), top: B:53:0x0011 }] */
    /* JADX WARN: Code duplicated, block: B:19:0x0024 A[Catch: all -> 0x0016, TryCatch #1 {all -> 0x0016, blocks: (B:8:0x0011, B:17:0x0020, B:19:0x0024, B:20:0x0026, B:22:0x002a, B:27:0x0033, B:29:0x0037, B:14:0x001a), top: B:53:0x0011 }] */
    /* JADX WARN: Code duplicated, block: B:25:0x0030  */
    public final IOException g(nn nnVar, boolean z, boolean z2, IOException iOException) {
        boolean z3;
        boolean z4;
        boolean z5;
        boolean z6;
        nnVar.getClass();
        if (nnVar.equals(this.s)) {
            synchronized (this) {
                z3 = false;
                if (z) {
                    try {
                        if (this.o) {
                            if (z) {
                                this.o = false;
                            }
                            if (z2) {
                                this.p = false;
                            }
                            z5 = this.o;
                            if (z5) {
                                z6 = false;
                            } else {
                                z6 = false;
                            }
                            if (!z5) {
                                z3 = true;
                            }
                            z4 = z3;
                            z3 = z6;
                        } else if (z2 || !this.p) {
                            z4 = false;
                        } else {
                            if (z) {
                                this.o = false;
                            }
                            if (z2) {
                                this.p = false;
                            }
                            z5 = this.o;
                            if (z5 || this.p) {
                                z6 = false;
                            } else {
                                z6 = true;
                            }
                            if (!z5 && !this.p && !this.q) {
                                z3 = true;
                            }
                            z4 = z3;
                            z3 = z6;
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                } else {
                    if (z2) {
                    }
                    z4 = false;
                }
            }
            if (z3) {
                this.s = null;
                zk1 zk1Var = this.m;
                if (zk1Var != null) {
                    synchronized (zk1Var) {
                        zk1Var.m++;
                    }
                }
            }
            if (z4) {
                return c(iOException);
            }
        }
        return iOException;
    }

    public final IOException h(IOException iOException) {
        boolean z;
        synchronized (this) {
            z = false;
            if (this.q) {
                this.q = false;
                if (!this.o && !this.p) {
                    z = true;
                }
            }
        }
        return z ? c(iOException) : iOException;
    }

    public final Socket i() {
        zk1 zk1Var = this.m;
        zk1Var.getClass();
        byte[] bArr = cd2.a;
        ArrayList arrayList = zk1Var.p;
        int size = arrayList.size();
        int i = 0;
        int i2 = 0;
        while (true) {
            if (i2 >= size) {
                i = -1;
                break;
            }
            Object obj = arrayList.get(i2);
            i2++;
            if (sm.d(((Reference) obj).get(), this)) {
                break;
            }
            i++;
        }
        if (i == -1) {
            dk.t("Check failed.");
            return null;
        }
        arrayList.remove(i);
        this.m = null;
        if (!arrayList.isEmpty()) {
            return null;
        }
        zk1Var.q = System.nanoTime();
        al1 al1Var = this.h;
        r32 r32Var = al1Var.b;
        ConcurrentLinkedQueue concurrentLinkedQueue = al1Var.d;
        byte[] bArr2 = cd2.a;
        if (!zk1Var.j) {
            r32Var.c(al1Var.c, 0L);
            return null;
        }
        zk1Var.j = true;
        concurrentLinkedQueue.remove(zk1Var);
        if (concurrentLinkedQueue.isEmpty()) {
            r32Var.a();
        }
        Socket socket = zk1Var.d;
        socket.getClass();
        return socket;
    }
}
