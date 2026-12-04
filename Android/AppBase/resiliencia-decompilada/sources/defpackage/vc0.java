package defpackage;

import android.content.Context;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class vc0 implements z12 {
    public final Context f;
    public final String g;
    public final m3 h;
    public final u22 i;
    public boolean j;

    public vc0(Context context, String str, m3 m3Var) {
        m3Var.getClass();
        this.f = context;
        this.g = str;
        this.h = m3Var;
        this.i = new u22(new v8(this, (byte) 10));
    }

    @Override // defpackage.z12
    public final qc0 O() {
        return ((uc0) this.i.getValue()).b(true);
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        if (this.i.g != v01.B) {
            ((uc0) this.i.getValue()).close();
        }
    }

    @Override // defpackage.z12
    public final String getDatabaseName() {
        return this.g;
    }

    @Override // defpackage.z12
    public final void setWriteAheadLoggingEnabled(boolean z) {
        if (this.i.g != v01.B) {
            ((uc0) this.i.getValue()).setWriteAheadLoggingEnabled(z);
        }
        this.j = z;
    }
}
