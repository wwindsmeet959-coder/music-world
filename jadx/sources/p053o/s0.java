package p053o;

import D2.a;
import E2.m;
import p028h1.C0603m;

/* JADX INFO: loaded from: classes.dex */
public final class s0 implements q0 {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f9407d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f9408e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Object f9409f;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public s0() {
        this.f9409f = new s0[256];
        this.f9407d = 0;
        this.f9408e = 0;
    }

    public int b() {
        return this.f9408e;
    }

    public int c() {
        return this.f9407d;
    }

    @Override // p053o.p0
    public r e(long j4, r rVar, r rVar2, r rVar3) {
        return ((C0603m) this.f9409f).e(j4, rVar, rVar2, rVar3);
    }

    @Override // p053o.p0
    public r f(long j4, r rVar, r rVar2, r rVar3) {
        return ((C0603m) this.f9409f).f(j4, rVar, rVar2, rVar3);
    }

    @Override // p053o.p0
    public long g(r rVar, r rVar2, r rVar3) {
        return ((long) (c() + b())) * 1000000;
    }

    public s0(int i4, int i5) {
        this.f9409f = null;
        this.f9407d = i4;
        int i6 = i5 & 7;
        this.f9408e = i6 == 0 ? 8 : i6;
    }

    /* JADX DEBUG: Multi-variable search result rejected for r3v0, resolved type: D2.a */
    /* JADX WARN: Multi-variable type inference failed */
    public s0(int i4, int i5, a aVar) {
        this.f9407d = i4;
        this.f9408e = i5;
        this.f9409f = (m) aVar;
    }

    public s0(int i4, int i5, InterfaceC0662x interfaceC0662x) {
        this.f9407d = i4;
        this.f9408e = i5;
        this.f9409f = new C0603m((A) new C(i4, i5, interfaceC0662x));
    }
}
