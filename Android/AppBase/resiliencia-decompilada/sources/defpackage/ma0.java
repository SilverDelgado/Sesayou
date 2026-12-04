package defpackage;

import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class ma0 implements hu {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ ma0(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // defpackage.hu
    public final void accept(Object obj) {
        switch (this.a) {
            case 0:
                na0 na0Var = (na0) obj;
                if (na0Var == null) {
                    na0Var = new na0(-3);
                }
                ((sk0) this.b).L(na0Var);
                return;
            default:
                na0 na0Var2 = (na0) obj;
                synchronized (oa0.c) {
                    try {
                        ax1 ax1Var = oa0.d;
                        ArrayList arrayList = (ArrayList) ax1Var.get((String) this.b);
                        if (arrayList == null) {
                            return;
                        }
                        ax1Var.remove((String) this.b);
                        for (int i = 0; i < arrayList.size(); i++) {
                            ((hu) arrayList.get(i)).accept(na0Var2);
                        }
                        return;
                    } catch (Throwable th) {
                        throw th;
                    }
                }
        }
    }
}
