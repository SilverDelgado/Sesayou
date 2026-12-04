package defpackage;

import android.os.Bundle;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class g41 implements kd0 {
    public final /* synthetic */ byte f;
    public final /* synthetic */ Bundle g;

    public /* synthetic */ g41(Bundle bundle, byte b) {
        this.f = b;
        this.g = bundle;
    }

    @Override // defpackage.kd0
    public final Object k(Object obj) {
        boolean zContainsKey;
        byte b = this.f;
        Bundle bundle = this.g;
        String str = (String) obj;
        switch (b) {
            case 0:
                str.getClass();
                zContainsKey = bundle.containsKey(str);
                break;
            default:
                str.getClass();
                zContainsKey = bundle.containsKey(str);
                break;
        }
        return Boolean.valueOf(!zContainsKey);
    }
}
