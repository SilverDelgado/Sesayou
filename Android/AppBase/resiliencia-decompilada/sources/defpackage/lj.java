package defpackage;

import java.util.concurrent.CancellationException;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class lj {
    public final f31 a;

    public lj(byte b) {
        switch (b) {
            case 1:
                this.a = new f31(new wr0[16]);
                break;
            default:
                this.a = new f31(new mu[16]);
                break;
        }
    }

    public void a(CancellationException cancellationException) {
        f31 f31Var = this.a;
        int i = f31Var.h;
        xl[] xlVarArr = new xl[i];
        for (int i2 = 0; i2 < i; i2++) {
            xlVarArr[i2] = ((mu) f31Var.f[i2]).b;
        }
        for (int i3 = 0; i3 < i; i3++) {
            xlVarArr[i3].m(cancellationException);
        }
        if (f31Var.h == 0) {
            return;
        }
        nk0.c("uncancelled requests present");
    }

    public void b() {
        f31 f31Var = this.a;
        am0 am0VarL = za1.L(0, f31Var.h);
        int i = am0VarL.f;
        int i2 = am0VarL.g;
        if (i <= i2) {
            while (true) {
                ((mu) f31Var.f[i]).b.h(nc2.a);
                if (i == i2) {
                    break;
                } else {
                    i++;
                }
            }
        }
        f31Var.g();
    }
}
