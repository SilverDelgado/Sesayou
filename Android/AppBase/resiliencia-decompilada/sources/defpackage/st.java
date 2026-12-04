package defpackage;

import java.io.PrintWriter;
import java.io.StringWriter;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class st implements kp1, q31 {
    public final kp1 f;
    public final q31 g;
    public iw h;
    public Throwable i;
    public final rt j;

    public st(kp1 kp1Var) {
        s31 s31Var = new s31();
        kp1Var.getClass();
        this.f = kp1Var;
        this.g = s31Var;
        this.j = new rt(this);
    }

    @Override // defpackage.kp1
    public final mp1 U(String str) {
        str.getClass();
        rt rtVar = this.j;
        if (rtVar == null) {
            return this.f.U(str);
        }
        Object objC = rtVar.c(str);
        objC.getClass();
        return new qt((mp1) objC);
    }

    @Override // defpackage.q31
    public final void b(Object obj) {
        this.g.b(null);
    }

    @Override // java.lang.AutoCloseable
    public final void close() throws Exception {
        rt rtVar = this.j;
        if (rtVar != null) {
            rtVar.e(-1);
        }
        this.f.close();
    }

    @Override // defpackage.q31
    public final Object d(hv hvVar) {
        return this.g.d(hvVar);
    }

    public final void k(StringBuilder sb) {
        int i;
        if (this.h == null && this.i == null) {
            sb.append("\t\tStatus: Free connection");
            sb.append('\n');
        } else {
            sb.append("\t\tStatus: Acquired connection");
            sb.append('\n');
            iw iwVar = this.h;
            if (iwVar != null) {
                sb.append("\t\tCoroutine: " + iwVar);
                sb.append('\n');
            }
            Throwable th = this.i;
            if (th != null) {
                sb.append("\t\tAcquired:");
                sb.append('\n');
                StringWriter stringWriter = new StringWriter();
                PrintWriter printWriter = new PrintWriter(stringWriter);
                th.printStackTrace(printWriter);
                printWriter.flush();
                String string = stringWriter.toString();
                string.getClass();
                Iterator it = oo.f0(p02.Q(string)).iterator();
                while (it.hasNext()) {
                    sb.append("\t\t" + ((String) it.next()));
                    sb.append('\n');
                }
            }
        }
        if (this.j != null) {
            StringBuilder sb2 = new StringBuilder("\t\tPrepared Statement Cache Size: ");
            rt rtVar = this.j;
            synchronized (rtVar.c) {
                i = rtVar.d;
            }
            sb2.append(i);
            sb.append(sb2.toString());
            sb.append('\n');
        }
    }

    @Override // defpackage.kp1
    public final boolean t() {
        return this.f.t();
    }

    public final String toString() {
        return this.f.toString();
    }
}
