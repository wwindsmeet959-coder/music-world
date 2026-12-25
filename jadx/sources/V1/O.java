package V1;

import com.ar.music.app.data.Album;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class O implements D2.a {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f4081d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ S2 f4082e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Album f4083f;

    public /* synthetic */ O(S2 s3, Album album, int i4) {
        this.f4081d = i4;
        this.f4082e = s3;
        this.f4083f = album;
    }

    @Override // D2.a
    public final Object a() {
        switch (this.f4081d) {
            case 0:
                this.f4082e.z("album", this.f4083f.getId());
                break;
            case 1:
                this.f4082e.z("artist", this.f4083f.getArtistId());
                break;
            default:
                String id = this.f4083f.getId();
                S2 s3 = this.f4082e;
                s3.getClass();
                E2.l.e("albumId", id);
                boolean zContains = ((j4) s3.f4227m.getValue()).f4699d.getSavedAlbumIds().contains(id);
                s3.k0(new C0215b2(zContains, id, 3));
                s3.Z(zContains ? "Removed from Your Library" : "Saved to Your Library", "success");
                break;
        }
        return p064q2.y.f10150a;
    }
}
