package com.ar.music.app.data.remote;

import E2.g;
import E2.l;

/* JADX INFO: loaded from: classes.dex */
public abstract class ShelfItem {
    public static final int $stable = 0;

    public static final class Card extends ShelfItem {
        public static final int $stable = 8;
        private final BrowseCard card;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Card(BrowseCard browseCard) {
            super(null);
            l.e("card", browseCard);
            this.card = browseCard;
        }

        public static /* synthetic */ Card copy$default(Card card, BrowseCard browseCard, int i4, Object obj) {
            if ((i4 & 1) != 0) {
                browseCard = card.card;
            }
            return card.copy(browseCard);
        }

        public final BrowseCard component1() {
            return this.card;
        }

        public final Card copy(BrowseCard browseCard) {
            l.e("card", browseCard);
            return new Card(browseCard);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof Card) && l.a(this.card, ((Card) obj).card);
        }

        public final BrowseCard getCard() {
            return this.card;
        }

        public int hashCode() {
            return this.card.hashCode();
        }

        public String toString() {
            return "Card(card=" + this.card + ")";
        }
    }

    public static final class Song extends ShelfItem {
        public static final int $stable = 8;
        private final RawTrack track;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Song(RawTrack rawTrack) {
            super(null);
            l.e("track", rawTrack);
            this.track = rawTrack;
        }

        public static /* synthetic */ Song copy$default(Song song, RawTrack rawTrack, int i4, Object obj) {
            if ((i4 & 1) != 0) {
                rawTrack = song.track;
            }
            return song.copy(rawTrack);
        }

        public final RawTrack component1() {
            return this.track;
        }

        public final Song copy(RawTrack rawTrack) {
            l.e("track", rawTrack);
            return new Song(rawTrack);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof Song) && l.a(this.track, ((Song) obj).track);
        }

        public final RawTrack getTrack() {
            return this.track;
        }

        public int hashCode() {
            return this.track.hashCode();
        }

        public String toString() {
            return "Song(track=" + this.track + ")";
        }
    }

    /* JADX DEBUG: Can't inline method, not implemented redirect type for insn: 0x0000: CONSTRUCTOR  A[MD:():void (m)] (LINE:1) call: com.ar.music.app.data.remote.ShelfItem.<init>():void type: THIS */
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public /* synthetic */ ShelfItem(g gVar) {
        this();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    private ShelfItem() {
    }
}
