package defpackage;

import java.io.IOException;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class d81 extends jb0 {
    public final /* synthetic */ e81 g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d81(e81 e81Var, mk mkVar) {
        super(mkVar);
        this.g = e81Var;
    }

    @Override // defpackage.zy1
    public final long x(ek ekVar, long j) throws IOException {
        try {
            ekVar.getClass();
            return this.f.x(ekVar, 8192L);
        } catch (IOException e) {
            this.g.h = e;
            throw e;
        }
    }
}
