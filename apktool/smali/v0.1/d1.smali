.class public final Lv0/d1;
.super Lw2/i;
.source "SourceFile"

# interfaces
.implements LD2/e;


# instance fields
.field public d:LS2/c;

.field public e:I

.field public synthetic f:Ljava/lang/Object;

.field public final synthetic g:Landroid/content/ContentResolver;

.field public final synthetic h:Landroid/net/Uri;

.field public final synthetic i:Lv0/e1;

.field public final synthetic j:LS2/e;

.field public final synthetic k:Landroid/content/Context;


# direct methods
.method public constructor <init>(Landroid/content/ContentResolver;Landroid/net/Uri;Lv0/e1;LS2/e;Landroid/content/Context;Lu2/d;)V
    .locals 0

    iput-object p1, p0, Lv0/d1;->g:Landroid/content/ContentResolver;

    iput-object p2, p0, Lv0/d1;->h:Landroid/net/Uri;

    iput-object p3, p0, Lv0/d1;->i:Lv0/e1;

    iput-object p4, p0, Lv0/d1;->j:LS2/e;

    iput-object p5, p0, Lv0/d1;->k:Landroid/content/Context;

    const/4 p1, 0x2

    invoke-direct {p0, p1, p6}, Lw2/i;-><init>(ILu2/d;)V

    return-void
.end method


# virtual methods
.method public final create(Ljava/lang/Object;Lu2/d;)Lu2/d;
    .locals 8

    new-instance v7, Lv0/d1;

    iget-object v4, p0, Lv0/d1;->j:LS2/e;

    iget-object v3, p0, Lv0/d1;->i:Lv0/e1;

    iget-object v1, p0, Lv0/d1;->g:Landroid/content/ContentResolver;

    iget-object v2, p0, Lv0/d1;->h:Landroid/net/Uri;

    iget-object v5, p0, Lv0/d1;->k:Landroid/content/Context;

    move-object v0, v7

    move-object v6, p2

    invoke-direct/range {v0 .. v6}, Lv0/d1;-><init>(Landroid/content/ContentResolver;Landroid/net/Uri;Lv0/e1;LS2/e;Landroid/content/Context;Lu2/d;)V

    iput-object p1, v7, Lv0/d1;->f:Ljava/lang/Object;

    return-object v7
.end method

.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    check-cast p1, LT2/g;

    check-cast p2, Lu2/d;

    invoke-virtual {p0, p1, p2}, Lv0/d1;->create(Ljava/lang/Object;Lu2/d;)Lu2/d;

    move-result-object p1

    check-cast p1, Lv0/d1;

    sget-object p2, Lq2/y;->a:Lq2/y;

    invoke-virtual {p1, p2}, Lv0/d1;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 10

    sget-object v0, Lv2/a;->d:Lv2/a;

    iget v1, p0, Lv0/d1;->e:I

    iget-object v2, p0, Lv0/d1;->i:Lv0/e1;

    const/4 v3, 0x2

    const/4 v4, 0x1

    iget-object v5, p0, Lv0/d1;->g:Landroid/content/ContentResolver;

    if-eqz v1, :cond_3

    if-eq v1, v4, :cond_2

    if-ne v1, v3, :cond_1

    iget-object v1, p0, Lv0/d1;->d:LS2/c;

    iget-object v6, p0, Lv0/d1;->f:Ljava/lang/Object;

    check-cast v6, LT2/g;

    :try_start_0
    invoke-static {p1}, Lq2/a;->e(Ljava/lang/Object;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    :cond_0
    move-object p1, v6

    move-object v6, v1

    goto :goto_0

    :catchall_0
    move-exception p1

    goto :goto_2

    :cond_1
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string v0, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_2
    iget-object v1, p0, Lv0/d1;->d:LS2/c;

    iget-object v6, p0, Lv0/d1;->f:Ljava/lang/Object;

    check-cast v6, LT2/g;

    :try_start_1
    invoke-static {p1}, Lq2/a;->e(Ljava/lang/Object;)V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    goto :goto_1

    :cond_3
    invoke-static {p1}, Lq2/a;->e(Ljava/lang/Object;)V

    iget-object p1, p0, Lv0/d1;->f:Ljava/lang/Object;

    check-cast p1, LT2/g;

    iget-object v1, p0, Lv0/d1;->h:Landroid/net/Uri;

    const/4 v6, 0x0

    invoke-virtual {v5, v1, v6, v2}, Landroid/content/ContentResolver;->registerContentObserver(Landroid/net/Uri;ZLandroid/database/ContentObserver;)V

    :try_start_2
    iget-object v1, p0, Lv0/d1;->j:LS2/e;

    new-instance v6, LS2/c;

    invoke-direct {v6, v1}, LS2/c;-><init>(LS2/e;)V

    :goto_0
    iput-object p1, p0, Lv0/d1;->f:Ljava/lang/Object;

    iput-object v6, p0, Lv0/d1;->d:LS2/c;

    iput v4, p0, Lv0/d1;->e:I

    invoke-virtual {v6, p0}, LS2/c;->b(Lw2/c;)Ljava/lang/Object;

    move-result-object v1

    if-ne v1, v0, :cond_4

    return-object v0

    :cond_4
    move-object v9, v6

    move-object v6, p1

    move-object p1, v1

    move-object v1, v9

    :goto_1
    check-cast p1, Ljava/lang/Boolean;

    invoke-virtual {p1}, Ljava/lang/Boolean;->booleanValue()Z

    move-result p1

    if-eqz p1, :cond_5

    invoke-virtual {v1}, LS2/c;->c()Ljava/lang/Object;

    iget-object p1, p0, Lv0/d1;->k:Landroid/content/Context;

    invoke-virtual {p1}, Landroid/content/Context;->getContentResolver()Landroid/content/ContentResolver;

    move-result-object p1

    const-string v7, "animator_duration_scale"

    const/high16 v8, 0x3f800000    # 1.0f

    invoke-static {p1, v7, v8}, Landroid/provider/Settings$Global;->getFloat(Landroid/content/ContentResolver;Ljava/lang/String;F)F

    move-result p1

    new-instance v7, Ljava/lang/Float;

    invoke-direct {v7, p1}, Ljava/lang/Float;-><init>(F)V

    iput-object v6, p0, Lv0/d1;->f:Ljava/lang/Object;

    iput-object v1, p0, Lv0/d1;->d:LS2/c;

    iput v3, p0, Lv0/d1;->e:I

    invoke-interface {v6, v7, p0}, LT2/g;->emit(Ljava/lang/Object;Lu2/d;)Ljava/lang/Object;

    move-result-object p1
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    if-ne p1, v0, :cond_0

    return-object v0

    :cond_5
    invoke-virtual {v5, v2}, Landroid/content/ContentResolver;->unregisterContentObserver(Landroid/database/ContentObserver;)V

    sget-object p1, Lq2/y;->a:Lq2/y;

    return-object p1

    :goto_2
    invoke-virtual {v5, v2}, Landroid/content/ContentResolver;->unregisterContentObserver(Landroid/database/ContentObserver;)V

    throw p1
.end method
