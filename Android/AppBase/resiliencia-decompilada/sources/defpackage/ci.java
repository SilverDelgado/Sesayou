package defpackage;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class ci implements ol0 {
    public final String a;
    public final String b;

    public /* synthetic */ ci(String str, String str2) {
        this.a = str;
        this.b = str2;
    }

    @Override // defpackage.ol0
    public ll0 toInstant() {
        throw new ml0(this.a + " when parsing an Instant from \"" + tm0.U(this.b, 64) + '\"');
    }
}
