package defpackage;

import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.CompositeEncoder;
import kotlinx.serialization.encoding.Encoder;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class k02 implements Encoder, CompositeEncoder {
    public final gs a;
    public final mo0 b;
    public final vi2 c;
    public final k02[] d;
    public final sw0 e;
    public boolean f;
    public String g;
    public String h;

    public k02(gs gsVar, mo0 mo0Var, vi2 vi2Var, k02[] k02VarArr) {
        gsVar.getClass();
        this.a = gsVar;
        this.b = mo0Var;
        this.c = vi2Var;
        this.d = k02VarArr;
        this.e = mo0Var.b;
        int iOrdinal = vi2Var.ordinal();
        if (k02VarArr != null) {
            k02 k02Var = k02VarArr[iOrdinal];
            if (k02Var == null && k02Var == this) {
                return;
            }
            k02VarArr[iOrdinal] = this;
        }
    }

    @Override // kotlinx.serialization.encoding.CompositeEncoder
    public final void A(cj1 cj1Var, int i, float f) {
        D(cj1Var, i);
        t(f);
    }

    @Override // kotlinx.serialization.encoding.Encoder
    public final void B(String str) {
        str.getClass();
        this.a.h(str);
    }

    @Override // kotlinx.serialization.encoding.CompositeEncoder
    public final void C(SerialDescriptor serialDescriptor, int i, String str) {
        serialDescriptor.getClass();
        str.getClass();
        D(serialDescriptor, i);
        B(str);
    }

    public final void D(SerialDescriptor serialDescriptor, int i) {
        serialDescriptor.getClass();
        int iOrdinal = this.c.ordinal();
        gs gsVar = this.a;
        boolean z = true;
        if (iOrdinal == 1) {
            if (!gsVar.a) {
                gsVar.d(',');
            }
            gsVar.a();
            return;
        }
        if (iOrdinal == 2) {
            if (gsVar.a) {
                this.f = true;
                gsVar.a();
                return;
            }
            if (i % 2 == 0) {
                gsVar.d(',');
                gsVar.a();
            } else {
                gsVar.d(':');
                gsVar.i();
                z = false;
            }
            this.f = z;
            return;
        }
        if (iOrdinal != 3) {
            if (!gsVar.a) {
                gsVar.d(',');
            }
            gsVar.a();
            vy0.J(this.b, serialDescriptor);
            B(serialDescriptor.e(i));
            gsVar.d(':');
            gsVar.i();
            return;
        }
        if (i == 0) {
            this.f = true;
        }
        if (i == 1) {
            gsVar.d(',');
            gsVar.i();
            this.f = false;
        }
    }

    @Override // kotlinx.serialization.encoding.Encoder
    public final CompositeEncoder a(SerialDescriptor serialDescriptor) {
        k02 k02Var;
        serialDescriptor.getClass();
        mo0 mo0Var = this.b;
        vi2 vi2VarN = rc1.n(mo0Var, serialDescriptor);
        char c = vi2VarN.f;
        gs gsVar = this.a;
        gsVar.d(c);
        gsVar.a = true;
        String str = this.g;
        if (str != null) {
            String strB = this.h;
            if (strB == null) {
                strB = serialDescriptor.b();
            }
            gsVar.a();
            gsVar.h(str);
            gsVar.d(':');
            B(strB);
            this.g = null;
            this.h = null;
        }
        if (this.c == vi2VarN) {
            return this;
        }
        k02[] k02VarArr = this.d;
        return (k02VarArr == null || (k02Var = k02VarArr[vi2VarN.ordinal()]) == null) ? new k02(gsVar, mo0Var, vi2VarN, k02VarArr) : k02Var;
    }

    @Override // kotlinx.serialization.encoding.CompositeEncoder
    public final void b(SerialDescriptor serialDescriptor) {
        serialDescriptor.getClass();
        gs gsVar = this.a;
        gsVar.getClass();
        gsVar.a = false;
        gsVar.d(this.c.g);
    }

    @Override // kotlinx.serialization.encoding.Encoder
    public final sw0 c() {
        return this.e;
    }

    @Override // kotlinx.serialization.encoding.CompositeEncoder
    public final void d(cj1 cj1Var, int i, double d) {
        D(cj1Var, i);
        g(d);
    }

    @Override // kotlinx.serialization.encoding.Encoder
    public final void e() {
        gs gsVar = this.a;
        gsVar.getClass();
        ((m3) gsVar.b).n("null");
    }

    @Override // kotlinx.serialization.encoding.CompositeEncoder
    public final void f(cj1 cj1Var, int i, short s) {
        D(cj1Var, i);
        h(s);
    }

    @Override // kotlinx.serialization.encoding.Encoder
    public final void g(double d) {
        if (this.f) {
            B(String.valueOf(d));
        } else {
            ((m3) this.a.b).n(String.valueOf(d));
        }
        if (Math.abs(d) > Double.MAX_VALUE) {
            throw new eo0(tm0.I(Double.valueOf(d), null), "It is possible to deserialize them using 'JsonBuilder.allowSpecialFloatingPointValues = true'");
        }
    }

    @Override // kotlinx.serialization.encoding.Encoder
    public final void h(short s) {
        if (this.f) {
            B(String.valueOf((int) s));
        } else {
            this.a.g(s);
        }
    }

    @Override // kotlinx.serialization.encoding.CompositeEncoder
    public final void i(SerialDescriptor serialDescriptor, int i, KSerializer kSerializer, Object obj) {
        serialDescriptor.getClass();
        kSerializer.getClass();
        D(serialDescriptor, i);
        s(kSerializer, obj);
    }

    @Override // kotlinx.serialization.encoding.CompositeEncoder
    public final void j(cj1 cj1Var, int i, boolean z) {
        D(cj1Var, i);
        l(z);
    }

    @Override // kotlinx.serialization.encoding.Encoder
    public final void k(byte b) {
        if (this.f) {
            B(String.valueOf((int) b));
        } else {
            this.a.c(b);
        }
    }

    @Override // kotlinx.serialization.encoding.Encoder
    public final void l(boolean z) {
        if (this.f) {
            B(String.valueOf(z));
        } else {
            ((m3) this.a.b).n(String.valueOf(z));
        }
    }

    @Override // kotlinx.serialization.encoding.Encoder
    public final void m(SerialDescriptor serialDescriptor, int i) {
        serialDescriptor.getClass();
        B(serialDescriptor.e(i));
    }

    @Override // kotlinx.serialization.encoding.CompositeEncoder
    public final void n(cj1 cj1Var, int i, char c) {
        D(cj1Var, i);
        x(c);
    }

    @Override // kotlinx.serialization.encoding.Encoder
    public final void o(int i) {
        if (this.f) {
            B(String.valueOf(i));
        } else {
            this.a.e(i);
        }
    }

    @Override // kotlinx.serialization.encoding.Encoder
    public final Encoder p(SerialDescriptor serialDescriptor) {
        serialDescriptor.getClass();
        boolean zA = l02.a(serialDescriptor);
        vi2 vi2Var = this.c;
        mo0 mo0Var = this.b;
        gs isVar = this.a;
        if (zA) {
            if (!(isVar instanceof js)) {
                isVar = new js((m3) isVar.b, this.f);
            }
            return new k02(isVar, mo0Var, vi2Var, null);
        }
        if (serialDescriptor.f() && serialDescriptor.equals(ho0.a)) {
            if (!(isVar instanceof is)) {
                isVar = new is((m3) isVar.b, this.f);
            }
            return new k02(isVar, mo0Var, vi2Var, null);
        }
        if (this.g != null) {
            this.h = serialDescriptor.b();
        }
        return this;
    }

    @Override // kotlinx.serialization.encoding.CompositeEncoder
    public final void q(cj1 cj1Var, int i, long j) {
        D(cj1Var, i);
        v(j);
    }

    @Override // kotlinx.serialization.encoding.CompositeEncoder
    public final void r(int i, int i2, SerialDescriptor serialDescriptor) {
        serialDescriptor.getClass();
        D(serialDescriptor, i);
        o(i2);
    }

    /* JADX WARN: Code duplicated, block: B:20:0x0039  */
    @Override // kotlinx.serialization.encoding.Encoder
    public final void s(KSerializer kSerializer, Object obj) {
        String strD;
        mo0 mo0Var = this.b;
        co0 co0Var = mo0Var.a;
        boolean z = kSerializer instanceof oh1;
        sn snVar = co0Var.b;
        if (!z) {
            int iOrdinal = snVar.ordinal();
            if (iOrdinal != 0) {
                if (iOrdinal == 1) {
                    t61 t61VarC = kSerializer.getDescriptor().c();
                    if (sm.d(t61VarC, y02.b) || sm.d(t61VarC, y02.e)) {
                        strD = ib1.d(kSerializer.getDescriptor(), mo0Var);
                    }
                } else if (iOrdinal != 2) {
                    dk.n();
                    return;
                }
            }
            strD = null;
        } else if (snVar != sn.f) {
            strD = ib1.d(kSerializer.getDescriptor(), mo0Var);
        } else {
            strD = null;
        }
        if (z) {
            oh1 oh1Var = (oh1) kSerializer;
            if (obj == null) {
                h81.f(oh1Var.getDescriptor(), " should always be non-null. Please report issue to the kotlinx.serialization tracker.", "Value for serializer ");
                return;
            } else {
                ec1.i(oh1Var, this, obj);
                throw null;
            }
        }
        if (strD != null) {
            SerialDescriptor descriptor = kSerializer.getDescriptor();
            descriptor.getClass();
            vy0.J(mo0Var, descriptor);
            if (d91.n(descriptor).contains(strD)) {
                String strB = kSerializer.getDescriptor().b();
                String strB2 = kSerializer.getDescriptor().b();
                String strL = (co0Var.b == sn.g && sm.d(strB, strB2)) ? "in ALL_JSON_OBJECTS class discriminator mode" : hz1.l("as base class '", strB, '\'');
                StringBuilder sb = new StringBuilder("Class '");
                sb.append(strB2);
                sb.append("' cannot be serialized ");
                sb.append(strL);
                sb.append(" because it has property name that conflicts with JSON class discriminator '");
                throw new eo0(hz1.p(sb, strD, "'."), "You can either change class discriminator in JsonConfiguration, or rename property with @SerialName annotation.");
            }
            t61 t61VarC2 = kSerializer.getDescriptor().c();
            t61VarC2.getClass();
            if (t61VarC2 instanceof uv1) {
                dk.t("Enums cannot be serialized polymorphically with 'type' parameter. You can use 'JsonBuilder.useArrayPolymorphism' instead");
                return;
            }
            if (t61VarC2 instanceof ej1) {
                dk.t("Primitives cannot be serialized polymorphically with 'type' parameter. You can use 'JsonBuilder.useArrayPolymorphism' instead");
                return;
            } else if (t61VarC2 instanceof nh1) {
                dk.t("Actual serializer for polymorphic cannot be polymorphic itself");
                return;
            } else {
                String strB3 = kSerializer.getDescriptor().b();
                this.g = strD;
                this.h = strB3;
            }
        }
        kSerializer.serialize(this, obj);
    }

    @Override // kotlinx.serialization.encoding.Encoder
    public final void t(float f) {
        if (this.f) {
            B(String.valueOf(f));
        } else {
            ((m3) this.a.b).n(String.valueOf(f));
        }
        if (Math.abs(f) > Float.MAX_VALUE) {
            throw new eo0(tm0.I(Float.valueOf(f), null), "It is possible to deserialize them using 'JsonBuilder.allowSpecialFloatingPointValues = true'");
        }
    }

    @Override // kotlinx.serialization.encoding.Encoder
    public final void v(long j) {
        if (this.f) {
            B(String.valueOf(j));
        } else {
            this.a.f(j);
        }
    }

    @Override // kotlinx.serialization.encoding.CompositeEncoder
    public final void w(cj1 cj1Var, int i, byte b) {
        D(cj1Var, i);
        k(b);
    }

    @Override // kotlinx.serialization.encoding.Encoder
    public final void x(char c) {
        B(String.valueOf(c));
    }

    @Override // kotlinx.serialization.encoding.CompositeEncoder
    public final Encoder y(cj1 cj1Var, int i) {
        D(cj1Var, i);
        return p(cj1Var.i(i));
    }

    @Override // kotlinx.serialization.encoding.CompositeEncoder
    public final boolean z(SerialDescriptor serialDescriptor) {
        serialDescriptor.getClass();
        return false;
    }
}
