package p076u;

import P0.a;
import V.c;
import V.h;
import androidx.media3.common.util.Log;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import p069s0.G;
import p080v.y;

/* JADX INFO: loaded from: classes.dex */
public final class l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final i f11007a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final y f11008b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f11009c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ boolean f11010d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ y f11011e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f11012f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ int f11013g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ c f11014h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ h f11015i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ boolean f11016j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ int f11017k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final /* synthetic */ int f11018l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final /* synthetic */ long f11019m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final /* synthetic */ w f11020n;

    public l(long j4, boolean z3, i iVar, y yVar, int i4, int i5, c cVar, h hVar, boolean z4, int i6, int i7, long j5, w wVar) {
        this.f11010d = z3;
        this.f11011e = yVar;
        this.f11012f = i4;
        this.f11013g = i5;
        this.f11014h = cVar;
        this.f11015i = hVar;
        this.f11016j = z4;
        this.f11017k = i6;
        this.f11018l = i7;
        this.f11019m = j5;
        this.f11020n = wVar;
        this.f11007a = iVar;
        this.f11008b = yVar;
        this.f11009c = p3.l.e(z3 ? a.h(j4) : Integer.MAX_VALUE, z3 ? Log.LOG_LEVEL_OFF : a.g(j4), 5);
    }

    public final p a(int i4, long j4) {
        List list;
        i iVar = this.f11007a;
        Object objD = iVar.d(i4);
        Object objB = iVar.b(i4);
        y yVar = this.f11008b;
        HashMap map = yVar.f11671g;
        List list2 = (List) map.get(Integer.valueOf(i4));
        if (list2 != null) {
            list = list2;
        } else {
            i iVar2 = yVar.f11670f;
            Object objD2 = iVar2.d(i4);
            List listM = yVar.f11669e.m(objD2, yVar.f11668d.a(objD2, i4, iVar2.b(i4)));
            int size = listM.size();
            ArrayList arrayList = new ArrayList(size);
            for (int i5 = 0; i5 < size; i5++) {
                arrayList.add(((G) listM.get(i5)).c(j4));
            }
            map.put(Integer.valueOf(i4), arrayList);
            list = arrayList;
        }
        return new p(i4, list, this.f11010d, this.f11014h, this.f11015i, this.f11011e.f11669e.getLayoutDirection(), this.f11016j, this.f11017k, this.f11018l, i4 == this.f11012f + (-1) ? 0 : this.f11013g, this.f11019m, objD, objB, this.f11020n.f11101n, j4);
    }
}
