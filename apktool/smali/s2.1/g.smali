.class public final Ls2/g;
.super Lr2/g;
.source "SourceFile"

# interfaces
.implements Ljava/io/Serializable;


# static fields
.field public static final e:Ls2/g;


# instance fields
.field public final d:Ls2/e;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    new-instance v0, Ls2/g;

    sget-object v1, Ls2/e;->q:Ls2/e;

    sget-object v1, Ls2/e;->q:Ls2/e;

    invoke-direct {v0, v1}, Ls2/g;-><init>(Ls2/e;)V

    sput-object v0, Ls2/g;->e:Ls2/g;

    return-void
.end method

.method public constructor <init>()V
    .locals 1

    .line 3
    new-instance v0, Ls2/e;

    invoke-direct {v0}, Ls2/e;-><init>()V

    invoke-direct {p0, v0}, Ls2/g;-><init>(Ls2/e;)V

    return-void
.end method

.method public constructor <init>(Ls2/e;)V
    .locals 1

    const-string v0, "backing"

    invoke-static {v0, p1}, LE2/l;->e(Ljava/lang/String;Ljava/lang/Object;)V

    .line 1
    invoke-direct {p0}, Lr2/g;-><init>()V

    .line 2
    iput-object p1, p0, Ls2/g;->d:Ls2/e;

    return-void
.end method


# virtual methods
.method public final a()I
    .locals 1

    iget-object v0, p0, Ls2/g;->d:Ls2/e;

    iget v0, v0, Ls2/e;->l:I

    return v0
.end method

.method public final add(Ljava/lang/Object;)Z
    .locals 1

    iget-object v0, p0, Ls2/g;->d:Ls2/e;

    invoke-virtual {v0, p1}, Ls2/e;->a(Ljava/lang/Object;)I

    move-result p1

    if-ltz p1, :cond_0

    const/4 p1, 0x1

    goto :goto_0

    :cond_0
    const/4 p1, 0x0

    :goto_0
    return p1
.end method

.method public final addAll(Ljava/util/Collection;)Z
    .locals 1

    const-string v0, "elements"

    invoke-static {v0, p1}, LE2/l;->e(Ljava/lang/String;Ljava/lang/Object;)V

    iget-object v0, p0, Ls2/g;->d:Ls2/e;

    invoke-virtual {v0}, Ls2/e;->c()V

    invoke-super {p0, p1}, Ljava/util/AbstractCollection;->addAll(Ljava/util/Collection;)Z

    move-result p1

    return p1
.end method

.method public final clear()V
    .locals 1

    iget-object v0, p0, Ls2/g;->d:Ls2/e;

    invoke-virtual {v0}, Ls2/e;->clear()V

    return-void
.end method

.method public final contains(Ljava/lang/Object;)Z
    .locals 1

    iget-object v0, p0, Ls2/g;->d:Ls2/e;

    invoke-virtual {v0, p1}, Ls2/e;->containsKey(Ljava/lang/Object;)Z

    move-result p1

    return p1
.end method

.method public final isEmpty()Z
    .locals 1

    iget-object v0, p0, Ls2/g;->d:Ls2/e;

    invoke-virtual {v0}, Ls2/e;->isEmpty()Z

    move-result v0

    return v0
.end method

.method public final iterator()Ljava/util/Iterator;
    .locals 3

    iget-object v0, p0, Ls2/g;->d:Ls2/e;

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    new-instance v1, Ls2/c;

    const/4 v2, 0x1

    invoke-direct {v1, v0, v2}, Ls2/c;-><init>(Ls2/e;I)V

    return-object v1
.end method

.method public final remove(Ljava/lang/Object;)Z
    .locals 1

    iget-object v0, p0, Ls2/g;->d:Ls2/e;

    invoke-virtual {v0}, Ls2/e;->c()V

    invoke-virtual {v0, p1}, Ls2/e;->h(Ljava/lang/Object;)I

    move-result p1

    if-gez p1, :cond_0

    const/4 p1, 0x0

    goto :goto_0

    :cond_0
    invoke-virtual {v0, p1}, Ls2/e;->l(I)V

    const/4 p1, 0x1

    :goto_0
    return p1
.end method

.method public final removeAll(Ljava/util/Collection;)Z
    .locals 1

    const-string v0, "elements"

    invoke-static {v0, p1}, LE2/l;->e(Ljava/lang/String;Ljava/lang/Object;)V

    iget-object v0, p0, Ls2/g;->d:Ls2/e;

    invoke-virtual {v0}, Ls2/e;->c()V

    invoke-super {p0, p1}, Ljava/util/AbstractCollection;->removeAll(Ljava/util/Collection;)Z

    move-result p1

    return p1
.end method

.method public final retainAll(Ljava/util/Collection;)Z
    .locals 1

    const-string v0, "elements"

    invoke-static {v0, p1}, LE2/l;->e(Ljava/lang/String;Ljava/lang/Object;)V

    iget-object v0, p0, Ls2/g;->d:Ls2/e;

    invoke-virtual {v0}, Ls2/e;->c()V

    invoke-super {p0, p1}, Ljava/util/AbstractCollection;->retainAll(Ljava/util/Collection;)Z

    move-result p1

    return p1
.end method
