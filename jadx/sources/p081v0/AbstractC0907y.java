package p081v0;

import B0.a;
import B0.h;
import B0.n;
import B0.t;
import android.R;
import java.util.LinkedHashMap;
import p016e1.b;
import p016e1.d;

/* JADX INFO: renamed from: v0.y, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC0907y {
    public static final void a(d dVar, n nVar) {
        if (K.f(nVar)) {
            t tVar = h.f280w;
            LinkedHashMap linkedHashMap = nVar.f295d.f284d;
            Object obj = linkedHashMap.get(tVar);
            if (obj == null) {
                obj = null;
            }
            a aVar = (a) obj;
            if (aVar != null) {
                dVar.a(new b(null, R.id.accessibilityActionPageUp, aVar.f244a, null));
            }
            Object obj2 = linkedHashMap.get(h.f282y);
            if (obj2 == null) {
                obj2 = null;
            }
            a aVar2 = (a) obj2;
            if (aVar2 != null) {
                dVar.a(new b(null, R.id.accessibilityActionPageDown, aVar2.f244a, null));
            }
            Object obj3 = linkedHashMap.get(h.f281x);
            if (obj3 == null) {
                obj3 = null;
            }
            a aVar3 = (a) obj3;
            if (aVar3 != null) {
                dVar.a(new b(null, R.id.accessibilityActionPageLeft, aVar3.f244a, null));
            }
            Object obj4 = linkedHashMap.get(h.f283z);
            if (obj4 == null) {
                obj4 = null;
            }
            a aVar4 = (a) obj4;
            if (aVar4 != null) {
                dVar.a(new b(null, R.id.accessibilityActionPageRight, aVar4.f244a, null));
            }
        }
    }
}
