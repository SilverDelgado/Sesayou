package defpackage;

import java.nio.ByteBuffer;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class rk1 implements lk {
    public final gx1 f;
    public final ek g;
    public boolean h;

    public rk1(gx1 gx1Var) {
        gx1Var.getClass();
        this.f = gx1Var;
        this.g = new ek();
    }

    @Override // defpackage.lk
    public final lk J(int i, byte[] bArr) {
        if (this.h) {
            dk.t("closed");
            return null;
        }
        this.g.T(i, bArr);
        b();
        return this;
    }

    @Override // defpackage.lk
    public final lk M(String str) {
        str.getClass();
        if (this.h) {
            dk.t("closed");
            return null;
        }
        this.g.c0(str);
        b();
        return this;
    }

    @Override // defpackage.lk
    public final lk N(long j) {
        if (this.h) {
            dk.t("closed");
            return null;
        }
        this.g.X(j);
        b();
        return this;
    }

    @Override // defpackage.lk
    public final lk P(el elVar) {
        elVar.getClass();
        if (this.h) {
            dk.t("closed");
            return null;
        }
        elVar.i(this.g, elVar.a());
        b();
        return this;
    }

    @Override // defpackage.gx1
    public final e82 a() {
        return this.f.a();
    }

    public final lk b() {
        if (this.h) {
            dk.t("closed");
            return null;
        }
        ek ekVar = this.g;
        long jQ = ekVar.q();
        if (jQ > 0) {
            this.f.e(ekVar, jQ);
        }
        return this;
    }

    @Override // defpackage.gx1, java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        gx1 gx1Var = this.f;
        if (this.h) {
            return;
        }
        ek ekVar = this.g;
        long j = ekVar.g;
        if (j > 0) {
            gx1Var.e(ekVar, j);
        }
        th = null;
        try {
            gx1Var.close();
        } catch (Throwable th) {
            if (th == null) {
                th = th;
            }
        }
        this.h = true;
        if (th != null) {
            throw th;
        }
    }

    @Override // defpackage.gx1
    public final void e(ek ekVar, long j) {
        ekVar.getClass();
        if (this.h) {
            dk.t("closed");
        } else {
            this.g.e(ekVar, j);
            b();
        }
    }

    @Override // defpackage.lk
    public final lk f(long j) {
        if (this.h) {
            dk.t("closed");
            return null;
        }
        this.g.Y(j);
        b();
        return this;
    }

    @Override // defpackage.lk, defpackage.gx1, java.io.Flushable
    public final void flush() {
        if (this.h) {
            dk.t("closed");
            return;
        }
        ek ekVar = this.g;
        long j = ekVar.g;
        gx1 gx1Var = this.f;
        if (j > 0) {
            gx1Var.e(ekVar, j);
        }
        gx1Var.flush();
    }

    @Override // java.nio.channels.Channel
    public final boolean isOpen() {
        return !this.h;
    }

    @Override // defpackage.lk
    public final ek r() {
        return this.g;
    }

    public final String toString() {
        return "buffer(" + this.f + ')';
    }

    @Override // java.nio.channels.WritableByteChannel
    public final int write(ByteBuffer byteBuffer) {
        byteBuffer.getClass();
        if (this.h) {
            dk.t("closed");
            return 0;
        }
        int iWrite = this.g.write(byteBuffer);
        b();
        return iWrite;
    }

    @Override // defpackage.lk
    public final lk writeByte(int i) {
        if (this.h) {
            dk.t("closed");
            return null;
        }
        this.g.W(i);
        b();
        return this;
    }

    @Override // defpackage.lk
    public final lk writeInt(int i) {
        if (this.h) {
            dk.t("closed");
            return null;
        }
        this.g.Z(i);
        b();
        return this;
    }

    @Override // defpackage.lk
    public final lk writeShort(int i) {
        if (this.h) {
            dk.t("closed");
            return null;
        }
        this.g.a0(i);
        b();
        return this;
    }

    @Override // defpackage.lk
    public final lk write(byte[] bArr) {
        bArr.getClass();
        if (!this.h) {
            this.g.T(bArr.length, bArr);
            b();
            return this;
        }
        dk.t("closed");
        return null;
    }
}
