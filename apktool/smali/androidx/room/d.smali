.class public final Landroidx/room/d;
.super Lw2/i;
.source "SourceFile"

# interfaces
.implements LD2/e;


# instance fields
.field public d:I

.field public synthetic e:Ljava/lang/Object;

.field public final synthetic f:Landroidx/room/v;

.field public final synthetic g:LT2/g;

.field public final synthetic h:[Ljava/lang/String;

.field public final synthetic i:Ljava/util/concurrent/Callable;


# direct methods
.method public constructor <init>(Landroidx/room/v;LT2/g;[Ljava/lang/String;Ljava/util/concurrent/Callable;Lu2/d;)V
    .locals 0

    iput-object p1, p0, Landroidx/room/d;->f:Landroidx/room/v;

    iput-object p2, p0, Landroidx/room/d;->g:LT2/g;

    iput-object p3, p0, Landroidx/room/d;->h:[Ljava/lang/String;

    iput-object p4, p0, Landroidx/room/d;->i:Ljava/util/concurrent/Callable;

    const/4 p1, 0x2

    invoke-direct {p0, p1, p5}, Lw2/i;-><init>(ILu2/d;)V

    return-void
.end method


# virtual methods
.method public final create(Ljava/lang/Object;Lu2/d;)Lu2/d;
    .locals 7

    new-instance v6, Landroidx/room/d;

    iget-object v3, p0, Landroidx/room/d;->h:[Ljava/lang/String;

    iget-object v4, p0, Landroidx/room/d;->i:Ljava/util/concurrent/Callable;

    iget-object v1, p0, Landroidx/room/d;->f:Landroidx/room/v;

    iget-object v2, p0, Landroidx/room/d;->g:LT2/g;

    move-object v0, v6

    move-object v5, p2

    invoke-direct/range {v0 .. v5}, Landroidx/room/d;-><init>(Landroidx/room/v;LT2/g;[Ljava/lang/String;Ljava/util/concurrent/Callable;Lu2/d;)V

    iput-object p1, v6, Landroidx/room/d;->e:Ljava/lang/Object;

    return-object v6
.end method

.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    check-cast p1, LQ2/w;

    check-cast p2, Lu2/d;

    invoke-virtual {p0, p1, p2}, Landroidx/room/d;->create(Ljava/lang/Object;Lu2/d;)Lu2/d;

    move-result-object p1

    check-cast p1, Landroidx/room/d;

    sget-object p2, Lq2/y;->a:Lq2/y;

    invoke-virtual {p1, p2}, Landroidx/room/d;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 14

    sget-object v0, Lv2/a;->d:Lv2/a;

    iget v1, p0, Landroidx/room/d;->d:I

    sget-object v2, Lq2/y;->a:Lq2/y;

    const/4 v3, 0x1

    if-eqz v1, :cond_1

    if-ne v1, v3, :cond_0

    invoke-static {p1}, Lq2/a;->e(Ljava/lang/Object;)V

    goto :goto_1

    :cond_0
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string v0, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_1
    invoke-static {p1}, Lq2/a;->e(Ljava/lang/Object;)V

    iget-object p1, p0, Landroidx/room/d;->e:Ljava/lang/Object;

    check-cast p1, LQ2/w;

    const/4 v1, -0x1

    const/4 v4, 0x6

    const/4 v5, 0x0

    invoke-static {v1, v4, v5}, LS2/l;->a(IILS2/a;)LS2/e;

    move-result-object v9

    new-instance v8, LA/A;

    iget-object v1, p0, Landroidx/room/d;->h:[Ljava/lang/String;

    invoke-direct {v8, v1, v9}, LA/A;-><init>([Ljava/lang/String;LS2/e;)V

    invoke-interface {v9, v2}, LS2/t;->l(Ljava/lang/Object;)Ljava/lang/Object;

    invoke-interface {p1}, LQ2/w;->n()Lu2/i;

    move-result-object v1

    sget-object v4, Landroidx/room/B;->d:LI0/E;

    invoke-interface {v1, v4}, Lu2/i;->f(Lu2/h;)Lu2/g;

    move-result-object v1

    if-nez v1, :cond_4

    iget-object v1, p0, Landroidx/room/d;->f:Landroidx/room/v;

    invoke-static {v1}, Landroidx/room/h;->c(Landroidx/room/v;)LQ2/s;

    move-result-object v1

    const/4 v4, 0x0

    const/4 v6, 0x7

    invoke-static {v4, v6, v5}, LS2/l;->a(IILS2/a;)LS2/e;

    move-result-object v4

    new-instance v13, Landroidx/room/c;

    iget-object v10, p0, Landroidx/room/d;->i:Ljava/util/concurrent/Callable;

    const/4 v12, 0x0

    iget-object v7, p0, Landroidx/room/d;->f:Landroidx/room/v;

    move-object v6, v13

    move-object v11, v4

    invoke-direct/range {v6 .. v12}, Landroidx/room/c;-><init>(Landroidx/room/v;LA/A;LS2/e;Ljava/util/concurrent/Callable;LS2/e;Lu2/d;)V

    const/4 v6, 0x2

    invoke-static {p1, v1, v5, v13, v6}, LQ2/y;->q(LQ2/w;Lu2/a;LQ2/x;LD2/e;I)LQ2/B;

    iput v3, p0, Landroidx/room/d;->d:I

    iget-object p1, p0, Landroidx/room/d;->g:LT2/g;

    invoke-static {p1, v4, v3, p0}, LT2/F;->h(LT2/g;LS2/i;ZLw2/c;)Ljava/lang/Object;

    move-result-object p1

    if-ne p1, v0, :cond_2

    goto :goto_0

    :cond_2
    move-object p1, v2

    :goto_0
    if-ne p1, v0, :cond_3

    return-object v0

    :cond_3
    :goto_1
    return-object v2

    :cond_4
    new-instance p1, Ljava/lang/ClassCastException;

    invoke-direct {p1}, Ljava/lang/ClassCastException;-><init>()V

    throw p1
.end method
