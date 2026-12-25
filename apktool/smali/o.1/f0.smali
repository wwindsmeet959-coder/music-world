.class public final Lo/f0;
.super Lw2/i;
.source "SourceFile"

# interfaces
.implements LD2/e;


# instance fields
.field public d:F

.field public e:I

.field public synthetic f:Ljava/lang/Object;

.field public final synthetic g:Lo/h0;


# direct methods
.method public constructor <init>(Lo/h0;Lu2/d;)V
    .locals 0

    iput-object p1, p0, Lo/f0;->g:Lo/h0;

    const/4 p1, 0x2

    invoke-direct {p0, p1, p2}, Lw2/i;-><init>(ILu2/d;)V

    return-void
.end method


# virtual methods
.method public final create(Ljava/lang/Object;Lu2/d;)Lu2/d;
    .locals 2

    new-instance v0, Lo/f0;

    iget-object v1, p0, Lo/f0;->g:Lo/h0;

    invoke-direct {v0, v1, p2}, Lo/f0;-><init>(Lo/h0;Lu2/d;)V

    iput-object p1, v0, Lo/f0;->f:Ljava/lang/Object;

    return-object v0
.end method

.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    check-cast p1, LQ2/w;

    check-cast p2, Lu2/d;

    invoke-virtual {p0, p1, p2}, Lo/f0;->create(Ljava/lang/Object;Lu2/d;)Lu2/d;

    move-result-object p1

    check-cast p1, Lo/f0;

    sget-object p2, Lq2/y;->a:Lq2/y;

    invoke-virtual {p1, p2}, Lo/f0;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 5

    sget-object v0, Lv2/a;->d:Lv2/a;

    iget v1, p0, Lo/f0;->e:I

    const/4 v2, 0x1

    if-eqz v1, :cond_1

    if-ne v1, v2, :cond_0

    iget v1, p0, Lo/f0;->d:F

    iget-object v3, p0, Lo/f0;->f:Ljava/lang/Object;

    check-cast v3, LQ2/w;

    invoke-static {p1}, Lq2/a;->e(Ljava/lang/Object;)V

    goto :goto_0

    :cond_0
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string v0, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_1
    invoke-static {p1}, Lq2/a;->e(Ljava/lang/Object;)V

    iget-object p1, p0, Lo/f0;->f:Ljava/lang/Object;

    check-cast p1, LQ2/w;

    invoke-interface {p1}, LQ2/w;->n()Lu2/i;

    move-result-object v1

    invoke-static {v1}, Lo/e;->i(Lu2/i;)F

    move-result v1

    move-object v3, p1

    :cond_2
    :goto_0
    invoke-static {v3}, LQ2/y;->n(LQ2/w;)Z

    move-result p1

    if-eqz p1, :cond_3

    new-instance p1, Lo/e0;

    iget-object v4, p0, Lo/f0;->g:Lo/h0;

    invoke-direct {p1, v4, v1}, Lo/e0;-><init>(Lo/h0;F)V

    iput-object v3, p0, Lo/f0;->f:Ljava/lang/Object;

    iput v1, p0, Lo/f0;->d:F

    iput v2, p0, Lo/f0;->e:I

    invoke-interface {p0}, Lu2/d;->getContext()Lu2/i;

    move-result-object v4

    invoke-static {v4}, LJ/d;->I(Lu2/i;)LJ/X;

    move-result-object v4

    invoke-interface {v4, p1, p0}, LJ/X;->c(LD2/c;Lu2/d;)Ljava/lang/Object;

    move-result-object p1

    if-ne p1, v0, :cond_2

    return-object v0

    :cond_3
    sget-object p1, Lq2/y;->a:Lq2/y;

    return-object p1
.end method
