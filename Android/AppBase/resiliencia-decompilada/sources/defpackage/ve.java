package defpackage;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class ve implements ue, we {
    public final float f;
    public final re g;
    public final float h;

    public ve(float f, re reVar) {
        this.f = f;
        this.g = reVar;
        this.h = f;
    }

    @Override // defpackage.ue, defpackage.we
    public final float a() {
        return this.h;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof ve) {
            ve veVar = (ve) obj;
            return h20.b(this.f, veVar.f) && this.g == veVar.g;
        }
        return false;
    }

    @Override // defpackage.ue
    public final void h(ez0 ez0Var, int i, int[] iArr, mq0 mq0Var, int[] iArr2) {
        int i2;
        int i3;
        if (iArr.length == 0) {
            return;
        }
        int iP = ez0Var.P(this.f);
        if (mq0Var == mq0.g) {
            int length = iArr.length - 1;
            i2 = 0;
            i3 = 0;
            while (-1 < length) {
                int i4 = iArr[length];
                int iMin = Math.min(i2, i - i4);
                iArr2[length] = iMin;
                int iMin2 = Math.min(iP, (i - iMin) - i4);
                int i5 = iArr2[length] + i4 + iMin2;
                length--;
                i3 = iMin2;
                i2 = i5;
            }
        } else {
            int length2 = iArr.length;
            i2 = 0;
            i3 = 0;
            int i6 = 0;
            int i7 = 0;
            while (i6 < length2) {
                int i8 = iArr[i6];
                int iMin3 = Math.min(i2, i - i8);
                iArr2[i7] = iMin3;
                int iMin4 = Math.min(iP, (i - iMin3) - i8);
                int i9 = iArr2[i7] + i8 + iMin4;
                i6++;
                i3 = iMin4;
                i2 = i9;
                i7++;
            }
        }
        int i10 = i2 - i3;
        if (i10 < i) {
            int iIntValue = ((Number) this.g.g(Integer.valueOf(i - i10), mq0Var)).intValue();
            int length3 = iArr2.length;
            for (int i11 = 0; i11 < length3; i11++) {
                iArr2[i11] = iArr2[i11] + iIntValue;
            }
        }
    }

    public final int hashCode() {
        return this.g.hashCode() + hz1.g(Float.hashCode(this.f) * 31, 31, true);
    }

    @Override // defpackage.we
    public final void j(int i, ez0 ez0Var, int[] iArr, int[] iArr2) {
        h(ez0Var, i, iArr, mq0.f, iArr2);
    }

    public final String toString() {
        return "Arrangement#spacedAligned(" + ((Object) h20.c(this.f)) + ", " + this.g + ')';
    }
}
