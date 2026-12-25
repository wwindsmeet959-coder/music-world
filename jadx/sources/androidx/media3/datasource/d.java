package androidx.media3.datasource;

import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class d implements Y1.f {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f6348d;

    /* JADX DEBUG: Marked for inline */
    /* JADX DEBUG: Method not inlined, still used in: [androidx.media3.datasource.DefaultHttpDataSource.NullFilteringHeadersMap.entrySet():java.util.Set<java.util.Map$Entry<java.lang.String, java.util.List<java.lang.String>>>, androidx.media3.datasource.DefaultHttpDataSource.NullFilteringHeadersMap.keySet():java.util.Set<java.lang.String>, androidx.media3.datasource.HttpDataSource.<clinit>():void] */
    public /* synthetic */ d(int i4) {
        this.f6348d = i4;
    }

    /* JADX DEBUG: Class process forced to load method for inline: androidx.media3.datasource.DefaultHttpDataSource.NullFilteringHeadersMap.b(java.lang.String):boolean */
    /* JADX DEBUG: Class process forced to load method for inline: androidx.media3.datasource.HttpDataSource.a(java.lang.String):boolean */
    @Override // Y1.f
    public final boolean apply(Object obj) {
        switch (this.f6348d) {
            case 0:
                return DefaultHttpDataSource.NullFilteringHeadersMap.lambda$entrySet$1((Map.Entry) obj);
            case 1:
                return DefaultHttpDataSource.NullFilteringHeadersMap.lambda$keySet$0((String) obj);
            default:
                return HttpDataSource.lambda$static$0((String) obj);
        }
    }
}
