package es.uma.seguridad.appbase.modelo;

import defpackage.sm;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public interface EstadoUi<T> {

    /* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
    public static final class Cargando implements EstadoUi {
        public static final int $stable = 0;
        public static final Cargando INSTANCE = new Cargando();

        private Cargando() {
        }

        public boolean equals(Object obj) {
            return this == obj || (obj instanceof Cargando);
        }

        public int hashCode() {
            return 1002287830;
        }

        public String toString() {
            return "Cargando";
        }
    }

    /* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
    public static final class Error implements EstadoUi {
        public static final int $stable = 8;
        private final MotivoError motivo;

        public Error(MotivoError motivoError) {
            motivoError.getClass();
            this.motivo = motivoError;
        }

        public static /* synthetic */ Error copy$default(Error error, MotivoError motivoError, int i, Object obj) {
            if ((i & 1) != 0) {
                motivoError = error.motivo;
            }
            return error.copy(motivoError);
        }

        public final MotivoError component1() {
            return this.motivo;
        }

        public final Error copy(MotivoError motivoError) {
            motivoError.getClass();
            return new Error(motivoError);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof Error) && sm.d(this.motivo, ((Error) obj).motivo);
        }

        public final MotivoError getMotivo() {
            return this.motivo;
        }

        public int hashCode() {
            return this.motivo.hashCode();
        }

        public String toString() {
            return "Error(motivo=" + this.motivo + ")";
        }
    }

    /* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
    public static final class Exito<T> implements EstadoUi<T> {
        public static final int $stable = 0;
        private final T datos;

        public Exito(T t) {
            this.datos = t;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ Exito copy$default(Exito exito, Object obj, int i, Object obj2) {
            if ((i & 1) != 0) {
                obj = exito.datos;
            }
            return exito.copy(obj);
        }

        public final T component1() {
            return this.datos;
        }

        public final Exito<T> copy(T t) {
            return new Exito<>(t);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof Exito) && sm.d(this.datos, ((Exito) obj).datos);
        }

        public final T getDatos() {
            return this.datos;
        }

        public int hashCode() {
            T t = this.datos;
            if (t == null) {
                return 0;
            }
            return t.hashCode();
        }

        public String toString() {
            return "Exito(datos=" + this.datos + ")";
        }
    }

    /* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
    public static final class Reposo implements EstadoUi {
        public static final int $stable = 0;
        public static final Reposo INSTANCE = new Reposo();

        private Reposo() {
        }

        public boolean equals(Object obj) {
            return this == obj || (obj instanceof Reposo);
        }

        public int hashCode() {
            return 818480089;
        }

        public String toString() {
            return "Reposo";
        }
    }
}
