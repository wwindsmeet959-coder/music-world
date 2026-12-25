.class public final Lo/g;
.super Lw2/i;
.source "SourceFile"

# interfaces
.implements LD2/e;


# instance fields
.field public d:LS2/c;

.field public e:I

.field public synthetic f:Ljava/lang/Object;

.field public final synthetic g:LS2/i;

.field public final synthetic h:Lo/d;

.field public final synthetic i:LJ/c0;

.field public final synthetic j:LJ/c0;


# direct methods
.method public constructor <init>(LS2/i;Lo/d;LJ/c0;LJ/c0;Lu2/d;)V
    .locals 0

    iput-object p1, p0, Lo/g;->g:LS2/i;

    iput-object p2, p0, Lo/g;->h:Lo/d;

    iput-object p3, p0, Lo/g;->i:LJ/c0;

    iput-object p4, p0, Lo/g;->j:LJ/c0;

    const/4 p1, 0x2

    invoke-direct {p0, p1, p5}, Lw2/i;-><init>(ILu2/d;)V

    return-void
.end method


# virtual methods
.method public final create(Ljava/lang/Object;Lu2/d;)Lu2/d;
    .locals 7

    new-instance v6, Lo/g;

    iget-object v3, p0, Lo/g;->i:LJ/c0;

    iget-object v4, p0, Lo/g;->j:LJ/c0;

    iget-object v1, p0, Lo/g;->g:LS2/i;

    iget-object v2, p0, Lo/g;->h:Lo/d;

    move-object v0, v6

    move-object v5, p2

    invoke-direct/range {v0 .. v5}, Lo/g;-><init>(LS2/i;Lo/d;LJ/c0;LJ/c0;Lu2/d;)V

    iput-object p1, v6, Lo/g;->f:Ljava/lang/Object;

    return-object v6
.end method

.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    check-cast p1, LQ2/w;

    check-cast p2, Lu2/d;

    invoke-virtual {p0, p1, p2}, Lo/g;->create(Ljava/lang/Object;Lu2/d;)Lu2/d;

    move-result-object p1

    check-cast p1, Lo/g;

    sget-object p2, Lq2/y;->a:Lq2/y;

    invoke-virtual {p1, p2}, Lo/g;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 14

    sget-object v0, Lv2/a;->d:Lv2/a;

    iget v1, p0, Lo/g;->e:I

    iget-object v2, p0, Lo/g;->g:LS2/i;

    const/4 v3, 0x1

    if-eqz v1, :cond_1

    if-ne v1, v3, :cond_0

    iget-object v1, p0, Lo/g;->d:LS2/c;

    iget-object v4, p0, Lo/g;->f:Ljava/lang/Object;

    check-cast v4, LQ2/w;

    invoke-static {p1}, Lq2/a;->e(Ljava/lang/Object;)V

    goto :goto_1

    :cond_0
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string v0, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_1
    invoke-static {p1}, Lq2/a;->e(Ljava/lang/Object;)V

    iget-object p1, p0, Lo/g;->f:Ljava/lang/Object;

    check-cast p1, LQ2/w;

    invoke-interface {v2}, LS2/s;->iterator()LS2/c;

    move-result-object v1

    move-object v4, p1

    :goto_0
    iput-object v4, p0, Lo/g;->f:Ljava/lang/Object;

    iput-object v1, p0, Lo/g;->d:LS2/c;

    iput v3, p0, Lo/g;->e:I

    invoke-virtual {v1, p0}, LS2/c;->b(Lw2/c;)Ljava/lang/Object;

    move-result-object p1

    if-ne p1, v0, :cond_2

    return-object v0

    :cond_2
    :goto_1
    check-cast p1, Ljava/lang/Boolean;

    invoke-virtual {p1}, Ljava/lang/Boolean;->booleanValue()Z

    move-result p1

    if-eqz p1, :cond_5

    invoke-virtual {v1}, LS2/c;->c()Ljava/lang/Object;

    move-result-object p1

    invoke-interface {v2}, LS2/s;->g()Ljava/lang/Object;

    move-result-object v5

    instance-of v6, v5, LS2/k;

    const/4 v7, 0x0

    if-nez v6, :cond_3

    goto :goto_2

    :cond_3
    move-object v5, v7

    :goto_2
    if-nez v5, :cond_4

    move-object v9, p1

    goto :goto_3

    :cond_4
    move-object v9, v5

    :goto_3
    new-instance p1, Lo/f;

    iget-object v12, p0, Lo/g;->j:LJ/c0;

    iget-object v11, p0, Lo/g;->i:LJ/c0;

    iget-object v10, p0, Lo/g;->h:Lo/d;

    const/4 v13, 0x0

    move-object v8, p1

    invoke-direct/range {v8 .. v13}, Lo/f;-><init>(Ljava/lang/Object;Lo/d;LJ/c0;LJ/c0;Lu2/d;)V

    const/4 v5, 0x3

    invoke-static {v4, v7, v7, p1, v5}, LQ2/y;->q(LQ2/w;Lu2/a;LQ2/x;LD2/e;I)LQ2/B;

    goto :goto_0

    :cond_5
    sget-object p1, Lq2/y;->a:Lq2/y;

    return-object p1
.end method
