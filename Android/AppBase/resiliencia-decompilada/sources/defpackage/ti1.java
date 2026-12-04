package defpackage;

import android.os.Build;
import java.util.Locale;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public abstract class ti1 {
    public static final si1 a;

    /* JADX WARN: Code duplicated, block: B:7:0x001b  */
    static {
        si1 si1Var;
        String str = Build.FINGERPRINT;
        if (str != null) {
            String lowerCase = str.toLowerCase(Locale.ROOT);
            lowerCase.getClass();
            if (lowerCase.equals("robolectric")) {
                si1Var = new si1();
            } else {
                si1Var = null;
            }
        } else {
            si1Var = null;
        }
        a = si1Var;
    }
}
