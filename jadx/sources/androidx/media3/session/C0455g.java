package androidx.media3.session;

import androidx.media3.common.util.Consumer;

/* JADX INFO: renamed from: androidx.media3.session.g, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C0455g implements Consumer {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f6854d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ MediaBrowserImplBase f6855e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ String f6856f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ int f6857g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ MediaLibraryService.LibraryParams f6858h;

    public /* synthetic */ C0455g(MediaBrowserImplBase mediaBrowserImplBase, String str, int i4, int i5, MediaLibraryService.LibraryParams libraryParams) {
        this.f6854d = i5;
        this.f6855e = mediaBrowserImplBase;
        this.f6856f = str;
        this.f6857g = i4;
        this.f6858h = libraryParams;
    }

    @Override // androidx.media3.common.util.Consumer
    public final void accept(Object obj) {
        MediaBrowser.Listener listener = (MediaBrowser.Listener) obj;
        switch (this.f6854d) {
            case 0:
                this.f6855e.lambda$notifySearchResultChanged$0(this.f6856f, this.f6857g, this.f6858h, listener);
                break;
            default:
                this.f6855e.lambda$notifyChildrenChanged$1(this.f6856f, this.f6857g, this.f6858h, listener);
                break;
        }
    }
}
