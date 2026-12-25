package V1;

import com.ar.music.app.data.Artist;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class W implements D2.a {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f4329d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ S2 f4330e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Artist f4331f;

    public /* synthetic */ W(S2 s3, Artist artist, int i4) {
        this.f4329d = i4;
        this.f4330e = s3;
        this.f4331f = artist;
    }

    @Override // D2.a
    public final Object a() {
        switch (this.f4329d) {
            case 0:
                this.f4330e.z("artist", this.f4331f.getId());
                break;
            default:
                String id = this.f4331f.getId();
                S2 s3 = this.f4330e;
                s3.getClass();
                E2.l.e("artistId", id);
                boolean zContains = ((j4) s3.f4227m.getValue()).f4699d.getFollowedArtistIds().contains(id);
                s3.k0(new C0215b2(zContains, id, 1));
                s3.Z(zContains ? "Unfollowed artist" : "Following artist", "success");
                break;
        }
        return p064q2.y.f10150a;
    }
}
