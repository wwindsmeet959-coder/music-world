.class public final LV1/U1;
.super Lw2/i;
.source "SourceFile"

# interfaces
.implements LD2/e;


# instance fields
.field public d:I

.field public synthetic e:Ljava/lang/Object;

.field public final synthetic f:Lcom/ar/music/app/data/Track;

.field public final synthetic g:LJ/c0;

.field public final synthetic h:LJ/h0;

.field public final synthetic i:Lu/w;


# direct methods
.method public constructor <init>(Lcom/ar/music/app/data/Track;LJ/c0;LJ/h0;Lu/w;Lu2/d;)V
    .locals 0

    iput-object p1, p0, LV1/U1;->f:Lcom/ar/music/app/data/Track;

    iput-object p2, p0, LV1/U1;->g:LJ/c0;

    iput-object p3, p0, LV1/U1;->h:LJ/h0;

    iput-object p4, p0, LV1/U1;->i:Lu/w;

    const/4 p1, 0x2

    invoke-direct {p0, p1, p5}, Lw2/i;-><init>(ILu2/d;)V

    return-void
.end method


# virtual methods
.method public final create(Ljava/lang/Object;Lu2/d;)Lu2/d;
    .locals 7

    new-instance v6, LV1/U1;

    iget-object v3, p0, LV1/U1;->h:LJ/h0;

    iget-object v4, p0, LV1/U1;->i:Lu/w;

    iget-object v1, p0, LV1/U1;->f:Lcom/ar/music/app/data/Track;

    iget-object v2, p0, LV1/U1;->g:LJ/c0;

    move-object v0, v6

    move-object v5, p2

    invoke-direct/range {v0 .. v5}, LV1/U1;-><init>(Lcom/ar/music/app/data/Track;LJ/c0;LJ/h0;Lu/w;Lu2/d;)V

    iput-object p1, v6, LV1/U1;->e:Ljava/lang/Object;

    return-object v6
.end method

.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    check-cast p1, LQ2/w;

    check-cast p2, Lu2/d;

    invoke-virtual {p0, p1, p2}, LV1/U1;->create(Ljava/lang/Object;Lu2/d;)Lu2/d;

    move-result-object p1

    check-cast p1, LV1/U1;

    sget-object p2, Lq2/y;->a:Lq2/y;

    invoke-virtual {p1, p2}, LV1/U1;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 6

    sget-object v0, Lv2/a;->d:Lv2/a;

    iget v1, p0, LV1/U1;->d:I

    sget-object v2, Lq2/y;->a:Lq2/y;

    const/4 v3, 0x1

    if-eqz v1, :cond_1

    if-ne v1, v3, :cond_0

    :try_start_0
    invoke-static {p1}, Lq2/a;->e(Ljava/lang/Object;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    goto :goto_2

    :catchall_0
    move-exception p1

    goto :goto_1

    :cond_0
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string v0, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_1
    invoke-static {p1}, Lq2/a;->e(Ljava/lang/Object;)V

    iget-object p1, p0, LV1/U1;->e:Ljava/lang/Object;

    check-cast p1, LQ2/w;

    iget-object p1, p0, LV1/U1;->g:LJ/c0;

    invoke-interface {p1}, LJ/X0;->getValue()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ljava/lang/String;

    iget-object v4, p0, LV1/U1;->f:Lcom/ar/music/app/data/Track;

    invoke-virtual {v4}, Lcom/ar/music/app/data/Track;->getId()Ljava/lang/String;

    move-result-object v5

    invoke-static {v1, v5}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_3

    invoke-virtual {v4}, Lcom/ar/music/app/data/Track;->getId()Ljava/lang/String;

    move-result-object v1

    invoke-interface {p1, v1}, LJ/c0;->setValue(Ljava/lang/Object;)V

    iget-object p1, p0, LV1/U1;->h:LJ/h0;

    const-wide/16 v4, 0x0

    invoke-virtual {p1, v4, v5}, LJ/h0;->i(J)V

    iget-object p1, p0, LV1/U1;->i:Lu/w;

    :try_start_1
    iput v3, p0, LV1/U1;->d:I

    sget-object v1, Lu/w;->x:LA/A;

    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    new-instance v1, Lu/t;

    const/4 v3, 0x0

    const/4 v4, 0x0

    invoke-direct {v1, p1, v4, v4, v3}, Lu/t;-><init>(Lu/w;IILu2/d;)V

    sget-object v3, Lp/j0;->d:Lp/j0;

    invoke-virtual {p1, v3, v1, p0}, Lu/w;->b(Lp/j0;LD2/e;Lw2/c;)Ljava/lang/Object;

    move-result-object p1
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    if-ne p1, v0, :cond_2

    goto :goto_0

    :cond_2
    move-object p1, v2

    :goto_0
    if-ne p1, v0, :cond_3

    return-object v0

    :goto_1
    invoke-static {p1}, Lq2/a;->b(Ljava/lang/Throwable;)Lq2/k;

    :cond_3
    :goto_2
    return-object v2
.end method
