.class public final Lr2/y;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/util/Iterator;
.implements LF2/a;


# instance fields
.field public d:I

.field public e:Ljava/lang/Object;

.field public f:I

.field public g:I

.field public final synthetic h:Lr2/z;


# direct methods
.method public constructor <init>(Lr2/z;)V
    .locals 1

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lr2/y;->h:Lr2/z;

    invoke-virtual {p1}, Lr2/z;->a()I

    move-result v0

    iput v0, p0, Lr2/y;->f:I

    iget p1, p1, Lr2/z;->f:I

    iput p1, p0, Lr2/y;->g:I

    return-void
.end method


# virtual methods
.method public final a()Z
    .locals 5

    const/4 v0, 0x3

    iput v0, p0, Lr2/y;->d:I

    iget v0, p0, Lr2/y;->f:I

    const/4 v1, 0x1

    if-nez v0, :cond_0

    const/4 v0, 0x2

    iput v0, p0, Lr2/y;->d:I

    goto :goto_0

    :cond_0
    iget-object v2, p0, Lr2/y;->h:Lr2/z;

    iget-object v3, v2, Lr2/z;->d:[Ljava/lang/Object;

    iget v4, p0, Lr2/y;->g:I

    aget-object v3, v3, v4

    iput-object v3, p0, Lr2/y;->e:Ljava/lang/Object;

    iput v1, p0, Lr2/y;->d:I

    add-int/2addr v4, v1

    iget v2, v2, Lr2/z;->e:I

    rem-int/2addr v4, v2

    iput v4, p0, Lr2/y;->g:I

    add-int/lit8 v0, v0, -0x1

    iput v0, p0, Lr2/y;->f:I

    :goto_0
    iget v0, p0, Lr2/y;->d:I

    if-ne v0, v1, :cond_1

    goto :goto_1

    :cond_1
    const/4 v1, 0x0

    :goto_1
    return v1
.end method

.method public final hasNext()Z
    .locals 2

    iget v0, p0, Lr2/y;->d:I

    if-eqz v0, :cond_1

    const/4 v1, 0x1

    if-eq v0, v1, :cond_2

    const/4 v1, 0x2

    if-ne v0, v1, :cond_0

    const/4 v1, 0x0

    goto :goto_0

    :cond_0
    new-instance v0, Ljava/lang/IllegalArgumentException;

    const-string v1, "hasNext called when the iterator is in the FAILED state."

    invoke-direct {v0, v1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw v0

    :cond_1
    invoke-virtual {p0}, Lr2/y;->a()Z

    move-result v1

    :cond_2
    :goto_0
    return v1
.end method

.method public final next()Ljava/lang/Object;
    .locals 3

    iget v0, p0, Lr2/y;->d:I

    const/4 v1, 0x1

    const/4 v2, 0x0

    if-ne v0, v1, :cond_0

    iput v2, p0, Lr2/y;->d:I

    iget-object v0, p0, Lr2/y;->e:Ljava/lang/Object;

    return-object v0

    :cond_0
    const/4 v1, 0x2

    if-eq v0, v1, :cond_1

    invoke-virtual {p0}, Lr2/y;->a()Z

    move-result v0

    if-eqz v0, :cond_1

    iput v2, p0, Lr2/y;->d:I

    iget-object v0, p0, Lr2/y;->e:Ljava/lang/Object;

    return-object v0

    :cond_1
    new-instance v0, Ljava/util/NoSuchElementException;

    invoke-direct {v0}, Ljava/util/NoSuchElementException;-><init>()V

    throw v0
.end method

.method public final remove()V
    .locals 2

    new-instance v0, Ljava/lang/UnsupportedOperationException;

    const-string v1, "Operation is not supported for read-only collection"

    invoke-direct {v0, v1}, Ljava/lang/UnsupportedOperationException;-><init>(Ljava/lang/String;)V

    throw v0
.end method
