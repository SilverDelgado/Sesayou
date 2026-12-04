package defpackage;

import java.io.IOException;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class g81 implements ml {
    public final dn1 f;
    public final Object g;
    public final Object[] h;
    public final i81 i;
    public final jv j;
    public volatile boolean k;
    public wk1 l;
    public Throwable m;
    public boolean n;

    public g81(dn1 dn1Var, Object obj, Object[] objArr, i81 i81Var, jv jvVar) {
        this.f = dn1Var;
        this.g = obj;
        this.h = objArr;
        this.i = i81Var;
        this.j = jvVar;
    }

    public final wk1 a() {
        hi0 hi0Var;
        ii0 ii0VarA;
        dn1 dn1Var = this.f;
        t61[] t61VarArr = dn1Var.j;
        Object[] objArr = this.h;
        int length = objArr.length;
        if (length != t61VarArr.length) {
            StringBuilder sbQ = hz1.q(length, "Argument count (", ") doesn't match expected count (");
            sbQ.append(t61VarArr.length);
            sbQ.append(")");
            throw new IllegalArgumentException(sbQ.toString());
        }
        zm1 zm1Var = new zm1(dn1Var.c, dn1Var.b, dn1Var.d, dn1Var.e, dn1Var.f, dn1Var.g, dn1Var.h, dn1Var.i);
        if (dn1Var.k) {
            length--;
        }
        ArrayList arrayList = new ArrayList(length);
        for (int i = 0; i < length; i++) {
            arrayList.add(objArr[i]);
            t61VarArr[i].c(zm1Var, objArr[i]);
        }
        ii0 ii0Var = zm1Var.b;
        hi0 hi0Var2 = zm1Var.d;
        if (hi0Var2 != null) {
            ii0VarA = hi0Var2.a();
        } else {
            String str = zm1Var.c;
            str.getClass();
            try {
                hi0Var = new hi0();
                hi0Var.c(ii0Var, str);
            } catch (IllegalArgumentException unused) {
                hi0Var = null;
            }
            ii0 ii0VarA2 = hi0Var != null ? hi0Var.a() : null;
            if (ii0VarA2 == null) {
                StringBuilder sb = new StringBuilder("Malformed URL. Base: ");
                sb.append(ii0Var);
                h81.l(sb, ", Relative: ", zm1Var.c);
                return null;
            }
            ii0VarA = ii0VarA2;
        }
        xm1 ym1Var = zm1Var.k;
        if (ym1Var == null) {
            sk0 sk0Var = zm1Var.j;
            if (sk0Var != null) {
                ym1Var = new fb0((ArrayList) sk0Var.g, (ArrayList) sk0Var.h);
            } else {
                ke keVar = zm1Var.i;
                if (keVar != null) {
                    ArrayList arrayList2 = (ArrayList) keVar.i;
                    if (arrayList2.isEmpty()) {
                        dk.t("Multipart body must have at least one part.");
                        return null;
                    }
                    ym1Var = new z11((el) keVar.g, (iz0) keVar.h, cd2.s(arrayList2));
                } else if (zm1Var.h) {
                    cd2.b(0L, 0L, 0L);
                    ym1Var = new wm1(null, 0, new byte[0]);
                }
            }
        }
        iz0 iz0Var = zm1Var.g;
        p1 p1Var = zm1Var.f;
        if (iz0Var != null) {
            if (ym1Var != null) {
                ym1Var = new ym1(ym1Var, iz0Var);
            } else {
                p1Var.f("Content-Type", iz0Var.a);
            }
        }
        mg mgVar = zm1Var.e;
        mgVar.a = ii0VarA;
        mgVar.c = p1Var.m().c();
        mgVar.s(zm1Var.a, ym1Var);
        mgVar.x(en0.class, new en0(this.g, dn1Var.a, arrayList));
        return new wk1(this.i, mgVar.f());
    }

    @Override // defpackage.ml
    public final void b(rl rlVar) {
        wk1 wk1Var;
        Throwable th;
        tk1 tk1Var;
        synchronized (this) {
            try {
                if (this.n) {
                    throw new IllegalStateException("Already executed.");
                }
                this.n = true;
                wk1Var = this.l;
                th = this.m;
                if (wk1Var == null && th == null) {
                    try {
                        wk1 wk1VarA = a();
                        this.l = wk1VarA;
                        wk1Var = wk1VarA;
                    } catch (Throwable th2) {
                        th = th2;
                        vy0.S(th);
                        this.m = th;
                    }
                }
            } catch (Throwable th3) {
                throw th3;
            }
        }
        if (th != null) {
            rlVar.e(this, th);
            return;
        }
        if (this.k) {
            wk1Var.cancel();
        }
        c81 c81Var = new c81(this, rlVar);
        wk1Var.getClass();
        if (!wk1Var.j.compareAndSet(false, true)) {
            dk.t("Already Executed");
            return;
        }
        uf1 uf1Var = uf1.a;
        wk1Var.k = uf1.a.g();
        a4 a4Var = wk1Var.f.f;
        tk1 tk1Var2 = new tk1(wk1Var, c81Var);
        synchronized (a4Var) {
            ((ArrayDeque) a4Var.g).add(tk1Var2);
            String str = ((ii0) wk1Var.g.b).d;
            Iterator it = ((ArrayDeque) a4Var.h).iterator();
            do {
                if (!it.hasNext()) {
                    Iterator it2 = ((ArrayDeque) a4Var.g).iterator();
                    do {
                        if (!it2.hasNext()) {
                            tk1Var = null;
                            break;
                        }
                        tk1Var = (tk1) it2.next();
                    } while (!sm.d(((ii0) tk1Var.h.g.b).d, str));
                } else {
                    tk1Var = (tk1) it.next();
                }
            } while (!sm.d(((ii0) tk1Var.h.g.b).d, str));
            if (tk1Var != null) {
                tk1Var2.g = tk1Var.g;
            }
        }
        a4Var.B();
    }

    public final wk1 c() throws IOException {
        wk1 wk1Var = this.l;
        if (wk1Var != null) {
            return wk1Var;
        }
        Throwable th = this.m;
        if (th != null) {
            if (th instanceof IOException) {
                throw ((IOException) th);
            }
            if (th instanceof RuntimeException) {
                throw ((RuntimeException) th);
            }
            throw ((Error) th);
        }
        try {
            wk1 wk1VarA = a();
            this.l = wk1VarA;
            return wk1VarA;
        } catch (IOException | Error | RuntimeException e) {
            vy0.S(e);
            this.m = e;
            throw e;
        }
    }

    @Override // defpackage.ml
    public final void cancel() {
        wk1 wk1Var;
        this.k = true;
        synchronized (this) {
            wk1Var = this.l;
        }
        if (wk1Var != null) {
            wk1Var.cancel();
        }
    }

    @Override // defpackage.ml
    /* JADX INFO: renamed from: clone, reason: collision with other method in class */
    public final ml mo11clone() {
        return new g81(this.f, this.g, this.h, this.i, this.j);
    }

    @Override // defpackage.ml
    public final synchronized ed d() {
        try {
        } catch (IOException e) {
            throw new RuntimeException("Unable to create request.", e);
        }
        return c().g;
    }

    public final mn1 e(nn1 nn1Var) throws IOException {
        on1 on1Var = nn1Var.l;
        ln1 ln1VarK = nn1Var.k();
        ln1VarK.g = new f81(on1Var.d(), on1Var.b());
        nn1 nn1VarA = ln1VarK.a();
        int i = nn1VarA.i;
        if (i < 200 || i >= 300) {
            try {
                on1Var.k().l(new ek());
                on1Var.d();
                on1Var.b();
                if (nn1VarA.d()) {
                    throw new IllegalArgumentException("rawResponse should not be successful response");
                }
                mn1 mn1Var = new mn1(nn1VarA, null);
                on1Var.close();
                return mn1Var;
            } catch (Throwable th) {
                on1Var.close();
                throw th;
            }
        }
        if (i == 204 || i == 205) {
            on1Var.close();
            if (nn1VarA.d()) {
                return new mn1(nn1VarA, null);
            }
            dk.i("rawResponse must be successful response");
            return null;
        }
        e81 e81Var = new e81(on1Var);
        try {
            Object objG = this.j.g(e81Var);
            if (nn1VarA.d()) {
                return new mn1(nn1VarA, objG);
            }
            throw new IllegalArgumentException("rawResponse must be successful response");
        } catch (RuntimeException e) {
            IOException iOException = e81Var.h;
            if (iOException == null) {
                throw e;
            }
            throw iOException;
        }
    }

    @Override // defpackage.ml
    public final boolean k() {
        boolean z = true;
        if (this.k) {
            return true;
        }
        synchronized (this) {
            try {
                wk1 wk1Var = this.l;
                if (wk1Var == null || !wk1Var.r) {
                    z = false;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return z;
    }

    public final Object clone() {
        return new g81(this.f, this.g, this.h, this.i, this.j);
    }
}
