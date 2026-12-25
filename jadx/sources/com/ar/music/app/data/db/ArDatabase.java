package com.ar.music.app.data.db;

import E2.g;
import androidx.room.v;

/* JADX INFO: loaded from: classes.dex */
public abstract class ArDatabase extends v {
    public static final int $stable = 0;
    public static final Companion Companion = new Companion(null);
    public static final String NAME = "ar-music-native.db";

    public static final class Companion {
        /* JADX DEBUG: Can't inline method, not implemented redirect type for insn: 0x0000: CONSTRUCTOR  A[MD:():void (m)] (LINE:1) call: com.ar.music.app.data.db.ArDatabase.Companion.<init>():void type: THIS */
        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        public /* synthetic */ Companion(g gVar) {
            this();
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
        private Companion() {
        }
    }

    public abstract DownloadDao downloadDao();

    public abstract PlaylistDao playlistDao();

    public abstract ProfileDao profileDao();

    public abstract TrackDao trackDao();
}
