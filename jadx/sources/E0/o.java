package E0;

import J.P;
import androidx.media3.datasource.cache.CacheSpan;
import androidx.media3.datasource.cache.LeastRecentlyUsedCacheEvictor;
import androidx.media3.extractor.metadata.mp4.SlowMotionData;
import java.util.Comparator;
import p077u0.D;
import p081v0.C;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class o implements Comparator {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f802d;

    /* JADX DEBUG: Marked for inline */
    /* JADX DEBUG: Method not inlined, still used in: [J.d.<clinit>():void, L0.d.a():float, androidx.media3.datasource.cache.LeastRecentlyUsedCacheEvictor.<init>(long):void, androidx.media3.extractor.metadata.mp4.SlowMotionData.Segment.<clinit>():void, u0.D.<clinit>():void, v0.D.H(boolean, java.util.ArrayList):java.util.ArrayList] */
    public /* synthetic */ o(int i4) {
        this.f802d = i4;
    }

    /* JADX DEBUG: Class process forced to load method for inline: androidx.media3.extractor.metadata.mp4.SlowMotionData.Segment.a(androidx.media3.extractor.metadata.mp4.SlowMotionData$Segment, androidx.media3.extractor.metadata.mp4.SlowMotionData$Segment):int */
    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        switch (this.f802d) {
            case 0:
                p064q2.i iVar = (p064q2.i) obj;
                p064q2.i iVar2 = (p064q2.i) obj2;
                return (((Number) iVar.f10129e).intValue() - ((Number) iVar.f10128d).intValue()) - (((Number) iVar2.f10129e).intValue() - ((Number) iVar2.f10128d).intValue());
            case 1:
                return E2.l.f(((P) obj).f1931b, ((P) obj2).f1931b);
            case 2:
                byte[] bArr = (byte[]) obj;
                byte[] bArr2 = (byte[]) obj2;
                if (bArr.length != bArr2.length) {
                    return bArr.length - bArr2.length;
                }
                for (int i4 = 0; i4 < bArr.length; i4++) {
                    byte b4 = bArr[i4];
                    byte b5 = bArr2[i4];
                    if (b4 != b5) {
                        return b4 - b5;
                    }
                }
                return 0;
            case 3:
                return LeastRecentlyUsedCacheEvictor.compare((CacheSpan) obj, (CacheSpan) obj2);
            case 4:
                return SlowMotionData.Segment.lambda$static$0((SlowMotionData.Segment) obj, (SlowMotionData.Segment) obj2);
            case 5:
                D d4 = (D) obj;
                D d5 = (D) obj2;
                float f4 = d4.f11149z.f11223r.f11182A;
                float f5 = d5.f11149z.f11223r.f11182A;
                return f4 == f5 ? E2.l.f(d4.t(), d5.t()) : Float.compare(f4, f5);
            default:
                return ((Number) C.f11684f.invoke(obj, obj2)).intValue();
        }
    }
}
