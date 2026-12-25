package p084w;

import A.w;
import D2.a;
import D2.e;
import E2.m;
import Q2.C0164h;
import Q2.InterfaceC0178w;
import java.util.concurrent.CancellationException;
import p013d1.S;
import p054o0.h;
import p064q2.y;
import p065r.C0714h;
import p065r.C0720k;
import p077u0.Z;
import p079u2.d;
import w2.i;

/* JADX INFO: loaded from: classes.dex */
public final class f extends i implements e {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f12186d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ i f12187e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Z f12188f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ m f12189g;

    /* JADX DEBUG: Multi-variable search result rejected for r3v0, resolved type: D2.a */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public f(i iVar, Z z3, a aVar, d dVar) {
        super(2, dVar);
        this.f12187e = iVar;
        this.f12188f = z3;
        this.f12189g = (m) aVar;
    }

    /* JADX WARN: Type inference failed for: r1v0, types: [D2.a, E2.m] */
    @Override // w2.a
    public final d create(Object obj, d dVar) {
        return new f(this.f12187e, this.f12188f, this.f12189g, dVar);
    }

    @Override // D2.e
    public final Object invoke(Object obj, Object obj2) {
        return ((f) create((InterfaceC0178w) obj, (d) obj2)).invokeSuspend(y.f10150a);
    }

    /* JADX WARN: Code duplicated, block: B:39:0x00d0  */
    /* JADX WARN: Type inference failed for: r6v0, types: [D2.a, E2.m] */
    @Override // w2.a
    public final Object invokeSuspend(Object obj) {
        Object objQ;
        p083v2.a aVar = p083v2.a.f12117d;
        int i4 = this.f12186d;
        y yVar = y.f10150a;
        if (i4 == 0) {
            p064q2.a.e(obj);
            i iVar = this.f12187e;
            C0720k c0720k = iVar.f12199q;
            e eVar = new e(iVar, this.f12188f, this.f12189g);
            this.f12186d = 1;
            c0720k.getClass();
            p005b0.d dVar = (p005b0.d) eVar.a();
            if (dVar == null || c0720k.K0(dVar, c0720k.f10424y)) {
                objQ = yVar;
            } else {
                C0164h c0164h = new C0164h(1, S.m(this));
                c0164h.r();
                C0714h c0714h = new C0714h(eVar, c0164h);
                h hVar = c0720k.f10420u;
                hVar.getClass();
                p005b0.d dVar2 = (p005b0.d) eVar.a();
                if (dVar2 == null) {
                    c0164h.resumeWith(yVar);
                } else {
                    c0164h.t(new w(hVar, c0714h, 25));
                    L.d dVar3 = hVar.f9469a;
                    int i5 = new K2.d(0, dVar3.f2478f - 1, 1).f2463e;
                    if (i5 < 0) {
                        dVar3.a(0, c0714h);
                        break;
                    }
                    while (true) {
                        p005b0.d dVar4 = (p005b0.d) ((C0714h) dVar3.f2476d[i5]).f10396a.a();
                        if (dVar4 != null) {
                            p005b0.d dVarD = dVar2.d(dVar4);
                            if (!dVarD.equals(dVar2)) {
                                if (!dVarD.equals(dVar4)) {
                                    CancellationException cancellationException = new CancellationException("bringIntoView call interrupted by a newer, non-overlapping call");
                                    int i6 = dVar3.f2478f - 1;
                                    if (i6 <= i5) {
                                        while (true) {
                                            ((C0714h) dVar3.f2476d[i5]).f10397b.h(cancellationException);
                                            if (i6 == i5) {
                                                break;
                                            }
                                            i6++;
                                        }
                                    }
                                }
                            } else {
                                dVar3.a(i5 + 1, c0714h);
                                break;
                            }
                        }
                        if (i5 == 0) {
                            dVar3.a(0, c0714h);
                            break;
                        }
                        i5--;
                    }
                    if (!c0720k.f10425z) {
                        c0720k.L0();
                    }
                }
                objQ = c0164h.q();
                if (objQ != aVar) {
                    objQ = yVar;
                }
            }
            if (objQ == aVar) {
                return aVar;
            }
        } else {
            if (i4 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            p064q2.a.e(obj);
        }
        return yVar;
    }
}
