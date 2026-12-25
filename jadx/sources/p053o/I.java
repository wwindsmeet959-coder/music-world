package p053o;

import A.C0011h;
import D2.a;
import E2.m;
import J0.o;
import T2.E;
import T2.x;
import p001a0.p;
import p064q2.y;
import p090y.C0914b0;

/* JADX INFO: loaded from: classes.dex */
public final class I extends m implements a {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f9183e = 0;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Object f9184f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ Object f9185g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ Object f9186h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ Object f9187i;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public I(Float f4, E e4, Float f5, D d4) {
        super(0);
        this.f9184f = f4;
        this.f9186h = e4;
        this.f9185g = f5;
        this.f9187i = d4;
    }

    @Override // D2.a
    public final Object a() {
        x xVarI;
        switch (this.f9183e) {
            case 0:
                E e4 = (E) this.f9186h;
                Float f4 = e4.f9165d;
                Float f5 = (Float) this.f9184f;
                boolean zEquals = f5.equals(f4);
                Float f6 = (Float) this.f9185g;
                if (!zEquals || !f6.equals(e4.f9166e)) {
                    e4.f9165d = f5;
                    e4.f9166e = f6;
                    e4.f9168g = new Z((D) this.f9187i, o0.f9387a, f5, f6, null);
                    e4.f9172k.f9180b.setValue(Boolean.TRUE);
                    e4.f9169h = false;
                    e4.f9170i = true;
                }
                return y.f10150a;
            default:
                if (!((C0914b0) this.f9184f).b()) {
                    ((p) this.f9185g).b();
                }
                int i4 = ((J0.m) this.f9186h).f2250d;
                if (!o.a(i4, 7) && !o.a(i4, 8) && (xVarI = ((C0011h) this.f9187i).i()) != null) {
                    ((E) xVarI).j(y.f10150a);
                }
                return Boolean.TRUE;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public I(C0914b0 c0914b0, p pVar, J0.m mVar, C0011h c0011h) {
        super(0);
        this.f9184f = c0914b0;
        this.f9185g = pVar;
        this.f9186h = mVar;
        this.f9187i = c0011h;
    }
}
