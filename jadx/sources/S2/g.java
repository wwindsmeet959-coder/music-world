package S2;

import Q2.InterfaceC0162f;

/* JADX INFO: loaded from: classes.dex */
public abstract class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final m f3205a = new m(-1, null, null, 0);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final int f3206b = V2.a.l("kotlinx.coroutines.bufferedChannel.segmentSize", 32, 0, 0, 12);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final int f3207c = V2.a.l("kotlinx.coroutines.bufferedChannel.expandBufferCompletionWaitIterations", 10000, 0, 0, 12);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final V2.u f3208d = new V2.u("BUFFERED", 0);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final V2.u f3209e = new V2.u("SHOULD_BUFFER", 0);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final V2.u f3210f = new V2.u("S_RESUMING_BY_RCV", 0);

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final V2.u f3211g = new V2.u("RESUMING_BY_EB", 0);

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final V2.u f3212h = new V2.u("POISONED", 0);

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final V2.u f3213i = new V2.u("DONE_RCV", 0);

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final V2.u f3214j = new V2.u("INTERRUPTED_SEND", 0);

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final V2.u f3215k = new V2.u("INTERRUPTED_RCV", 0);

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final V2.u f3216l = new V2.u("CHANNEL_CLOSED", 0);

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final V2.u f3217m = new V2.u("SUSPEND", 0);

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static final V2.u f3218n = new V2.u("SUSPEND_NO_WAITER", 0);

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static final V2.u f3219o = new V2.u("FAILED", 0);

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public static final V2.u f3220p = new V2.u("NO_RECEIVE_RESULT", 0);

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public static final V2.u f3221q = new V2.u("CLOSE_HANDLER_CLOSED", 0);

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public static final V2.u f3222r = new V2.u("CLOSE_HANDLER_INVOKED", 0);

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public static final V2.u f3223s = new V2.u("NO_CLOSE_CAUSE", 0);

    public static final boolean a(InterfaceC0162f interfaceC0162f, Object obj, D2.f fVar) {
        V2.u uVarD = interfaceC0162f.d(obj, fVar);
        if (uVarD == null) {
            return false;
        }
        interfaceC0162f.v(uVarD);
        return true;
    }
}
