package p069s0;

import P0.a;

/* JADX INFO: renamed from: s0.k, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0762k implements G {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f10660d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final G f10661e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f10662f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int f10663g;

    public /* synthetic */ C0762k(G g4, int i4, int i5, int i6) {
        this.f10660d = i6;
        this.f10661e = g4;
        this.f10662f = i4;
        this.f10663g = i5;
    }

    @Override // p069s0.G
    public final Q c(long j4) {
        switch (this.f10660d) {
            case 0:
                int i4 = this.f10663g;
                int i5 = this.f10662f;
                G g4 = this.f10661e;
                if (i4 == 1) {
                    return new C0764m(i5 == 2 ? g4.i0(a.g(j4)) : g4.f0(a.g(j4)), a.c(j4) ? a.g(j4) : 32767, 0);
                }
                return new C0764m(a.d(j4) ? a.h(j4) : 32767, i5 == 2 ? g4.d(a.h(j4)) : g4.j0(a.h(j4)), 0);
            case 1:
                int i6 = this.f10663g;
                int i7 = this.f10662f;
                G g5 = this.f10661e;
                if (i6 == 1) {
                    return new C0764m(i7 == 2 ? g5.i0(a.g(j4)) : g5.f0(a.g(j4)), a.c(j4) ? a.g(j4) : 32767, 1);
                }
                return new C0764m(a.d(j4) ? a.h(j4) : 32767, i7 == 2 ? g5.d(a.h(j4)) : g5.j0(a.h(j4)), 1);
            default:
                int i8 = this.f10663g;
                int i9 = this.f10662f;
                G g6 = this.f10661e;
                if (i8 == 1) {
                    return new C0764m(i9 == 2 ? g6.i0(a.g(j4)) : g6.f0(a.g(j4)), a.c(j4) ? a.g(j4) : 32767, 2);
                }
                return new C0764m(a.d(j4) ? a.h(j4) : 32767, i9 == 2 ? g6.d(a.h(j4)) : g6.j0(a.h(j4)), 2);
        }
    }

    @Override // p069s0.G
    public final int d(int i4) {
        switch (this.f10660d) {
            case 0:
                break;
            case 1:
                break;
        }
        return this.f10661e.d(i4);
    }

    @Override // p069s0.G
    public final int f0(int i4) {
        switch (this.f10660d) {
            case 0:
                break;
            case 1:
                break;
        }
        return this.f10661e.f0(i4);
    }

    @Override // p069s0.G
    public final int i0(int i4) {
        switch (this.f10660d) {
            case 0:
                break;
            case 1:
                break;
        }
        return this.f10661e.i0(i4);
    }

    @Override // p069s0.G
    public final Object j() {
        switch (this.f10660d) {
            case 0:
                break;
            case 1:
                break;
        }
        return this.f10661e.j();
    }

    @Override // p069s0.G
    public final int j0(int i4) {
        switch (this.f10660d) {
            case 0:
                break;
            case 1:
                break;
        }
        return this.f10661e.j0(i4);
    }
}
