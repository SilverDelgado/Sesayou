package defpackage;

import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class fj0 implements Iterable, cp0 {
    public final /* synthetic */ byte f;
    public final Object g;

    public /* synthetic */ fj0(Object obj, byte b) {
        this.f = b;
        this.g = obj;
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        byte b = this.f;
        Object obj = this.g;
        switch (b) {
            case 0:
                return new z(np0.z((Object[]) ((v8) obj).g));
            default:
                return new z((l60) obj);
        }
    }
}
