package defpackage;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class w72 implements hw {
    public final ThreadLocal f;

    public w72(ThreadLocal threadLocal) {
        this.f = threadLocal;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof w72) && sm.d(this.f, ((w72) obj).f);
    }

    public final int hashCode() {
        return this.f.hashCode();
    }

    public final String toString() {
        return "ThreadLocalKey(threadLocal=" + this.f + ')';
    }
}
