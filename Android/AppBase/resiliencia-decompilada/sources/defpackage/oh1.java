package defpackage;

import kotlin.Lazy;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class oh1 implements KSerializer {
    public final tn a;
    public final Lazy b = to1.F(rt0.f, new v8((Object) this, (byte) 24));

    public oh1(tn tnVar) {
        this.a = tnVar;
    }

    @Override // kotlinx.serialization.KSerializer
    public final Object deserialize(Decoder decoder) {
        ls lsVarA = decoder.a(getDescriptor());
        String strG = null;
        while (true) {
            int iK = lsVarA.k(getDescriptor());
            if (iK == -1) {
                throw new IllegalArgumentException(("Polymorphic value has not been read for class " + strG).toString());
            }
            if (iK != 0) {
                if (iK == 1) {
                    if (strG == null) {
                        throw new IllegalArgumentException("Cannot read polymorphic value before its type token");
                    }
                    ec1.h(this, lsVarA, strG);
                    throw null;
                }
                StringBuilder sb = new StringBuilder("Invalid index in polymorphic deserialization of ");
                if (strG == null) {
                    strG = "unknown class";
                }
                sb.append(strG);
                sb.append("\n Expected 0, 1 or DECODE_DONE(-1), but found ");
                sb.append(iK);
                throw new wv1(sb.toString());
            }
            strG = lsVarA.g(getDescriptor(), iK);
        }
    }

    @Override // kotlinx.serialization.KSerializer
    public final SerialDescriptor getDescriptor() {
        return (SerialDescriptor) this.b.getValue();
    }

    @Override // kotlinx.serialization.KSerializer
    public final void serialize(Encoder encoder, Object obj) {
        obj.getClass();
        ec1.i(this, encoder, obj);
        throw null;
    }

    public final String toString() {
        return "kotlinx.serialization.PolymorphicSerializer(baseClass: " + this.a + ')';
    }
}
