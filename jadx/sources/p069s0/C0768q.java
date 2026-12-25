package p069s0;

import D2.c;
import P0.k;
import java.util.Map;
import p013d1.r;

/* JADX INFO: renamed from: s0.q, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0768q implements J, InterfaceC0766o {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final k f10669d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ InterfaceC0766o f10670e;

    public C0768q(InterfaceC0766o interfaceC0766o, k kVar) {
        this.f10669d = kVar;
        this.f10670e = interfaceC0766o;
    }

    @Override // P0.b
    public final long A(float f4) {
        return this.f10670e.A(f4);
    }

    @Override // P0.b
    public final long D(long j4) {
        return this.f10670e.D(j4);
    }

    @Override // P0.b
    public final float E(float f4) {
        return this.f10670e.E(f4);
    }

    @Override // P0.b
    public final float L(long j4) {
        return this.f10670e.L(j4);
    }

    @Override // P0.b
    public final int S(float f4) {
        return this.f10670e.S(f4);
    }

    @Override // P0.b
    public final long Z(long j4) {
        return this.f10670e.Z(j4);
    }

    @Override // P0.b
    public final float a() {
        return this.f10670e.a();
    }

    @Override // P0.b
    public final float c0(long j4) {
        return this.f10670e.c0(j4);
    }

    @Override // p069s0.InterfaceC0766o
    public final k getLayoutDirection() {
        return this.f10669d;
    }

    @Override // P0.b
    public final long l0(float f4) {
        return this.f10670e.l0(f4);
    }

    @Override // p069s0.J
    public final I o(int i4, int i5, Map map, c cVar) {
        if (i4 < 0) {
            i4 = 0;
        }
        if (i5 < 0) {
            i5 = 0;
        }
        if ((i4 & (-16777216)) == 0 && ((-16777216) & i5) == 0) {
            return new C0767p(i4, i5, map);
        }
        r.r("Size(" + i4 + " x " + i5 + ") is out of range. Each dimension must be between 0 and 16777215.");
        throw null;
    }

    @Override // P0.b
    public final float p() {
        return this.f10670e.p();
    }

    @Override // P0.b
    public final float r0(int i4) {
        return this.f10670e.r0(i4);
    }

    @Override // P0.b
    public final float s0(float f4) {
        return this.f10670e.s0(f4);
    }

    @Override // p069s0.InterfaceC0766o
    public final boolean w() {
        return this.f10670e.w();
    }
}
