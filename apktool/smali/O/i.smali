.class public final LO/i;
.super Ljava/util/AbstractCollection;
.source "SourceFile"

# interfaces
.implements Ljava/util/Collection;
.implements LF2/b;


# instance fields
.field public final synthetic d:I

.field public final e:Ljava/lang/Object;


# direct methods
.method public constructor <init>(LR/c;)V
    .locals 1

    const/4 v0, 0x0

    iput v0, p0, LO/i;->d:I

    .line 1
    invoke-direct {p0}, Ljava/util/AbstractCollection;-><init>()V

    .line 2
    iput-object p1, p0, LO/i;->e:Ljava/lang/Object;

    return-void
.end method

.method public constructor <init>(Ls2/e;)V
    .locals 1

    const/4 v0, 0x1

    iput v0, p0, LO/i;->d:I

    const-string v0, "backing"

    invoke-static {v0, p1}, LE2/l;->e(Ljava/lang/String;Ljava/lang/Object;)V

    .line 3
    invoke-direct {p0}, Ljava/util/AbstractCollection;-><init>()V

    .line 4
    iput-object p1, p0, LO/i;->e:Ljava/lang/Object;

    return-void
.end method


# virtual methods
.method public final add(Ljava/lang/Object;)Z
    .locals 0

    iget p1, p0, LO/i;->d:I

    packed-switch p1, :pswitch_data_0

    new-instance p1, Ljava/lang/UnsupportedOperationException;

    invoke-direct {p1}, Ljava/lang/UnsupportedOperationException;-><init>()V

    throw p1

    :pswitch_0
    new-instance p1, Ljava/lang/UnsupportedOperationException;

    invoke-direct {p1}, Ljava/lang/UnsupportedOperationException;-><init>()V

    throw p1

    nop

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method

.method public addAll(Ljava/util/Collection;)Z
    .locals 1

    iget v0, p0, LO/i;->d:I

    packed-switch v0, :pswitch_data_0

    invoke-super {p0, p1}, Ljava/util/AbstractCollection;->addAll(Ljava/util/Collection;)Z

    move-result p1

    return p1

    :pswitch_0
    const-string v0, "elements"

    invoke-static {v0, p1}, LE2/l;->e(Ljava/lang/String;Ljava/lang/Object;)V

    new-instance p1, Ljava/lang/UnsupportedOperationException;

    invoke-direct {p1}, Ljava/lang/UnsupportedOperationException;-><init>()V

    throw p1

    nop

    :pswitch_data_0
    .packed-switch 0x1
        :pswitch_0
    .end packed-switch
.end method

.method public final clear()V
    .locals 1

    iget v0, p0, LO/i;->d:I

    packed-switch v0, :pswitch_data_0

    iget-object v0, p0, LO/i;->e:Ljava/lang/Object;

    check-cast v0, Ls2/e;

    invoke-virtual {v0}, Ls2/e;->clear()V

    return-void

    :pswitch_0
    iget-object v0, p0, LO/i;->e:Ljava/lang/Object;

    check-cast v0, LR/c;

    invoke-virtual {v0}, LR/c;->clear()V

    return-void

    nop

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method

.method public final contains(Ljava/lang/Object;)Z
    .locals 1

    iget v0, p0, LO/i;->d:I

    packed-switch v0, :pswitch_data_0

    iget-object v0, p0, LO/i;->e:Ljava/lang/Object;

    check-cast v0, Ls2/e;

    invoke-virtual {v0, p1}, Ls2/e;->containsValue(Ljava/lang/Object;)Z

    move-result p1

    return p1

    :pswitch_0
    iget-object v0, p0, LO/i;->e:Ljava/lang/Object;

    check-cast v0, LR/c;

    invoke-virtual {v0, p1}, Ljava/util/AbstractMap;->containsValue(Ljava/lang/Object;)Z

    move-result p1

    return p1

    nop

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method

.method public isEmpty()Z
    .locals 1

    iget v0, p0, LO/i;->d:I

    packed-switch v0, :pswitch_data_0

    invoke-super {p0}, Ljava/util/AbstractCollection;->isEmpty()Z

    move-result v0

    return v0

    :pswitch_0
    iget-object v0, p0, LO/i;->e:Ljava/lang/Object;

    check-cast v0, Ls2/e;

    invoke-virtual {v0}, Ls2/e;->isEmpty()Z

    move-result v0

    return v0

    nop

    :pswitch_data_0
    .packed-switch 0x1
        :pswitch_0
    .end packed-switch
.end method

.method public final iterator()Ljava/util/Iterator;
    .locals 6

    iget v0, p0, LO/i;->d:I

    packed-switch v0, :pswitch_data_0

    iget-object v0, p0, LO/i;->e:Ljava/lang/Object;

    check-cast v0, Ls2/e;

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    new-instance v1, Ls2/c;

    const/4 v2, 0x2

    invoke-direct {v1, v0, v2}, Ls2/c;-><init>(Ls2/e;I)V

    return-object v1

    :pswitch_0
    new-instance v0, LO/h;

    const/16 v1, 0x8

    new-array v2, v1, [LO/n;

    const/4 v3, 0x0

    :goto_0
    if-ge v3, v1, :cond_0

    new-instance v4, LO/o;

    const/4 v5, 0x2

    invoke-direct {v4, v5}, LO/o;-><init>(I)V

    aput-object v4, v2, v3

    add-int/lit8 v3, v3, 0x1

    goto :goto_0

    :cond_0
    iget-object v1, p0, LO/i;->e:Ljava/lang/Object;

    check-cast v1, LR/c;

    invoke-direct {v0, v1, v2}, LO/e;-><init>(LR/c;[LO/n;)V

    return-object v0

    nop

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method

.method public remove(Ljava/lang/Object;)Z
    .locals 1

    iget v0, p0, LO/i;->d:I

    packed-switch v0, :pswitch_data_0

    invoke-super {p0, p1}, Ljava/util/AbstractCollection;->remove(Ljava/lang/Object;)Z

    move-result p1

    return p1

    :pswitch_0
    iget-object v0, p0, LO/i;->e:Ljava/lang/Object;

    check-cast v0, Ls2/e;

    invoke-virtual {v0}, Ls2/e;->c()V

    invoke-virtual {v0, p1}, Ls2/e;->i(Ljava/lang/Object;)I

    move-result p1

    if-gez p1, :cond_0

    const/4 p1, 0x0

    goto :goto_0

    :cond_0
    invoke-virtual {v0, p1}, Ls2/e;->l(I)V

    const/4 p1, 0x1

    :goto_0
    return p1

    :pswitch_data_0
    .packed-switch 0x1
        :pswitch_0
    .end packed-switch
.end method

.method public removeAll(Ljava/util/Collection;)Z
    .locals 1

    iget v0, p0, LO/i;->d:I

    packed-switch v0, :pswitch_data_0

    invoke-super {p0, p1}, Ljava/util/AbstractCollection;->removeAll(Ljava/util/Collection;)Z

    move-result p1

    return p1

    :pswitch_0
    const-string v0, "elements"

    invoke-static {v0, p1}, LE2/l;->e(Ljava/lang/String;Ljava/lang/Object;)V

    iget-object v0, p0, LO/i;->e:Ljava/lang/Object;

    check-cast v0, Ls2/e;

    invoke-virtual {v0}, Ls2/e;->c()V

    invoke-super {p0, p1}, Ljava/util/AbstractCollection;->removeAll(Ljava/util/Collection;)Z

    move-result p1

    return p1

    nop

    :pswitch_data_0
    .packed-switch 0x1
        :pswitch_0
    .end packed-switch
.end method

.method public retainAll(Ljava/util/Collection;)Z
    .locals 1

    iget v0, p0, LO/i;->d:I

    packed-switch v0, :pswitch_data_0

    invoke-super {p0, p1}, Ljava/util/AbstractCollection;->retainAll(Ljava/util/Collection;)Z

    move-result p1

    return p1

    :pswitch_0
    const-string v0, "elements"

    invoke-static {v0, p1}, LE2/l;->e(Ljava/lang/String;Ljava/lang/Object;)V

    iget-object v0, p0, LO/i;->e:Ljava/lang/Object;

    check-cast v0, Ls2/e;

    invoke-virtual {v0}, Ls2/e;->c()V

    invoke-super {p0, p1}, Ljava/util/AbstractCollection;->retainAll(Ljava/util/Collection;)Z

    move-result p1

    return p1

    nop

    :pswitch_data_0
    .packed-switch 0x1
        :pswitch_0
    .end packed-switch
.end method

.method public final size()I
    .locals 1

    iget v0, p0, LO/i;->d:I

    packed-switch v0, :pswitch_data_0

    iget-object v0, p0, LO/i;->e:Ljava/lang/Object;

    check-cast v0, Ls2/e;

    iget v0, v0, Ls2/e;->l:I

    goto :goto_0

    :pswitch_0
    iget-object v0, p0, LO/i;->e:Ljava/lang/Object;

    check-cast v0, LR/c;

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    iget v0, v0, LR/c;->h:I

    :goto_0
    return v0

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
