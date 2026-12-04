package defpackage;

import android.os.Handler;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class jj1 implements pu0 {
    public static final jj1 n = new jj1();
    public int f;
    public int g;
    public Handler j;
    public boolean h = true;
    public boolean i = true;
    public final su0 k = new su0(this, true);
    public final t l = new t(this, 9);
    public final gh1 m = new gh1((Object) this, (byte) 1);

    public final void a() {
        int i = this.g + 1;
        this.g = i;
        if (i == 1) {
            if (this.h) {
                this.k.d(hu0.ON_RESUME);
                this.h = false;
            } else {
                Handler handler = this.j;
                handler.getClass();
                handler.removeCallbacks(this.l);
            }
        }
    }

    @Override // defpackage.pu0
    public final su0 g() {
        return this.k;
    }
}
