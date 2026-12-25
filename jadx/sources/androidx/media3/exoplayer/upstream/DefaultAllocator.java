package androidx.media3.exoplayer.upstream;

import androidx.media3.common.util.Assertions;
import androidx.media3.common.util.UnstableApi;
import androidx.media3.common.util.Util;
import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
@UnstableApi
public final class DefaultAllocator implements Allocator {
    private static final int AVAILABLE_EXTRA_CAPACITY = 100;
    private int allocatedCount;
    private Allocation[] availableAllocations;
    private int availableCount;
    private final int individualAllocationSize;
    private final byte[] initialAllocationBlock;
    private int targetBufferSize;
    private final boolean trimOnReset;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public DefaultAllocator(boolean z3, int i4) {
        this(z3, i4, 0);
    }

    @Override // androidx.media3.exoplayer.upstream.Allocator
    public synchronized Allocation allocate() {
        Allocation allocation;
        try {
            this.allocatedCount++;
            int i4 = this.availableCount;
            if (i4 > 0) {
                Allocation[] allocationArr = this.availableAllocations;
                int i5 = i4 - 1;
                this.availableCount = i5;
                allocation = (Allocation) Assertions.checkNotNull(allocationArr[i5]);
                this.availableAllocations[this.availableCount] = null;
            } else {
                allocation = new Allocation(new byte[this.individualAllocationSize], 0);
                int i6 = this.allocatedCount;
                Allocation[] allocationArr2 = this.availableAllocations;
                if (i6 > allocationArr2.length) {
                    this.availableAllocations = (Allocation[]) Arrays.copyOf(allocationArr2, allocationArr2.length * 2);
                }
            }
        } catch (Throwable th) {
            throw th;
        }
        return allocation;
    }

    @Override // androidx.media3.exoplayer.upstream.Allocator
    public int getIndividualAllocationLength() {
        return this.individualAllocationSize;
    }

    @Override // androidx.media3.exoplayer.upstream.Allocator
    public synchronized int getTotalBytesAllocated() {
        return this.allocatedCount * this.individualAllocationSize;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // androidx.media3.exoplayer.upstream.Allocator
    public synchronized void release(Allocation allocation) {
        Allocation[] allocationArr = this.availableAllocations;
        int i4 = this.availableCount;
        this.availableCount = i4 + 1;
        allocationArr[i4] = allocation;
        this.allocatedCount--;
        notifyAll();
    }

    public synchronized void reset() {
        if (this.trimOnReset) {
            setTargetBufferSize(0);
        }
    }

    public synchronized void setTargetBufferSize(int i4) {
        boolean z3 = i4 < this.targetBufferSize;
        this.targetBufferSize = i4;
        if (z3) {
            trim();
        }
    }

    @Override // androidx.media3.exoplayer.upstream.Allocator
    public synchronized void trim() {
        try {
            int i4 = 0;
            int iMax = Math.max(0, Util.ceilDivide(this.targetBufferSize, this.individualAllocationSize) - this.allocatedCount);
            int i5 = this.availableCount;
            if (iMax >= i5) {
                return;
            }
            if (this.initialAllocationBlock != null) {
                int i6 = i5 - 1;
                while (i4 <= i6) {
                    Allocation allocation = (Allocation) Assertions.checkNotNull(this.availableAllocations[i4]);
                    if (allocation.data == this.initialAllocationBlock) {
                        i4++;
                    } else {
                        Allocation allocation2 = (Allocation) Assertions.checkNotNull(this.availableAllocations[i6]);
                        if (allocation2.data != this.initialAllocationBlock) {
                            i6--;
                        } else {
                            Allocation[] allocationArr = this.availableAllocations;
                            allocationArr[i4] = allocation2;
                            allocationArr[i6] = allocation;
                            i6--;
                            i4++;
                        }
                    }
                }
                iMax = Math.max(iMax, i4);
                if (iMax >= this.availableCount) {
                    return;
                }
            }
            Arrays.fill(this.availableAllocations, iMax, this.availableCount, (Object) null);
            this.availableCount = iMax;
        } catch (Throwable th) {
            throw th;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public DefaultAllocator(boolean z3, int i4, int i5) {
        Assertions.checkArgument(i4 > 0);
        Assertions.checkArgument(i5 >= 0);
        this.trimOnReset = z3;
        this.individualAllocationSize = i4;
        this.availableCount = i5;
        this.availableAllocations = new Allocation[i5 + AVAILABLE_EXTRA_CAPACITY];
        if (i5 <= 0) {
            this.initialAllocationBlock = null;
            return;
        }
        this.initialAllocationBlock = new byte[i5 * i4];
        for (int i6 = 0; i6 < i5; i6++) {
            this.availableAllocations[i6] = new Allocation(this.initialAllocationBlock, i6 * i4);
        }
    }

    @Override // androidx.media3.exoplayer.upstream.Allocator
    public synchronized void release(Allocator.AllocationNode allocationNode) {
        while (allocationNode != null) {
            try {
                Allocation[] allocationArr = this.availableAllocations;
                int i4 = this.availableCount;
                this.availableCount = i4 + 1;
                allocationArr[i4] = allocationNode.getAllocation();
                this.allocatedCount--;
                allocationNode = allocationNode.next();
            } catch (Throwable th) {
                throw th;
            }
        }
        notifyAll();
    }
}
