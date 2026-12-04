package defpackage;

import android.os.LocaleList;
import java.util.Locale;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class pw0 {
    public final qw0 a;

    static {
        new LocaleList(new Locale[0]);
    }

    public pw0(qw0 qw0Var) {
        this.a = qw0Var;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof pw0) {
            return this.a.equals(((pw0) obj).a);
        }
        return false;
    }

    public final int hashCode() {
        return this.a.a.hashCode();
    }

    public final String toString() {
        return this.a.a.toString();
    }
}
