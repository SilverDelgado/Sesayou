package defpackage;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public abstract class gw0 {
    public final s71 f;
    public boolean g;
    public int h = -1;
    public final /* synthetic */ g21 i;

    public gw0(g21 g21Var, s71 s71Var) {
        this.i = g21Var;
        this.f = s71Var;
    }

    public final void a(boolean z) {
        if (z == this.g) {
            return;
        }
        this.g = z;
        int i = z ? 1 : -1;
        g21 g21Var = this.i;
        int i2 = g21Var.c;
        g21Var.c = i + i2;
        if (!g21Var.d) {
            g21Var.d = true;
            while (true) {
                try {
                    int i3 = g21Var.c;
                    if (i2 == i3) {
                        break;
                    } else {
                        i2 = i3;
                    }
                } catch (Throwable th) {
                    g21Var.d = false;
                    throw th;
                }
            }
            g21Var.d = false;
        }
        if (this.g) {
            g21Var.c(this);
        }
    }

    public boolean e(ob0 ob0Var) {
        return false;
    }

    public boolean f() {
        return true;
    }

    public void c() {
    }
}
