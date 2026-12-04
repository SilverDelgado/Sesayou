package defpackage;

import java.nio.channels.ReadableByteChannel;
import java.nio.charset.Charset;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public interface mk extends zy1, ReadableByteChannel {
    int E(sa1 sa1Var);

    void L(long j);

    long R();

    String S(Charset charset);

    el j(long j);

    long l(ek ekVar);

    String n();

    byte readByte();

    int readInt();

    short readShort();

    void skip(long j);

    String z(long j);
}
