package com.ar.music.app.data.remote;

import E2.g;
import E2.l;

/* JADX INFO: loaded from: classes.dex */
public abstract class StreamOutcome {
    public static final int $stable = 0;

    public static final class Err extends StreamOutcome {
        public static final int $stable = 0;
        private final StreamFailure error;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Err(StreamFailure streamFailure) {
            super(null);
            l.e("error", streamFailure);
            this.error = streamFailure;
        }

        public static /* synthetic */ Err copy$default(Err err, StreamFailure streamFailure, int i4, Object obj) {
            if ((i4 & 1) != 0) {
                streamFailure = err.error;
            }
            return err.copy(streamFailure);
        }

        public final StreamFailure component1() {
            return this.error;
        }

        public final Err copy(StreamFailure streamFailure) {
            l.e("error", streamFailure);
            return new Err(streamFailure);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof Err) && l.a(this.error, ((Err) obj).error);
        }

        public final StreamFailure getError() {
            return this.error;
        }

        public int hashCode() {
            return this.error.hashCode();
        }

        public String toString() {
            return "Err(error=" + this.error + ")";
        }
    }

    public static final class Ok extends StreamOutcome {
        public static final int $stable = 0;
        private final ResolvedStream stream;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Ok(ResolvedStream resolvedStream) {
            super(null);
            l.e(StreamResolverKt.STREAM_HOST, resolvedStream);
            this.stream = resolvedStream;
        }

        public static /* synthetic */ Ok copy$default(Ok ok, ResolvedStream resolvedStream, int i4, Object obj) {
            if ((i4 & 1) != 0) {
                resolvedStream = ok.stream;
            }
            return ok.copy(resolvedStream);
        }

        public final ResolvedStream component1() {
            return this.stream;
        }

        public final Ok copy(ResolvedStream resolvedStream) {
            l.e(StreamResolverKt.STREAM_HOST, resolvedStream);
            return new Ok(resolvedStream);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof Ok) && l.a(this.stream, ((Ok) obj).stream);
        }

        public final ResolvedStream getStream() {
            return this.stream;
        }

        public int hashCode() {
            return this.stream.hashCode();
        }

        public String toString() {
            return "Ok(stream=" + this.stream + ")";
        }
    }

    /* JADX DEBUG: Can't inline method, not implemented redirect type for insn: 0x0000: CONSTRUCTOR  A[MD:():void (m)] (LINE:1) call: com.ar.music.app.data.remote.StreamOutcome.<init>():void type: THIS */
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public /* synthetic */ StreamOutcome(g gVar) {
        this();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    private StreamOutcome() {
    }
}
