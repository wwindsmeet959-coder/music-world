.class public final LV1/B2;
.super Lw2/i;
.source "SourceFile"

# interfaces
.implements LD2/e;


# instance fields
.field public d:I

.field public final synthetic e:LV1/S2;

.field public final synthetic f:Lcom/ar/music/app/data/PlaybackSnapshot;


# direct methods
.method public constructor <init>(LV1/S2;Lcom/ar/music/app/data/PlaybackSnapshot;Lu2/d;)V
    .locals 0

    iput-object p1, p0, LV1/B2;->e:LV1/S2;

    iput-object p2, p0, LV1/B2;->f:Lcom/ar/music/app/data/PlaybackSnapshot;

    const/4 p1, 0x2

    invoke-direct {p0, p1, p3}, Lw2/i;-><init>(ILu2/d;)V

    return-void
.end method


# virtual methods
.method public final create(Ljava/lang/Object;Lu2/d;)Lu2/d;
    .locals 2

    new-instance p1, LV1/B2;

    iget-object v0, p0, LV1/B2;->e:LV1/S2;

    iget-object v1, p0, LV1/B2;->f:Lcom/ar/music/app/data/PlaybackSnapshot;

    invoke-direct {p1, v0, v1, p2}, LV1/B2;-><init>(LV1/S2;Lcom/ar/music/app/data/PlaybackSnapshot;Lu2/d;)V

    return-object p1
.end method

.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    check-cast p1, LQ2/w;

    check-cast p2, Lu2/d;

    invoke-virtual {p0, p1, p2}, LV1/B2;->create(Ljava/lang/Object;Lu2/d;)Lu2/d;

    move-result-object p1

    check-cast p1, LV1/B2;

    sget-object p2, Lq2/y;->a:Lq2/y;

    invoke-virtual {p1, p2}, LV1/B2;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 3

    sget-object v0, Lv2/a;->d:Lv2/a;

    iget v1, p0, LV1/B2;->d:I

    const/4 v2, 0x1

    if-eqz v1, :cond_1

    if-ne v1, v2, :cond_0

    invoke-static {p1}, Lq2/a;->e(Ljava/lang/Object;)V

    goto :goto_0

    :cond_0
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string v0, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_1
    invoke-static {p1}, Lq2/a;->e(Ljava/lang/Object;)V

    iget-object p1, p0, LV1/B2;->e:LV1/S2;

    iget-object p1, p1, LV1/S2;->d:Lcom/ar/music/app/data/prefs/UserPrefsStore;

    iput v2, p0, LV1/B2;->d:I

    iget-object v1, p0, LV1/B2;->f:Lcom/ar/music/app/data/PlaybackSnapshot;

    invoke-virtual {p1, v1, p0}, Lcom/ar/music/app/data/prefs/UserPrefsStore;->savePlayback(Lcom/ar/music/app/data/PlaybackSnapshot;Lu2/d;)Ljava/lang/Object;

    move-result-object p1

    if-ne p1, v0, :cond_2

    return-object v0

    :cond_2
    :goto_0
    sget-object p1, Lq2/y;->a:Lq2/y;

    return-object p1
.end method
