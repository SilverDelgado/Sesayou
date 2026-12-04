package defpackage;

import java.util.Map;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.CompositeEncoder;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class oy0 implements KSerializer {
    public final KSerializer a;
    public final KSerializer b;
    public final /* synthetic */ byte c;
    public final sv1 d;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public oy0(final KSerializer kSerializer, final KSerializer kSerializer2, byte b) {
        this(kSerializer, kSerializer2, (char) 0);
        this.c = b;
        final byte b2 = 0;
        switch (b) {
            case 1:
                this(kSerializer, kSerializer2, (char) 0);
                final byte b3 = 1;
                this.d = rc1.c("kotlin.Pair", new SerialDescriptor[0], new kd0() { // from class: my0
                    @Override // defpackage.kd0
                    public final Object k(Object obj) {
                        byte b4 = b3;
                        nc2 nc2Var = nc2.a;
                        KSerializer kSerializer3 = kSerializer2;
                        KSerializer kSerializer4 = kSerializer;
                        un unVar = (un) obj;
                        switch (b4) {
                            case 0:
                                unVar.getClass();
                                un.a(unVar, "key", kSerializer4.getDescriptor());
                                un.a(unVar, "value", kSerializer3.getDescriptor());
                                break;
                            default:
                                unVar.getClass();
                                un.a(unVar, "first", kSerializer4.getDescriptor());
                                un.a(unVar, "second", kSerializer3.getDescriptor());
                                break;
                        }
                        return nc2Var;
                    }
                });
                break;
            default:
                this.d = rc1.d("kotlin.collections.Map.Entry", y02.d, new SerialDescriptor[0], new kd0() { // from class: my0
                    @Override // defpackage.kd0
                    public final Object k(Object obj) {
                        byte b4 = b2;
                        nc2 nc2Var = nc2.a;
                        KSerializer kSerializer3 = kSerializer2;
                        KSerializer kSerializer4 = kSerializer;
                        un unVar = (un) obj;
                        switch (b4) {
                            case 0:
                                unVar.getClass();
                                un.a(unVar, "key", kSerializer4.getDescriptor());
                                un.a(unVar, "value", kSerializer3.getDescriptor());
                                break;
                            default:
                                unVar.getClass();
                                un.a(unVar, "first", kSerializer4.getDescriptor());
                                un.a(unVar, "second", kSerializer3.getDescriptor());
                                break;
                        }
                        return nc2Var;
                    }
                });
                break;
        }
    }

    @Override // kotlinx.serialization.KSerializer
    public final Object deserialize(Decoder decoder) {
        Object ny0Var;
        SerialDescriptor descriptor = getDescriptor();
        ls lsVarA = decoder.a(descriptor);
        Object obj = np0.u;
        Object objS = obj;
        Object objS2 = objS;
        while (true) {
            int iK = lsVarA.k(getDescriptor());
            if (iK == -1) {
                if (objS == obj) {
                    throw new wv1("Element 'key' is missing");
                }
                if (objS2 == obj) {
                    throw new wv1("Element 'value' is missing");
                }
                switch (this.c) {
                    case 0:
                        ny0Var = new ny0(objS, objS2);
                        break;
                    default:
                        ny0Var = new ic1(objS, objS2);
                        break;
                }
                lsVarA.b(descriptor);
                return ny0Var;
            }
            if (iK == 0) {
                objS = lsVarA.s(getDescriptor(), 0, this.a, null);
            } else {
                if (iK != 1) {
                    throw new wv1(hz1.k("Invalid index: ", iK));
                }
                objS2 = lsVarA.s(getDescriptor(), 1, this.b, null);
            }
        }
    }

    @Override // kotlinx.serialization.KSerializer
    public final SerialDescriptor getDescriptor() {
        byte b = this.c;
        return this.d;
    }

    @Override // kotlinx.serialization.KSerializer
    public final void serialize(Encoder encoder, Object obj) {
        Object key;
        Object value;
        CompositeEncoder compositeEncoderA = encoder.a(getDescriptor());
        SerialDescriptor descriptor = getDescriptor();
        KSerializer kSerializer = this.a;
        byte b = this.c;
        switch (b) {
            case 0:
                Map.Entry entry = (Map.Entry) obj;
                entry.getClass();
                key = entry.getKey();
                break;
            default:
                ic1 ic1Var = (ic1) obj;
                ic1Var.getClass();
                key = ic1Var.f;
                break;
        }
        k02 k02Var = (k02) compositeEncoderA;
        k02Var.i(descriptor, 0, kSerializer, key);
        SerialDescriptor descriptor2 = getDescriptor();
        KSerializer kSerializer2 = this.b;
        switch (b) {
            case 0:
                Map.Entry entry2 = (Map.Entry) obj;
                entry2.getClass();
                value = entry2.getValue();
                break;
            default:
                ic1 ic1Var2 = (ic1) obj;
                ic1Var2.getClass();
                value = ic1Var2.g;
                break;
        }
        k02Var.i(descriptor2, 1, kSerializer2, value);
        compositeEncoderA.b(getDescriptor());
    }

    public oy0(KSerializer kSerializer, KSerializer kSerializer2, char c) {
        this.a = kSerializer;
        this.b = kSerializer2;
    }
}
