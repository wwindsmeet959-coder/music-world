package h3;

import C.C0028l;
import D0.AbstractC0053l;
import D0.C0046e;
import D0.C0051j;
import D0.C0052k;
import J.G;
import androidx.media3.common.util.Log;
import java.security.cert.Certificate;
import java.security.cert.X509Certificate;
import java.util.ArrayList;
import java.util.List;
import java.util.NoSuchElementException;
import p009c0.M;
import p013d1.S;
import p057p.C0690p;
import p065r.C0714h;
import p065r.C0720k;
import p065r.InterfaceC0706d;
import p065r.Y0;
import p077u0.C0819s;
import p077u0.D;
import p077u0.E;
import p077u0.F;
import p077u0.I;
import p077u0.K;
import p077u0.O;
import p077u0.Z;
import p081v0.AbstractC0860a;
import p081v0.ViewOnAttachStateChangeListenerC0903w;
import p081v0.W;
import p090y.G0;

/* JADX INFO: loaded from: classes.dex */
public final class e extends E2.m implements D2.a {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f8198e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Object f8199f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ Object f8200g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ Object f8201h;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ e(Object obj, Object obj2, Object obj3, int i4) {
        super(0);
        this.f8198e = i4;
        this.f8199f = obj;
        this.f8200g = obj2;
        this.f8201h = obj3;
    }

    /* JADX WARN: Code duplicated, block: B:89:0x01fd  */
    /* JADX WARN: Code duplicated, block: B:94:0x020c  */
    /* JADX WARN: Code duplicated, block: B:96:0x020f  */
    /* JADX WARN: Type inference failed for: r4v14, types: [D2.a, E2.m] */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // D2.a
    public final Object a() {
        p005b0.d dVarJ0;
        p064q2.y yVar = p064q2.y.f10150a;
        Object obj = this.f8199f;
        Object obj2 = this.f8201h;
        Object obj3 = this.f8200g;
        switch (this.f8198e) {
            case 0:
                S s3 = ((f) obj).f8204b;
                List<Certificate> listF = (List) obj3;
                if (s3 != null) {
                    listF = s3.f((String) obj2, listF);
                }
                ArrayList arrayList = new ArrayList(p067r2.n.y(listF, 10));
                for (Certificate certificate : listF) {
                    E2.l.c("null cannot be cast to non-null type java.security.cert.X509Certificate", certificate);
                    arrayList.add((X509Certificate) certificate);
                }
                return arrayList;
            case 1:
                S s4 = ((f) obj).f8204b;
                E2.l.b(s4);
                return s4.f(((a) obj2).f8177h.f8265d, ((l) obj3).a());
            case 2:
                F f4 = (F) obj2;
                ((E2.w) obj).f881d = ((C0690p) obj3).f9937t.c(f4.f11158d.b(), f4.getLayoutDirection(), f4);
                return yVar;
            case 3:
                C0720k c0720k = (C0720k) obj;
                p054o0.h hVar = c0720k.f10420u;
                while (hVar.f9469a.m()) {
                    L.d dVar = hVar.f9469a;
                    if (dVar.l()) {
                        throw new NoSuchElementException("MutableVector is empty.");
                    }
                    p005b0.d dVar2 = (p005b0.d) ((C0714h) dVar.f2476d[dVar.f2478f - 1]).f10396a.a();
                    if (!(dVar2 == null ? true : c0720k.K0(dVar2, c0720k.f10424y))) {
                        if (c0720k.f10423x) {
                            dVarJ0 = c0720k.J0();
                            if (dVarJ0 == null && c0720k.K0(dVarJ0, c0720k.f10424y)) {
                                c0720k.f10423x = false;
                            }
                        }
                        ((Y0) obj3).f10363e = C0720k.I0(c0720k, (InterfaceC0706d) obj2);
                        return yVar;
                    }
                    ((C0714h) dVar.o(dVar.f2478f - 1)).f10397b.resumeWith(yVar);
                }
                if (c0720k.f10423x) {
                    dVarJ0 = c0720k.J0();
                    if (dVarJ0 == null && c0720k.K0(dVarJ0, c0720k.f10424y)) {
                        c0720k.f10423x = false;
                    }
                }
                ((Y0) obj3).f10363e = C0720k.I0(c0720k, (InterfaceC0706d) obj2);
                return yVar;
            case 4:
                p076u.g gVar = (p076u.g) ((G) obj).getValue();
                p076u.w wVar = (p076u.w) obj3;
                return new p076u.i(wVar, gVar, (p076u.c) obj2, new C0028l((K2.d) ((p080v.z) wVar.f11091d.f900e).getValue(), gVar));
            case 5:
                I i4 = (I) obj;
                K k4 = i4.f11181z;
                k4.f11215j = 0;
                L.d dVarV = k4.f11206a.v();
                int i5 = dVarV.f2478f;
                if (i5 > 0) {
                    Object[] objArr = dVarV.f2476d;
                    int i6 = 0;
                    do {
                        I i7 = ((D) objArr[i6]).f11149z.f11224s;
                        E2.l.b(i7);
                        i7.f11165j = i7.f11166k;
                        i7.f11166k = Log.LOG_LEVEL_OFF;
                        if (i7.f11167l == 2) {
                            i7.f11167l = 3;
                        }
                        i6++;
                    } while (i6 < i5);
                }
                K k5 = i4.f11181z;
                L.d dVarV2 = k5.f11206a.v();
                int i8 = dVarV2.f2478f;
                if (i8 > 0) {
                    Object[] objArr2 = dVarV2.f2476d;
                    int i9 = 0;
                    do {
                        I i10 = ((D) objArr2[i9]).f11149z.f11224s;
                        E2.l.b(i10);
                        i10.f11174s.getClass();
                        i9++;
                    } while (i9 < i8);
                }
                C0819s c0819s = i4.v().f11373N;
                K k6 = (K) obj2;
                if (c0819s != null) {
                    boolean z3 = c0819s.f11235k;
                    L.a aVar = (L.a) k6.f11206a.n();
                    int i11 = aVar.f2470d.f2478f;
                    for (int i12 = 0; i12 < i11; i12++) {
                        O oT0 = ((Z) ((D) aVar.get(i12)).f11148y.f2108d).T0();
                        if (oT0 != null) {
                            oT0.f11235k = z3;
                        }
                    }
                }
                ((C0819s) obj3).E0().m();
                if (i4.v().f11373N != null) {
                    L.a aVar2 = (L.a) k6.f11206a.n();
                    int i13 = aVar2.f2470d.f2478f;
                    for (int i14 = 0; i14 < i13; i14++) {
                        O oT1 = ((Z) ((D) aVar2.get(i14)).f11148y.f2108d).T0();
                        if (oT1 != null) {
                            oT1.f11235k = false;
                        }
                    }
                }
                D d4 = k5.f11206a;
                L.d dVarV3 = d4.v();
                int i15 = dVarV3.f2478f;
                if (i15 > 0) {
                    Object[] objArr3 = dVarV3.f2476d;
                    int i16 = 0;
                    do {
                        I i17 = ((D) objArr3[i16]).f11149z.f11224s;
                        E2.l.b(i17);
                        int i18 = i17.f11165j;
                        int i19 = i17.f11166k;
                        if (i18 != i19 && i19 == Integer.MAX_VALUE) {
                            i17.y0();
                        }
                        i16++;
                    } while (i16 < i15);
                }
                L.d dVarV4 = d4.v();
                int i20 = dVarV4.f2478f;
                if (i20 > 0) {
                    Object[] objArr4 = dVarV4.f2476d;
                    int i21 = 0;
                    do {
                        I i22 = ((D) objArr4[i21]).f11149z.f11224s;
                        E2.l.b(i22);
                        E e4 = i22.f11174s;
                        e4.getClass();
                        e4.f11152c = false;
                        i21++;
                    } while (i21 < i20);
                }
                return yVar;
            case 6:
                M m4 = Z.f11280H;
                ((Z) obj).P0((p009c0.r) obj3, (p019f0.b) obj2);
                return yVar;
            case 7:
                AbstractC0860a abstractC0860a = (AbstractC0860a) obj;
                abstractC0860a.removeOnAttachStateChangeListener((ViewOnAttachStateChangeListenerC0903w) obj3);
                androidx.media3.extractor.metadata.id3.a aVar3 = (androidx.media3.extractor.metadata.id3.a) obj2;
                E2.l.e("listener", aVar3);
                p067r2.x.j(abstractC0860a).f7969a.remove(aVar3);
                return yVar;
            case 8:
                p084w.i iVar = (p084w.i) obj;
                p005b0.d dVarI0 = p084w.i.I0(iVar, (Z) obj3, (E2.m) obj2);
                if (dVarI0 == null) {
                    return null;
                }
                C0720k c0720k2 = iVar.f12199q;
                if (P0.j.a(c0720k2.f10424y, 0L)) {
                    throw new IllegalStateException("Expected BringIntoViewRequester to not be used before parents are placed.");
                }
                return dVarI0.h(c0720k2.M0(dVarI0, c0720k2.f10424y) ^ (-9223372034707292160L));
            default:
                AbstractC0053l abstractC0053l = (AbstractC0053l) ((C0046e) obj3).f651a;
                W w3 = (W) obj2;
                ((G0) obj).getClass();
                if (abstractC0053l instanceof C0052k) {
                    abstractC0053l.getClass();
                    try {
                        w3.a(((C0052k) abstractC0053l).f670a);
                        break;
                    } catch (IllegalArgumentException unused) {
                    }
                } else if (abstractC0053l instanceof C0051j) {
                    abstractC0053l.getClass();
                }
                return yVar;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    /* JADX DEBUG: Multi-variable search result rejected for r4v0, resolved type: D2.a */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public e(p084w.i iVar, Z z3, D2.a aVar) {
        super(0);
        this.f8198e = 8;
        this.f8199f = iVar;
        this.f8200g = z3;
        this.f8201h = (E2.m) aVar;
    }
}
