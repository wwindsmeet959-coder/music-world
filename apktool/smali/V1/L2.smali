.class public final LV1/L2;
.super Lw2/i;
.source "SourceFile"

# interfaces
.implements LD2/e;


# instance fields
.field public d:I

.field public final synthetic e:LV1/S2;

.field public final synthetic f:Landroid/net/Uri;

.field public final synthetic g:LV1/C3;


# direct methods
.method public constructor <init>(LV1/S2;Landroid/net/Uri;LV1/C3;Lu2/d;)V
    .locals 0

    iput-object p1, p0, LV1/L2;->e:LV1/S2;

    iput-object p2, p0, LV1/L2;->f:Landroid/net/Uri;

    iput-object p3, p0, LV1/L2;->g:LV1/C3;

    const/4 p1, 0x2

    invoke-direct {p0, p1, p4}, Lw2/i;-><init>(ILu2/d;)V

    return-void
.end method


# virtual methods
.method public final create(Ljava/lang/Object;Lu2/d;)Lu2/d;
    .locals 3

    new-instance p1, LV1/L2;

    iget-object v0, p0, LV1/L2;->g:LV1/C3;

    iget-object v1, p0, LV1/L2;->e:LV1/S2;

    iget-object v2, p0, LV1/L2;->f:Landroid/net/Uri;

    invoke-direct {p1, v1, v2, v0, p2}, LV1/L2;-><init>(LV1/S2;Landroid/net/Uri;LV1/C3;Lu2/d;)V

    return-object p1
.end method

.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    check-cast p1, LQ2/w;

    check-cast p2, Lu2/d;

    invoke-virtual {p0, p1, p2}, LV1/L2;->create(Ljava/lang/Object;Lu2/d;)Lu2/d;

    move-result-object p1

    check-cast p1, LV1/L2;

    sget-object p2, Lq2/y;->a:Lq2/y;

    invoke-virtual {p1, p2}, LV1/L2;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 4

    sget-object v0, Lv2/a;->d:Lv2/a;

    iget v1, p0, LV1/L2;->d:I

    iget-object v2, p0, LV1/L2;->e:LV1/S2;

    const/4 v3, 0x1

    if-eqz v1, :cond_1

    if-ne v1, v3, :cond_0

    invoke-static {p1}, Lq2/a;->e(Ljava/lang/Object;)V

    goto :goto_0

    :cond_0
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string v0, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_1
    invoke-static {p1}, Lq2/a;->e(Ljava/lang/Object;)V

    iget-object p1, v2, LV1/S2;->k:Lcom/ar/music/app/data/ProfileRepository;

    iput v3, p0, LV1/L2;->d:I

    iget-object v1, p0, LV1/L2;->f:Landroid/net/Uri;

    invoke-virtual {p1, v1, p0}, Lcom/ar/music/app/data/ProfileRepository;->stageAvatar(Landroid/net/Uri;Lu2/d;)Ljava/lang/Object;

    move-result-object p1

    if-ne p1, v0, :cond_2

    return-object v0

    :cond_2
    :goto_0
    check-cast p1, Ljava/lang/String;

    iget-object v0, p0, LV1/L2;->g:LV1/C3;

    invoke-virtual {v0, p1}, LV1/C3;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    if-nez p1, :cond_3

    const-string p1, "Could not read that image. Try another picture."

    const-string v0, "warning"

    invoke-virtual {v2, p1, v0}, LV1/S2;->Z(Ljava/lang/String;Ljava/lang/String;)V

    :cond_3
    sget-object p1, Lq2/y;->a:Lq2/y;

    return-object p1
.end method
