package A0;

import Q2.InterfaceC0178w;
import android.graphics.Rect;
import android.view.ScrollCaptureSession;
import java.util.function.Consumer;
import p009c0.AbstractC0514p;
import p064q2.y;

/* JADX INFO: loaded from: classes.dex */
public final class d extends w2.i implements D2.e {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f114d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ h f115e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ ScrollCaptureSession f116f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ Rect f117g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ Consumer f118h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(h hVar, ScrollCaptureSession scrollCaptureSession, Rect rect, Consumer consumer, p079u2.d dVar) {
        super(2, dVar);
        this.f115e = hVar;
        this.f116f = scrollCaptureSession;
        this.f117g = rect;
        this.f118h = consumer;
    }

    @Override // w2.a
    public final p079u2.d create(Object obj, p079u2.d dVar) {
        return new d(this.f115e, this.f116f, this.f117g, this.f118h, dVar);
    }

    @Override // D2.e
    public final Object invoke(Object obj, Object obj2) {
        return ((d) create((InterfaceC0178w) obj, (p079u2.d) obj2)).invokeSuspend(y.f10150a);
    }

    @Override // w2.a
    public final Object invokeSuspend(Object obj) {
        p083v2.a aVar = p083v2.a.f12117d;
        int i4 = this.f114d;
        if (i4 == 0) {
            p064q2.a.e(obj);
            ScrollCaptureSession scrollCaptureSession = this.f116f;
            Rect rect = this.f117g;
            P0.i iVar = new P0.i(rect.left, rect.top, rect.right, rect.bottom);
            this.f114d = 1;
            obj = h.a(this.f115e, scrollCaptureSession, iVar, this);
            if (obj == aVar) {
                return aVar;
            }
        } else {
            if (i4 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            p064q2.a.e(obj);
        }
        this.f118h.accept(AbstractC0514p.B((P0.i) obj));
        return y.f10150a;
    }
}
