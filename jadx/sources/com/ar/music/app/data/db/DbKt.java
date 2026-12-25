package com.ar.music.app.data.db;

import E2.l;
import com.ar.music.app.data.DownloadRecord;
import com.ar.music.app.data.Track;
import com.ar.music.app.data.UserPlaylist;
import com.ar.music.app.data.UserProfile;
import d3.C0568c;
import d3.a0;
import e3.b;
import e3.c;
import java.util.List;
import kotlinx.serialization.KSerializer;
import p064q2.a;
import p064q2.k;
import p067r2.t;

/* JADX INFO: loaded from: classes.dex */
public final class DbKt {
    private static final KSerializer artistsSerializer;
    private static final KSerializer profileListSerializer;

    static {
        a0 a0Var = a0.f7609a;
        artistsSerializer = new C0568c(a0Var);
        profileListSerializer = new C0568c(a0Var);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static final TrackEntity toEntity(Track track) {
        l.e("<this>", track);
        return new TrackEntity(track.getId(), track.getVideoId(), track.getTitle(), c.f7709d.b(artistsSerializer, track.getArtists()), track.getArtistLine(), track.getAlbumTitle(), track.getDurationSec(), track.getArtworkUrl(), track.getPlays(), track.getExplicit(), track.getMood(), track.getProviderId(), track.getPaletteKey(), track.getArtStyle(), track.isDemo());
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static final UserPlaylist toModel(PlaylistEntity playlistEntity) {
        Object objB;
        l.e("<this>", playlistEntity);
        String id = playlistEntity.getId();
        String name = playlistEntity.getName();
        String description = playlistEntity.getDescription();
        try {
            objB = (List) c.f7709d.a(playlistEntity.getTrackIdsJson(), artistsSerializer);
        } catch (Throwable th) {
            objB = a.b(th);
        }
        Object obj = t.f10570d;
        if (objB instanceof k) {
            objB = obj;
        }
        return new UserPlaylist(id, name, description, (List) objB, playlistEntity.getPaletteKey(), playlistEntity.getArtStyle(), playlistEntity.getCreatedAt());
    }

    public static final Track toTrack(TrackEntity trackEntity) {
        Object objB;
        l.e("<this>", trackEntity);
        try {
            objB = (List) c.f7709d.a(trackEntity.getArtistsJson(), artistsSerializer);
        } catch (Throwable th) {
            objB = a.b(th);
        }
        Object obj = t.f10570d;
        if (objB instanceof k) {
            objB = obj;
        }
        return new Track(trackEntity.getId(), trackEntity.getVideoId(), trackEntity.getTitle(), (List) objB, trackEntity.getArtistLine(), trackEntity.getAlbumTitle(), trackEntity.getDurationSec(), trackEntity.getArtworkUrl(), trackEntity.getPlays(), trackEntity.getExplicit(), trackEntity.getMood(), trackEntity.getProviderId(), trackEntity.getPaletteKey(), trackEntity.getArtStyle(), trackEntity.isDemo());
    }

    public static final DownloadRecord toModel(DownloadEntity downloadEntity) {
        l.e("<this>", downloadEntity);
        return new DownloadRecord(downloadEntity.getTrackId(), downloadEntity.getVideoId(), downloadEntity.getTitle(), downloadEntity.getArtist(), downloadEntity.getFilePath(), downloadEntity.getMimeType(), downloadEntity.getQuality(), downloadEntity.getSizeBytes(), downloadEntity.getCreatedAt());
    }

    public static final PlaylistEntity toEntity(UserPlaylist userPlaylist) {
        l.e("<this>", userPlaylist);
        return new PlaylistEntity(userPlaylist.getId(), userPlaylist.getName(), userPlaylist.getDescription(), c.f7709d.b(artistsSerializer, userPlaylist.getTrackIds()), userPlaylist.getPaletteKey(), userPlaylist.getArtStyle(), userPlaylist.getCreatedAt());
    }

    public static final UserProfile toModel(ProfileEntity profileEntity) {
        Object objB;
        Object objB2;
        l.e("<this>", profileEntity);
        String id = profileEntity.getId();
        String username = profileEntity.getUsername();
        String displayName = profileEntity.getDisplayName();
        String bio = profileEntity.getBio();
        String location = profileEntity.getLocation();
        String avatarFile = profileEntity.getAvatarFile();
        String themeKey = profileEntity.getThemeKey();
        try {
            objB = (List) c.f7709d.a(profileEntity.getGenresJson(), profileListSerializer);
        } catch (Throwable th) {
            objB = a.b(th);
        }
        Object obj = t.f10570d;
        if (objB instanceof k) {
            objB = obj;
        }
        List list = (List) objB;
        try {
            objB2 = (List) c.f7709d.a(profileEntity.getArtistsJson(), profileListSerializer);
        } catch (Throwable th2) {
            objB2 = a.b(th2);
        }
        if (!(objB2 instanceof k)) {
            obj = objB2;
        }
        return new UserProfile(id, username, displayName, bio, location, avatarFile, themeKey, list, (List) obj, profileEntity.isPrivate(), profileEntity.getShowListeningHistory(), profileEntity.getShowRecentlyPlayed(), profileEntity.getShowProfilePicture(), profileEntity.getCreatedAt(), profileEntity.getUpdatedAt());
    }

    public static final ProfileEntity toEntity(UserProfile userProfile) {
        l.e("<this>", userProfile);
        String id = userProfile.getId();
        String username = userProfile.getUsername();
        String displayName = userProfile.getDisplayName();
        String bio = userProfile.getBio();
        String location = userProfile.getLocation();
        String avatarFile = userProfile.getAvatarFile();
        String themeKey = userProfile.getThemeKey();
        b bVar = c.f7709d;
        KSerializer kSerializer = profileListSerializer;
        return new ProfileEntity(id, username, displayName, bio, location, avatarFile, themeKey, bVar.b(kSerializer, userProfile.getGenres()), bVar.b(kSerializer, userProfile.getFavoriteArtists()), userProfile.isPrivate(), userProfile.getShowListeningHistory(), userProfile.getShowRecentlyPlayed(), userProfile.getShowProfilePicture(), userProfile.getCreatedAt(), userProfile.getUpdatedAt());
    }
}
