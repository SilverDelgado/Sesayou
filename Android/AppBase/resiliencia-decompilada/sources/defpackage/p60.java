package defpackage;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public abstract class p60 extends kw {
    public static final /* synthetic */ int k = 0;
    public long h;
    public boolean i;
    public ze j;

    public final void Y(boolean z) {
        long j = this.h - (z ? 4294967296L : 1L);
        this.h = j;
        if (j <= 0 && this.i) {
            shutdown();
        }
    }

    public final void Z(i10 i10Var) {
        ze zeVar = this.j;
        if (zeVar == null) {
            zeVar = new ze();
            this.j = zeVar;
        }
        zeVar.addLast(i10Var);
    }

    public final void a0(boolean z) {
        this.h = (z ? 4294967296L : 1L) + this.h;
        if (z) {
            return;
        }
        this.i = true;
    }

    public abstract long b0();

    public final boolean c0() {
        ze zeVar = this.j;
        if (zeVar == null) {
            return false;
        }
        i10 i10Var = (i10) (zeVar.isEmpty() ? null : zeVar.removeFirst());
        if (i10Var == null) {
            return false;
        }
        i10Var.run();
        return true;
    }

    public abstract void shutdown();
}
