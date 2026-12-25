.class public final LV1/O2;
.super Lw2/i;
.source "SourceFile"

# interfaces
.implements LD2/e;


# instance fields
.field public d:I

.field public synthetic e:Ljava/lang/Object;

.field public final synthetic f:LV1/S2;

.field public final synthetic g:Ljava/lang/String;


# direct methods
.method public constructor <init>(LV1/S2;Ljava/lang/String;Lu2/d;)V
    .locals 0

    iput-object p1, p0, LV1/O2;->f:LV1/S2;

    iput-object p2, p0, LV1/O2;->g:Ljava/lang/String;

    const/4 p1, 0x2

    invoke-direct {p0, p1, p3}, Lw2/i;-><init>(ILu2/d;)V

    return-void
.end method


# virtual methods
.method public final create(Ljava/lang/Object;Lu2/d;)Lu2/d;
    .locals 3

    new-instance v0, LV1/O2;

    iget-object v1, p0, LV1/O2;->f:LV1/S2;

    iget-object v2, p0, LV1/O2;->g:Ljava/lang/String;

    invoke-direct {v0, v1, v2, p2}, LV1/O2;-><init>(LV1/S2;Ljava/lang/String;Lu2/d;)V

    iput-object p1, v0, LV1/O2;->e:Ljava/lang/Object;

    return-object v0
.end method

.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    check-cast p1, LQ2/w;

    check-cast p2, Lu2/d;

    invoke-virtual {p0, p1, p2}, LV1/O2;->create(Ljava/lang/Object;Lu2/d;)Lu2/d;

    move-result-object p1

    check-cast p1, LV1/O2;

    sget-object p2, Lq2/y;->a:Lq2/y;

    invoke-virtual {p1, p2}, LV1/O2;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 5

    sget-object v0, Lv2/a;->d:Lv2/a;

    iget v1, p0, LV1/O2;->d:I

    iget-object v2, p0, LV1/O2;->f:LV1/S2;

    const/4 v3, 0x2

    const/4 v4, 0x1

    if-eqz v1, :cond_2

    if-eq v1, v4, :cond_1

    if-ne v1, v3, :cond_0

    invoke-static {p1}, Lq2/a;->e(Ljava/lang/Object;)V

    goto :goto_3

    :cond_0
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string v0, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_1
    :try_start_0
    invoke-static {p1}, Lq2/a;->e(Ljava/lang/Object;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    goto :goto_0

    :catchall_0
    move-exception p1

    goto :goto_1

    :cond_2
    invoke-static {p1}, Lq2/a;->e(Ljava/lang/Object;)V

    iget-object p1, p0, LV1/O2;->e:Ljava/lang/Object;

    check-cast p1, LQ2/w;

    iget-object p1, p0, LV1/O2;->g:Ljava/lang/String;

    :try_start_1
    iget-object v1, v2, LV1/S2;->h:Lcom/ar/music/app/playback/OfflineDownloadManager;

    iput v4, p0, LV1/O2;->d:I

    invoke-virtual {v1, p1, p0}, Lcom/ar/music/app/playback/OfflineDownloadManager;->delete(Ljava/lang/String;Lu2/d;)Ljava/lang/Object;

    move-result-object p1

    if-ne p1, v0, :cond_3

    return-object v0

    :cond_3
    :goto_0
    check-cast p1, Lcom/ar/music/app/data/DownloadRecord;
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    goto :goto_2

    :goto_1
    invoke-static {p1}, Lq2/a;->b(Ljava/lang/Throwable;)Lq2/k;

    :goto_2
    sget-object p1, LQ2/F;->a:LX2/e;

    sget-object p1, LV2/n;->a:LR2/d;

    new-instance v1, LV1/N2;

    const/4 v4, 0x0

    invoke-direct {v1, v2, v4}, LV1/N2;-><init>(LV1/S2;Lu2/d;)V

    iput v3, p0, LV1/O2;->d:I

    invoke-static {p1, v1, p0}, LQ2/y;->y(Lu2/i;LD2/e;Lu2/d;)Ljava/lang/Object;

    move-result-object p1

    if-ne p1, v0, :cond_4

    return-object v0

    :cond_4
    :goto_3
    sget-object p1, Lq2/y;->a:Lq2/y;

    return-object p1
.end method
