package defpackage;

import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class c41 implements nu0 {
    public final /* synthetic */ byte f;
    public final /* synthetic */ Object g;

    public /* synthetic */ c41(Object obj, byte b) {
        this.f = b;
        this.g = obj;
    }

    @Override // defpackage.nu0
    public final void p(pu0 pu0Var, hu0 hu0Var) {
        byte b = this.f;
        int i = 0;
        Object obj = this.g;
        switch (b) {
            case 0:
                e41 e41Var = (e41) obj;
                e41Var.q = hu0Var.a();
                if (e41Var.c != null) {
                    ArrayList arrayListW0 = oo.w0(e41Var.f);
                    int size = arrayListW0.size();
                    while (i < size) {
                        Object obj2 = arrayListW0.get(i);
                        i++;
                        w31 w31Var = (w31) obj2;
                        w31Var.getClass();
                        w31Var.i = hu0Var.a();
                        w31Var.c();
                    }
                }
                break;
            default:
                mq1 mq1Var = (mq1) obj;
                if (hu0Var == hu0.ON_START) {
                    mq1Var.h = true;
                } else if (hu0Var == hu0.ON_STOP) {
                    mq1Var.h = false;
                }
                break;
        }
    }
}
