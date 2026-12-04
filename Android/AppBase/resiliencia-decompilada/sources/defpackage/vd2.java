package defpackage;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public interface vd2 {
    boolean a();

    long b(sb sbVar, sb sbVar2, sb sbVar3);

    sb l(long j, sb sbVar, sb sbVar2, sb sbVar3);

    sb p(long j, sb sbVar, sb sbVar2, sb sbVar3);

    default sb q(sb sbVar, sb sbVar2, sb sbVar3) {
        return l(b(sbVar, sbVar2, sbVar3), sbVar, sbVar2, sbVar3);
    }
}
