package V1;

import com.ar.music.app.data.Track;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class P implements D2.a {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f4108d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ S2 f4109e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Track f4110f;

    public /* synthetic */ P(S2 s3, Track track, int i4) {
        this.f4108d = i4;
        this.f4109e = s3;
        this.f4110f = track;
    }

    @Override // D2.a
    public final Object a() {
        switch (this.f4108d) {
            case 0:
                this.f4109e.z("album", this.f4110f.getAlbumId());
                break;
            case 1:
                this.f4109e.e0(this.f4110f.getId());
                break;
            case 2:
                this.f4109e.I(this.f4110f.getId(), null);
                break;
            case 3:
                this.f4109e.z("album", this.f4110f.getAlbumId());
                break;
            case 4:
                this.f4109e.e0(this.f4110f.getId());
                break;
            case 5:
                this.f4109e.z("album", this.f4110f.getAlbumId());
                break;
            case 6:
                S2 s3 = this.f4109e;
                s3.l();
                s3.z("artist", this.f4110f.getArtistId());
                break;
            case 7:
                S2 s4 = this.f4109e;
                s4.l();
                s4.z("artist", this.f4110f.getArtistId());
                break;
            case 8:
                S2.F(this.f4109e, this.f4110f.getId(), null, 6);
                break;
            case 9:
                this.f4109e.e0(this.f4110f.getId());
                break;
            case 10:
                this.f4109e.z("artist", this.f4110f.getArtistId());
                break;
            case 11:
                this.f4109e.z("album", this.f4110f.getAlbumId());
                break;
            case 12:
                this.f4109e.e0(this.f4110f.getId());
                break;
            case 13:
                S2.F(this.f4109e, this.f4110f.getId(), null, 6);
                break;
            default:
                this.f4109e.d0(this.f4110f.getId());
                break;
        }
        return p064q2.y.f10150a;
    }
}
