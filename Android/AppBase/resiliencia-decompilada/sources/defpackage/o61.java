package defpackage;

import android.app.ActivityManager;
import android.content.Context;
import es.uma.seguridad.appbase.datos.BaseDatos;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class o61 {
    public final /* synthetic */ byte a;
    public final Object b;
    public final Object c;
    public final Object d;
    public Object e;
    public Object f;
    public Object g;
    public Object h;
    public Object i;
    public final Object j;
    public Object k;

    public o61(Context context) {
        this.a = (byte) 1;
        this.d = new ArrayList();
        this.e = new ArrayList();
        this.h = new fk0((byte) 2);
        this.i = new LinkedHashSet();
        this.j = new LinkedHashSet();
        this.k = new ArrayList();
        this.b = bm1.a(BaseDatos.class);
        this.c = context;
    }

    public static o01 b(n01 n01Var, o01 o01Var) {
        o01 o01VarD;
        if (n01Var instanceof t01) {
            o01VarD = ((t01) n01Var).d();
            o01VarD.h = u61.f(o01VarD);
        } else {
            ug ugVar = new ug();
            ugVar.h = u61.d(n01Var);
            ugVar.t = n01Var;
            new HashSet();
            o01VarD = ugVar;
        }
        if (o01VarD.s) {
            kk0.b("A ModifierNodeElement cannot return an already attached node from create() ");
        }
        o01VarD.n = true;
        o01 o01Var2 = o01Var.k;
        if (o01Var2 != null) {
            o01Var2.j = o01VarD;
            o01VarD.k = o01Var2;
        }
        o01Var.k = o01VarD;
        o01VarD.j = o01Var;
        return o01VarD;
    }

    public static o01 c(o01 o01Var) {
        boolean z = o01Var.s;
        if (z) {
            m21 m21Var = u61.a;
            if (!z) {
                kk0.b("autoInvalidateRemovedNode called on unattached node");
            }
            u61.a(o01Var, -1, 2);
            o01Var.B0();
            o01Var.v0();
        }
        o01 o01Var2 = o01Var.k;
        o01 o01Var3 = o01Var.j;
        if (o01Var2 != null) {
            o01Var2.j = o01Var3;
            o01Var.k = null;
        }
        if (o01Var3 != null) {
            o01Var3.k = o01Var2;
            o01Var.j = null;
        }
        o01Var3.getClass();
        return o01Var3;
    }

    public static void i(n01 n01Var, n01 n01Var2, o01 o01Var) {
        if ((n01Var instanceof t01) && (n01Var2 instanceof t01)) {
            o01Var.getClass();
            ((t01) n01Var2).f(o01Var);
            if (o01Var.s) {
                u61.c(o01Var);
                return;
            } else {
                o01Var.o = true;
                return;
            }
        }
        if (!(o01Var instanceof ug)) {
            kk0.b("Unknown Modifier.Node type");
            return;
        }
        ug ugVar = (ug) o01Var;
        boolean z = ugVar.s;
        if (z) {
            if (!z) {
                kk0.b("unInitializeModifier called on unattached node");
            }
            if ((ugVar.h & 8) != 0) {
                ((b5) to1.R(ugVar)).A();
            }
        }
        ugVar.t = n01Var2;
        ugVar.h = u61.d(n01Var2);
        if (ugVar.s) {
            ugVar.E0(false);
        }
        if (o01Var.s) {
            u61.c(o01Var);
        } else {
            o01Var.o = true;
        }
    }

    public so1 a() {
        String name;
        uo1 uo1VarC;
        z12 z12VarB;
        z12 z12VarB2;
        LinkedHashSet linkedHashSet = (LinkedHashSet) this.i;
        pe peVar = (pe) this.f;
        if (peVar == null && ((pe) this.g) == null) {
            pe peVar2 = qe.c;
            this.g = peVar2;
            this.f = peVar2;
        } else if (peVar != null && ((pe) this.g) == null) {
            this.g = peVar;
        } else if (peVar == null) {
            this.f = (pe) this.g;
        }
        LinkedHashSet linkedHashSet2 = (LinkedHashSet) this.j;
        if (!linkedHashSet2.isEmpty()) {
            Iterator it = linkedHashSet2.iterator();
            while (it.hasNext()) {
                int iIntValue = ((Number) it.next()).intValue();
                if (linkedHashSet.contains(Integer.valueOf(iIntValue))) {
                    dk.e(hz1.k("Inconsistency detected. A Migration was supplied to addMigration() that has a start or end version equal to a start version supplied to fallbackToDestructiveMigrationFrom(). Start version is: ", iIntValue));
                    return null;
                }
            }
        }
        wg wgVar = new wg((byte) 23);
        Context context = (Context) this.c;
        fk0 fk0Var = (fk0) this.h;
        ArrayList arrayList = (ArrayList) this.d;
        Object systemService = context.getSystemService("activity");
        ActivityManager activityManager = systemService instanceof ActivityManager ? (ActivityManager) systemService : null;
        ro1 ro1Var = (activityManager == null || activityManager.isLowRamDevice()) ? ro1.f : ro1.g;
        pe peVar3 = (pe) this.f;
        if (peVar3 == null) {
            dk.i("Required value was null.");
            return null;
        }
        pe peVar4 = (pe) this.g;
        if (peVar4 == null) {
            dk.i("Required value was null.");
            return null;
        }
        qx qxVar = new qx(context, "appbase.db", wgVar, fk0Var, arrayList, false, ro1Var, peVar3, peVar4, null, true, false, linkedHashSet, null, null, null, (ArrayList) this.e, (ArrayList) this.k, false, null, null);
        Class clsA = ((tn) this.b).a();
        clsA.getClass();
        Package r0 = clsA.getPackage();
        if (r0 == null || (name = r0.getName()) == null) {
            name = "";
        }
        String canonicalName = clsA.getCanonicalName();
        canonicalName.getClass();
        if (name.length() != 0) {
            canonicalName = canonicalName.substring(name.length() + 1);
        }
        String strReplace = canonicalName.replace('.', '_');
        strReplace.getClass();
        String strConcat = strReplace.concat("_Impl");
        try {
            Class<?> cls = Class.forName(name.length() == 0 ? strConcat : name + '.' + strConcat, true, clsA.getClassLoader());
            cls.getClass();
            so1 so1Var = (so1) cls.getDeclaredConstructor(null).newInstance(null);
            so1Var.getClass();
            so1Var.j = true;
            try {
                uo1VarC = so1Var.c();
                uo1VarC.getClass();
            } catch (d71 unused) {
                uo1VarC = null;
            }
            if (uo1VarC == null) {
                new zy0(qxVar, new au0(so1Var), new w90(2, so1Var, to1.class, "compatTransactionCoroutineExecute", "compatTransactionCoroutineExecute(Landroidx/room/RoomDatabase;Lkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", 1, (byte) 1));
                throw null;
            }
            so1Var.e = new zy0(qxVar, uo1VarC, new w90(2, so1Var, to1.class, "compatTransactionCoroutineExecute", "compatTransactionCoroutineExecute(Landroidx/room/RoomDatabase;Lkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", 1, (byte) 2));
            so1Var.f = so1Var.b();
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            Set setE = so1Var.e();
            List list = qxVar.m;
            int size = list.size();
            boolean[] zArr = new boolean[size];
            Iterator it2 = setE.iterator();
            while (true) {
                int i = -1;
                if (!it2.hasNext()) {
                    int size2 = list.size() - 1;
                    if (size2 >= 0) {
                        while (true) {
                            int i2 = size2 - 1;
                            if (size2 >= size || !zArr[size2]) {
                                dk.i("Unexpected auto migration specs found. Annotate AutoMigrationSpec implementation with @ProvidedAutoMigrationSpec annotation or remove this spec from the builder.");
                                return null;
                            }
                            if (i2 < 0) {
                                break;
                            }
                            size2 = i2;
                        }
                    }
                    Iterator it3 = so1Var.a(linkedHashMap).iterator();
                    if (it3.hasNext()) {
                        it3.next().getClass();
                        h81.m();
                        return null;
                    }
                    LinkedHashMap linkedHashMapF = so1Var.f();
                    List list2 = qxVar.l;
                    boolean[] zArr2 = new boolean[list2.size()];
                    for (Map.Entry entry : linkedHashMapF.entrySet()) {
                        tn tnVar = (tn) entry.getKey();
                        for (tn tnVar2 : (List) entry.getValue()) {
                            int size3 = list2.size() - 1;
                            if (size3 < 0) {
                                size3 = -1;
                                break;
                            }
                            while (true) {
                                int i3 = size3 - 1;
                                if (tnVar2.d(list2.get(size3))) {
                                    zArr2[size3] = true;
                                    break;
                                }
                                if (i3 < 0) {
                                    size3 = -1;
                                    break;
                                }
                                size3 = i3;
                            }
                            if (size3 < 0) {
                                dk.u("A required type converter (", tnVar2.b(), ") for ", tnVar.b(), " is missing in the database configuration.");
                                return null;
                            }
                            Object obj = list2.get(size3);
                            tnVar2.getClass();
                            obj.getClass();
                            so1Var.i.put(tnVar2, obj);
                        }
                    }
                    int size4 = list2.size() - 1;
                    if (size4 >= 0) {
                        while (true) {
                            int i4 = size4 - 1;
                            if (!zArr2[size4]) {
                                throw new IllegalArgumentException("Unexpected type converter " + list2.get(size4) + ". Annotate TypeConverter class with @ProvidedTypeConverter annotation or remove this converter from the builder.");
                            }
                            if (i4 < 0) {
                                break;
                            }
                            size4 = i4;
                        }
                    }
                    so1Var.c = qxVar.g;
                    so1Var.d = new c92(qxVar.h);
                    Executor executor = so1Var.c;
                    if (executor == null) {
                        sm.L("internalQueryExecutor");
                        throw null;
                    }
                    ev evVarB = p5.b(d91.M(new c70(executor), new s12(null)));
                    so1Var.a = evVarB;
                    iw iwVar = evVarB.f;
                    c92 c92Var = so1Var.d;
                    if (c92Var == null) {
                        sm.L("internalTransactionExecutor");
                        throw null;
                    }
                    so1Var.b = iwVar.q(new c70(c92Var));
                    zy0 zy0Var = so1Var.e;
                    if (zy0Var == null) {
                        sm.L("connectionManager");
                        throw null;
                    }
                    z12 z12Var = (z12) zy0Var.g;
                    if (z12Var == null) {
                        z12VarB = null;
                        break;
                    }
                    z12VarB = z12Var;
                    while (!(z12VarB instanceof ii1)) {
                        if (!(z12VarB instanceof pz)) {
                            z12VarB = null;
                            break;
                        }
                        z12VarB = ((pz) z12VarB).b();
                    }
                    zy0 zy0Var2 = so1Var.e;
                    if (zy0Var2 == null) {
                        sm.L("connectionManager");
                        throw null;
                    }
                    z12 z12Var2 = (z12) zy0Var2.g;
                    if (z12Var2 == null) {
                        z12VarB2 = null;
                        break;
                    }
                    z12VarB2 = z12Var2;
                    while (!(z12VarB2 instanceof xf)) {
                        if (!(z12VarB2 instanceof pz)) {
                            z12VarB2 = null;
                            break;
                        }
                        z12VarB2 = ((pz) z12VarB2).b();
                    }
                    return so1Var;
                }
                tn tnVar3 = (tn) it2.next();
                int size5 = list.size() - 1;
                if (size5 >= 0) {
                    while (true) {
                        int i5 = size5 - 1;
                        if (tnVar3.d(list.get(size5))) {
                            zArr[size5] = true;
                            i = size5;
                            break;
                        }
                        if (i5 < 0) {
                            break;
                        }
                        size5 = i5;
                    }
                }
                if (i < 0) {
                    h81.f(tnVar3.b(), ") is missing in the database configuration.", "A required auto migration spec (");
                    return null;
                }
                linkedHashMap.put(tnVar3, list.get(i));
            }
        } catch (ClassNotFoundException e) {
            throw new RuntimeException("Cannot find implementation for " + clsA.getCanonicalName() + ". " + strConcat + " does not exist. Is Room annotation processor correctly configured?", e);
        } catch (IllegalAccessException e2) {
            throw new RuntimeException("Cannot access the constructor " + clsA.getCanonicalName(), e2);
        } catch (InstantiationException e3) {
            throw new RuntimeException("Failed to create an instance of " + clsA.getCanonicalName(), e3);
        }
    }

    public boolean d(int i) {
        return (((o01) this.g).i & i) != 0;
    }

    public void e(o01 o01Var, s61 s61Var) {
        for (o01 o01Var2 = o01Var.j; o01Var2 != null; o01Var2 = o01Var2.j) {
            if (o01Var2 == ((n61) this.c)) {
                dr0 dr0VarU = ((dr0) this.b).u();
                s61Var.v = dr0VarU != null ? (qk0) dr0VarU.J.d : null;
                this.e = s61Var;
                return;
            } else {
                if ((o01Var2.h & 2) != 0) {
                    return;
                }
                o01Var2.D0(s61Var);
            }
        }
    }

    public void f() {
        for (o01 o01Var = (o01) this.g; o01Var != null; o01Var = o01Var.k) {
            o01Var.A0();
            if (o01Var.n) {
                m21 m21Var = u61.a;
                if (!o01Var.s) {
                    kk0.b("autoInvalidateInsertedNode called on unattached node");
                }
                u61.a(o01Var, -1, 1);
            }
            if (o01Var.o) {
                u61.c(o01Var);
            }
            o01Var.n = false;
            o01Var.o = false;
        }
    }

    /* JADX WARN: Code duplicated, block: B:174:0x0142 A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:33:0x00f3  */
    /* JADX WARN: Code duplicated, block: B:34:0x00f6  */
    /* JADX WARN: Code duplicated, block: B:36:0x00fa  */
    /* JADX WARN: Code duplicated, block: B:37:0x00fd  */
    /* JADX WARN: Code duplicated, block: B:40:0x010b A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:46:0x011e  */
    /* JADX WARN: Code duplicated, block: B:48:0x0128  */
    /* JADX WARN: Code duplicated, block: B:53:0x0140  */
    /* JADX WARN: Code duplicated, block: B:72:0x018a  */
    /* JADX WARN: Code duplicated, block: B:73:0x018d  */
    /* JADX WARN: Code duplicated, block: B:75:0x0191  */
    /* JADX WARN: Code duplicated, block: B:76:0x0194  */
    /*  JADX ERROR: JadxRuntimeException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Not found exit edge by exit block: B:78:0x01a0
        	at jadx.core.dex.visitors.regions.maker.LoopRegionMaker.checkLoopExits(LoopRegionMaker.java:272)
        	at jadx.core.dex.visitors.regions.maker.LoopRegionMaker.makeLoopRegion(LoopRegionMaker.java:237)
        	at jadx.core.dex.visitors.regions.maker.LoopRegionMaker.process(LoopRegionMaker.java:80)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:92)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:111)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:111)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.LoopRegionMaker.makeEndlessLoop(LoopRegionMaker.java:590)
        	at jadx.core.dex.visitors.regions.maker.LoopRegionMaker.process(LoopRegionMaker.java:82)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:92)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:117)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.LoopRegionMaker.makeEndlessLoop(LoopRegionMaker.java:590)
        	at jadx.core.dex.visitors.regions.maker.LoopRegionMaker.process(LoopRegionMaker.java:82)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:92)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:111)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.LoopRegionMaker.makeEndlessLoop(LoopRegionMaker.java:590)
        	at jadx.core.dex.visitors.regions.maker.LoopRegionMaker.process(LoopRegionMaker.java:82)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:92)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:117)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:111)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.LoopRegionMaker.makeEndlessLoop(LoopRegionMaker.java:590)
        	at jadx.core.dex.visitors.regions.maker.LoopRegionMaker.process(LoopRegionMaker.java:82)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:92)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeMthRegion(RegionMaker.java:49)
        	at jadx.core.dex.visitors.regions.RegionMakerVisitor.visit(RegionMakerVisitor.java:25)
        */
    public void g(int r32, defpackage.f31 r33, defpackage.f31 r34, defpackage.o01 r35, boolean r36) {
        /*
            Method dump skipped, instruction units count: 929
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.o61.g(int, f31, f31, o01, boolean):void");
    }

    public void h() {
        wq0 wq0Var;
        ob1 ob1Var;
        dr0 dr0Var = (dr0) this.b;
        s61 s61Var = (qk0) this.d;
        for (o01 o01Var = ((d32) this.f).j; o01Var != null; o01Var = o01Var.j) {
            uq0 uq0VarL = to1.l(o01Var);
            if (uq0VarL != null) {
                s61 s61Var2 = o01Var.m;
                if (s61Var2 != null) {
                    wq0Var = (wq0) s61Var2;
                    uq0 uq0Var = wq0Var.W;
                    wq0Var.t1(uq0VarL);
                    if (uq0Var != o01Var && (ob1Var = wq0Var.Q) != null) {
                        ((ef0) ob1Var).c();
                    }
                } else {
                    wq0Var = new wq0(dr0Var, uq0VarL);
                    o01Var.D0(wq0Var);
                }
                s61Var.v = wq0Var;
                wq0Var.u = s61Var;
                s61Var = wq0Var;
            } else {
                o01Var.D0(s61Var);
            }
        }
        dr0 dr0VarU = dr0Var.u();
        s61Var.v = dr0VarU != null ? (qk0) dr0VarU.J.d : null;
        this.e = s61Var;
    }

    public String toString() {
        switch (this.a) {
            case 0:
                StringBuilder sb = new StringBuilder("[");
                o01 o01Var = (o01) this.g;
                d32 d32Var = (d32) this.f;
                if (o01Var == d32Var) {
                    sb.append("]");
                } else {
                    while (o01Var != null && o01Var != d32Var) {
                        sb.append(String.valueOf(o01Var));
                        if (o01Var.k == d32Var) {
                            sb.append("]");
                        } else {
                            sb.append(",");
                            o01Var = o01Var.k;
                        }
                    }
                }
                return sb.toString();
            default:
                return super.toString();
        }
    }

    public o61(dr0 dr0Var) {
        this.a = (byte) 0;
        this.b = dr0Var;
        n61 n61Var = new n61();
        n61Var.i = -1;
        this.c = n61Var;
        qk0 qk0Var = new qk0(dr0Var);
        this.d = qk0Var;
        this.e = qk0Var;
        d32 d32Var = qk0Var.W;
        this.f = d32Var;
        this.g = d32Var;
        this.j = new f31(new p01[16]);
    }
}
