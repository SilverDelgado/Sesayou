package defpackage;

import android.database.sqlite.SQLiteDatabase;
import java.io.Closeable;
import kotlin.Lazy;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class qc0 implements Closeable {
    public static final String[] g = new String[0];
    public static final Lazy h;
    public static final Lazy i;
    public final SQLiteDatabase f;

    static {
        z2 z2Var = new z2((byte) 10);
        rt0 rt0Var = rt0.f;
        h = to1.F(rt0Var, z2Var);
        i = to1.F(rt0Var, new z2((byte) 11));
    }

    public qc0(SQLiteDatabase sQLiteDatabase) {
        this.f = sQLiteDatabase;
    }

    public final void b() {
        this.f.beginTransaction();
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        this.f.close();
    }

    public final void d() {
        this.f.endTransaction();
    }

    public final boolean isOpen() {
        return this.f.isOpen();
    }

    public final boolean t() {
        return this.f.inTransaction();
    }
}
