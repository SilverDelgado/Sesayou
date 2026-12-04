package defpackage;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public abstract class uo1 {
    public final int a;
    public final String b;
    public final String c;

    public uo1(int i, String str, String str2) {
        this.a = i;
        this.b = str;
        this.c = str2;
    }

    public void a(kp1 kp1Var) {
        kp1Var.getClass();
        rc1.g(kp1Var, "CREATE TABLE IF NOT EXISTS `elementos` (`id` INTEGER NOT NULL, `titulo` TEXT NOT NULL, `contenido` TEXT NOT NULL, `fecha` TEXT NOT NULL, `propietario` TEXT NOT NULL, PRIMARY KEY(`id`))");
        rc1.g(kp1Var, "CREATE TABLE IF NOT EXISTS room_master_table (id INTEGER PRIMARY KEY,identity_hash TEXT)");
        rc1.g(kp1Var, "INSERT OR REPLACE INTO room_master_table (id,identity_hash) VALUES(42, '075b34455317ebbc5c5111fe67e04aed')");
    }

    public void b(kp1 kp1Var) {
        kp1Var.getClass();
        rc1.g(kp1Var, "DROP TABLE IF EXISTS `elementos`");
    }

    public void c(kp1 kp1Var) {
        kp1Var.getClass();
    }

    public void d(kp1 kp1Var) {
        kp1Var.getClass();
        throw new IllegalStateException("NOP delegate should never be called");
    }

    public void e(kp1 kp1Var) {
        kp1Var.getClass();
    }

    public void f(kp1 kp1Var) {
        kp1Var.getClass();
        throw new IllegalStateException("NOP delegate should never be called");
    }

    public gs g(kp1 kp1Var) {
        kp1Var.getClass();
        throw new IllegalStateException("NOP delegate should never be called");
    }
}
