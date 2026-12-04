package defpackage;

import java.util.List;
import java.util.Set;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class ry1 {
    public final kd0 a;
    public boolean c;
    public r81 h;
    public qy1 i;
    public final AtomicReference b = new AtomicReference(null);
    public final u7 d = new u7(this, 18);
    public final rv1 e = new rv1((Object) this, (byte) 3);
    public final f31 f = new f31(new qy1[16]);
    public final Object g = new Object();
    public long j = -1;

    public ry1(kd0 kd0Var) {
        this.a = kd0Var;
    }

    public final void a() {
        synchronized (this.g) {
            f31 f31Var = this.f;
            Object[] objArr = f31Var.f;
            int i = f31Var.h;
            for (int i2 = 0; i2 < i; i2++) {
                qy1 qy1Var = (qy1) objArr[i2];
                qy1Var.e.a();
                qy1Var.f.a();
                qy1Var.l.a();
                qy1Var.m.clear();
            }
        }
    }

    public final boolean b() {
        boolean z;
        Set set;
        Set set2;
        synchronized (this.g) {
            z = this.c;
        }
        if (z) {
            return false;
        }
        boolean z2 = false;
        while (true) {
            AtomicReference atomicReference = this.b;
            while (true) {
                Object obj = atomicReference.get();
                set = null;
                Object obj2 = null;
                Object objSubList = null;
                if (obj == null) {
                    break;
                }
                if (obj instanceof Set) {
                    set2 = (Set) obj;
                } else {
                    if (!(obj instanceof List)) {
                        ks.b("Unexpected notification");
                        dk.d();
                        return false;
                    }
                    List list = (List) obj;
                    Set set3 = (Set) list.get(0);
                    if (list.size() == 2) {
                        objSubList = list.get(1);
                    } else if (list.size() > 2) {
                        objSubList = list.subList(1, list.size());
                    }
                    set2 = set3;
                    obj2 = objSubList;
                }
                do {
                    if (atomicReference.compareAndSet(obj, obj2)) {
                        set = set2;
                        break;
                    }
                } while (atomicReference.get() == obj);
            }
            if (set == null) {
                return z2;
            }
            synchronized (this.g) {
                f31 f31Var = this.f;
                Object[] objArr = f31Var.f;
                int i = f31Var.h;
                for (int i2 = 0; i2 < i; i2++) {
                    z2 = ((qy1) objArr[i2]).a(set) || z2;
                }
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:142:0x0222 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:91:0x01df  */
    /* JADX WARN: Multi-variable type inference failed */
    public final void c(Object obj, kd0 kd0Var, zc0 zc0Var) {
        f31 f31Var;
        Object obj2;
        qy1 qy1Var;
        boolean z;
        qy1 qy1Var2;
        long j;
        long j2;
        qy1 qy1Var3;
        ux1 x92Var;
        long j3;
        m21 m21Var;
        int i;
        long j4;
        m21 m21Var2;
        long jE = ec1.e();
        synchronized (this.g) {
            f31Var = this.f;
            Object[] objArr = f31Var.f;
            int i2 = f31Var.h;
            int i3 = 0;
            while (true) {
                if (i3 >= i2) {
                    obj2 = null;
                    break;
                }
                obj2 = objArr[i3];
                if (((qy1) obj2).a == kd0Var) {
                    break;
                } else {
                    i3++;
                }
            }
            qy1Var = (qy1) obj2;
            z = true;
            if (qy1Var == null) {
                kd0Var.getClass();
                wa2.f(1, kd0Var);
                qy1Var = new qy1(kd0Var);
                f31Var.b(qy1Var);
            }
            qy1Var2 = this.i;
            j = this.j;
        }
        Object obj3 = f31Var;
        if (j != -1 && j != jE) {
            obj3 = f31Var;
            li1.a("Detected multithreaded access to SnapshotStateObserver: previousThreadId=" + j + "), currentThread={id=" + jE + ", name=" + Thread.currentThread().getName() + "}. Note that observation on multiple threads in layout/draw is not supported. Make sure your measure/layout/draw for each Owner (AndroidComposeView) is executed on the same thread.");
            obj3 = "}. Note that observation on multiple threads in layout/draw is not supported. Make sure your measure/layout/draw for each Owner (AndroidComposeView) is executed on the same thread.";
        }
        try {
            obj3 = f31Var;
            synchronized (this.g) {
                try {
                    this.i = qy1Var;
                    this.j = jE;
                } catch (Throwable th) {
                    th = th;
                    j2 = obj3;
                }
            }
            rv1 rv1Var = this.e;
            Object obj4 = qy1Var.b;
            m21 m21Var3 = qy1Var.c;
            int i4 = qy1Var.d;
            qy1Var.b = obj;
            qy1Var.c = (m21) qy1Var.f.g(obj);
            if (qy1Var.d == -1) {
                qy1Var.d = Long.hashCode(dy1.h().g());
            }
            ge0 ge0Var = qy1Var.i;
            f31 f31VarA = jy1.a();
            try {
                f31VarA.b(ge0Var);
                if (rv1Var == null) {
                    zc0Var.a();
                    qy1Var3 = qy1Var;
                } else {
                    ux1 ux1Var = (ux1) dy1.b.f();
                    if (ux1Var instanceof x92) {
                        qy1Var3 = qy1Var;
                        if (((x92) ux1Var).t == ec1.e()) {
                            kd0 kd0Var2 = ((x92) ux1Var).r;
                            kd0 kd0Var3 = ((x92) ux1Var).s;
                            try {
                                ((x92) ux1Var).r = dy1.i(rv1Var, kd0Var2, true);
                                ((x92) ux1Var).s = kd0Var3;
                                zc0Var.a();
                                ((x92) ux1Var).r = kd0Var2;
                                ((x92) ux1Var).s = kd0Var3;
                            } catch (Throwable th2) {
                                ((x92) ux1Var).r = kd0Var2;
                                ((x92) ux1Var).s = kd0Var3;
                                throw th2;
                            }
                        }
                    } else {
                        qy1Var3 = qy1Var;
                    }
                    if (ux1Var == null || (ux1Var instanceof c31)) {
                        x92Var = new x92(ux1Var instanceof c31 ? (c31) ux1Var : null, rv1Var, null, true, false);
                    } else {
                        x92Var = ux1Var.u(rv1Var);
                    }
                    try {
                        ux1 ux1VarJ = x92Var.j();
                        try {
                            zc0Var.a();
                            ux1.q(ux1VarJ);
                            x92Var.c();
                        } catch (Throwable th3) {
                            try {
                                ux1.q(ux1VarJ);
                                throw th3;
                            } catch (Throwable th4) {
                                th = th4;
                                try {
                                    x92Var.c();
                                    throw th;
                                } catch (Throwable th5) {
                                    th = th5;
                                    f31VarA.k(f31VarA.h - 1);
                                    throw th;
                                }
                            }
                        }
                    } catch (Throwable th6) {
                        th = th6;
                    }
                }
                f31VarA.k(f31VarA.h - 1);
                qy1 qy1Var4 = qy1Var3;
                Object obj5 = qy1Var4.b;
                obj5.getClass();
                int i5 = qy1Var4.d;
                m21 m21Var4 = qy1Var4.c;
                if (m21Var4 != null) {
                    try {
                        long[] jArr = m21Var4.a;
                        int length = jArr.length - 2;
                        if (length >= 0) {
                            int i6 = 0;
                            while (true) {
                                long j5 = jArr[i6];
                                boolean z2 = z;
                                m21 m21Var5 = m21Var4;
                                if ((((~j5) << 7) & j5 & (-9187201950435737472L)) != -9187201950435737472L) {
                                    int i7 = 8 - ((~(i6 - length)) >>> 31);
                                    int i8 = 0;
                                    while (i8 < i7) {
                                        if ((j5 & 255) < 128) {
                                            i = i8;
                                            int i9 = (i6 << 3) + i;
                                            j4 = j5;
                                            m21Var2 = m21Var5;
                                            Object obj6 = m21Var2.b[i9];
                                            j3 = j;
                                            try {
                                                boolean z3 = m21Var2.c[i9] != i5 ? z2 : false;
                                                if (z3) {
                                                    qy1Var4.c(obj5, obj6);
                                                }
                                                if (z3) {
                                                    m21Var2.f(i9);
                                                }
                                            } catch (Throwable th7) {
                                                th = th7;
                                                j2 = j3;
                                                synchronized (this.g) {
                                                    this.i = qy1Var2;
                                                    this.j = j2;
                                                    throw th;
                                                }
                                            }
                                        } else {
                                            i = i8;
                                            j4 = j5;
                                            m21Var2 = m21Var5;
                                            j3 = j;
                                        }
                                        i8 = i + 1;
                                        long j6 = j3;
                                        m21Var5 = m21Var2;
                                        j5 = j4 >> 8;
                                        j = j6;
                                    }
                                    m21Var = m21Var5;
                                    j3 = j;
                                    if (i7 != 8) {
                                        break;
                                    }
                                } else {
                                    m21Var = m21Var5;
                                    j3 = j;
                                }
                                if (i6 == length) {
                                    break;
                                }
                                i6++;
                                m21Var4 = m21Var;
                                z = z2;
                                j = j3;
                            }
                        } else {
                            j3 = j;
                        }
                    } catch (Throwable th8) {
                        th = th8;
                        j3 = j;
                        j2 = j3;
                        synchronized (this.g) {
                            this.i = qy1Var2;
                            this.j = j2;
                        }
                        throw th;
                    }
                } else {
                    j3 = j;
                }
                qy1Var4.b = obj4;
                qy1Var4.c = m21Var3;
                qy1Var4.d = i4;
                synchronized (this.g) {
                    this.i = qy1Var2;
                    this.j = j3;
                }
            } catch (Throwable th9) {
                th = th9;
                f31VarA.k(f31VarA.h - 1);
                throw th;
            }
        } catch (Throwable th10) {
            th = th10;
            j2 = j;
        }
    }

    public final void d() {
        u7 u7Var = this.d;
        dy1.b(dy1.a);
        synchronized (dy1.c) {
            dy1.h = oo.p0(dy1.h, u7Var);
        }
        this.h = new r81(u7Var);
    }
}
