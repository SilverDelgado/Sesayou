package defpackage;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class sk extends wg {
    @Override // defpackage.wg
    public final List c(Executor executor) {
        return Arrays.asList(new wp(), new ay(executor));
    }

    @Override // defpackage.wg
    public final List d() {
        return Collections.singletonList(new rk((byte) 1));
    }
}
