package defpackage;

import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class cf implements Iterator, cp0 {
    public int f;
    public int g;
    public boolean h;
    public final /* synthetic */ byte i;
    public final /* synthetic */ Object j;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public cf(gf gfVar, byte b) {
        this(gfVar.h);
        this.i = b;
        switch (b) {
            case 1:
                this.j = gfVar;
                this(gfVar.h);
                break;
            default:
                this.j = gfVar;
                break;
        }
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.g < this.f;
    }

    @Override // java.util.Iterator
    public final Object next() {
        Object objE;
        if (!hasNext()) {
            h81.b();
            return null;
        }
        int i = this.g;
        byte b = this.i;
        Object obj = this.j;
        switch (b) {
            case 0:
                objE = ((gf) obj).e(i);
                break;
            case 1:
                objE = ((gf) obj).h(i);
                break;
            default:
                objE = ((jf) obj).g[i];
                break;
        }
        this.g++;
        this.h = true;
        return objE;
    }

    @Override // java.util.Iterator
    public final void remove() {
        if (!this.h) {
            dk.t("Call next() before removing an element.");
            return;
        }
        int i = this.g - 1;
        this.g = i;
        byte b = this.i;
        Object obj = this.j;
        switch (b) {
            case 0:
                ((gf) obj).f(i);
                break;
            case 1:
                ((gf) obj).f(i);
                break;
            default:
                ((jf) obj).a(i);
                break;
        }
        this.f--;
        this.h = false;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public cf(jf jfVar) {
        this(jfVar.h);
        this.i = (byte) 2;
        this.j = jfVar;
    }

    public cf(int i) {
        this.f = i;
    }
}
