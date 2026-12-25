package p069s0;

import D2.c;
import D2.e;
import L.a;
import P0.k;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import p013d1.r;
import p067r2.l;
import p077u0.D;

/* JADX INFO: renamed from: s0.x, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0774x implements a0 {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public k f10686d = k.f2772e;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public float f10687e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public float f10688f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ D f10689g;

    public C0774x(D d4) {
        this.f10689g = d4;
    }

    @Override // P0.b
    public final float a() {
        return this.f10687e;
    }

    @Override // p069s0.InterfaceC0766o
    public final k getLayoutDirection() {
        return this.f10686d;
    }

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
    @Override // p069s0.a0
    public final List m(Object obj, e eVar) {
        D d4;
        D d5 = this.f10689g;
        d5.e();
        D d6 = d5.f10597d;
        int i4 = d6.f11149z.f11208c;
        if (!(i4 == 1 || i4 == 3 || i4 == 2 || i4 == 4)) {
            r.r("subcompose can only be used inside the measure or layout blocks");
            throw null;
        }
        HashMap map = d5.f10603j;
        Object obj2 = map.get(obj);
        Object obj3 = obj2;
        if (obj2 == null) {
            D d7 = (D) d5.f10606m.remove(obj);
            if (d7 != null) {
                int i5 = d5.f10611r;
                if (i5 <= 0) {
                    r.r("Check failed.");
                    throw null;
                }
                d5.f10611r = i5 - 1;
                d4 = d7;
            } else {
                D dJ = d5.j(obj);
                if (dJ == null) {
                    int i6 = d5.f10600g;
                    D d8 = new D(true, 2, 0);
                    d6.f11137n = true;
                    d6.x(i6, d8);
                    d6.f11137n = false;
                    d4 = d8;
                } else {
                    d4 = dJ;
                }
            }
            map.put(obj, d4);
            obj3 = d4;
        }
        D d9 = (D) obj3;
        if (l.J(d5.f10600g, d6.p()) != d9) {
            int iK = ((a) d6.p()).f2470d.k(d9);
            int i7 = d5.f10600g;
            if (iK < i7) {
                throw new IllegalArgumentException(("Key \"" + obj + "\" was already used. If you are using LazyColumn/Row please make sure you provide a unique key for each item.").toString());
            }
            if (i7 != iK) {
                d6.f11137n = true;
                d6.I(iK, i7, 1);
                d6.f11137n = false;
            }
        }
        d5.f10600g++;
        d5.h(d9, obj, eVar);
        return (i4 == 1 || i4 == 3) ? d9.m() : d9.l();
    }

    @Override // p069s0.J
    public final I o(int i4, int i5, Map map, c cVar) {
        if ((i4 & (-16777216)) == 0 && ((-16777216) & i5) == 0) {
            return new C0773w(i4, i5, map, this, this.f10689g, cVar);
        }
        r.r("Size(" + i4 + " x " + i5 + ") is out of range. Each dimension must be between 0 and 16777215.");
        throw null;
    }

    @Override // P0.b
    public final float p() {
        return this.f10688f;
    }

    @Override // p069s0.InterfaceC0766o
    public final boolean w() {
        int i4 = this.f10689g.f10597d.f11149z.f11208c;
        return i4 == 4 || i4 == 2;
    }
}
