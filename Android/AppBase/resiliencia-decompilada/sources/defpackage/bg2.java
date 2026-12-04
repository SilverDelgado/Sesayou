package defpackage;

import es.uma.seguridad.appbase.modelo.EstadoUi;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class bg2 extends ef2 {
    public final ke b;
    public final zz1 c;
    public final qk1 d;
    public final zz1 e;
    public final qk1 f;

    public bg2(ke keVar) {
        this.b = keVar;
        EstadoUi.Reposo reposo = EstadoUi.Reposo.INSTANCE;
        zz1 zz1VarA = vy0.a(reposo);
        this.c = zz1VarA;
        this.d = new qk1(zz1VarA);
        zz1 zz1VarA2 = vy0.a(reposo);
        this.e = zz1VarA2;
        this.f = new qk1(zz1VarA2);
    }
}
