package defpackage;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class mm1 implements rw, jm1 {
    public static final em i = new em((byte) 0);
    public final iw f;
    public final mm1 g = this;
    public volatile iw h;

    public mm1(iw iwVar) {
        this.f = iwVar;
    }

    public final void b() {
        synchronized (this.g) {
            try {
                iw iwVar = this.h;
                if (iwVar == null) {
                    this.h = i;
                } else {
                    qk.p(iwVar, new eb0((byte) 0));
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // defpackage.jm1
    public final void c() {
        b();
    }

    @Override // defpackage.jm1
    public final void e() {
        b();
    }

    @Override // defpackage.rw
    public final iw k() {
        iw iwVarQ;
        iw iwVar = this.h;
        if (iwVar == null || iwVar == i) {
            qs qsVar = (qs) this.f.u(qs.g);
            iw lm1Var = qsVar != null ? new lm1(qsVar, this) : r50.f;
            synchronized (this.g) {
                try {
                    iw iwVar2 = this.h;
                    if (iwVar2 == null) {
                        iw iwVar3 = this.f;
                        iwVarQ = iwVar3.q(new on0((mn0) iwVar3.u(o3.V))).q(r50.f).q(lm1Var);
                    } else if (iwVar2 == i) {
                        iw iwVar4 = this.f;
                        on0 on0Var = new on0((mn0) iwVar4.u(o3.V));
                        on0Var.s(new eb0((byte) 0));
                        iwVarQ = iwVar4.q(on0Var).q(r50.f).q(lm1Var);
                    } else {
                        iwVarQ = iwVar2;
                    }
                    this.h = iwVarQ;
                } catch (Throwable th) {
                    throw th;
                }
            }
            iwVar = iwVarQ;
        }
        iwVar.getClass();
        return iwVar;
    }

    @Override // defpackage.jm1
    public final void a() {
    }
}
