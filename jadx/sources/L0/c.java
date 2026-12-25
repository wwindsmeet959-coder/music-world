package L0;

import E2.m;
import I0.AbstractC0095l;
import I0.C0091h;
import I0.C0096m;
import I0.L;
import I0.M;
import I0.s;
import I0.t;
import I0.y;
import android.database.sqlite.SQLiteCursor;
import android.database.sqlite.SQLiteCursorDriver;
import android.database.sqlite.SQLiteQuery;
import android.graphics.Typeface;

/* JADX INFO: loaded from: classes.dex */
public final class c extends m implements D2.g {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f2491e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Object f2492f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ c(int i4, Object obj) {
        super(4);
        this.f2491e = i4;
        this.f2492f = obj;
    }

    @Override // D2.g
    public final Object f(Object obj, Object obj2, Object obj3, Object obj4) {
        switch (this.f2491e) {
            case 0:
                int i4 = ((s) obj3).f1763a;
                int i5 = ((t) obj4).f1764a;
                d dVar = (d) this.f2492f;
                M mB = ((C0096m) dVar.f2497h).b((AbstractC0095l) obj, (y) obj2, i4, i5);
                if (mB instanceof L) {
                    Object obj5 = ((L) mB).f1717d;
                    E2.l.c("null cannot be cast to non-null type android.graphics.Typeface", obj5);
                    return (Typeface) obj5;
                }
                C0091h c0091h = new C0091h(mB, dVar.f2502m);
                dVar.f2502m = c0091h;
                Object obj6 = c0091h.f1746g;
                E2.l.c("null cannot be cast to non-null type android.graphics.Typeface", obj6);
                return (Typeface) obj6;
            default:
                SQLiteQuery sQLiteQuery = (SQLiteQuery) obj4;
                E2.l.b(sQLiteQuery);
                ((p092y1.d) this.f2492f).i(new p096z1.h(sQLiteQuery));
                return new SQLiteCursor((SQLiteCursorDriver) obj2, (String) obj3, sQLiteQuery);
        }
    }
}
