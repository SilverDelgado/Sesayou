package defpackage;

import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class jo0 implements KSerializer {
    public static final jo0 a = new jo0();
    public static final sv1 b = rc1.d("kotlinx.serialization.json.JsonElement", nh1.c, new SerialDescriptor[0], new q2(25));

    @Override // kotlinx.serialization.KSerializer
    public final Object deserialize(Decoder decoder) {
        return tx.J(decoder).u0();
    }

    @Override // kotlinx.serialization.KSerializer
    public final SerialDescriptor getDescriptor() {
        return b;
    }

    @Override // kotlinx.serialization.KSerializer
    public final void serialize(Encoder encoder, Object obj) {
        go0 go0Var = (go0) obj;
        go0Var.getClass();
        tx.K(encoder);
        if (go0Var instanceof xo0) {
            encoder.s(yo0.a, go0Var);
            return;
        }
        if (go0Var instanceof to0) {
            encoder.s(vo0.a, go0Var);
        } else if (go0Var instanceof yn0) {
            encoder.s(ao0.a, go0Var);
        } else {
            dk.n();
        }
    }
}
