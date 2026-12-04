package es.uma.seguridad.appbase.modelo;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public interface MotivoError {

    /* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
    public static final class CredencialesNoValidas implements MotivoError {
        public static final int $stable = 0;
        public static final CredencialesNoValidas INSTANCE = new CredencialesNoValidas();

        private CredencialesNoValidas() {
        }

        public boolean equals(Object obj) {
            return this == obj || (obj instanceof CredencialesNoValidas);
        }

        public int hashCode() {
            return -822883656;
        }

        public String toString() {
            return "CredencialesNoValidas";
        }
    }

    /* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
    public static final class Desconocido implements MotivoError {
        public static final int $stable = 0;
        public static final Desconocido INSTANCE = new Desconocido();

        private Desconocido() {
        }

        public boolean equals(Object obj) {
            return this == obj || (obj instanceof Desconocido);
        }

        public int hashCode() {
            return 115911185;
        }

        public String toString() {
            return "Desconocido";
        }
    }

    /* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
    public static final class SesionCaducada implements MotivoError {
        public static final int $stable = 0;
        public static final SesionCaducada INSTANCE = new SesionCaducada();

        private SesionCaducada() {
        }

        public boolean equals(Object obj) {
            return this == obj || (obj instanceof SesionCaducada);
        }

        public int hashCode() {
            return 1789197552;
        }

        public String toString() {
            return "SesionCaducada";
        }
    }

    /* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
    public static final class SinConexion implements MotivoError {
        public static final int $stable = 0;
        public static final SinConexion INSTANCE = new SinConexion();

        private SinConexion() {
        }

        public boolean equals(Object obj) {
            return this == obj || (obj instanceof SinConexion);
        }

        public int hashCode() {
            return -1351236852;
        }

        public String toString() {
            return "SinConexion";
        }
    }
}
