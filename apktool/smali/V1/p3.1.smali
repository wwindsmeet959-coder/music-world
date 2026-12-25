.class public final LV1/p3;
.super Lw2/i;
.source "SourceFile"

# interfaces
.implements LD2/e;


# instance fields
.field public d:I

.field public final synthetic e:LJ/c0;

.field public final synthetic f:Lcom/ar/music/app/data/Track;

.field public final synthetic g:LJ/c0;

.field public final synthetic h:Z

.field public final synthetic i:Lo/d;


# direct methods
.method public constructor <init>(LJ/c0;Lcom/ar/music/app/data/Track;LJ/c0;ZLo/d;Lu2/d;)V
    .locals 0

    iput-object p1, p0, LV1/p3;->e:LJ/c0;

    iput-object p2, p0, LV1/p3;->f:Lcom/ar/music/app/data/Track;

    iput-object p3, p0, LV1/p3;->g:LJ/c0;

    iput-boolean p4, p0, LV1/p3;->h:Z

    iput-object p5, p0, LV1/p3;->i:Lo/d;

    const/4 p1, 0x2

    invoke-direct {p0, p1, p6}, Lw2/i;-><init>(ILu2/d;)V

    return-void
.end method


# virtual methods
.method public final create(Ljava/lang/Object;Lu2/d;)Lu2/d;
    .locals 7

    new-instance p1, LV1/p3;

    iget-boolean v4, p0, LV1/p3;->h:Z

    iget-object v5, p0, LV1/p3;->i:Lo/d;

    iget-object v1, p0, LV1/p3;->e:LJ/c0;

    iget-object v2, p0, LV1/p3;->f:Lcom/ar/music/app/data/Track;

    iget-object v3, p0, LV1/p3;->g:LJ/c0;

    move-object v0, p1

    move-object v6, p2

    invoke-direct/range {v0 .. v6}, LV1/p3;-><init>(LJ/c0;Lcom/ar/music/app/data/Track;LJ/c0;ZLo/d;Lu2/d;)V

    return-object p1
.end method

.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    check-cast p1, LQ2/w;

    check-cast p2, Lu2/d;

    invoke-virtual {p0, p1, p2}, LV1/p3;->create(Ljava/lang/Object;Lu2/d;)Lu2/d;

    move-result-object p1

    check-cast p1, LV1/p3;

    sget-object p2, Lq2/y;->a:Lq2/y;

    invoke-virtual {p1, p2}, LV1/p3;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 13

    sget-object v6, Lv2/a;->d:Lv2/a;

    iget v0, p0, LV1/p3;->d:I

    sget-object v7, Lq2/y;->a:Lq2/y;

    const/high16 v1, 0x3f800000    # 1.0f

    const/4 v2, 0x3

    const/4 v3, 0x1

    const/4 v8, 0x0

    iget-object v9, p0, LV1/p3;->g:LJ/c0;

    const/4 v4, 0x2

    if-eqz v0, :cond_3

    if-eq v0, v3, :cond_2

    if-eq v0, v4, :cond_1

    if-ne v0, v2, :cond_0

    invoke-static {p1}, Lq2/a;->e(Ljava/lang/Object;)V

    goto/16 :goto_2

    :cond_0
    new-instance v0, Ljava/lang/IllegalStateException;

    const-string v1, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw v0

    :cond_1
    invoke-static {p1}, Lq2/a;->e(Ljava/lang/Object;)V

    goto :goto_1

    :cond_2
    invoke-static {p1}, Lq2/a;->e(Ljava/lang/Object;)V

    goto :goto_0

    :cond_3
    invoke-static {p1}, Lq2/a;->e(Ljava/lang/Object;)V

    iget-object v0, p0, LV1/p3;->e:LJ/c0;

    invoke-interface {v0}, LJ/X0;->getValue()Ljava/lang/Object;

    move-result-object v5

    check-cast v5, Lcom/ar/music/app/data/Track;

    invoke-virtual {v5}, Lcom/ar/music/app/data/Track;->getId()Ljava/lang/String;

    move-result-object v10

    iget-object v11, p0, LV1/p3;->f:Lcom/ar/music/app/data/Track;

    invoke-virtual {v11}, Lcom/ar/music/app/data/Track;->getId()Ljava/lang/String;

    move-result-object v12

    invoke-static {v10, v12}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v10

    if-eqz v10, :cond_4

    invoke-interface {v0, v11}, LJ/c0;->setValue(Ljava/lang/Object;)V

    return-object v7

    :cond_4
    invoke-interface {v9, v5}, LJ/c0;->setValue(Ljava/lang/Object;)V

    invoke-interface {v0, v11}, LJ/c0;->setValue(Ljava/lang/Object;)V

    iget-boolean v0, p0, LV1/p3;->h:Z

    iget-object v5, p0, LV1/p3;->i:Lo/d;

    if-eqz v0, :cond_6

    new-instance v0, Ljava/lang/Float;

    invoke-direct {v0, v1}, Ljava/lang/Float;-><init>(F)V

    iput v3, p0, LV1/p3;->d:I

    invoke-virtual {v5, v0, p0}, Lo/d;->e(Ljava/lang/Object;Lu2/d;)Ljava/lang/Object;

    move-result-object v0

    if-ne v0, v6, :cond_5

    return-object v6

    :cond_5
    :goto_0
    invoke-interface {v9, v8}, LJ/c0;->setValue(Ljava/lang/Object;)V

    return-object v7

    :cond_6
    new-instance v0, Ljava/lang/Float;

    const/4 v3, 0x0

    invoke-direct {v0, v3}, Ljava/lang/Float;-><init>(F)V

    iput v4, p0, LV1/p3;->d:I

    invoke-virtual {v5, v0, p0}, Lo/d;->e(Ljava/lang/Object;Lu2/d;)Ljava/lang/Object;

    move-result-object v0

    if-ne v0, v6, :cond_7

    return-object v6

    :cond_7
    :goto_1
    new-instance v3, Ljava/lang/Float;

    invoke-direct {v3, v1}, Ljava/lang/Float;-><init>(F)V

    sget-object v0, Lo/y;->a:Lo/u;

    const/16 v1, 0x2a8

    const/4 v5, 0x0

    invoke-static {v1, v5, v0, v4}, Lo/e;->m(IILo/x;I)Lo/m0;

    move-result-object v4

    iput v2, p0, LV1/p3;->d:I

    const/4 v5, 0x0

    const/16 v10, 0xc

    iget-object v0, p0, LV1/p3;->i:Lo/d;

    move-object v1, v3

    move-object v2, v4

    move-object v3, v5

    move-object v4, p0

    move v5, v10

    invoke-static/range {v0 .. v5}, Lo/d;->c(Lo/d;Ljava/lang/Object;Lo/l;LD2/c;Lu2/d;I)Ljava/lang/Object;

    move-result-object v0

    if-ne v0, v6, :cond_8

    return-object v6

    :cond_8
    :goto_2
    invoke-interface {v9, v8}, LJ/c0;->setValue(Ljava/lang/Object;)V

    return-object v7
.end method
