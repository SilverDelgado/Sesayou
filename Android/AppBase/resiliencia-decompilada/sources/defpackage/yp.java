package defpackage;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class yp implements gv {
    public static final yp g = new yp(0);
    public static final yp h = new yp(1);
    public final /* synthetic */ byte f;

    public /* synthetic */ yp(byte b) {
        this.f = b;
    }

    @Override // defpackage.gv
    public final iw f() {
        switch (this.f) {
            case 0:
                throw new IllegalStateException("This continuation is already complete");
            default:
                return r50.f;
        }
    }

    @Override // defpackage.gv
    public final void h(Object obj) {
        switch (this.f) {
            case 0:
                throw new IllegalStateException("This continuation is already complete");
            default:
                return;
        }
    }

    public String toString() {
        switch (this.f) {
            case 0:
                return "This continuation is already complete";
            default:
                return super.toString();
        }
    }

    private final void a(Object obj) {
    }
}
