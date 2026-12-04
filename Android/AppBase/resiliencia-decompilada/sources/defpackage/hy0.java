package defpackage;

import java.nio.ByteBuffer;
import java.util.ConcurrentModificationException;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public abstract class hy0 {
    public int f;
    public int g;
    public int h;
    public Object i;

    public hy0() {
        if (v22.g == null) {
            v22.g = new v22((byte) 6);
        }
    }

    public int a(int i) {
        if (i < this.h) {
            return ((ByteBuffer) this.i).getShort(this.g + i);
        }
        return 0;
    }

    public void b() {
        if (((iy0) this.i).m != this.h) {
            throw new ConcurrentModificationException();
        }
    }

    public void c() {
        while (true) {
            int i = this.f;
            iy0 iy0Var = (iy0) this.i;
            if (i >= iy0Var.k || iy0Var.h[i] >= 0) {
                return;
            } else {
                this.f = i + 1;
            }
        }
    }

    public boolean hasNext() {
        return this.f < ((iy0) this.i).k;
    }

    public void remove() {
        iy0 iy0Var = (iy0) this.i;
        b();
        if (this.g == -1) {
            dk.t("Call next() before removing element from the iterator.");
            return;
        }
        iy0Var.c();
        iy0Var.k(this.g);
        this.g = -1;
        this.h = iy0Var.m;
    }
}
