package androidx.profileinstaller;

import android.content.Context;
import android.view.Choreographer;
import defpackage.dk0;
import defpackage.qj1;
import defpackage.sw0;
import java.util.Collections;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public class ProfileInstallerInitializer implements dk0 {
    @Override // defpackage.dk0
    public final List a() {
        return Collections.EMPTY_LIST;
    }

    @Override // defpackage.dk0
    public final Object b(Context context) {
        Choreographer.getInstance().postFrameCallback(new qj1(this, context.getApplicationContext()));
        return new sw0((byte) 14);
    }
}
