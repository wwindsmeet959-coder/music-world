package V1;

import J.C0119l;
import J.C0127p;
import com.ar.music.app.data.LyricCue;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class Z1 extends E2.m implements D2.g {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ List f4415e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f4416f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ double f4417g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ String f4418h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ boolean f4419i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ boolean f4420j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ D2.c f4421k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Z1(List list, int i4, double d4, String str, boolean z3, boolean z4, D2.c cVar) {
        super(4);
        this.f4415e = list;
        this.f4416f = i4;
        this.f4417g = d4;
        this.f4418h = str;
        this.f4419i = z3;
        this.f4420j = z4;
        this.f4421k = cVar;
    }

    @Override // D2.g
    public final Object f(Object obj, Object obj2, Object obj3, Object obj4) {
        int i4;
        p076u.c cVar = (p076u.c) obj;
        int iIntValue = ((Number) obj2).intValue();
        C0127p c0127p = (C0127p) obj3;
        int iIntValue2 = ((Number) obj4).intValue();
        if ((iIntValue2 & 6) == 0) {
            i4 = (c0127p.g(cVar) ? 4 : 2) | iIntValue2;
        } else {
            i4 = iIntValue2;
        }
        if ((iIntValue2 & 48) == 0) {
            i4 |= c0127p.e(iIntValue) ? 32 : 16;
        }
        if ((i4 & 147) == 146 && c0127p.C()) {
            c0127p.Q();
        } else {
            LyricCue lyricCue = (LyricCue) this.f4415e.get(iIntValue);
            c0127p.V(1258194123);
            c0127p.V(1010428319);
            D2.c cVar2 = this.f4421k;
            boolean zG = c0127p.g(cVar2) | c0127p.i(lyricCue);
            Object objL = c0127p.L();
            if (zG || objL == C0119l.f2024a) {
                objL = new Y1(cVar2, lyricCue);
                c0127p.f0(objL);
            }
            c0127p.q(false);
            int i5 = LyricCue.$stable | (i4 & 112);
            p000a.a.G(lyricCue, iIntValue, this.f4416f, this.f4417g, this.f4418h, this.f4419i, this.f4420j, (D2.a) objL, c0127p, i5);
            c0127p.q(false);
        }
        return p064q2.y.f10150a;
    }
}
