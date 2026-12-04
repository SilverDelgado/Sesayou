package es.uma.seguridad.appbase.modelo;

import defpackage.qa1;
import defpackage.sm;
import defpackage.vv1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.CompositeEncoder;
import kotlinx.serialization.internal.SerializationConstructorMarker;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
@vv1
public final class PeticionLogin {
    public static final int $stable = 0;
    public static final Companion Companion = new Companion(null);
    private final String clave;
    private final String usuario;

    public /* synthetic */ PeticionLogin(int i, String str, String str2, SerializationConstructorMarker serializationConstructorMarker) {
        if (3 != (i & 3)) {
            qa1.k(i, 3, PeticionLogin$$serializer.INSTANCE.getDescriptor());
            throw null;
        }
        this.usuario = str;
        this.clave = str2;
    }

    public static /* synthetic */ PeticionLogin copy$default(PeticionLogin peticionLogin, String str, String str2, int i, Object obj) {
        if ((i & 1) != 0) {
            str = peticionLogin.usuario;
        }
        if ((i & 2) != 0) {
            str2 = peticionLogin.clave;
        }
        return peticionLogin.copy(str, str2);
    }

    public static final /* synthetic */ void write$Self$app(PeticionLogin peticionLogin, CompositeEncoder compositeEncoder, SerialDescriptor serialDescriptor) {
        compositeEncoder.C(serialDescriptor, 0, peticionLogin.usuario);
        compositeEncoder.C(serialDescriptor, 1, peticionLogin.clave);
    }

    public final String component1() {
        return this.usuario;
    }

    public final String component2() {
        return this.clave;
    }

    public final PeticionLogin copy(String str, String str2) {
        str.getClass();
        str2.getClass();
        return new PeticionLogin(str, str2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof PeticionLogin)) {
            return false;
        }
        PeticionLogin peticionLogin = (PeticionLogin) obj;
        return sm.d(this.usuario, peticionLogin.usuario) && sm.d(this.clave, peticionLogin.clave);
    }

    public final String getClave() {
        return this.clave;
    }

    public final String getUsuario() {
        return this.usuario;
    }

    public int hashCode() {
        return this.clave.hashCode() + (this.usuario.hashCode() * 31);
    }

    public String toString() {
        return "PeticionLogin(usuario=" + this.usuario + ", clave=" + this.clave + ")";
    }

    /* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
    public static final class Companion {
        private Companion() {
        }

        public final KSerializer serializer() {
            return PeticionLogin$$serializer.INSTANCE;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public PeticionLogin(String str, String str2) {
        str.getClass();
        str2.getClass();
        this.usuario = str;
        this.clave = str2;
    }
}
