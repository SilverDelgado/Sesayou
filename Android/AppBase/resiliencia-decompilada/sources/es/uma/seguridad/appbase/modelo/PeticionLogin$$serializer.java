package es.uma.seguridad.appbase.modelo;

import defpackage.d00;
import defpackage.ls;
import defpackage.ne0;
import defpackage.o02;
import defpackage.pc2;
import defpackage.to1;
import defpackage.wg1;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.CompositeEncoder;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
@d00
public final /* synthetic */ class PeticionLogin$$serializer implements ne0 {
    public static final int $stable;
    public static final PeticionLogin$$serializer INSTANCE;
    private static final SerialDescriptor descriptor;

    static {
        PeticionLogin$$serializer peticionLogin$$serializer = new PeticionLogin$$serializer();
        INSTANCE = peticionLogin$$serializer;
        $stable = 8;
        wg1 wg1Var = new wg1("es.uma.seguridad.appbase.modelo.PeticionLogin", peticionLogin$$serializer, 2);
        wg1Var.j("usuario", false);
        wg1Var.j("clave", false);
        descriptor = wg1Var;
    }

    private PeticionLogin$$serializer() {
    }

    @Override // defpackage.ne0
    public final KSerializer[] childSerializers() {
        o02 o02Var = o02.a;
        return new KSerializer[]{o02Var, o02Var};
    }

    @Override // kotlinx.serialization.KSerializer
    public final PeticionLogin deserialize(Decoder decoder) {
        decoder.getClass();
        SerialDescriptor serialDescriptor = descriptor;
        ls lsVarA = decoder.a(serialDescriptor);
        boolean z = true;
        int i = 0;
        String strG = null;
        String strG2 = null;
        while (z) {
            int iK = lsVarA.k(serialDescriptor);
            if (iK == -1) {
                z = false;
            } else if (iK == 0) {
                strG = lsVarA.g(serialDescriptor, 0);
                i |= 1;
            } else {
                if (iK != 1) {
                    throw new pc2(iK);
                }
                strG2 = lsVarA.g(serialDescriptor, 1);
                i |= 2;
            }
        }
        lsVarA.b(serialDescriptor);
        return new PeticionLogin(i, strG, strG2, null);
    }

    @Override // kotlinx.serialization.KSerializer
    public final SerialDescriptor getDescriptor() {
        return descriptor;
    }

    @Override // kotlinx.serialization.KSerializer
    public final void serialize(Encoder encoder, PeticionLogin peticionLogin) {
        encoder.getClass();
        peticionLogin.getClass();
        SerialDescriptor serialDescriptor = descriptor;
        CompositeEncoder compositeEncoderA = encoder.a(serialDescriptor);
        PeticionLogin.write$Self$app(peticionLogin, compositeEncoderA, serialDescriptor);
        compositeEncoderA.b(serialDescriptor);
    }

    @Override // defpackage.ne0
    public KSerializer[] typeParametersSerializers() {
        return to1.f;
    }
}
