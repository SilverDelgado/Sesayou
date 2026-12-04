package defpackage;

import android.os.Bundle;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class r41 implements kd0 {
    public final /* synthetic */ byte f;
    public final /* synthetic */ yl1 g;

    public /* synthetic */ r41(yl1 yl1Var, byte b) {
        this.f = b;
        this.g = yl1Var;
    }

    @Override // defpackage.kd0
    public final Object k(Object obj) {
        byte b = this.f;
        yl1 yl1Var = this.g;
        switch (b) {
            case 0:
                String str = (String) obj;
                str.getClass();
                Object obj2 = yl1Var.f;
                boolean z = true;
                if (obj2 != null && ((Bundle) obj2).containsKey(str)) {
                    z = false;
                }
                return Boolean.valueOf(z);
            default:
                aa2 aa2Var = (aa2) obj;
                aa2Var.getClass();
                qs0 qs0Var = ((ca2) aa2Var).t;
                List listF = (List) yl1Var.f;
                if (listF != null) {
                    listF.add(qs0Var);
                } else {
                    listF = d91.F(qs0Var);
                }
                yl1Var.f = listF;
                return z92.g;
        }
    }
}
