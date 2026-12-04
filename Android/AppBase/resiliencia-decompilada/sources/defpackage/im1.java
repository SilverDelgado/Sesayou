package defpackage;

import android.os.Trace;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class im1 {
    public Set a;
    public qs b;
    public final f31 c;
    public y21 d;
    public f31 e;
    public final f31 f;
    public final f31 g;
    public y21 h;
    public x21 i;
    public ArrayList j;
    public y21 k;

    public im1() {
        f31 f31Var = new f31(new le0[16]);
        this.c = f31Var;
        y21 y21Var = jr1.a;
        this.d = new y21();
        this.e = f31Var;
        this.f = new f31(new Object[16]);
        this.g = new f31(new zc0[16]);
    }

    public static final boolean f(le0 le0Var, f31 f31Var) {
        Object[] objArr = f31Var.f;
        int i = f31Var.h;
        for (int i2 = 0; i2 < i; i2++) {
            jm1 jm1Var = ((le0) objArr[i2]).a;
            if (jm1Var instanceof te1) {
                f31 f31Var2 = ((te1) jm1Var).g;
                if (f31Var2.j(le0Var) || f(le0Var, f31Var2)) {
                    return true;
                }
            }
        }
        return false;
    }

    public final void a() {
        this.a = null;
        this.b = null;
        f31 f31Var = this.c;
        f31Var.g();
        this.d.b();
        this.e = f31Var;
        this.f.g();
        this.g.g();
        this.h = null;
        this.i = null;
        this.j = null;
    }

    public final void b() {
        Set set = this.a;
        if (set == null || set.isEmpty()) {
            return;
        }
        Trace.beginSection("Compose:abandons");
        try {
            Iterator it = set.iterator();
            while (it.hasNext()) {
                jm1 jm1Var = (jm1) it.next();
                it.remove();
                jm1Var.c();
            }
            Trace.endSection();
        } catch (Throwable th) {
            Trace.endSection();
            throw th;
        }
    }

    /* JADX WARN: Bottom block not found for handler: all -> 0x0061 */
    /* JADX WARN: Bottom block not found for handler: all -> 0x009e */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void c() {
        /*
            r7 = this;
            java.util.Set r0 = r7.a
            if (r0 != 0) goto L6
            goto La3
        L6:
            r1 = 0
            r7.k = r1
            f31 r1 = r7.f
            int r2 = r1.h
            r3 = 4
            if (r2 == 0) goto L66
            java.lang.String r2 = "Compose:onForgotten"
            android.os.Trace.beginSection(r2)
            y21 r2 = r7.h     // Catch: java.lang.Throwable -> L61
            int r4 = r1.h     // Catch: java.lang.Throwable -> L61
            int r4 = r4 + (-1)
        L1b:
            r5 = -1
            if (r5 >= r4) goto L5d
            java.lang.Object[] r5 = r1.f     // Catch: java.lang.Throwable -> L61
            r5 = r5[r4]     // Catch: java.lang.Throwable -> L61
            boolean r6 = r5 instanceof defpackage.le0     // Catch: java.lang.Throwable -> L32
            if (r6 == 0) goto L34
            r6 = r5
            le0 r6 = (defpackage.le0) r6     // Catch: java.lang.Throwable -> L32
            jm1 r6 = r6.a     // Catch: java.lang.Throwable -> L32
            r0.remove(r6)     // Catch: java.lang.Throwable -> L32
            r6.e()     // Catch: java.lang.Throwable -> L32
            goto L34
        L32:
            r0 = move-exception
            goto L50
        L34:
            boolean r6 = r5 instanceof defpackage.nr     // Catch: java.lang.Throwable -> L32
            if (r6 == 0) goto L4d
            if (r2 == 0) goto L47
            boolean r6 = r2.c(r5)     // Catch: java.lang.Throwable -> L32
            if (r6 == 0) goto L47
            r6 = r5
            nr r6 = (defpackage.nr) r6     // Catch: java.lang.Throwable -> L32
            r6.a()     // Catch: java.lang.Throwable -> L32
            goto L4d
        L47:
            r6 = r5
            nr r6 = (defpackage.nr) r6     // Catch: java.lang.Throwable -> L32
            r6.b()     // Catch: java.lang.Throwable -> L32
        L4d:
            int r4 = r4 + (-1)
            goto L1b
        L50:
            qs r7 = r7.b     // Catch: java.lang.Throwable -> L61
            if (r7 == 0) goto L5c
            k9 r1 = new k9     // Catch: java.lang.Throwable -> L61
            r1.<init>(r7, r5, r3)     // Catch: java.lang.Throwable -> L61
            defpackage.vy0.W(r0, r1)     // Catch: java.lang.Throwable -> L61
        L5c:
            throw r0     // Catch: java.lang.Throwable -> L61
        L5d:
            android.os.Trace.endSection()
            goto L66
        L61:
            r7 = move-exception
            android.os.Trace.endSection()
            throw r7
        L66:
            f31 r0 = r7.c
            int r1 = r0.h
            if (r1 == 0) goto La3
            java.lang.String r1 = "Compose:onRemembered"
            android.os.Trace.beginSection(r1)
            java.util.Set r1 = r7.a     // Catch: java.lang.Throwable -> L9e
            if (r1 != 0) goto L76
            goto L9a
        L76:
            java.lang.Object[] r2 = r0.f     // Catch: java.lang.Throwable -> L9e
            int r0 = r0.h     // Catch: java.lang.Throwable -> L9e
            r4 = 0
        L7b:
            if (r4 >= r0) goto L9a
            r5 = r2[r4]     // Catch: java.lang.Throwable -> L9e
            le0 r5 = (defpackage.le0) r5     // Catch: java.lang.Throwable -> L9e
            jm1 r6 = r5.a     // Catch: java.lang.Throwable -> L9e
            r1.remove(r6)     // Catch: java.lang.Throwable -> L9e
            r6.a()     // Catch: java.lang.Throwable -> L8c
            int r4 = r4 + 1
            goto L7b
        L8c:
            r0 = move-exception
            qs r7 = r7.b     // Catch: java.lang.Throwable -> L9e
            if (r7 == 0) goto L99
            k9 r1 = new k9     // Catch: java.lang.Throwable -> L9e
            r1.<init>(r7, r5, r3)     // Catch: java.lang.Throwable -> L9e
            defpackage.vy0.W(r0, r1)     // Catch: java.lang.Throwable -> L9e
        L99:
            throw r0     // Catch: java.lang.Throwable -> L9e
        L9a:
            android.os.Trace.endSection()
            return
        L9e:
            r7 = move-exception
            android.os.Trace.endSection()
            throw r7
        La3:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.im1.c():void");
    }

    public final void d() {
        f31 f31Var = this.g;
        if (f31Var.h != 0) {
            Trace.beginSection("Compose:sideeffects");
            try {
                Object[] objArr = f31Var.f;
                int i = f31Var.h;
                for (int i2 = 0; i2 < i; i2++) {
                    ((zc0) objArr[i2]).a();
                }
                f31Var.g();
            } finally {
                Trace.endSection();
            }
        }
    }

    public final void e(le0 le0Var) {
        if (!this.d.c(le0Var)) {
            y21 y21Var = this.k;
            if (y21Var == null || !y21Var.c(le0Var)) {
                this.f.b(le0Var);
                return;
            }
            return;
        }
        this.d.l(le0Var);
        if (!this.e.j(le0Var)) {
            f31 f31Var = this.c;
            if (!f31Var.j(le0Var)) {
                f(le0Var, f31Var);
            }
        }
        Set set = this.a;
        if (set == null) {
            return;
        }
        set.add(le0Var.a);
    }

    public final void g(Set set, qs qsVar) {
        a();
        this.a = set;
        this.b = qsVar;
    }
}
