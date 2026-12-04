package es.uma.seguridad.appbase.modelo;

import defpackage.af;
import defpackage.qa1;
import defpackage.rt0;
import defpackage.sm;
import defpackage.to1;
import defpackage.v31;
import defpackage.vv1;
import java.util.List;
import kotlin.Lazy;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.internal.SerializationConstructorMarker;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
@vv1
public final class RespuestaElementos {
    private final List<Elemento> elementos;
    public static final Companion Companion = new Companion(null);
    public static final int $stable = 8;
    private static final Lazy[] $childSerializers = {to1.F(rt0.f, new v31((byte) 4))};

    public /* synthetic */ RespuestaElementos(int i, List list, SerializationConstructorMarker serializationConstructorMarker) {
        if (1 == (i & 1)) {
            this.elementos = list;
        } else {
            qa1.k(i, 1, RespuestaElementos$$serializer.INSTANCE.getDescriptor());
            throw null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ KSerializer _childSerializers$_anonymous_() {
        return new af(Elemento$$serializer.INSTANCE, (byte) 0);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ RespuestaElementos copy$default(RespuestaElementos respuestaElementos, List list, int i, Object obj) {
        if ((i & 1) != 0) {
            list = respuestaElementos.elementos;
        }
        return respuestaElementos.copy(list);
    }

    public final List<Elemento> component1() {
        return this.elementos;
    }

    public final RespuestaElementos copy(List<Elemento> list) {
        list.getClass();
        return new RespuestaElementos(list);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof RespuestaElementos) && sm.d(this.elementos, ((RespuestaElementos) obj).elementos);
    }

    public final List<Elemento> getElementos() {
        return this.elementos;
    }

    public int hashCode() {
        return this.elementos.hashCode();
    }

    public String toString() {
        return "RespuestaElementos(elementos=" + this.elementos + ")";
    }

    /* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
    public static final class Companion {
        private Companion() {
        }

        public final KSerializer serializer() {
            return RespuestaElementos$$serializer.INSTANCE;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public RespuestaElementos(List<Elemento> list) {
        list.getClass();
        this.elementos = list;
    }
}
