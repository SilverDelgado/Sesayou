package defpackage;

import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.CompositeEncoder;
import kotlinx.serialization.encoding.Encoder;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class pv0 extends s {
    public final KSerializer a;
    public final KSerializer b;
    public final ov0 c;

    public pv0(KSerializer kSerializer, KSerializer kSerializer2) {
        kSerializer.getClass();
        kSerializer2.getClass();
        this.a = kSerializer;
        this.b = kSerializer2;
        this.c = new ov0(kSerializer.getDescriptor(), kSerializer2.getDescriptor());
    }

    @Override // defpackage.s
    public final Object a() {
        return new LinkedHashMap();
    }

    @Override // defpackage.s
    public final int b(Object obj) {
        LinkedHashMap linkedHashMap = (LinkedHashMap) obj;
        linkedHashMap.getClass();
        return linkedHashMap.size() * 2;
    }

    @Override // defpackage.s
    public final Iterator c(Object obj) {
        Map map = (Map) obj;
        map.getClass();
        return map.entrySet().iterator();
    }

    @Override // defpackage.s
    public final int d(Object obj) {
        Map map = (Map) obj;
        map.getClass();
        return map.size();
    }

    @Override // defpackage.s
    public final void f(ls lsVar, int i, Object obj) {
        Map map = (Map) obj;
        map.getClass();
        KSerializer kSerializer = this.a;
        ov0 ov0Var = this.c;
        Object objS = lsVar.s(ov0Var, i, kSerializer, null);
        int iK = lsVar.k(ov0Var);
        if (iK != i + 1) {
            dk.e(hz1.i(i, iK, "Value must follow key in a map, index for key: ", ", returned index for value: "));
            return;
        }
        boolean zContainsKey = map.containsKey(objS);
        KSerializer kSerializer2 = this.b;
        map.put(objS, (!zContainsKey || (kSerializer2.getDescriptor().c() instanceof ej1)) ? lsVar.s(ov0Var, iK, kSerializer2, null) : lsVar.s(ov0Var, iK, kSerializer2, qy0.I(objS, map)));
    }

    @Override // defpackage.s
    public final Object g(Object obj) {
        throw null;
    }

    @Override // kotlinx.serialization.KSerializer
    public final SerialDescriptor getDescriptor() {
        return this.c;
    }

    @Override // defpackage.s
    public final Object h(Object obj) {
        LinkedHashMap linkedHashMap = (LinkedHashMap) obj;
        linkedHashMap.getClass();
        return linkedHashMap;
    }

    @Override // kotlinx.serialization.KSerializer
    public final void serialize(Encoder encoder, Object obj) {
        d(obj);
        ov0 ov0Var = this.c;
        CompositeEncoder compositeEncoderU = encoder.u(ov0Var);
        Iterator itC = c(obj);
        int i = 0;
        while (itC.hasNext()) {
            Map.Entry entry = (Map.Entry) itC.next();
            Object key = entry.getKey();
            Object value = entry.getValue();
            int i2 = i + 1;
            compositeEncoderU.i(ov0Var, i, this.a, key);
            i += 2;
            compositeEncoderU.i(ov0Var, i2, this.b, value);
        }
        compositeEncoderU.b(ov0Var);
    }
}
