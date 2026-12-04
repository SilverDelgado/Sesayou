package defpackage;

import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class yo0 implements KSerializer {
    public static final yo0 a = new yo0();
    public static final sv1 b = rc1.e("kotlinx.serialization.json.JsonPrimitive", ej1.j, new SerialDescriptor[0]);

    @Override // kotlinx.serialization.KSerializer
    public final Object deserialize(Decoder decoder) {
        j02 j02VarJ = tx.J(decoder);
        go0 go0VarU0 = j02VarJ.u0();
        if (go0VarU0 instanceof xo0) {
            return (xo0) go0VarU0;
        }
        throw new eo0(tm0.u(-1, "Unexpected JSON element, expected JsonPrimitive, had " + bm1.a(go0VarU0.getClass()), null, null, j02VarJ.v0().a.c ? tm0.G(-1, go0VarU0.toString()).toString() : null));
    }

    @Override // kotlinx.serialization.KSerializer
    public final SerialDescriptor getDescriptor() {
        return b;
    }

    @Override // kotlinx.serialization.KSerializer
    public final void serialize(Encoder encoder, Object obj) {
        xo0 xo0Var = (xo0) obj;
        xo0Var.getClass();
        tx.K(encoder);
        if (xo0Var instanceof qo0) {
            encoder.s(ro0.a, qo0.INSTANCE);
        } else {
            encoder.s(oo0.a, (no0) xo0Var);
        }
    }
}
