.class public final LZ1/G;
.super LZ1/x0;
.source "SourceFile"

# interfaces
.implements Ljava/io/Serializable;


# instance fields
.field public final d:Landroidx/media3/exoplayer/trackselection/b;


# direct methods
.method public constructor <init>(Landroidx/media3/exoplayer/trackselection/b;)V
    .locals 0

    invoke-direct {p0}, LZ1/x0;-><init>()V

    iput-object p1, p0, LZ1/G;->d:Landroidx/media3/exoplayer/trackselection/b;

    return-void
.end method


# virtual methods
.method public final compare(Ljava/lang/Object;Ljava/lang/Object;)I
    .locals 1

    iget-object v0, p0, LZ1/G;->d:Landroidx/media3/exoplayer/trackselection/b;

    invoke-virtual {v0, p1, p2}, Landroidx/media3/exoplayer/trackselection/b;->compare(Ljava/lang/Object;Ljava/lang/Object;)I

    move-result p1

    return p1
.end method

.method public final equals(Ljava/lang/Object;)Z
    .locals 1

    if-ne p1, p0, :cond_0

    const/4 p1, 0x1

    return p1

    :cond_0
    instance-of v0, p1, LZ1/G;

    if-eqz v0, :cond_1

    check-cast p1, LZ1/G;

    iget-object v0, p0, LZ1/G;->d:Landroidx/media3/exoplayer/trackselection/b;

    iget-object p1, p1, LZ1/G;->d:Landroidx/media3/exoplayer/trackselection/b;

    invoke-virtual {v0, p1}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result p1

    return p1

    :cond_1
    const/4 p1, 0x0

    return p1
.end method

.method public final hashCode()I
    .locals 1

    iget-object v0, p0, LZ1/G;->d:Landroidx/media3/exoplayer/trackselection/b;

    invoke-virtual {v0}, Ljava/lang/Object;->hashCode()I

    move-result v0

    return v0
.end method

.method public final toString()Ljava/lang/String;
    .locals 1

    iget-object v0, p0, LZ1/G;->d:Landroidx/media3/exoplayer/trackselection/b;

    invoke-virtual {v0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v0

    return-object v0
.end method
