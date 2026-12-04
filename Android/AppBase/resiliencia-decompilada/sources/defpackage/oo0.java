package defpackage;

import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class oo0 implements KSerializer {
    public static final oo0 a = new oo0();
    public static final fj1 b;

    static {
        ej1 ej1Var = ej1.j;
        if (p02.O("kotlinx.serialization.json.JsonLiteral")) {
            dk.i("Blank serial names are prohibited");
            return;
        }
        Object it = ((ky0) gj1.a.values()).iterator();
        while (((hy0) it).hasNext()) {
            KSerializer kSerializer = (KSerializer) ((fy0) it).next();
            if ("kotlinx.serialization.json.JsonLiteral".equals(kSerializer.getDescriptor().b())) {
                dk.i(q02.x("\n                The name of serial descriptor should uniquely identify associated serializer.\n                For serial name kotlinx.serialization.json.JsonLiteral there already exists " + bm1.a(kSerializer.getClass()).c() + ".\n                Please refer to SerialDescriptor documentation for additional information.\n            "));
                return;
            }
        }
        b = new fj1("kotlinx.serialization.json.JsonLiteral", ej1Var);
    }

    @Override // kotlinx.serialization.KSerializer
    public final Object deserialize(Decoder decoder) {
        j02 j02VarJ = tx.J(decoder);
        go0 go0VarU0 = j02VarJ.u0();
        if (go0VarU0 instanceof no0) {
            return (no0) go0VarU0;
        }
        throw new eo0(tm0.u(-1, "Unexpected JSON element, expected JsonLiteral, had " + bm1.a(go0VarU0.getClass()), null, null, j02VarJ.v0().a.c ? tm0.G(-1, go0VarU0.toString()).toString() : null));
    }

    @Override // kotlinx.serialization.KSerializer
    public final SerialDescriptor getDescriptor() {
        return b;
    }

    @Override // kotlinx.serialization.KSerializer
    public final void serialize(Encoder encoder, Object obj) {
        Double dValueOf;
        no0 no0Var = (no0) obj;
        no0Var.getClass();
        String str = no0Var.g;
        tx.K(encoder);
        if (no0Var.f) {
            encoder.B(str);
            return;
        }
        Long lH = w02.H(str);
        if (lH != null) {
            encoder.v(lH.longValue());
            return;
        }
        yb2 yb2VarR = rc1.r(str);
        if (yb2VarR != null) {
            encoder.p(cc2.b).v(yb2VarR.f);
            return;
        }
        Boolean bool = null;
        try {
            dValueOf = v02.z(str) ? Double.valueOf(Double.parseDouble(str)) : null;
        } catch (NumberFormatException unused) {
        }
        if (dValueOf != null) {
            encoder.g(dValueOf.doubleValue());
            return;
        }
        if (str.equals("true")) {
            bool = Boolean.TRUE;
        } else if (str.equals("false")) {
            bool = Boolean.FALSE;
        }
        if (bool != null) {
            encoder.l(bool.booleanValue());
        } else {
            encoder.B(str);
        }
    }
}
