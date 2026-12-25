package P1;

import android.util.Log;
import java.util.LinkedHashMap;
import java.util.TreeMap;
import p067r2.x;

/* JADX INFO: loaded from: classes.dex */
public final class n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final LinkedHashMap f2874a;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public n(int i4) {
        switch (i4) {
            case 2:
                this.f2874a = new LinkedHashMap();
                break;
            case 3:
                this.f2874a = new LinkedHashMap(0, 0.75f, true);
                break;
            default:
                this.f2874a = new LinkedHashMap();
                break;
        }
    }

    public void a(p082v1.a... aVarArr) {
        E2.l.e("migrations", aVarArr);
        for (p082v1.a aVar : aVarArr) {
            int i4 = aVar.startVersion;
            int i5 = aVar.endVersion;
            LinkedHashMap linkedHashMap = this.f2874a;
            Integer numValueOf = Integer.valueOf(i4);
            Object treeMap = linkedHashMap.get(numValueOf);
            if (treeMap == null) {
                treeMap = new TreeMap();
                linkedHashMap.put(numValueOf, treeMap);
            }
            TreeMap treeMap2 = (TreeMap) treeMap;
            if (treeMap2.containsKey(Integer.valueOf(i5))) {
                Log.w("ROOM", "Overriding migration " + treeMap2.get(Integer.valueOf(i5)) + " with " + aVar);
            }
            treeMap2.put(Integer.valueOf(i5), aVar);
        }
    }

    public n(o oVar) {
        this.f2874a = x.t(oVar.f2876d);
    }
}
