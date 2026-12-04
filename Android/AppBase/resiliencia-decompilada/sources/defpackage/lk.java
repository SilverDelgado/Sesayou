package defpackage;

import java.nio.channels.WritableByteChannel;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public interface lk extends gx1, WritableByteChannel {
    lk J(int i, byte[] bArr);

    lk M(String str);

    lk N(long j);

    lk P(el elVar);

    lk f(long j);

    @Override // defpackage.gx1, java.io.Flushable
    void flush();

    ek r();

    lk write(byte[] bArr);

    lk writeByte(int i);

    lk writeInt(int i);

    lk writeShort(int i);
}
