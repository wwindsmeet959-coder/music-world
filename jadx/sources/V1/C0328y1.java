package V1;

import J.C0127p;
import J.InterfaceC0102c0;
import java.util.List;

/* JADX INFO: renamed from: V1.y1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0328y1 implements D2.e {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ W1.b f5049d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f5050e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ W1.a f5051f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ String f5052g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ InterfaceC0102c0 f5053h;

    public C0328y1(W1.b bVar, String str, W1.a aVar, String str2, InterfaceC0102c0 interfaceC0102c0) {
        this.f5049d = bVar;
        this.f5050e = str;
        this.f5051f = aVar;
        this.f5052g = str2;
        this.f5053h = interfaceC0102c0;
    }

    @Override // D2.e
    public final Object invoke(Object obj, Object obj2) {
        C0127p c0127p = (C0127p) obj;
        if ((((Number) obj2).intValue() & 3) == 2 && c0127p.C()) {
            c0127p.Q();
        } else {
            W1.b bVar = this.f5049d;
            List list = B1.f3741a;
            boolean zA = E2.l.a((String) this.f5053h.getValue(), this.f5050e);
            W1.a aVar = this.f5051f;
            G.M.b(this.f5052g, null, zA ? aVar.f5179h : aVar.f5173b, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, bVar.f5204k, c0127p, 0, 0, 65530);
        }
        return p064q2.y.f10150a;
    }
}
