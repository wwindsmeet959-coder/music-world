package u3;

/* JADX INFO: loaded from: classes.dex */
public final class A implements J {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final InterfaceC0836j f11437d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final C0834h f11438e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public E f11439f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f11440g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f11441h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public long f11442i;

    public A(InterfaceC0836j interfaceC0836j) {
        this.f11437d = interfaceC0836j;
        C0834h c0834hV = interfaceC0836j.v();
        this.f11438e = c0834hV;
        E e4 = c0834hV.f11488d;
        this.f11439f = e4;
        this.f11440g = e4 != null ? e4.f11451b : -1;
    }

    @Override // u3.J
    public final L a() {
        return this.f11437d.a();
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        this.f11441h = true;
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:0x0020, code lost:
    
        if (r3 == r5.f11451b) goto L15;
     */
    @Override // u3.J
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final long m(u3.C0834h r9, long r10) {
        /*
            r8 = this;
            java.lang.String r0 = "sink"
            E2.l.e(r0, r9)
            r0 = 0
            int r2 = (r10 > r0 ? 1 : (r10 == r0 ? 0 : -1))
            if (r2 < 0) goto L6c
            boolean r3 = r8.f11441h
            if (r3 != 0) goto L64
            u3.E r3 = r8.f11439f
            u3.h r4 = r8.f11438e
            if (r3 == 0) goto L2b
            u3.E r5 = r4.f11488d
            if (r3 != r5) goto L23
            int r3 = r8.f11440g
            E2.l.b(r5)
            int r5 = r5.f11451b
            if (r3 != r5) goto L23
            goto L2b
        L23:
            java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
            java.lang.String r10 = "Peek source is invalid because upstream source was used"
            r9.<init>(r10)
            throw r9
        L2b:
            if (r2 != 0) goto L2e
            return r0
        L2e:
            long r0 = r8.f11442i
            r2 = 1
            long r0 = r0 + r2
            u3.j r2 = r8.f11437d
            boolean r0 = r2.l(r0)
            if (r0 != 0) goto L3e
            r9 = -1
            return r9
        L3e:
            u3.E r0 = r8.f11439f
            if (r0 != 0) goto L4c
            u3.E r0 = r4.f11488d
            if (r0 == 0) goto L4c
            r8.f11439f = r0
            int r0 = r0.f11451b
            r8.f11440g = r0
        L4c:
            long r0 = r4.f11489e
            long r2 = r8.f11442i
            long r0 = r0 - r2
            long r10 = java.lang.Math.min(r10, r0)
            u3.h r2 = r8.f11438e
            long r4 = r8.f11442i
            r3 = r9
            r6 = r10
            r2.c(r3, r4, r6)
            long r0 = r8.f11442i
            long r0 = r0 + r10
            r8.f11442i = r0
            return r10
        L64:
            java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
            java.lang.String r10 = "closed"
            r9.<init>(r10)
            throw r9
        L6c:
            java.lang.String r9 = "byteCount < 0: "
            java.lang.String r9 = p046m0.a.e(r9, r10)
            java.lang.IllegalArgumentException r10 = new java.lang.IllegalArgumentException
            java.lang.String r9 = r9.toString()
            r10.<init>(r9)
            throw r10
        */
        throw new UnsupportedOperationException("Method not decompiled: u3.A.m(u3.h, long):long");
    }
}
