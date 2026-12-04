package defpackage;

import android.content.Context;
import android.graphics.Typeface;
import android.os.Bundle;
import android.util.Log;
import android.view.ActionMode;
import android.view.Menu;
import android.view.MenuItem;
import java.io.InterruptedIOException;
import java.nio.ByteBuffer;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.SynchronousQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import javax.crypto.Cipher;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class a4 implements ag, yd2 {
    public Object f;
    public Object g;
    public Object h;
    public Object i;

    public a4(Typeface typeface, f01 f01Var) {
        int i;
        int i2;
        int i3;
        int i4;
        this.i = typeface;
        this.f = f01Var;
        this.h = new g01(1024);
        int iA = f01Var.a(6);
        if (iA != 0) {
            int i5 = iA + f01Var.f;
            i = ((ByteBuffer) f01Var.i).getInt(((ByteBuffer) f01Var.i).getInt(i5) + i5);
        } else {
            i = 0;
        }
        this.g = new char[i * 2];
        int iA2 = f01Var.a(6);
        if (iA2 != 0) {
            int i6 = iA2 + f01Var.f;
            i2 = ((ByteBuffer) f01Var.i).getInt(((ByteBuffer) f01Var.i).getInt(i6) + i6);
        } else {
            i2 = 0;
        }
        for (int i7 = 0; i7 < i2; i7++) {
            eb2 eb2Var = new eb2(this, i7);
            e01 e01VarB = eb2Var.b();
            int iA3 = e01VarB.a(4);
            Character.toChars(iA3 != 0 ? ((ByteBuffer) e01VarB.i).getInt(iA3 + e01VarB.f) : 0, (char[]) this.g, i7 * 2);
            e01 e01VarB2 = eb2Var.b();
            int iA4 = e01VarB2.a(16);
            if (iA4 != 0) {
                int i8 = iA4 + e01VarB2.f;
                i3 = ((ByteBuffer) e01VarB2.i).getInt(((ByteBuffer) e01VarB2.i).getInt(i8) + i8);
            } else {
                i3 = 0;
            }
            if (!(i3 > 0)) {
                dk.i("invalid metadata codepoint length");
                throw null;
            }
            g01 g01Var = (g01) this.h;
            e01 e01VarB3 = eb2Var.b();
            int iA5 = e01VarB3.a(16);
            if (iA5 != 0) {
                int i9 = iA5 + e01VarB3.f;
                i4 = ((ByteBuffer) e01VarB3.i).getInt(((ByteBuffer) e01VarB3.i).getInt(i9) + i9);
            } else {
                i4 = 0;
            }
            g01Var.a(eb2Var, 0, i4 - 1);
        }
    }

    public static void d(a4 a4Var, o51 o51Var) {
        a4Var.getClass();
        o51Var.getClass();
        if (((r21) a4Var.h).a(o51Var)) {
            r51 r51Var = (r51) a4Var.g;
            if (o51Var.e != null) {
                h81.f(o51Var, "' is already registered with a dispatcher", "Handler '");
                return;
            }
            r51Var.e.addFirst(o51Var);
            o51Var.e = a4Var;
            r51Var.b();
        }
    }

    public boolean A(o2 o2Var, mz0 mz0Var) {
        ActionMode.Callback callback = (ActionMode.Callback) this.f;
        t12 t12VarR = r(o2Var);
        ax1 ax1Var = (ax1) this.i;
        Menu d01Var = (Menu) ax1Var.get(mz0Var);
        if (d01Var == null) {
            d01Var = new d01((Context) this.g, mz0Var);
            ax1Var.put(mz0Var, d01Var);
        }
        return callback.onCreateActionMode(t12VarR, d01Var);
    }

    /* JADX WARN: Code duplicated, block: B:20:0x0063  */
    /* JADX WARN: Code duplicated, block: B:24:0x0071 A[Catch: all -> 0x009f, TRY_LEAVE, TryCatch #4 {, blocks: (B:22:0x006b, B:24:0x0071), top: B:53:0x006b }] */
    /* JADX WARN: Code duplicated, block: B:53:0x006b A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Instruction removed from duplicated block: B:24:0x0071, please report this as an issue */
    public void B() {
        int size;
        int i;
        tk1 tk1Var;
        ThreadPoolExecutor threadPoolExecutor;
        byte[] bArr = cd2.a;
        ArrayList arrayList = new ArrayList();
        synchronized (this) {
            try {
                Iterator it = ((ArrayDeque) this.g).iterator();
                it.getClass();
                while (it.hasNext()) {
                    tk1 tk1Var2 = (tk1) it.next();
                    if (((ArrayDeque) this.h).size() >= 64) {
                        break;
                    }
                    if (tk1Var2.g.get() < 5) {
                        it.remove();
                        tk1Var2.g.incrementAndGet();
                        arrayList.add(tk1Var2);
                        ((ArrayDeque) this.h).add(tk1Var2);
                    }
                }
                synchronized (this) {
                    ((ArrayDeque) this.h).size();
                    ((ArrayDeque) this.i).size();
                }
                size = arrayList.size();
                for (i = 0; i < size; i++) {
                    tk1Var = (tk1) arrayList.get(i);
                    synchronized (this) {
                        threadPoolExecutor = (ThreadPoolExecutor) this.f;
                        if (threadPoolExecutor == null) {
                            ThreadPoolExecutor threadPoolExecutor2 = new ThreadPoolExecutor(0, Integer.MAX_VALUE, 60L, TimeUnit.SECONDS, new SynchronousQueue(), new bd2(cd2.f + " Dispatcher", false));
                            this.f = threadPoolExecutor2;
                            threadPoolExecutor = threadPoolExecutor2;
                        }
                    }
                    tk1Var.getClass();
                    wk1 wk1Var = tk1Var.h;
                    byte[] bArr2 = cd2.a;
                    try {
                        try {
                            threadPoolExecutor.execute(tk1Var);
                        } catch (RejectedExecutionException e) {
                            InterruptedIOException interruptedIOException = new InterruptedIOException("executor rejected");
                            interruptedIOException.initCause(e);
                            wk1Var.h(interruptedIOException);
                            tk1Var.f.i(interruptedIOException);
                            wk1Var.f.f.n(tk1Var);
                        }
                    } catch (Throwable th) {
                        wk1Var.f.f.n(tk1Var);
                        throw th;
                    }
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        size = arrayList.size();
        while (i < size) {
            tk1Var = (tk1) arrayList.get(i);
            synchronized (this) {
                threadPoolExecutor = (ThreadPoolExecutor) this.f;
                if (threadPoolExecutor == null) {
                    ThreadPoolExecutor threadPoolExecutor3 = new ThreadPoolExecutor(0, Integer.MAX_VALUE, 60L, TimeUnit.SECONDS, new SynchronousQueue(), new bd2(cd2.f + " Dispatcher", false));
                    this.f = threadPoolExecutor3;
                    threadPoolExecutor = threadPoolExecutor3;
                }
                tk1Var.getClass();
                wk1 wk1Var2 = tk1Var.h;
                byte[] bArr3 = cd2.a;
                threadPoolExecutor.execute(tk1Var);
            }
        }
    }

    public Bundle C(String str, Bundle bundle) {
        HashMap map = (HashMap) this.h;
        return bundle != null ? (Bundle) map.put(str, bundle) : (Bundle) map.remove(str);
    }

    @Override // defpackage.vd2
    public long b(sb sbVar, sb sbVar2, sb sbVar3) {
        int iB = sbVar.b();
        long jMax = 0;
        for (int i = 0; i < iB; i++) {
            jMax = Math.max(jMax, ((gh1) this.f).h(i).d(sbVar.a(i), sbVar2.a(i), sbVar3.a(i)));
        }
        return jMax;
    }

    public void c(ob0 ob0Var) {
        if (((ArrayList) this.f).contains(ob0Var)) {
            throw new IllegalStateException("Fragment already added: " + ob0Var);
        }
        synchronized (((ArrayList) this.f)) {
            ((ArrayList) this.f).add(ob0Var);
        }
        ob0Var.p = true;
    }

    public void e(q51 q51Var) {
        if (((r21) this.i).a(q51Var)) {
            ((r51) this.g).a(this, q51Var, -1);
        }
    }

    public void f(m81 m81Var, int i) {
        if (i != 1 && i != 0) {
            dk.e(hz1.k("Unsupported priority value: ", i));
        } else if (((r21) this.i).a(m81Var)) {
            ((r51) this.g).a(this, m81Var, i);
        }
    }

    public void g(q51 q51Var, m51 m51Var) {
        r51 r51Var = (r51) this.g;
        if (r51Var.g != 0) {
            return;
        }
        o51 o51VarC = r51Var.c(-1);
        r51Var.f = o51VarC;
        r51Var.g = -1;
        r51Var.h = q51Var;
        if (m51Var != null) {
            if (o51VarC != null) {
                o51VarC.d(m51Var);
            }
            r51Var.a.h(null, new t51(m51Var));
        }
    }

    /* JADX WARN: Code duplicated, block: B:60:0x00d3 A[PHI: r14
  0x00d3: PHI (r14v9 f31) = (r14v8 f31), (r14v8 f31), (r14v11 f31) binds: [B:42:0x009e, B:44:0x00a2, B:58:0x00cd] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:8:0x0018  */
    public Object h(long j, long j2, hv hvVar) {
        a61 a61Var;
        int i;
        e61 e61Var;
        long j3;
        e61 e61Var2;
        aa2 aa2Var;
        o61 o61Var;
        aa2 aa2Var2;
        o61 o61Var2;
        if (hvVar instanceof a61) {
            a61Var = (a61) hvVar;
            int i2 = a61Var.k;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                a61Var.k = i2 - Integer.MIN_VALUE;
            } else {
                a61Var = new a61(this, hvVar);
            }
        } else {
            a61Var = new a61(this, hvVar);
        }
        a61 a61Var2 = a61Var;
        Object obj = a61Var2.i;
        int i3 = a61Var2.k;
        f31 f31Var = null;
        if (i3 == 0) {
            oa1.s(obj);
            e61 e61Var3 = (e61) this.f;
            int i4 = 262144;
            if (e61Var3 == null || !e61Var3.s) {
                i = 262144;
                e61Var = null;
            } else {
                if (!e61Var3.f.s) {
                    kk0.b("visitAncestors called on an unattached node");
                }
                o01 o01Var = e61Var3.f.j;
                dr0 dr0VarQ = to1.Q(e61Var3);
                loop0: while (true) {
                    if (dr0VarQ == null) {
                        i = i4;
                        aa2Var2 = null;
                        break;
                    }
                    if ((((o01) dr0VarQ.J.g).i & i4) != 0) {
                        while (o01Var != null) {
                            if ((o01Var.h & i4) != 0) {
                                f31 f31Var2 = f31Var;
                                o01 o01VarM = o01Var;
                                while (o01VarM != null) {
                                    if (o01VarM instanceof aa2) {
                                        aa2Var2 = (aa2) o01VarM;
                                        i = i4;
                                        if (sm.d(e61Var3.p(), aa2Var2.p()) && e61.class == aa2Var2.getClass()) {
                                            break loop0;
                                        }
                                    } else {
                                        i = i4;
                                    }
                                    if ((o01VarM.h & i) == 0 || !(o01VarM instanceof oz)) {
                                        o01VarM = to1.M(f31Var2);
                                    } else {
                                        int i5 = 0;
                                        for (o01 o01Var2 = ((oz) o01VarM).u; o01Var2 != null; o01Var2 = o01Var2.k) {
                                            if ((o01Var2.h & i) != 0) {
                                                i5++;
                                                if (i5 == 1) {
                                                    o01VarM = o01Var2;
                                                } else {
                                                    if (f31Var2 == null) {
                                                        f31Var2 = new f31(new o01[16]);
                                                    }
                                                    if (o01VarM != null) {
                                                        f31Var2.b(o01VarM);
                                                        o01VarM = null;
                                                    }
                                                    f31Var2.b(o01Var2);
                                                }
                                            }
                                        }
                                        if (i5 != 1) {
                                            o01VarM = to1.M(f31Var2);
                                        }
                                    }
                                    i4 = i;
                                }
                            }
                            o01Var = o01Var.j;
                            i4 = i4;
                            f31Var = null;
                        }
                    }
                    int i6 = i4;
                    dr0VarQ = dr0VarQ.u();
                    o01Var = (dr0VarQ == null || (o61Var2 = dr0VarQ.J) == null) ? null : (d32) o61Var2.f;
                    i4 = i6;
                    f31Var = null;
                }
                e61Var = (e61) aa2Var2;
            }
            j3 = 0;
            sw swVar = sw.f;
            if (e61Var == null) {
                e61 e61Var4 = (e61) this.g;
                if (e61Var4 != null) {
                    a61Var2.k = 1;
                    Object objF0 = e61Var4.F0(j, j2, a61Var2);
                    if (objF0 != swVar) {
                        obj = objF0;
                        j3 = ((ce2) obj).a;
                    }
                    return swVar;
                }
            } else {
                e61 e61Var5 = (e61) this.f;
                if (e61Var5 == null || !e61Var5.s) {
                    e61Var2 = null;
                } else {
                    if (!e61Var5.f.s) {
                        kk0.b("visitAncestors called on an unattached node");
                    }
                    o01 o01Var3 = e61Var5.f.j;
                    dr0 dr0VarQ2 = to1.Q(e61Var5);
                    loop3: while (true) {
                        if (dr0VarQ2 == null) {
                            aa2Var = null;
                            break;
                        }
                        if ((((o01) dr0VarQ2.J.g).i & i) != 0) {
                            while (o01Var3 != null) {
                                if ((o01Var3.h & i) != 0) {
                                    o01 o01VarM2 = o01Var3;
                                    f31 f31Var3 = null;
                                    while (o01VarM2 != null) {
                                        if (o01VarM2 instanceof aa2) {
                                            aa2 aa2Var3 = (aa2) o01VarM2;
                                            if (sm.d(e61Var5.p(), aa2Var3.p()) && e61.class == aa2Var3.getClass()) {
                                                aa2Var = aa2Var3;
                                                break loop3;
                                            }
                                        }
                                        if ((o01VarM2.h & i) != 0 && (o01VarM2 instanceof oz)) {
                                            int i7 = 0;
                                            for (o01 o01Var4 = ((oz) o01VarM2).u; o01Var4 != null; o01Var4 = o01Var4.k) {
                                                if ((o01Var4.h & i) != 0) {
                                                    i7++;
                                                    if (i7 == 1) {
                                                        o01VarM2 = o01Var4;
                                                    } else {
                                                        if (f31Var3 == null) {
                                                            f31Var3 = new f31(new o01[16]);
                                                        }
                                                        if (o01VarM2 != null) {
                                                            f31Var3.b(o01VarM2);
                                                            o01VarM2 = null;
                                                        }
                                                        f31Var3.b(o01Var4);
                                                    }
                                                }
                                            }
                                            if (i7 == 1) {
                                            }
                                        }
                                        o01VarM2 = to1.M(f31Var3);
                                    }
                                }
                                o01Var3 = o01Var3.j;
                            }
                        }
                        dr0VarQ2 = dr0VarQ2.u();
                        o01Var3 = (dr0VarQ2 == null || (o61Var = dr0VarQ2.J) == null) ? null : (d32) o61Var.f;
                    }
                    e61Var2 = (e61) aa2Var;
                }
                if (e61Var2 != null) {
                    a61Var2.k = 2;
                    Object objF1 = e61Var2.F0(j, j2, a61Var2);
                    if (objF1 != swVar) {
                        obj = objF1;
                        j3 = ((ce2) obj).a;
                    }
                    return swVar;
                }
            }
        } else if (i3 == 1) {
            oa1.s(obj);
            j3 = ((ce2) obj).a;
        } else {
            if (i3 != 2) {
                dk.t("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            oa1.s(obj);
            j3 = ((ce2) obj).a;
        }
        return new ce2(j3);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public Object i(long j, hv hvVar) {
        b61 b61Var;
        long j2;
        o61 o61Var;
        if (hvVar instanceof b61) {
            b61Var = (b61) hvVar;
            int i = b61Var.k;
            if ((i & Integer.MIN_VALUE) != 0) {
                b61Var.k = i - Integer.MIN_VALUE;
            } else {
                b61Var = new b61(this, hvVar);
            }
        } else {
            b61Var = new b61(this, hvVar);
        }
        Object objH0 = b61Var.i;
        int i2 = b61Var.k;
        e61 e61Var = null;
        aa2 aa2Var = null;
        e61Var = null;
        if (i2 == 0) {
            oa1.s(objH0);
            e61 e61Var2 = (e61) this.f;
            if (e61Var2 != null && e61Var2.s) {
                if (!e61Var2.f.s) {
                    kk0.b("visitAncestors called on an unattached node");
                }
                o01 o01Var = e61Var2.f.j;
                dr0 dr0VarQ = to1.Q(e61Var2);
                loop0: while (dr0VarQ != null) {
                    if ((((o01) dr0VarQ.J.g).i & 262144) != 0) {
                        while (o01Var != null) {
                            if ((o01Var.h & 262144) != 0) {
                                o01 o01VarM = o01Var;
                                f31 f31Var = null;
                                while (o01VarM != null) {
                                    if (o01VarM instanceof aa2) {
                                        aa2 aa2Var2 = (aa2) o01VarM;
                                        if (sm.d(e61Var2.p(), aa2Var2.p()) && e61.class == aa2Var2.getClass()) {
                                            aa2Var = aa2Var2;
                                            break loop0;
                                        }
                                    }
                                    if ((o01VarM.h & 262144) != 0 && (o01VarM instanceof oz)) {
                                        int i3 = 0;
                                        for (o01 o01Var2 = ((oz) o01VarM).u; o01Var2 != null; o01Var2 = o01Var2.k) {
                                            if ((o01Var2.h & 262144) != 0) {
                                                i3++;
                                                if (i3 == 1) {
                                                    o01VarM = o01Var2;
                                                } else {
                                                    if (f31Var == null) {
                                                        f31Var = new f31(new o01[16]);
                                                    }
                                                    if (o01VarM != null) {
                                                        f31Var.b(o01VarM);
                                                        o01VarM = null;
                                                    }
                                                    f31Var.b(o01Var2);
                                                }
                                            }
                                        }
                                        if (i3 == 1) {
                                        }
                                    }
                                    o01VarM = to1.M(f31Var);
                                }
                            }
                            o01Var = o01Var.j;
                        }
                    }
                    dr0VarQ = dr0VarQ.u();
                    o01Var = (dr0VarQ == null || (o61Var = dr0VarQ.J) == null) ? null : (d32) o61Var.f;
                }
                e61Var = (e61) aa2Var;
            }
            if (e61Var != null) {
                b61Var.k = 1;
                objH0 = e61Var.H0(j, b61Var);
                sw swVar = sw.f;
                if (objH0 == swVar) {
                    return swVar;
                }
            } else {
                j2 = 0;
            }
            return new ce2(j2);
        }
        if (i2 != 1) {
            dk.t("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        oa1.s(objH0);
        j2 = ((ce2) objH0).a;
        return new ce2(j2);
    }

    public ob0 j(String str) {
        jc0 jc0Var = (jc0) ((HashMap) this.g).get(str);
        if (jc0Var != null) {
            return jc0Var.c;
        }
        return null;
    }

    @Override // defpackage.vd2
    public sb l(long j, sb sbVar, sb sbVar2, sb sbVar3) {
        sb sbVarC = (sb) this.h;
        if (sbVarC == null) {
            sbVarC = sbVar3.c();
            this.h = sbVarC;
        }
        int iB = sbVarC.b();
        int i = 0;
        while (true) {
            sb sbVar4 = (sb) this.h;
            if (i >= iB) {
                if (sbVar4 != null) {
                    return sbVar4;
                }
                sm.L("velocityVector");
                throw null;
            }
            if (sbVar4 == null) {
                sm.L("velocityVector");
                throw null;
            }
            long j2 = j;
            sbVar4.e(i, ((gh1) this.f).h(i).c(j2, sbVar.a(i), sbVar2.a(i), sbVar3.a(i)));
            i++;
            j = j2;
        }
    }

    public ob0 m(String str) {
        for (jc0 jc0Var : ((HashMap) this.g).values()) {
            if (jc0Var != null) {
                ob0 ob0VarM = jc0Var.c;
                if (!str.equals(ob0VarM.j)) {
                    ob0VarM = ob0VarM.A.c.m(str);
                }
                if (ob0VarM != null) {
                    return ob0VarM;
                }
            }
        }
        return null;
    }

    public void n(tk1 tk1Var) {
        tk1Var.g.decrementAndGet();
        ArrayDeque arrayDeque = (ArrayDeque) this.h;
        synchronized (this) {
            if (!arrayDeque.remove(tk1Var)) {
                throw new AssertionError("Call wasn't in-flight!");
            }
        }
        B();
    }

    @Override // defpackage.vd2
    public sb p(long j, sb sbVar, sb sbVar2, sb sbVar3) {
        sb sbVarC = (sb) this.g;
        if (sbVarC == null) {
            sbVarC = sbVar.c();
            this.g = sbVarC;
        }
        int iB = sbVarC.b();
        int i = 0;
        while (true) {
            sb sbVar4 = (sb) this.g;
            if (i >= iB) {
                if (sbVar4 != null) {
                    return sbVar4;
                }
                sm.L("valueVector");
                throw null;
            }
            if (sbVar4 == null) {
                sm.L("valueVector");
                throw null;
            }
            long j2 = j;
            sbVar4.e(i, ((gh1) this.f).h(i).b(j2, sbVar.a(i), sbVar2.a(i), sbVar3.a(i)));
            i++;
            j = j2;
        }
    }

    @Override // defpackage.vd2
    public sb q(sb sbVar, sb sbVar2, sb sbVar3) {
        sb sbVarC = (sb) this.i;
        if (sbVarC == null) {
            sbVarC = sbVar3.c();
            this.i = sbVarC;
        }
        int iB = sbVarC.b();
        int i = 0;
        while (true) {
            sb sbVar4 = (sb) this.i;
            if (i >= iB) {
                if (sbVar4 != null) {
                    return sbVar4;
                }
                sm.L("endVelocityVector");
                throw null;
            }
            if (sbVar4 == null) {
                sm.L("endVelocityVector");
                throw null;
            }
            sbVar4.e(i, ((gh1) this.f).h(i).e(sbVar.a(i), sbVar2.a(i), sbVar3.a(i)));
            i++;
        }
    }

    public t12 r(o2 o2Var) {
        ArrayList arrayList = (ArrayList) this.h;
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            t12 t12Var = (t12) arrayList.get(i);
            if (t12Var != null && t12Var.b == o2Var) {
                return t12Var;
            }
        }
        t12 t12Var2 = new t12((Context) this.g, o2Var);
        arrayList.add(t12Var2);
        return t12Var2;
    }

    public ArrayList s() {
        ArrayList arrayList = new ArrayList();
        for (jc0 jc0Var : ((HashMap) this.g).values()) {
            if (jc0Var != null) {
                arrayList.add(jc0Var);
            }
        }
        return arrayList;
    }

    public ArrayList t() {
        ArrayList arrayList = new ArrayList();
        for (jc0 jc0Var : ((HashMap) this.g).values()) {
            if (jc0Var != null) {
                arrayList.add(jc0Var.c);
            } else {
                arrayList.add(null);
            }
        }
        return arrayList;
    }

    public List u() {
        ArrayList arrayList;
        if (((ArrayList) this.f).isEmpty()) {
            return Collections.EMPTY_LIST;
        }
        synchronized (((ArrayList) this.f)) {
            arrayList = new ArrayList((ArrayList) this.f);
        }
        return arrayList;
    }

    public sb v(long j, sb sbVar, sb sbVar2) {
        sb sbVarC = (sb) this.h;
        if (sbVarC == null) {
            sbVarC = sbVar.c();
            this.h = sbVarC;
        }
        int iB = sbVarC.b();
        int i = 0;
        while (true) {
            sb sbVar3 = (sb) this.h;
            if (i >= iB) {
                if (sbVar3 != null) {
                    return sbVar3;
                }
                sm.L("velocityVector");
                throw null;
            }
            if (sbVar3 == null) {
                sm.L("velocityVector");
                throw null;
            }
            gh1 gh1Var = (gh1) this.f;
            sbVar.getClass();
            long j2 = j / 1000000;
            d80 d80VarA = ((e80) gh1Var.g).a(sbVar2.a(i));
            long j3 = d80VarA.c;
            sbVar3.e(i, (((Math.signum(d80VarA.a) * y6.a(j3 > 0 ? j2 / j3 : 1.0f).b) * d80VarA.b) / j3) * 1000.0f);
            i++;
        }
    }

    public ef2 w(tn tnVar, String str) {
        ef2 ef2Var;
        ef2 ef2VarA;
        synchronized (((sw0) this.i)) {
            try {
                ef2Var = (ef2) ((kf2) this.f).a.get(str);
                if (tnVar.d(ef2Var)) {
                    if2 if2Var = (if2) this.g;
                    if (if2Var instanceof pq1) {
                        pq1 pq1Var = (pq1) if2Var;
                        ef2Var.getClass();
                        su0 su0Var = pq1Var.d;
                        if (su0Var != null) {
                            c81 c81Var = pq1Var.e;
                            c81Var.getClass();
                            sm.f(ef2Var, c81Var, su0Var);
                        }
                    }
                    ef2Var.getClass();
                } else {
                    a21 a21Var = new a21((yw) this.h);
                    a21Var.a.put(wa2.k, str);
                    if2 if2Var2 = (if2) this.g;
                    if2Var2.getClass();
                    try {
                        try {
                            ef2VarA = if2Var2.c(tnVar, a21Var);
                        } catch (AbstractMethodError unused) {
                            Class cls = tnVar.a;
                            cls.getClass();
                            ef2VarA = if2Var2.a(cls);
                        }
                    } catch (AbstractMethodError unused2) {
                        Class cls2 = tnVar.a;
                        cls2.getClass();
                        ef2VarA = if2Var2.b(cls2, a21Var);
                    }
                    ef2Var = ef2VarA;
                    kf2 kf2Var = (kf2) this.f;
                    kf2Var.getClass();
                    ef2Var.getClass();
                    ef2 ef2Var2 = (ef2) kf2Var.a.put(str, ef2Var);
                    if (ef2Var2 != null) {
                        ef2Var2.b();
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return ef2Var;
    }

    public void x(jc0 jc0Var) {
        ob0 ob0Var = jc0Var.c;
        String str = ob0Var.j;
        HashMap map = (HashMap) this.g;
        if (map.get(str) != null) {
            return;
        }
        map.put(ob0Var.j, jc0Var);
        if (dc0.J(2)) {
            Log.v("FragmentManager", "Added fragment to active set " + ob0Var);
        }
    }

    public void y(jc0 jc0Var) {
        HashMap map = (HashMap) this.g;
        ob0 ob0Var = jc0Var.c;
        if (ob0Var.H) {
            ((fc0) this.i).h(ob0Var);
        }
        if (map.get(ob0Var.j) == jc0Var && ((jc0) map.put(ob0Var.j, null)) != null && dc0.J(2)) {
            Log.v("FragmentManager", "Removed fragment from active set " + ob0Var);
        }
    }

    public boolean z(o2 o2Var, MenuItem menuItem) {
        return ((ActionMode.Callback) this.f).onActionItemClicked(r(o2Var), new tz0((Context) this.g, (x12) menuItem));
    }

    public a4(kf2 kf2Var, if2 if2Var, yw ywVar) {
        kf2Var.getClass();
        if2Var.getClass();
        ywVar.getClass();
        this.f = kf2Var;
        this.g = if2Var;
        this.h = ywVar;
        this.i = new sw0((byte) 28);
    }

    public a4(byte b) {
        switch (b) {
            case 3:
                this.f = new ArrayList();
                this.g = new HashMap();
                this.h = new HashMap();
                break;
            case 6:
                this.h = new g8(this, (byte) 11);
                break;
            default:
                this.g = new ArrayDeque();
                this.h = new ArrayDeque();
                this.i = new ArrayDeque();
                break;
        }
    }

    public /* synthetic */ a4(Object obj) {
        this.f = obj;
    }

    public a4(Cipher cipher) {
        this.f = null;
        this.g = cipher;
        this.h = null;
        this.i = null;
    }

    public a4(i80 i80Var) {
        this(new gh1((Object) i80Var, (byte) 20));
    }
}
