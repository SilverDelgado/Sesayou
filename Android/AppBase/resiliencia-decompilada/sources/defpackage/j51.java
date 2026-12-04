package defpackage;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class j51 {
    public final ji0 a;
    public int b;
    public String c;
    public boolean d;
    public boolean e;

    public j51() {
        ji0 ji0Var = new ji0();
        ji0Var.f = -1;
        ji0Var.g = -1;
        this.a = ji0Var;
        this.b = -1;
    }

    public final void a(String str) {
        if (p02.O(str)) {
            dk.i("Cannot pop up to an empty route");
        } else {
            this.c = str;
            this.d = false;
        }
    }
}
