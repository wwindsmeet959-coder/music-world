.class public final LV1/E2;
.super Lw2/i;
.source "SourceFile"

# interfaces
.implements LD2/e;


# instance fields
.field public d:I

.field public synthetic e:Ljava/lang/Object;

.field public final synthetic f:LV1/S2;

.field public final synthetic g:Ljava/util/List;


# direct methods
.method public constructor <init>(LV1/S2;Ljava/util/List;Lu2/d;)V
    .locals 0

    iput-object p1, p0, LV1/E2;->f:LV1/S2;

    iput-object p2, p0, LV1/E2;->g:Ljava/util/List;

    const/4 p1, 0x2

    invoke-direct {p0, p1, p3}, Lw2/i;-><init>(ILu2/d;)V

    return-void
.end method


# virtual methods
.method public final create(Ljava/lang/Object;Lu2/d;)Lu2/d;
    .locals 3

    new-instance v0, LV1/E2;

    iget-object v1, p0, LV1/E2;->f:LV1/S2;

    iget-object v2, p0, LV1/E2;->g:Ljava/util/List;

    invoke-direct {v0, v1, v2, p2}, LV1/E2;-><init>(LV1/S2;Ljava/util/List;Lu2/d;)V

    iput-object p1, v0, LV1/E2;->e:Ljava/lang/Object;

    return-object v0
.end method

.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    check-cast p1, LQ2/w;

    check-cast p2, Lu2/d;

    invoke-virtual {p0, p1, p2}, LV1/E2;->create(Ljava/lang/Object;Lu2/d;)Lu2/d;

    move-result-object p1

    check-cast p1, LV1/E2;

    sget-object p2, Lq2/y;->a:Lq2/y;

    invoke-virtual {p1, p2}, LV1/E2;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 5

    sget-object v0, Lv2/a;->d:Lv2/a;

    iget v1, p0, LV1/E2;->d:I

    const/4 v2, 0x1

    if-eqz v1, :cond_1

    if-ne v1, v2, :cond_0

    :try_start_0
    invoke-static {p1}, Lq2/a;->e(Ljava/lang/Object;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    goto :goto_1

    :catchall_0
    move-exception p1

    goto :goto_2

    :cond_0
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string v0, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_1
    invoke-static {p1}, Lq2/a;->e(Ljava/lang/Object;)V

    iget-object p1, p0, LV1/E2;->e:Ljava/lang/Object;

    check-cast p1, LQ2/w;

    iget-object p1, p0, LV1/E2;->f:LV1/S2;

    iget-object v1, p0, LV1/E2;->g:Ljava/util/List;

    :try_start_1
    iget-object p1, p1, LV1/S2;->e:Lcom/ar/music/app/data/db/TrackDao;

    new-instance v3, Ljava/util/ArrayList;

    const/16 v4, 0xa

    invoke-static {v1, v4}, Lr2/n;->y(Ljava/lang/Iterable;I)I

    move-result v4

    invoke-direct {v3, v4}, Ljava/util/ArrayList;-><init>(I)V

    invoke-interface {v1}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v1

    :goto_0
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    move-result v4

    if-eqz v4, :cond_2

    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v4

    check-cast v4, Lcom/ar/music/app/data/Track;

    invoke-static {v4}, Lcom/ar/music/app/data/db/DbKt;->toEntity(Lcom/ar/music/app/data/Track;)Lcom/ar/music/app/data/db/TrackEntity;

    move-result-object v4

    invoke-virtual {v3, v4}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_0

    :cond_2
    iput v2, p0, LV1/E2;->d:I

    invoke-interface {p1, v3, p0}, Lcom/ar/music/app/data/db/TrackDao;->upsertAll(Ljava/util/List;Lu2/d;)Ljava/lang/Object;

    move-result-object p1

    if-ne p1, v0, :cond_3

    return-object v0

    :cond_3
    :goto_1
    sget-object p1, Lq2/y;->a:Lq2/y;
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    goto :goto_3

    :goto_2
    invoke-static {p1}, Lq2/a;->b(Ljava/lang/Throwable;)Lq2/k;

    move-result-object p1

    :goto_3
    new-instance v0, Lq2/l;

    invoke-direct {v0, p1}, Lq2/l;-><init>(Ljava/lang/Object;)V

    return-object v0
.end method
