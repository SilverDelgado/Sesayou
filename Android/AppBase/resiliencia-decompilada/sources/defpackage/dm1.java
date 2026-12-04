package defpackage;

import java.io.Serializable;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class dm1 implements Serializable {
    public final Pattern f;

    public dm1(String str, int i) {
        str.getClass();
        Pattern patternCompile = Pattern.compile(str, 66);
        patternCompile.getClass();
        this.f = patternCompile;
    }

    public final ke a(String str) {
        str.getClass();
        Matcher matcher = this.f.matcher(str);
        matcher.getClass();
        if (matcher.matches()) {
            return new ke(matcher, str);
        }
        return null;
    }

    public final boolean b(CharSequence charSequence) {
        charSequence.getClass();
        return this.f.matcher(charSequence).matches();
    }

    public final String toString() {
        String string = this.f.toString();
        string.getClass();
        return string;
    }

    public dm1(String str) {
        str.getClass();
        Pattern patternCompile = Pattern.compile(str);
        patternCompile.getClass();
        this.f = patternCompile;
    }
}
