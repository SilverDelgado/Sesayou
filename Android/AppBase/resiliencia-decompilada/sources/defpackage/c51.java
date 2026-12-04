package defpackage;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class c51 implements zc0 {
    public final /* synthetic */ byte f;
    public final /* synthetic */ wz1 g;

    public /* synthetic */ c51(wz1 wz1Var, byte b) {
        this.f = b;
        this.g = wz1Var;
    }

    @Override // defpackage.zc0
    public final Object a() {
        byte b = this.f;
        wz1 wz1Var = this.g;
        switch (b) {
            case 0:
                List list = (List) wz1Var.getValue();
                ArrayList arrayList = new ArrayList();
                for (Object obj : list) {
                    if (sm.d(((w31) obj).g.f, "composable")) {
                        arrayList.add(obj);
                    }
                }
                return arrayList;
            case 1:
                x71 x71Var = (x71) wz1Var.getValue();
                long j = x71Var.a;
                return x71Var;
            case 2:
                pb pbVar = mu1.a;
                x71 x71Var2 = (x71) wz1Var.getValue();
                long j2 = x71Var2.a;
                return x71Var2;
            case 3:
                return Boolean.valueOf(((Number) wz1Var.getValue()).floatValue() > 0.0f);
            default:
                return Boolean.valueOf(((Number) wz1Var.getValue()).floatValue() > 0.0f);
        }
    }
}
