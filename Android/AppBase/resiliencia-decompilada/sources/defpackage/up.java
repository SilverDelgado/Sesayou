package defpackage;

import java.lang.reflect.Type;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class up implements ol {
    public final /* synthetic */ byte f;
    public final Type g;

    public /* synthetic */ up(Type type, byte b) {
        this.f = b;
        this.g = type;
    }

    @Override // defpackage.ol
    public final Type h() {
        byte b = this.f;
        return this.g;
    }

    @Override // defpackage.ol
    public final Object i(g81 g81Var) {
        switch (this.f) {
            case 0:
                vp vpVar = new vp(g81Var);
                g81Var.b(new tp(vpVar, (byte) 0));
                return vpVar;
            default:
                vp vpVar2 = new vp(g81Var);
                g81Var.b(new tp(vpVar2, (byte) 1));
                return vpVar2;
        }
    }
}
