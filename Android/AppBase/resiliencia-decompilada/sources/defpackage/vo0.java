package defpackage;

import java.util.Map;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class vo0 implements KSerializer {
    public static final vo0 a = new vo0();
    public static final uo0 b = uo0.b;

    @Override // kotlinx.serialization.KSerializer
    public final Object deserialize(Decoder decoder) {
        tx.J(decoder);
        return new to0((Map) new pv0(o02.a, jo0.a).e(decoder));
    }

    @Override // kotlinx.serialization.KSerializer
    public final SerialDescriptor getDescriptor() {
        return b;
    }

    @Override // kotlinx.serialization.KSerializer
    public final void serialize(Encoder encoder, Object obj) {
        to0 to0Var = (to0) obj;
        to0Var.getClass();
        tx.K(encoder);
        new pv0(o02.a, jo0.a).serialize(encoder, to0Var);
    }
}
