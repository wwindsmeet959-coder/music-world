.class public final Lcom/ar/music/app/data/ProfileRepository$special$$inlined$map$1$2;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LT2/g;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/ar/music/app/data/ProfileRepository$special$$inlined$map$1;->collect(LT2/g;Lu2/d;)Ljava/lang/Object;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "<T:",
        "Ljava/lang/Object;",
        ">",
        "Ljava/lang/Object;",
        "LT2/g;"
    }
.end annotation


# instance fields
.field final synthetic $this_unsafeFlow:LT2/g;


# direct methods
.method public constructor <init>(LT2/g;)V
    .locals 0

    iput-object p1, p0, Lcom/ar/music/app/data/ProfileRepository$special$$inlined$map$1$2;->$this_unsafeFlow:LT2/g;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final emit(Ljava/lang/Object;Lu2/d;)Ljava/lang/Object;
    .locals 5

    instance-of v0, p2, Lcom/ar/music/app/data/ProfileRepository$special$$inlined$map$1$2$1;

    if-eqz v0, :cond_0

    move-object v0, p2

    check-cast v0, Lcom/ar/music/app/data/ProfileRepository$special$$inlined$map$1$2$1;

    iget v1, v0, Lcom/ar/music/app/data/ProfileRepository$special$$inlined$map$1$2$1;->label:I

    const/high16 v2, -0x80000000

    and-int v3, v1, v2

    if-eqz v3, :cond_0

    sub-int/2addr v1, v2

    iput v1, v0, Lcom/ar/music/app/data/ProfileRepository$special$$inlined$map$1$2$1;->label:I

    goto :goto_0

    :cond_0
    new-instance v0, Lcom/ar/music/app/data/ProfileRepository$special$$inlined$map$1$2$1;

    invoke-direct {v0, p0, p2}, Lcom/ar/music/app/data/ProfileRepository$special$$inlined$map$1$2$1;-><init>(Lcom/ar/music/app/data/ProfileRepository$special$$inlined$map$1$2;Lu2/d;)V

    :goto_0
    iget-object p2, v0, Lcom/ar/music/app/data/ProfileRepository$special$$inlined$map$1$2$1;->result:Ljava/lang/Object;

    sget-object v1, Lv2/a;->d:Lv2/a;

    iget v2, v0, Lcom/ar/music/app/data/ProfileRepository$special$$inlined$map$1$2$1;->label:I

    const/4 v3, 0x1

    if-eqz v2, :cond_2

    if-ne v2, v3, :cond_1

    invoke-static {p2}, Lq2/a;->e(Ljava/lang/Object;)V

    goto :goto_2

    :cond_1
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string p2, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {p1, p2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_2
    invoke-static {p2}, Lq2/a;->e(Ljava/lang/Object;)V

    iget-object p2, p0, Lcom/ar/music/app/data/ProfileRepository$special$$inlined$map$1$2;->$this_unsafeFlow:LT2/g;

    check-cast p1, Ljava/util/List;

    new-instance v2, Ljava/util/ArrayList;

    const/16 v4, 0xa

    invoke-static {p1, v4}, Lr2/n;->y(Ljava/lang/Iterable;I)I

    move-result v4

    invoke-direct {v2, v4}, Ljava/util/ArrayList;-><init>(I)V

    invoke-interface {p1}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object p1

    :goto_1
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    move-result v4

    if-eqz v4, :cond_3

    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v4

    check-cast v4, Lcom/ar/music/app/data/db/ProfileEntity;

    invoke-static {v4}, Lcom/ar/music/app/data/db/DbKt;->toModel(Lcom/ar/music/app/data/db/ProfileEntity;)Lcom/ar/music/app/data/UserProfile;

    move-result-object v4

    invoke-interface {v2, v4}, Ljava/util/Collection;->add(Ljava/lang/Object;)Z

    goto :goto_1

    :cond_3
    iput v3, v0, Lcom/ar/music/app/data/ProfileRepository$special$$inlined$map$1$2$1;->label:I

    invoke-interface {p2, v2, v0}, LT2/g;->emit(Ljava/lang/Object;Lu2/d;)Ljava/lang/Object;

    move-result-object p1

    if-ne p1, v1, :cond_4

    return-object v1

    :cond_4
    :goto_2
    sget-object p1, Lq2/y;->a:Lq2/y;

    return-object p1
.end method
