package defpackage;

import java.io.Serializable;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public abstract class ql implements bp0, Serializable {
    public transient bp0 f;
    public final Object g;
    public final Class h;
    public final String i;
    public final String j;
    public final boolean k;

    public ql(Object obj, Class cls, String str, String str2, boolean z) {
        this.g = obj;
        this.h = cls;
        this.i = str;
        this.j = str2;
        this.k = z;
    }

    public bp0 e() {
        bm1.a.getClass();
        return this;
    }

    public final rn f() {
        boolean z = this.k;
        Class cls = this.h;
        if (!z) {
            return bm1.a(cls);
        }
        bm1.a.getClass();
        return new wb1(cls);
    }
}
