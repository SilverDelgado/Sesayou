package defpackage;

import java.util.regex.Pattern;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class cl1 extends on1 {
    public final /* synthetic */ byte f;
    public final long g;
    public final Object h;
    public final mk i;

    public /* synthetic */ cl1(Object obj, long j, mk mkVar, byte b) {
        this.f = b;
        this.h = obj;
        this.g = j;
        this.i = mkVar;
    }

    @Override // defpackage.on1
    public final long b() {
        switch (this.f) {
            case 0:
                break;
        }
        return this.g;
    }

    @Override // defpackage.on1
    public final iz0 d() {
        byte b = this.f;
        Object obj = this.h;
        switch (b) {
            case 0:
                String str = (String) obj;
                if (str == null) {
                    return null;
                }
                Pattern pattern = iz0.d;
                try {
                    return qk.B(str);
                } catch (IllegalArgumentException unused) {
                    return null;
                }
            default:
                return (iz0) obj;
        }
    }

    @Override // defpackage.on1
    public final mk k() {
        byte b = this.f;
        mk mkVar = this.i;
        switch (b) {
            case 0:
                return (sk1) mkVar;
            default:
                return (ek) mkVar;
        }
    }
}
