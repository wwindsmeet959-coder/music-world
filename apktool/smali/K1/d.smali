.class public final LK1/d;
.super Lw2/i;
.source "SourceFile"

# interfaces
.implements LD2/e;


# instance fields
.field public d:I

.field public final synthetic e:LK1/h;

.field public final synthetic f:LE2/w;

.field public final synthetic g:LE2/w;

.field public final synthetic h:LP1/i;

.field public final synthetic i:Ljava/lang/Object;

.field public final synthetic j:LE2/w;

.field public final synthetic k:LF1/c;


# direct methods
.method public constructor <init>(LK1/h;LE2/w;LE2/w;LP1/i;Ljava/lang/Object;LE2/w;LF1/c;Lu2/d;)V
    .locals 0

    iput-object p1, p0, LK1/d;->e:LK1/h;

    iput-object p2, p0, LK1/d;->f:LE2/w;

    iput-object p3, p0, LK1/d;->g:LE2/w;

    iput-object p4, p0, LK1/d;->h:LP1/i;

    iput-object p5, p0, LK1/d;->i:Ljava/lang/Object;

    iput-object p6, p0, LK1/d;->j:LE2/w;

    iput-object p7, p0, LK1/d;->k:LF1/c;

    const/4 p1, 0x2

    invoke-direct {p0, p1, p8}, Lw2/i;-><init>(ILu2/d;)V

    return-void
.end method


# virtual methods
.method public final create(Ljava/lang/Object;Lu2/d;)Lu2/d;
    .locals 9

    new-instance p1, LK1/d;

    iget-object v6, p0, LK1/d;->j:LE2/w;

    iget-object v7, p0, LK1/d;->k:LF1/c;

    iget-object v1, p0, LK1/d;->e:LK1/h;

    iget-object v2, p0, LK1/d;->f:LE2/w;

    iget-object v3, p0, LK1/d;->g:LE2/w;

    iget-object v4, p0, LK1/d;->h:LP1/i;

    iget-object v5, p0, LK1/d;->i:Ljava/lang/Object;

    move-object v0, p1

    move-object v8, p2

    invoke-direct/range {v0 .. v8}, LK1/d;-><init>(LK1/h;LE2/w;LE2/w;LP1/i;Ljava/lang/Object;LE2/w;LF1/c;Lu2/d;)V

    return-object p1
.end method

.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    check-cast p1, LQ2/w;

    check-cast p2, Lu2/d;

    invoke-virtual {p0, p1, p2}, LK1/d;->create(Ljava/lang/Object;Lu2/d;)Lu2/d;

    move-result-object p1

    check-cast p1, LK1/d;

    sget-object p2, Lq2/y;->a:Lq2/y;

    invoke-virtual {p1, p2}, LK1/d;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 11

    sget-object v0, Lv2/a;->d:Lv2/a;

    iget v1, p0, LK1/d;->d:I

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

    iget-object p1, p0, LK1/d;->f:LE2/w;

    iget-object p1, p1, LE2/w;->d:Ljava/lang/Object;

    move-object v4, p1

    check-cast v4, LJ1/m;

    iget-object p1, p0, LK1/d;->g:LE2/w;

    iget-object p1, p1, LE2/w;->d:Ljava/lang/Object;

    move-object v5, p1

    check-cast v5, LF1/b;

    iget-object p1, p0, LK1/d;->j:LE2/w;

    iget-object p1, p1, LE2/w;->d:Ljava/lang/Object;

    move-object v8, p1

    check-cast v8, LP1/m;

    iput v2, p0, LK1/d;->d:I

    iget-object v6, p0, LK1/d;->h:LP1/i;

    iget-object v7, p0, LK1/d;->i:Ljava/lang/Object;

    iget-object v9, p0, LK1/d;->k:LF1/c;

    iget-object v3, p0, LK1/d;->e:LK1/h;

    move-object v10, p0

    invoke-static/range {v3 .. v10}, LK1/h;->a(LK1/h;LJ1/m;LF1/b;LP1/i;Ljava/lang/Object;LP1/m;LF1/c;Lw2/c;)Ljava/lang/Object;

    move-result-object p1

    if-ne p1, v0, :cond_2

    return-object v0

    :cond_2
    :goto_0
    return-object p1
.end method
