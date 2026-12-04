package defpackage;

import java.util.LinkedHashMap;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public abstract class yw {
    public final LinkedHashMap a = new LinkedHashMap();

    public Object a(xw xwVar) {
        return null;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof yw) {
            return this.a.equals(((yw) obj).a);
        }
        return false;
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return "CreationExtras(extras=" + this.a + ")";
    }
}
