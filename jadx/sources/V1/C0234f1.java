package V1;

import J.C0127p;
import com.ar.music.app.data.Track;
import java.util.List;

/* JADX INFO: renamed from: V1.f1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0234f1 extends E2.m implements D2.g {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ List f4578e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ j4 f4579f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ S2 f4580g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0234f1(List list, j4 j4Var, S2 s3) {
        super(4);
        this.f4578e = list;
        this.f4579f = j4Var;
        this.f4580g = s3;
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
            Track track = (Track) this.f4578e.get(iIntValue);
            c0127p.V(-1899319732);
            E1.b.k(track, this.f4579f, this.f4580g, c0127p, Track.$stable | 576);
            c0127p.q(false);
        }
        return p064q2.y.f10150a;
    }
}
