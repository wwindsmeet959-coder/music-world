.class public final Lo/G;
.super Lw2/i;
.source "SourceFile"

# interfaces
.implements LD2/e;


# instance fields
.field public d:LE2/t;

.field public e:I

.field public synthetic f:Ljava/lang/Object;

.field public final synthetic g:LJ/c0;

.field public final synthetic h:Lo/H;


# direct methods
.method public constructor <init>(LJ/c0;Lo/H;Lu2/d;)V
    .locals 0

    iput-object p1, p0, Lo/G;->g:LJ/c0;

    iput-object p2, p0, Lo/G;->h:Lo/H;

    const/4 p1, 0x2

    invoke-direct {p0, p1, p3}, Lw2/i;-><init>(ILu2/d;)V

    return-void
.end method


# virtual methods
.method public final create(Ljava/lang/Object;Lu2/d;)Lu2/d;
    .locals 3

    new-instance v0, Lo/G;

    iget-object v1, p0, Lo/G;->g:LJ/c0;

    iget-object v2, p0, Lo/G;->h:Lo/H;

    invoke-direct {v0, v1, v2, p2}, Lo/G;-><init>(LJ/c0;Lo/H;Lu2/d;)V

    iput-object p1, v0, Lo/G;->f:Ljava/lang/Object;

    return-object v0
.end method

.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    check-cast p1, LQ2/w;

    check-cast p2, Lu2/d;

    invoke-virtual {p0, p1, p2}, Lo/G;->create(Ljava/lang/Object;Lu2/d;)Lu2/d;

    move-result-object p1

    check-cast p1, Lo/G;

    sget-object p2, Lq2/y;->a:Lq2/y;

    invoke-virtual {p1, p2}, Lo/G;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    sget-object p1, Lv2/a;->d:Lv2/a;

    return-object p1
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 11

    sget-object v0, Lv2/a;->d:Lv2/a;

    iget v1, p0, Lo/G;->e:I

    const/4 v2, 0x1

    const/4 v3, 0x2

    if-eqz v1, :cond_2

    if-eq v1, v2, :cond_1

    if-ne v1, v3, :cond_0

    iget-object v1, p0, Lo/G;->d:LE2/t;

    iget-object v4, p0, Lo/G;->f:Ljava/lang/Object;

    check-cast v4, LQ2/w;

    invoke-static {p1}, Lq2/a;->e(Ljava/lang/Object;)V

    move-object p1, v4

    goto :goto_0

    :cond_0
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string v0, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_1
    iget-object v1, p0, Lo/G;->d:LE2/t;

    iget-object v4, p0, Lo/G;->f:Ljava/lang/Object;

    check-cast v4, LQ2/w;

    invoke-static {p1}, Lq2/a;->e(Ljava/lang/Object;)V

    move-object p1, v4

    goto :goto_1

    :cond_2
    invoke-static {p1}, Lq2/a;->e(Ljava/lang/Object;)V

    iget-object p1, p0, Lo/G;->f:Ljava/lang/Object;

    check-cast p1, LQ2/w;

    new-instance v1, LE2/t;

    invoke-direct {v1}, Ljava/lang/Object;-><init>()V

    const/high16 v4, 0x3f800000    # 1.0f

    iput v4, v1, LE2/t;->d:F

    :cond_3
    :goto_0
    new-instance v4, Lo/a;

    iget-object v6, p0, Lo/G;->g:LJ/c0;

    iget-object v7, p0, Lo/G;->h:Lo/H;

    const/4 v10, 0x1

    move-object v5, v4

    move-object v8, v1

    move-object v9, p1

    invoke-direct/range {v5 .. v10}, Lo/a;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;I)V

    iput-object p1, p0, Lo/G;->f:Ljava/lang/Object;

    iput-object v1, p0, Lo/G;->d:LE2/t;

    iput v2, p0, Lo/G;->e:I

    invoke-interface {p0}, Lu2/d;->getContext()Lu2/i;

    move-result-object v5

    sget-object v6, Lv0/p0;->d:Lv0/p0;

    invoke-interface {v5, v6}, Lu2/i;->f(Lu2/h;)Lu2/g;

    move-result-object v5

    if-nez v5, :cond_5

    invoke-interface {p0}, Lu2/d;->getContext()Lu2/i;

    move-result-object v5

    invoke-static {v5}, LJ/d;->I(Lu2/i;)LJ/X;

    move-result-object v5

    invoke-interface {v5, v4, p0}, LJ/X;->c(LD2/c;Lu2/d;)Ljava/lang/Object;

    move-result-object v4

    if-ne v4, v0, :cond_4

    return-object v0

    :cond_4
    :goto_1
    iget v4, v1, LE2/t;->d:F

    const/4 v5, 0x0

    cmpg-float v4, v4, v5

    if-nez v4, :cond_3

    new-instance v4, LA/z;

    const/16 v5, 0x1b

    invoke-direct {v4, v5, p1}, LA/z;-><init>(ILjava/lang/Object;)V

    invoke-static {v4}, LJ/d;->W(LD2/a;)LA/G;

    move-result-object v4

    new-instance v5, Lo/F;

    const/4 v6, 0x0

    invoke-direct {v5, v3, v6}, Lw2/i;-><init>(ILu2/d;)V

    iput-object p1, p0, Lo/G;->f:Ljava/lang/Object;

    iput-object v1, p0, Lo/G;->d:LE2/t;

    iput v3, p0, Lo/G;->e:I

    invoke-static {v4, v5, p0}, LT2/F;->i(LT2/f;LD2/e;Lw2/c;)Ljava/lang/Object;

    move-result-object v4

    if-ne v4, v0, :cond_3

    return-object v0

    :cond_5
    new-instance p1, Ljava/lang/ClassCastException;

    invoke-direct {p1}, Ljava/lang/ClassCastException;-><init>()V

    throw p1
.end method
