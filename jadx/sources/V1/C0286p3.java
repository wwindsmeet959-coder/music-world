package V1;

import J.InterfaceC0102c0;
import Q2.InterfaceC0178w;
import com.ar.music.app.data.Track;
import p053o.AbstractC0644e;
import p053o.AbstractC0663y;
import p053o.C0643d;

/* JADX INFO: renamed from: V1.p3, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0286p3 extends w2.i implements D2.e {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f4850d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ InterfaceC0102c0 f4851e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Track f4852f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ InterfaceC0102c0 f4853g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ boolean f4854h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ C0643d f4855i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0286p3(InterfaceC0102c0 interfaceC0102c0, Track track, InterfaceC0102c0 interfaceC0102c1, boolean z3, C0643d c0643d, p079u2.d dVar) {
        super(2, dVar);
        this.f4851e = interfaceC0102c0;
        this.f4852f = track;
        this.f4853g = interfaceC0102c1;
        this.f4854h = z3;
        this.f4855i = c0643d;
    }

    @Override // w2.a
    public final p079u2.d create(Object obj, p079u2.d dVar) {
        return new C0286p3(this.f4851e, this.f4852f, this.f4853g, this.f4854h, this.f4855i, dVar);
    }

    @Override // D2.e
    public final Object invoke(Object obj, Object obj2) {
        return ((C0286p3) create((InterfaceC0178w) obj, (p079u2.d) obj2)).invokeSuspend(p064q2.y.f10150a);
    }

    /* JADX WARN: Code duplicated, block: B:28:0x0097 A[RETURN] */
    @Override // w2.a
    public final Object invokeSuspend(Object obj) {
        Float f4;
        p053o.m0 m0VarM;
        p083v2.a aVar = p083v2.a.f12117d;
        int i4 = this.f4850d;
        p064q2.y yVar = p064q2.y.f10150a;
        InterfaceC0102c0 interfaceC0102c0 = this.f4853g;
        if (i4 == 0) {
            p064q2.a.e(obj);
            InterfaceC0102c0 interfaceC0102c1 = this.f4851e;
            Track track = (Track) interfaceC0102c1.getValue();
            String id = track.getId();
            Track track2 = this.f4852f;
            if (E2.l.a(id, track2.getId())) {
                interfaceC0102c1.setValue(track2);
                return yVar;
            }
            interfaceC0102c0.setValue(track);
            interfaceC0102c1.setValue(track2);
            boolean z3 = this.f4854h;
            C0643d c0643d = this.f4855i;
            if (z3) {
                Float f5 = new Float(1.0f);
                this.f4850d = 1;
                if (c0643d.e(f5, this) == aVar) {
                    return aVar;
                }
                interfaceC0102c0.setValue(null);
                return yVar;
            }
            Float f6 = new Float(0.0f);
            this.f4850d = 2;
            if (c0643d.e(f6, this) == aVar) {
                return aVar;
            }
            f4 = new Float(1.0f);
            m0VarM = AbstractC0644e.m(680, 0, AbstractC0663y.f9427a, 2);
            this.f4850d = 3;
            if (C0643d.c(this.f4855i, f4, m0VarM, null, this, 12) == aVar) {
                return aVar;
            }
        } else {
            if (i4 == 1) {
                p064q2.a.e(obj);
                interfaceC0102c0.setValue(null);
                return yVar;
            }
            if (i4 == 2) {
                p064q2.a.e(obj);
                f4 = new Float(1.0f);
                m0VarM = AbstractC0644e.m(680, 0, AbstractC0663y.f9427a, 2);
                this.f4850d = 3;
                if (C0643d.c(this.f4855i, f4, m0VarM, null, this, 12) == aVar) {
                    return aVar;
                }
            } else {
                if (i4 != 3) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                p064q2.a.e(obj);
            }
        }
        interfaceC0102c0.setValue(null);
        return yVar;
    }
}
