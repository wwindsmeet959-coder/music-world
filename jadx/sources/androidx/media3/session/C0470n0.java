package androidx.media3.session;

/* JADX INFO: renamed from: androidx.media3.session.n0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C0470n0 implements com.google.common.util.concurrent.r {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f6899d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ MediaLibraryServiceLegacyStub f6900e;

    public /* synthetic */ C0470n0(MediaLibraryServiceLegacyStub mediaLibraryServiceLegacyStub, int i4) {
        this.f6899d = i4;
        this.f6900e = mediaLibraryServiceLegacyStub;
    }

    /* JADX DEBUG: Class process forced to load method for inline: androidx.media3.session.MediaLibraryServiceLegacyStub.n(androidx.media3.session.MediaLibraryServiceLegacyStub, androidx.media3.session.LibraryResult):com.google.common.util.concurrent.A */
    @Override // com.google.common.util.concurrent.r
    public final com.google.common.util.concurrent.A apply(Object obj) {
        switch (this.f6899d) {
            case 0:
                return this.f6900e.lambda$createMediaItemToBrowserItemAsyncFunction$15((LibraryResult) obj);
            default:
                return this.f6900e.lambda$createMediaItemsToBrowserItemsAsyncFunction$12((LibraryResult) obj);
        }
    }
}
