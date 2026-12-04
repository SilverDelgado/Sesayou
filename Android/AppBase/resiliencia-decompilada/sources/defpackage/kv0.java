package defpackage;

import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class kv0 implements Iterator, cp0 {
    public final CharSequence f;
    public byte g;
    public int h;
    public int i;
    public int j;

    public kv0(CharSequence charSequence) {
        this.f = charSequence;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        int i;
        int i2;
        byte b = this.g;
        if (b != 0) {
            return b == 1;
        }
        if (this.j < 0) {
            this.g = (byte) 2;
            return false;
        }
        CharSequence charSequence = this.f;
        int length = charSequence.length();
        int length2 = charSequence.length();
        for (int i3 = this.h; i3 < length2; i3++) {
            char cCharAt = charSequence.charAt(i3);
            if (cCharAt == '\n' || cCharAt == '\r') {
                i = (cCharAt == '\r' && (i2 = i3 + 1) < charSequence.length() && charSequence.charAt(i2) == '\n') ? 2 : 1;
                length = i3;
                this.g = (byte) 1;
                this.j = i;
                this.i = length;
                return true;
            }
        }
        i = -1;
        this.g = (byte) 1;
        this.j = i;
        this.i = length;
        return true;
    }

    @Override // java.util.Iterator
    public final Object next() {
        if (!hasNext()) {
            h81.b();
            return null;
        }
        this.g = (byte) 0;
        int i = this.i;
        int i2 = this.h;
        this.h = this.j + i;
        return this.f.subSequence(i2, i).toString();
    }

    @Override // java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}
