package defpackage;

import android.database.sqlite.SQLiteProgram;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public class wc0 implements a22 {
    public final SQLiteProgram f;

    public wc0(SQLiteProgram sQLiteProgram) {
        this.f = sQLiteProgram;
    }

    @Override // defpackage.a22
    public final void A(int i, long j) {
        this.f.bindLong(i, j);
    }

    @Override // defpackage.a22
    public final void H(int i, byte[] bArr) {
        this.f.bindBlob(i, bArr);
    }

    @Override // defpackage.a22
    public final void I(String str, int i) {
        str.getClass();
        this.f.bindString(i, str);
    }

    @Override // defpackage.a22
    public final void c() {
        this.f.clearBindings();
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        this.f.close();
    }

    @Override // defpackage.a22
    public final void m(int i) {
        this.f.bindNull(i);
    }

    @Override // defpackage.a22
    public final void o(int i, double d) {
        this.f.bindDouble(i, d);
    }
}
