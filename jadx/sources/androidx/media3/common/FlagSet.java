package androidx.media3.common;

import android.util.SparseBooleanArray;
import androidx.media3.common.util.Assertions;
import androidx.media3.common.util.UnstableApi;
import androidx.media3.common.util.Util;
import com.google.errorprone.annotations.CanIgnoreReturnValue;

/* JADX INFO: loaded from: classes.dex */
@UnstableApi
public final class FlagSet {
    private final SparseBooleanArray flags;

    public boolean contains(int i4) {
        return this.flags.get(i4);
    }

    public boolean containsAny(int... iArr) {
        for (int i4 : iArr) {
            if (contains(i4)) {
                return true;
            }
        }
        return false;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof FlagSet)) {
            return false;
        }
        FlagSet flagSet = (FlagSet) obj;
        if (Util.SDK_INT >= 24) {
            return this.flags.equals(flagSet.flags);
        }
        if (size() != flagSet.size()) {
            return false;
        }
        for (int i4 = 0; i4 < size(); i4++) {
            if (get(i4) != flagSet.get(i4)) {
                return false;
            }
        }
        return true;
    }

    public int get(int i4) {
        Assertions.checkIndex(i4, 0, size());
        return this.flags.keyAt(i4);
    }

    public int hashCode() {
        if (Util.SDK_INT >= 24) {
            return this.flags.hashCode();
        }
        int size = size();
        for (int i4 = 0; i4 < size(); i4++) {
            size = (size * 31) + get(i4);
        }
        return size;
    }

    public int size() {
        return this.flags.size();
    }

    public static final class Builder {
        private boolean buildCalled;
        private final SparseBooleanArray flags = new SparseBooleanArray();

        @CanIgnoreReturnValue
        public Builder add(int i4) {
            Assertions.checkState(!this.buildCalled);
            this.flags.append(i4, true);
            return this;
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        @CanIgnoreReturnValue
        public Builder addAll(int... iArr) {
            for (int i4 : iArr) {
                add(i4);
            }
            return this;
        }

        @CanIgnoreReturnValue
        public Builder addIf(int i4, boolean z3) {
            return z3 ? add(i4) : this;
        }

        public FlagSet build() {
            Assertions.checkState(!this.buildCalled);
            this.buildCalled = true;
            return new FlagSet(this.flags);
        }

        @CanIgnoreReturnValue
        public Builder remove(int i4) {
            Assertions.checkState(!this.buildCalled);
            this.flags.delete(i4);
            return this;
        }

        @CanIgnoreReturnValue
        public Builder removeAll(int... iArr) {
            for (int i4 : iArr) {
                remove(i4);
            }
            return this;
        }

        @CanIgnoreReturnValue
        public Builder removeIf(int i4, boolean z3) {
            return z3 ? remove(i4) : this;
        }

        @CanIgnoreReturnValue
        public Builder addAll(FlagSet flagSet) {
            for (int i4 = 0; i4 < flagSet.size(); i4++) {
                add(flagSet.get(i4));
            }
            return this;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    private FlagSet(SparseBooleanArray sparseBooleanArray) {
        this.flags = sparseBooleanArray;
    }
}
