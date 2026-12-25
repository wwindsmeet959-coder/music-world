.class public final Lo/f;
.super Lw2/i;
.source "SourceFile"

# interfaces
.implements LD2/e;


# instance fields
.field public d:I

.field public final synthetic e:Ljava/lang/Object;

.field public final synthetic f:Lo/d;

.field public final synthetic g:LJ/c0;

.field public final synthetic h:LJ/c0;


# direct methods
.method public constructor <init>(Ljava/lang/Object;Lo/d;LJ/c0;LJ/c0;Lu2/d;)V
    .locals 0

    iput-object p1, p0, Lo/f;->e:Ljava/lang/Object;

    iput-object p2, p0, Lo/f;->f:Lo/d;

    iput-object p3, p0, Lo/f;->g:LJ/c0;

    iput-object p4, p0, Lo/f;->h:LJ/c0;

    const/4 p1, 0x2

    invoke-direct {p0, p1, p5}, Lw2/i;-><init>(ILu2/d;)V

    return-void
.end method


# virtual methods
.method public final create(Ljava/lang/Object;Lu2/d;)Lu2/d;
    .locals 6

    new-instance p1, Lo/f;

    iget-object v3, p0, Lo/f;->g:LJ/c0;

    iget-object v4, p0, Lo/f;->h:LJ/c0;

    iget-object v1, p0, Lo/f;->e:Ljava/lang/Object;

    iget-object v2, p0, Lo/f;->f:Lo/d;

    move-object v0, p1

    move-object v5, p2

    invoke-direct/range {v0 .. v5}, Lo/f;-><init>(Ljava/lang/Object;Lo/d;LJ/c0;LJ/c0;Lu2/d;)V

    return-object p1
.end method

.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    check-cast p1, LQ2/w;

    check-cast p2, Lu2/d;

    invoke-virtual {p0, p1, p2}, Lo/f;->create(Ljava/lang/Object;Lu2/d;)Lu2/d;

    move-result-object p1

    check-cast p1, Lo/f;

    sget-object p2, Lq2/y;->a:Lq2/y;

    invoke-virtual {p1, p2}, Lo/f;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 10

    sget-object v0, Lv2/a;->d:Lv2/a;

    iget v1, p0, Lo/f;->d:I

    iget-object v2, p0, Lo/f;->f:Lo/d;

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

    iget-object p1, v2, Lo/d;->e:LJ/j0;

    invoke-virtual {p1}, LJ/j0;->getValue()Ljava/lang/Object;

    move-result-object p1

    iget-object v1, p0, Lo/f;->e:Ljava/lang/Object;

    invoke-static {v1, p1}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result p1

    if-nez p1, :cond_3

    sget-object p1, Lo/h;->a:Lo/S;

    iget-object p1, p0, Lo/f;->g:LJ/c0;

    invoke-interface {p1}, LJ/X0;->getValue()Ljava/lang/Object;

    move-result-object p1

    move-object v6, p1

    check-cast v6, Lo/l;

    iput v3, p0, Lo/f;->d:I

    const/4 v7, 0x0

    const/16 v9, 0xc

    iget-object v4, p0, Lo/f;->f:Lo/d;

    iget-object v5, p0, Lo/f;->e:Ljava/lang/Object;

    move-object v8, p0

    invoke-static/range {v4 .. v9}, Lo/d;->c(Lo/d;Ljava/lang/Object;Lo/l;LD2/c;Lu2/d;I)Ljava/lang/Object;

    move-result-object p1

    if-ne p1, v0, :cond_2

    return-object v0

    :cond_2
    :goto_0
    sget-object p1, Lo/h;->a:Lo/S;

    iget-object p1, p0, Lo/f;->h:LJ/c0;

    invoke-interface {p1}, LJ/X0;->getValue()Ljava/lang/Object;

    move-result-object p1

    check-cast p1, LD2/c;

    if-eqz p1, :cond_3

    invoke-virtual {v2}, Lo/d;->d()Ljava/lang/Object;

    move-result-object v0

    invoke-interface {p1, v0}, LD2/c;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    :cond_3
    sget-object p1, Lq2/y;->a:Lq2/y;

    return-object p1
.end method
