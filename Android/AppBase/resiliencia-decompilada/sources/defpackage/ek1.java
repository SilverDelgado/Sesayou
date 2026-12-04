package defpackage;

import javax.crypto.Cipher;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class ek1 extends np0 {
    public final /* synthetic */ kd0 v;
    public final /* synthetic */ kd0 w;

    public ek1(kd0 kd0Var, kd0 kd0Var2) {
        this.v = kd0Var;
        this.w = kd0Var2;
    }

    @Override // defpackage.np0
    public final void D(CharSequence charSequence) {
        charSequence.getClass();
        this.v.k("No se ha completado la autenticación.");
    }

    @Override // defpackage.np0
    public final void E(bi biVar) {
        a4 a4Var = biVar.a;
        Cipher cipher = a4Var != null ? (Cipher) a4Var.g : null;
        if (cipher == null) {
            this.v.k("El sistema no ha devuelto el objeto criptográfico.");
        } else {
            this.w.k(cipher);
        }
    }
}
