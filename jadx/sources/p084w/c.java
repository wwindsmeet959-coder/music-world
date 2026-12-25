package p084w;

import L.d;

/* JADX INFO: loaded from: classes.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final d f12181a = new d(new d[16]);

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x005e, code lost:
    
        if (r8 >= r2) goto L22;
     */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:18:0x005a -> B:20:0x005d). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object a(p005b0.d r8, w2.c r9) {
        /*
            r7 = this;
            boolean r0 = r9 instanceof p084w.b
            if (r0 == 0) goto L13
            r0 = r9
            w.b r0 = (p084w.b) r0
            int r1 = r0.f12180j
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f12180j = r1
            goto L18
        L13:
            w.b r0 = new w.b
            r0.<init>(r7, r9)
        L18:
            java.lang.Object r9 = r0.f12178h
            v2.a r1 = p083v2.a.f12117d
            int r2 = r0.f12180j
            r3 = 1
            if (r2 == 0) goto L38
            if (r2 != r3) goto L30
            int r8 = r0.f12177g
            int r2 = r0.f12176f
            java.lang.Object[] r4 = r0.f12175e
            b0.d r5 = r0.f12174d
            p064q2.a.e(r9)
            r9 = r5
            goto L5d
        L30:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
            r8.<init>(r9)
            throw r8
        L38:
            p064q2.a.e(r9)
            L.d r9 = r7.f12181a
            int r2 = r9.f2478f
            if (r2 <= 0) goto L60
            java.lang.Object[] r9 = r9.f2476d
            r4 = 0
            r6 = r9
            r9 = r8
            r8 = r4
            r4 = r6
        L48:
            r5 = r4[r8]
            w.d r5 = (p084w.d) r5
            r0.f12174d = r9
            r0.f12175e = r4
            r0.f12176f = r2
            r0.f12177g = r8
            r0.f12180j = r3
            java.lang.Object r5 = p016e1.f.p(r5, r9, r0)
            if (r5 != r1) goto L5d
            return r1
        L5d:
            int r8 = r8 + r3
            if (r8 < r2) goto L48
        L60:
            q2.y r8 = p064q2.y.f10150a
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: p084w.c.a(b0.d, w2.c):java.lang.Object");
    }
}
