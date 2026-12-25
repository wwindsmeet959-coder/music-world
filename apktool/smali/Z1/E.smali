.class public final LZ1/E;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/util/Iterator;


# instance fields
.field public d:I

.field public e:I

.field public f:I

.field public final synthetic g:LZ1/F;


# direct methods
.method public constructor <init>(LZ1/F;)V
    .locals 1

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LZ1/E;->g:LZ1/F;

    iget v0, p1, LZ1/F;->g:I

    iput v0, p0, LZ1/E;->d:I

    invoke-virtual {p1}, LZ1/F;->isEmpty()Z

    move-result p1

    const/4 v0, -0x1

    if-eqz p1, :cond_0

    move p1, v0

    goto :goto_0

    :cond_0
    const/4 p1, 0x0

    :goto_0
    iput p1, p0, LZ1/E;->e:I

    iput v0, p0, LZ1/E;->f:I

    return-void
.end method


# virtual methods
.method public final hasNext()Z
    .locals 1

    iget v0, p0, LZ1/E;->e:I

    if-ltz v0, :cond_0

    const/4 v0, 0x1

    goto :goto_0

    :cond_0
    const/4 v0, 0x0

    :goto_0
    return v0
.end method

.method public final next()Ljava/lang/Object;
    .locals 3

    iget-object v0, p0, LZ1/E;->g:LZ1/F;

    iget v1, v0, LZ1/F;->g:I

    iget v2, p0, LZ1/E;->d:I

    if-ne v1, v2, :cond_2

    invoke-virtual {p0}, LZ1/E;->hasNext()Z

    move-result v1

    if-eqz v1, :cond_1

    iget v1, p0, LZ1/E;->e:I

    iput v1, p0, LZ1/E;->f:I

    invoke-virtual {v0}, LZ1/F;->i()[Ljava/lang/Object;

    move-result-object v2

    aget-object v1, v2, v1

    iget v2, p0, LZ1/E;->e:I

    add-int/lit8 v2, v2, 0x1

    iget v0, v0, LZ1/F;->h:I

    if-ge v2, v0, :cond_0

    goto :goto_0

    :cond_0
    const/4 v2, -0x1

    :goto_0
    iput v2, p0, LZ1/E;->e:I

    return-object v1

    :cond_1
    new-instance v0, Ljava/util/NoSuchElementException;

    invoke-direct {v0}, Ljava/util/NoSuchElementException;-><init>()V

    throw v0

    :cond_2
    new-instance v0, Ljava/util/ConcurrentModificationException;

    invoke-direct {v0}, Ljava/util/ConcurrentModificationException;-><init>()V

    throw v0
.end method

.method public final remove()V
    .locals 4

    iget-object v0, p0, LZ1/E;->g:LZ1/F;

    iget v1, v0, LZ1/F;->g:I

    iget v2, p0, LZ1/E;->d:I

    if-ne v1, v2, :cond_1

    iget v1, p0, LZ1/E;->f:I

    const/4 v2, 0x1

    if-ltz v1, :cond_0

    move v1, v2

    goto :goto_0

    :cond_0
    const/4 v1, 0x0

    :goto_0
    const-string v3, "no calls to next() since the last call to remove()"

    invoke-static {v3, v1}, Landroid/support/v4/media/session/b;->B(Ljava/lang/String;Z)V

    iget v1, p0, LZ1/E;->d:I

    add-int/lit8 v1, v1, 0x20

    iput v1, p0, LZ1/E;->d:I

    iget v1, p0, LZ1/E;->f:I

    invoke-virtual {v0}, LZ1/F;->i()[Ljava/lang/Object;

    move-result-object v3

    aget-object v1, v3, v1

    invoke-virtual {v0, v1}, LZ1/F;->remove(Ljava/lang/Object;)Z

    iget v0, p0, LZ1/E;->e:I

    sub-int/2addr v0, v2

    iput v0, p0, LZ1/E;->e:I

    const/4 v0, -0x1

    iput v0, p0, LZ1/E;->f:I

    return-void

    :cond_1
    new-instance v0, Ljava/util/ConcurrentModificationException;

    invoke-direct {v0}, Ljava/util/ConcurrentModificationException;-><init>()V

    throw v0
.end method
