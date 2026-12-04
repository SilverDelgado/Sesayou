package defpackage;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class mu {
    public final qj a;
    public final zl b;

    public mu(qj qjVar, zl zlVar) {
        this.a = qjVar;
        this.b = zlVar;
    }

    public final String toString() {
        zl zlVar = this.b;
        String str = ((nw) zlVar.j.u(nw.g)) != null ? "Room Invalidation Tracker Refresh" : null;
        StringBuilder sb = new StringBuilder("Request@");
        int iHashCode = hashCode();
        yi.i(16);
        String string = Integer.toString(iHashCode, 16);
        string.getClass();
        sb.append(string);
        sb.append(str != null ? hz1.m("[", str, "](") : "(");
        sb.append("currentBounds()=");
        sb.append(this.a.a());
        sb.append(", continuation=");
        sb.append(zlVar);
        sb.append(')');
        return sb.toString();
    }
}
