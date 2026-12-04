package defpackage;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public abstract class o01 implements nz {
    public ev g;
    public int h;
    public o01 j;
    public o01 k;
    public v71 l;
    public s61 m;
    public boolean n;
    public boolean o;
    public boolean p;
    public boolean q;
    public s4 r;
    public boolean s;
    public o01 f = this;
    public int i = -1;

    public void A0() {
        if (!this.s) {
            kk0.b("Must run markAsAttached() prior to runAttachLifecycle");
        }
        if (!this.p) {
            kk0.b("Must run runAttachLifecycle() only once after markAsAttached()");
        }
        this.p = false;
        w0();
        this.q = true;
    }

    public void B0() {
        if (!this.s) {
            kk0.b("node detached multiple times");
        }
        if (this.m == null) {
            kk0.b("detach invoked on a node without a coordinator");
        }
        if (!this.q) {
            kk0.b("Must run runDetachLifecycle() once after runAttachLifecycle() and before markAsDetached()");
        }
        this.q = false;
        s4 s4Var = this.r;
        if (s4Var != null) {
            s4Var.a();
        }
        x0();
    }

    public void C0(o01 o01Var) {
        this.f = o01Var;
    }

    public void D0(s61 s61Var) {
        this.m = s61Var;
    }

    public final rw s0() {
        ev evVar = this.g;
        if (evVar != null) {
            return evVar;
        }
        ev evVarB = p5.b(((b5) to1.R(this)).getCoroutineContext().q(new on0((mn0) ((b5) to1.R(this)).getCoroutineContext().u(o3.V))));
        this.g = evVarB;
        return evVarB;
    }

    public boolean t0() {
        return !(this instanceof tg);
    }

    public void u0() {
        if (this.s) {
            kk0.b("node attached multiple times");
        }
        if (this.m == null) {
            kk0.b("attach invoked on a node without a coordinator");
        }
        this.s = true;
        this.p = true;
    }

    public void v0() {
        if (!this.s) {
            kk0.b("Cannot detach a node that is not attached");
        }
        if (this.p) {
            kk0.b("Must run runAttachLifecycle() before markAsDetached()");
        }
        if (this.q) {
            kk0.b("Must run runDetachLifecycle() before markAsDetached()");
        }
        this.s = false;
        ev evVar = this.g;
        if (evVar != null) {
            p5.n(evVar, new s01("The Modifier.Node was detached", (byte) 2));
            this.g = null;
        }
    }

    public void z0() {
        if (!this.s) {
            kk0.b("reset() called on an unattached node");
        }
        y0();
    }

    public void w0() {
    }

    public void x0() {
    }

    public void y0() {
    }
}
