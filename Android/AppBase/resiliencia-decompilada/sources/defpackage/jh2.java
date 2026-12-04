package defpackage;

import android.view.DisplayCutout;
import android.view.WindowInsets;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public class jh2 extends ih2 {
    public jh2(th2 th2Var, WindowInsets windowInsets) {
        super(th2Var, windowInsets);
    }

    @Override // defpackage.qh2
    public th2 a() {
        return th2.c(this.c.consumeDisplayCutout(), null);
    }

    @Override // defpackage.hh2, defpackage.qh2
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof jh2)) {
            return false;
        }
        jh2 jh2Var = (jh2) obj;
        return Objects.equals(this.c, jh2Var.c) && Objects.equals(this.g, jh2Var.g) && hh2.L(this.h, jh2Var.h);
    }

    @Override // defpackage.qh2
    public m10 g() {
        DisplayCutout displayCutout = this.c.getDisplayCutout();
        if (displayCutout == null) {
            return null;
        }
        return new m10(displayCutout);
    }

    @Override // defpackage.qh2
    public int hashCode() {
        return this.c.hashCode();
    }
}
