package p075t2;

import E2.l;
import androidx.media3.exoplayer.upstream.CmcdData;
import java.util.Comparator;

/* JADX INFO: loaded from: classes.dex */
public final class b implements Comparator {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final b f10950e = new b(0);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final b f10951f = new b(1);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f10952d;

    /* JADX DEBUG: Marked for inline */
    /* JADX DEBUG: Method not inlined, still used in: [t2.b.<clinit>():void] */
    public /* synthetic */ b(int i4) {
        this.f10952d = i4;
    }

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        switch (this.f10952d) {
            case 0:
                Comparable comparable = (Comparable) obj;
                Comparable comparable2 = (Comparable) obj2;
                l.e(CmcdData.Factory.OBJECT_TYPE_AUDIO_ONLY, comparable);
                l.e("b", comparable2);
                return comparable.compareTo(comparable2);
            default:
                Comparable comparable3 = (Comparable) obj;
                Comparable comparable4 = (Comparable) obj2;
                l.e(CmcdData.Factory.OBJECT_TYPE_AUDIO_ONLY, comparable3);
                l.e("b", comparable4);
                return comparable4.compareTo(comparable3);
        }
    }

    @Override // java.util.Comparator
    public final Comparator reversed() {
        switch (this.f10952d) {
            case 0:
                return f10951f;
            default:
                return f10950e;
        }
    }
}
