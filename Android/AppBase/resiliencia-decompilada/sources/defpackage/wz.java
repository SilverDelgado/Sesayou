package defpackage;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class wz implements r40 {
    public final int a;
    public final int b;

    public wz(int i, int i2) {
        this.a = i;
        this.b = i2;
        if (i >= 0 && i2 >= 0) {
            return;
        }
        lk0.a("Expected lengthBeforeCursor and lengthAfterCursor to be non-negative, were " + i + " and " + i2 + " respectively.");
    }

    @Override // defpackage.r40
    public final void a(s40 s40Var) {
        int i = 0;
        for (int i2 = 0; i2 < this.a; i2++) {
            int i3 = i + 1;
            int i4 = s40Var.b;
            if (i4 <= i3) {
                i = i4;
                break;
            }
            i = (Character.isHighSurrogate(s40Var.b((i4 - i3) + (-1))) && Character.isLowSurrogate(s40Var.b(s40Var.b - i3))) ? i + 2 : i3;
        }
        int iC = 0;
        for (int i5 = 0; i5 < this.b; i5++) {
            int i6 = iC + 1;
            int i7 = s40Var.c;
            ae aeVar = s40Var.a;
            if (i7 + i6 >= aeVar.c()) {
                iC = aeVar.c() - s40Var.c;
                break;
            }
            iC = (Character.isHighSurrogate(s40Var.b((s40Var.c + i6) + (-1))) && Character.isLowSurrogate(s40Var.b(s40Var.c + i6))) ? iC + 2 : i6;
        }
        int i8 = s40Var.c;
        s40Var.a(i8, iC + i8);
        int i9 = s40Var.b;
        s40Var.a(i9 - i, i9);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof wz)) {
            return false;
        }
        wz wzVar = (wz) obj;
        return this.a == wzVar.a && this.b == wzVar.b;
    }

    public final int hashCode() {
        return (this.a * 31) + this.b;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("DeleteSurroundingTextInCodePointsCommand(lengthBeforeCursor=");
        sb.append(this.a);
        sb.append(", lengthAfterCursor=");
        return hz1.o(sb, this.b, ')');
    }
}
