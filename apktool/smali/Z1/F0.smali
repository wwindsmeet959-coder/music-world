.class public final LZ1/F0;
.super LZ1/i0;
.source "SourceFile"


# static fields
.field public static final l:[Ljava/lang/Object;

.field public static final m:LZ1/F0;


# instance fields
.field public final transient g:[Ljava/lang/Object;

.field public final transient h:I

.field public final transient i:[Ljava/lang/Object;

.field public final transient j:I

.field public final transient k:I


# direct methods
.method static constructor <clinit>()V
    .locals 7

    const/4 v0, 0x0

    new-array v6, v0, [Ljava/lang/Object;

    sput-object v6, LZ1/F0;->l:[Ljava/lang/Object;

    new-instance v0, LZ1/F0;

    const/4 v3, 0x0

    const/4 v4, 0x0

    const/4 v2, 0x0

    move-object v1, v0

    move-object v5, v6

    invoke-direct/range {v1 .. v6}, LZ1/F0;-><init>(III[Ljava/lang/Object;[Ljava/lang/Object;)V

    sput-object v0, LZ1/F0;->m:LZ1/F0;

    return-void
.end method

.method public constructor <init>(III[Ljava/lang/Object;[Ljava/lang/Object;)V
    .locals 0

    invoke-direct {p0}, Ljava/util/AbstractCollection;-><init>()V

    iput-object p4, p0, LZ1/F0;->g:[Ljava/lang/Object;

    iput p1, p0, LZ1/F0;->h:I

    iput-object p5, p0, LZ1/F0;->i:[Ljava/lang/Object;

    iput p2, p0, LZ1/F0;->j:I

    iput p3, p0, LZ1/F0;->k:I

    return-void
.end method


# virtual methods
.method public final contains(Ljava/lang/Object;)Z
    .locals 4

    const/4 v0, 0x0

    if-eqz p1, :cond_3

    iget-object v1, p0, LZ1/F0;->i:[Ljava/lang/Object;

    array-length v2, v1

    if-nez v2, :cond_0

    goto :goto_1

    :cond_0
    invoke-static {p1}, LZ1/y;->q(Ljava/lang/Object;)I

    move-result v2

    :goto_0
    iget v3, p0, LZ1/F0;->j:I

    and-int/2addr v2, v3

    aget-object v3, v1, v2

    if-nez v3, :cond_1

    return v0

    :cond_1
    invoke-virtual {v3, p1}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result v3

    if-eqz v3, :cond_2

    const/4 p1, 0x1

    return p1

    :cond_2
    add-int/lit8 v2, v2, 0x1

    goto :goto_0

    :cond_3
    :goto_1
    return v0
.end method

.method public final g([Ljava/lang/Object;I)I
    .locals 3

    iget-object v0, p0, LZ1/F0;->g:[Ljava/lang/Object;

    const/4 v1, 0x0

    iget v2, p0, LZ1/F0;->k:I

    invoke-static {v0, v1, p1, p2, v2}, Ljava/lang/System;->arraycopy(Ljava/lang/Object;ILjava/lang/Object;II)V

    add-int/2addr p2, v2

    return p2
.end method

.method public final h()[Ljava/lang/Object;
    .locals 1

    iget-object v0, p0, LZ1/F0;->g:[Ljava/lang/Object;

    return-object v0
.end method

.method public final hashCode()I
    .locals 1

    iget v0, p0, LZ1/F0;->h:I

    return v0
.end method

.method public final i()I
    .locals 1

    iget v0, p0, LZ1/F0;->k:I

    return v0
.end method

.method public final j()I
    .locals 1

    const/4 v0, 0x0

    return v0
.end method

.method public final k()Z
    .locals 1

    const/4 v0, 0x0

    return v0
.end method

.method public final l()LZ1/O0;
    .locals 2

    invoke-virtual {p0}, LZ1/i0;->a()LZ1/Y;

    move-result-object v0

    const/4 v1, 0x0

    invoke-virtual {v0, v1}, LZ1/Y;->q(I)LZ1/W;

    move-result-object v0

    return-object v0
.end method

.method public final p()LZ1/Y;
    .locals 2

    iget-object v0, p0, LZ1/F0;->g:[Ljava/lang/Object;

    iget v1, p0, LZ1/F0;->k:I

    invoke-static {v0, v1}, LZ1/Y;->m([Ljava/lang/Object;I)LZ1/z0;

    move-result-object v0

    return-object v0
.end method

.method public final size()I
    .locals 1

    iget v0, p0, LZ1/F0;->k:I

    return v0
.end method
