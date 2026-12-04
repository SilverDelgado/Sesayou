package defpackage;

import android.content.Context;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class a41 implements zc0 {
    public final /* synthetic */ byte f;
    public final /* synthetic */ t41 g;

    public /* synthetic */ a41(t41 t41Var, byte b) {
        this.f = b;
        this.g = t41Var;
    }

    @Override // defpackage.zc0
    public final Object a() {
        int i;
        byte b = this.f;
        t41 t41Var = this.g;
        switch (b) {
            case 0:
                vb0 vb0Var = t41Var.f;
                boolean z = false;
                if (t41Var.g) {
                    ze zeVar = t41Var.b.f;
                    if (zeVar == null || !zeVar.isEmpty()) {
                        Iterator it = zeVar.iterator();
                        i = 0;
                        while (it.hasNext()) {
                            if (!(((w31) it.next()).g instanceof n41) && (i = i + 1) < 0) {
                                throw new ArithmeticException("Count overflow has happened.");
                            }
                        }
                    } else {
                        i = 0;
                    }
                    if (i > 1) {
                        z = true;
                    }
                }
                vb0Var.d(z);
                return nc2.a;
            default:
                Context context = t41Var.a;
                w51 w51Var = t41Var.b.s;
                context.getClass();
                w51Var.getClass();
                return new h51();
        }
    }
}
