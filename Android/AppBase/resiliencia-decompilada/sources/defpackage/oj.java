package defpackage;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class oj {
    public final f31 a = new f31(new pj[16]);

    /* JADX WARN: Code duplicated, block: B:16:0x0045  */
    /* JADX WARN: Code duplicated, block: B:18:0x0061 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:17:0x005f -> B:19:0x0062). Please report as a decompilation issue!!! */
    /*  JADX ERROR: StackOverflowError in pass: RegionMakerVisitor
        java.lang.StackOverflowError
        	at jadx.core.utils.BlockUtils.traverseSuccessorsUntil(BlockUtils.java:731)
        	at jadx.core.utils.BlockUtils.traverseSuccessorsUntil(BlockUtils.java:749)
        */
    public final java.lang.Object a(defpackage.rl1 r8, defpackage.hv r9) {
        /*
            r7 = this;
            boolean r0 = r9 instanceof defpackage.nj
            if (r0 == 0) goto L13
            r0 = r9
            nj r0 = (defpackage.nj) r0
            int r1 = r0.o
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.o = r1
            goto L18
        L13:
            nj r0 = new nj
            r0.<init>(r7, r9)
        L18:
            java.lang.Object r9 = r0.m
            int r1 = r0.o
            r2 = 1
            if (r1 == 0) goto L35
            if (r1 != r2) goto L2e
            int r7 = r0.l
            int r8 = r0.k
            java.lang.Object[] r1 = r0.j
            rl1 r3 = r0.i
            defpackage.oa1.s(r9)
            r9 = r3
            goto L62
        L2e:
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.dk.t(r7)
            r7 = 0
            return r7
        L35:
            defpackage.oa1.s(r9)
            f31 r7 = r7.a
            java.lang.Object[] r9 = r7.f
            int r7 = r7.h
            r1 = 0
            r6 = r9
            r9 = r8
            r8 = r1
            r1 = r6
        L43:
            if (r8 >= r7) goto L64
            r3 = r1[r8]
            pj r3 = (defpackage.pj) r3
            v8 r4 = new v8
            r5 = 5
            r4.<init>(r9, r5)
            r0.i = r9
            r0.j = r1
            r0.k = r8
            r0.l = r7
            r0.o = r2
            java.lang.Object r3 = defpackage.to1.n(r3, r4, r0)
            sw r4 = defpackage.sw.f
            if (r3 != r4) goto L62
            return r4
        L62:
            int r8 = r8 + r2
            goto L43
        L64:
            nc2 r7 = defpackage.nc2.a
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.oj.a(rl1, hv):java.lang.Object");
    }
}
