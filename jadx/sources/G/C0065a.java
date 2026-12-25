package G;

import J.C0127p;
import J.InterfaceC0102c0;
import androidx.media3.exoplayer.RendererCapabilities;
import p009c0.P;
import p057p.C0;

/* JADX INFO: renamed from: G.a, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0065a extends E2.m implements D2.e {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ V.q f1132e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ p053o.M f1133f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ InterfaceC0102c0 f1134g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ C0 f1135h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ P f1136i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ long f1137j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ float f1138k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final /* synthetic */ float f1139l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final /* synthetic */ R.a f1140m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0065a(V.q qVar, p053o.M m4, InterfaceC0102c0 interfaceC0102c0, C0 c4, P p4, long j4, float f4, float f5, R.a aVar) {
        super(2);
        this.f1132e = qVar;
        this.f1133f = m4;
        this.f1134g = interfaceC0102c0;
        this.f1135h = c4;
        this.f1136i = p4;
        this.f1137j = j4;
        this.f1138k = f4;
        this.f1139l = f5;
        this.f1140m = aVar;
    }

    @Override // D2.e
    public final Object invoke(Object obj, Object obj2) {
        C0127p c0127p = (C0127p) obj;
        if ((((Number) obj2).intValue() & 3) == 2 && c0127p.C()) {
            c0127p.Q();
        } else {
            y.a(this.f1132e, this.f1133f, this.f1134g, this.f1135h, this.f1136i, this.f1137j, this.f1138k, this.f1139l, this.f1140m, c0127p, RendererCapabilities.DECODER_SUPPORT_MASK);
        }
        return p064q2.y.f10150a;
    }
}
