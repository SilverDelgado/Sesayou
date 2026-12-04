package defpackage;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class w10 extends fq0 implements zc0 {
    public final /* synthetic */ boolean g;
    public final /* synthetic */ c81 h;
    public final /* synthetic */ String i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w10(boolean z, c81 c81Var, String str) {
        super(0);
        this.g = z;
        this.h = c81Var;
        this.i = str;
    }

    @Override // defpackage.zc0
    public final Object a() {
        if (this.g) {
            c81 c81Var = this.h;
            String str = this.i;
            mq1 mq1Var = (mq1) c81Var.g;
            synchronized (mq1Var.c) {
            }
        }
        return nc2.a;
    }
}
